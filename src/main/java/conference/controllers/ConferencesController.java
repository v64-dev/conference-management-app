package conference.controllers;

import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import conference.domain.Conference;
import conference.forms.CreateConferenceForm;
import conference.services.ConferenceService;
import conference.services.TracksService;

import java.util.List;
import java.util.Optional;

@Controller
public class ConferencesController {
    private final ConferenceService conferenceService;
    private final TracksService tracksService;

    public ConferencesController(ConferenceService conferenceService, TracksService tracksService){
        this.conferenceService = conferenceService;
        this.tracksService = tracksService;
    }

    @GetMapping({"/", "/conferences"})
    public String conferences(Model model){
        
        List<Conference> conferences = conferenceService.findAll();
        model.addAttribute("conferences", conferences);

        return "conferences";
    }

    @GetMapping("/conferences/{id}")
    public String conferenceDetails(@PathVariable long id, Model model){

        Optional<Conference> maybeConference = conferenceService.findById(id);
        if (maybeConference.isEmpty()){
            return "error";
        }

        model.addAttribute("conferenceTalks", conferenceService.getConferenceTalks(id));



        model.addAttribute("conference", maybeConference.get());
        return "conference-details";
    }


    @GetMapping("/create/conference")
    public String createConference(Model model){
        model.addAttribute("createConferenceForm", new CreateConferenceForm());
        model.addAttribute("tracks", tracksService.findAll());

        return "create-conference";
    }

    @PostMapping("/create/conference")
    public String createConference(@Valid @ModelAttribute("createConferenceForm") CreateConferenceForm form,
                                   BindingResult bindingResult,
                                   Model model){

        if (bindingResult.hasErrors()){
            model.addAttribute("tracks", tracksService.findAll());
            return "create-conference";
        }

        conferenceService.createConference(form);
        return "redirect:/conferences";


    }
}
