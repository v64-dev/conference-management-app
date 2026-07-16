package conference.controllers;

import jakarta.validation.Valid;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import conference.domain.SpeakerProfile;
import conference.forms.SpeakerChangeBioForm;
import conference.forms.SpeakerRegistrationForm;
import conference.services.SpeakerService;

@Controller
public class SpeakerController {
    private final SpeakerService speakerRegistrationService;
    public SpeakerController(SpeakerService speakerRegistrationService){
        this.speakerRegistrationService = speakerRegistrationService;
    }



    @GetMapping("/speaker/view-talks")
    public String speakerViewTalks(Model model, Authentication authentication){
        String username = authentication.getName();

        model.addAttribute("talks", speakerRegistrationService.speakerViewTalks(username));

        return "speaker-talks";
    }

    @GetMapping("/speaker/registration")
    public String speakerRegistration(Model model){
        model.addAttribute("speakerRegistrationFrom", new SpeakerRegistrationForm());
        return "speaker-registration";
    }


    @PostMapping("/speaker/registration")
    public String speakerRegistration(@Valid @ModelAttribute("speakerRegistrationFrom") SpeakerRegistrationForm speakerRegistrationForm,
                                          BindingResult bindingResult){



        if (bindingResult.hasErrors()){
            return "speaker-registration";
        }

        speakerRegistrationService.registerSpeaker(speakerRegistrationForm, bindingResult);

        if (bindingResult.hasErrors()){
            return "speaker-registration";
        }

        return "redirect:/login";
    }


    @GetMapping("/speaker/change-bio")
    public String speakerChangeBio(Model model, Authentication authentication){
        String currentBio = speakerRegistrationService.getBioByUsername(authentication.getName());
        model.addAttribute("currentBio", currentBio);
        model.addAttribute("speakerChangeBioForm", new SpeakerChangeBioForm(currentBio));
        return "speaker-change-bio";
    }


    @PostMapping("/speaker/change-bio")
    public String speakerChangeBio(@Valid @ModelAttribute("speakerChangeBioForm") SpeakerChangeBioForm form,
                                   BindingResult bindingResult,
                                   Model model,
                                   Authentication authentication){
        if (bindingResult.hasErrors()){
            model.addAttribute("currentBio", speakerRegistrationService.getBioByUsername(authentication.getName()));
            return "speaker-change-bio";
        }

        speakerRegistrationService.changeBioByUsername(authentication.getName(), form.getBio());
        return "redirect:/speaker/profile";
    }

    @GetMapping("/speaker/profile")
    public String speakerProfile(Model model, Authentication authentication){
        SpeakerProfile speakerProfile = speakerRegistrationService.findByUserUsername(authentication.getName());
        model.addAttribute("username", speakerProfile.getUser().getUsername());
        model.addAttribute("email", speakerProfile.getEmail());
        model.addAttribute("bio", speakerProfile.getBio());
        return "speaker-profile";
    }
    
}
