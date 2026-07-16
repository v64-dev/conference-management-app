package conference.controllers;


import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import conference.domain.SpeakerProfile;
import conference.domain.Talk;
import conference.forms.TalksForm;
import conference.repositories.TalkRepository;
import conference.services.RoomsService;
import conference.services.SpeakerService;
import conference.services.TalksService;
import conference.services.TracksService;

import java.util.Optional;
import java.util.stream.Collectors;

@Controller
public class TalksController {
    private final TalksService talksService;
    private final TalkRepository talkRepository;
    private final TracksService tracksService;
    private final RoomsService roomsService;
    private final SpeakerService speakerService;

    public TalksController(TalksService talksService, TalkRepository talkRepository, TracksService tracksService, RoomsService roomsService, SpeakerService speakerService){
        this.talksService = talksService;
        this.talkRepository = talkRepository;
        this.tracksService = tracksService;
        this.roomsService = roomsService;
        this.speakerService = speakerService;
    }

    @GetMapping("/talks/{id}")
    public String talkDetails(@PathVariable Long id, Model model){
        Optional<Talk> maybeTalk = talksService.findById(id);

        if (maybeTalk.isEmpty()){
            return "error";
        }

        Talk talk = maybeTalk.get();

        model.addAttribute("speakerNames", talk.getSpeakers().stream().map(s -> s.getUser().getUsername()).toList());
        model.addAttribute("talk", talk);
        return "talk-details";
    }

    @GetMapping("/create/talk")
    public String createTalk(Model model){
        model.addAttribute("createTalkForm", new TalksForm());
        model.addAttribute("tracks", tracksService.findAll());
        model.addAttribute("rooms", roomsService.findAll());
        model.addAttribute("speakers", speakerService.findAll());

        return "create-talk";
    }

    @PostMapping("/create/talk")
    public String createTalk(@Valid @ModelAttribute("createTalkForm") TalksForm form,
                             BindingResult bindingResult,
                             Model model){
        if (bindingResult.hasErrors()){
            model.addAttribute("tracks", tracksService.findAll());
            model.addAttribute("rooms", roomsService.findAll());
            model.addAttribute("speakers", speakerService.findAll());
            return "create-talk";
        }



        Talk talk = talksService.registerTalk(form);
        return "redirect:/talks/" + talk.getId();

    }

    @GetMapping("/edit/talk/{id}")
    public String editTalk(@PathVariable Long id,
                           Model model){


        Optional<Talk> maybeTalk = talksService.findById(id);

        if (maybeTalk.isEmpty()){
            return "error";
        }
        Talk talk = maybeTalk.get();

        TalksForm talkFormUpdated = new TalksForm();
        talkFormUpdated.setName(talk.getName());
        talkFormUpdated.setRoomId(talk.getRooms().getId());
        talkFormUpdated.setTrackId(talk.getTrack().getId());
        talkFormUpdated.setSpeakerIds(talk.getSpeakers().stream().map(SpeakerProfile::getId).collect(Collectors.toSet()));




        model.addAttribute("editTalkForm", talkFormUpdated);
        model.addAttribute("talkId", id);
        model.addAttribute("tracks", tracksService.findAll());
        model.addAttribute("rooms", roomsService.findAll());
        model.addAttribute("speakers", speakerService.findAll());
        return "edit-talk";


    }

    @PostMapping("/edit/talk/{id}")
    public String editTalkPost(@Valid @ModelAttribute("editTalkForm") TalksForm form,
                           @PathVariable Long id,
                           BindingResult bindingResult,
                           Model model){
        Optional<Talk> maybeTalk = talksService.findById(id);

        if (maybeTalk.isEmpty()){
            return "error";
        }
        Talk talk = maybeTalk.get();

        if (bindingResult.hasErrors()){
            model.addAttribute("talkId", id);
            model.addAttribute("tracks", tracksService.findAll());
            model.addAttribute("rooms", roomsService.findAll());
            model.addAttribute("speakers", speakerService.findAll());
            model.addAttribute("talk", talk);
            return "edit-talk";
        }




        Talk editTalk = talksService.editTalk(form, id);



        return "redirect:/talks/" + editTalk.getId();

    }

}
