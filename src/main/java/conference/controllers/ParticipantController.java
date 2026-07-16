package conference.controllers;


import jakarta.validation.Valid;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import conference.forms.ParticipantDeleteRegistrationForm;
import conference.forms.ParticipantRegisterTalkForm;
import conference.forms.ParticipantRegistrationForm;

import conference.services.ParticipantService;
import conference.services.TalksService;

@Controller
public class ParticipantController {

    private final ParticipantService participantService;
    private final TalksService talksService;

    public ParticipantController(ParticipantService participantRegistrationService, TalksService talksService){
        this.participantService = participantRegistrationService;
        this.talksService = talksService;
    }

    @GetMapping("/participant/registration")
    public String participantRegistration(Model model){
        model.addAttribute("participantRegistrationForm", new ParticipantRegistrationForm());
        return "participant-registration";
    }


    @PostMapping("/participant/registration")
    public String participantRegistration(@Valid @ModelAttribute("participantRegistrationForm") ParticipantRegistrationForm participantRegistrationForm,
                                          BindingResult bindingResult){



        if (bindingResult.hasErrors()){
            return "participant-registration";
        }

        participantService.registerParticipant(participantRegistrationForm, bindingResult);

        if (bindingResult.hasErrors()){
            return "participant-registration";
        }

        return "redirect:/login";
    }



    @GetMapping("/participant/register-talk")
    public String registerTalk(Model model){
        model.addAttribute("registerTalkForm", new ParticipantRegisterTalkForm());
        model.addAttribute("talks", talksService.getTalks());

        return "participant-register-talk";
    }

    @PostMapping("/participant/register-talk")
    public String registerTalk(@Valid @ModelAttribute("registerTalkForm") ParticipantRegisterTalkForm form,
                               BindingResult bindingResult,
                               Authentication authentication,
                               RedirectAttributes redirectAttributes,
                               Model model){
        if (bindingResult.hasErrors()){
            model.addAttribute("talks", talksService.getTalks());
            return "participant-register-talk";
        }

        String username = authentication.getName();
        participantService.participantRegisterTalk(form, username, bindingResult);

        if (bindingResult.hasErrors()){
            model.addAttribute("talks", talksService.getTalks());
            return "participant-register-talk";
        }



        redirectAttributes.addFlashAttribute("participantTalks", participantService.participantGetRegisteredTalks(username));
        return "redirect:/participant/view-talk-registrations";
    }

    @GetMapping("participant/view-talk-registrations")
    public String participantViewTalkRegistrations(Model model, Authentication authentication){
        model.addAttribute("participantTalks", participantService.participantGetRegisteredTalks(authentication.getName()));
        return "view-talk-registrations";
    }


    @GetMapping("/participant/cancel-registration")
    public String cancelRegistration(Model model, Authentication authentication){
        model.addAttribute("deleteForm", new ParticipantDeleteRegistrationForm());
        model.addAttribute("participantTalks", participantService.findAllParticipantTalks(authentication.getName()));
        return "participant-cancel-registration";
    }


    @PostMapping("/participant/cancel-registration")
    public String cancelRegistration(@Valid @ModelAttribute("deleteForm") ParticipantDeleteRegistrationForm form,
                                     BindingResult bindingResult,
                                     Authentication authentication,
                                     Model model){
        String username = authentication.getName();

        if (bindingResult.hasErrors()){
            model.addAttribute("participantTalks", participantService.findAllParticipantTalks(username));
            return "participant-cancel-registration";
        }

        participantService.participantCancelRegistration(form, username, bindingResult);

        if (bindingResult.hasErrors()){
            model.addAttribute("participantTalks", participantService.findAllParticipantTalks(username));
            return "participant-cancel-registration";
        }

        return "redirect:/participant/view-talk-registrations";
    }


}



