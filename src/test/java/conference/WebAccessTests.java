package conference;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import conference.repositories.AppUserRepository;
import conference.repositories.ConferenceRepository;
import conference.repositories.TalkRepository;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.model;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;

@SpringBootTest
@AutoConfigureMockMvc
class WebAccessTests {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private AppUserRepository appUserRepository;

    @Autowired
    private ConferenceRepository conferenceRepository;

    @Autowired
    private TalkRepository talkRepository;



    @Test
    void conferenceCatalogueIsPublic() throws Exception {
        mockMvc.perform(get("/conferences"))
                .andExpect(status().isOk())
                .andExpect(view().name("conferences"))
                .andExpect(model().attributeExists("conferences"));
    }

    @Test
    void anonymousUserIsSentToLoginForAdminPage() throws Exception {
        mockMvc.perform(get("/users"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/login"));
    }

    @Test
    void failedLoginShowsAnErrorMessage() throws Exception {
        mockMvc.perform(get("/login").queryParam("error"))
                .andExpect(status().isOk())
                .andExpect(view().name("login"))
                .andExpect(model().attribute("globalError", "Invalid username or password."));
    }

    @Test
    @WithMockUser(roles = "SPEAKER")
    void speakerCannotOpenAdminPage() throws Exception {
        mockMvc.perform(get("/users"))
                .andExpect(status().isForbidden());
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    void administratorCanOpenUserManagement() throws Exception {
        mockMvc.perform(get("/users"))
                .andExpect(status().isOk())
                .andExpect(view().name("users"))
                .andExpect(model().attributeExists("users", "roles"));
    }


    @Test
    @WithMockUser(roles = "EVENT_MANAGER")
    void eventManagerCanOpenTalkCreation() throws Exception {
        mockMvc.perform(get("/create/talk"))
                .andExpect(status().isOk())
                .andExpect(view().name("create-talk"))
                .andExpect(model().attributeExists("tracks", "rooms", "speakers"));
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    void roleChangeRequiresCsrfToken() throws Exception {
        mockMvc.perform(post("/change-role/1").param("role", "SPEAKER"))
                .andExpect(status().isForbidden());

        mockMvc.perform(post("/change-role/999999")
                        .with(csrf())
                        .param("role", "SPEAKER"))
                .andExpect(status().isOk())
                .andExpect(view().name("error"));
    }

    @Test
    void invalidParticipantRegistrationDoesNotCreateUser() throws Exception {
        String username = "invalid-short-password";

        mockMvc.perform(post("/participant/registration")
                        .with(csrf())
                        .param("username", username)
                        .param("password", "short")
                        .param("email", "candidate@example.com"))
                .andExpect(status().isOk())
                .andExpect(view().name("participant-registration"))
                .andExpect(model().attributeHasFieldErrors("participantRegistrationForm", "password"));

        assertFalse(appUserRepository.existsByUsername(username));
    }

    @Test
    @WithMockUser(roles = "EVENT_MANAGER")
    void invalidConferenceFormDoesNotCreateConference() throws Exception {
        long conferencesBefore = conferenceRepository.count();

        mockMvc.perform(post("/create/conference")
                        .with(csrf())
                        .param("name", ""))
                .andExpect(status().isOk())
                .andExpect(view().name("create-conference"))
                .andExpect(model().attributeHasFieldErrors("createConferenceForm", "name"));

        assertEquals(conferencesBefore, conferenceRepository.count());
    }


    @Test
    @WithMockUser(roles = "EVENT_MANAGER")
    void invalidTalkFormDoesNotCreateTalk() throws Exception {
        long talksBefore = talkRepository.count();

        mockMvc.perform(post("/create/talk")
                        .with(csrf())
                        .param("name", ""))
                .andExpect(status().isOk())
                .andExpect(view().name("create-talk"))
                .andExpect(model().attributeHasFieldErrors(
                        "createTalkForm", "name", "trackId", "roomId"));

        assertEquals(talksBefore, talkRepository.count());
    }
}
