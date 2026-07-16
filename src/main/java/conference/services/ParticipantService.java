package conference.services;

import conference.domain.AppUser;
import conference.domain.ParticipantProfile;
import conference.domain.Talk;
import conference.domain.UserRoles;
import conference.repositories.AppUserRepository;
import conference.repositories.ParticipantProfileRepository;
import conference.repositories.TalkRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.BindingResult;
import conference.forms.ParticipantDeleteRegistrationForm;
import conference.forms.ParticipantRegisterTalkForm;
import conference.forms.ParticipantRegistrationForm;


import java.util.List;
import java.util.Set;

@Service
public class ParticipantService {

    private final AppUserRepository appUserRepository;
    private final TalkRepository talkRepository;
    private final ParticipantProfileRepository participantProfileRepository;
    private final PasswordEncoder passwordEncoder;

    ParticipantService(AppUserRepository appUserRepository,
                       TalkRepository talkRepository,
                       ParticipantProfileRepository participantProfileRepository,
                       PasswordEncoder passwordEncoder){
        this.appUserRepository = appUserRepository;
        this.talkRepository = talkRepository;
        this.passwordEncoder = passwordEncoder;
        this.participantProfileRepository = participantProfileRepository;
    }

    @Transactional
    public void registerParticipant(ParticipantRegistrationForm form, BindingResult bindingResult){


        if (appUserRepository.existsByUsername(form.getUsername())){
            bindingResult.rejectValue("username", "participant.username", "Provided username is occupied");
            return;
        }

        AppUser user = new AppUser(form.getUsername(), passwordEncoder.encode(form.getPassword()), UserRoles.PARTICIPANT);

        ParticipantProfile profile = new ParticipantProfile();
        user.setParticipantProfile(profile);
        profile.setUser(user);

        profile.setEmail(form.getEmail());


        appUserRepository.save(user);
        participantProfileRepository.save(profile);
    }

    public Set<Talk> participantGetRegisteredTalks(String username){
        ParticipantProfile participantProfile = participantProfileRepository.findByUserUsername(username).orElseThrow();
        return participantProfile.getTalks();
    }

    @Transactional
    public void participantRegisterTalk(ParticipantRegisterTalkForm form, String username, BindingResult bindingResult){
        if (! talkRepository.existsById(form.getTalkId())){
            bindingResult.rejectValue("talkId", "invalid.talkId");
            return;
        }

        Talk talk = talkRepository.findById(form.getTalkId()).orElseThrow();
        ParticipantProfile participantProfile = participantProfileRepository.findByUserUsername(username).orElseThrow();

        talk.addParticipant(participantProfile);

    }

    @Transactional
    public Set<Talk> findAllParticipantTalks(String username){
        ParticipantProfile participantProfile = participantProfileRepository.findByUserUsername(username).orElseThrow();
        return participantProfile.getTalks();
    }


    @Transactional
    public void participantCancelRegistration(ParticipantDeleteRegistrationForm form, String username, BindingResult bindingResult){
        ParticipantProfile participantProfile = participantProfileRepository.findByUserUsername(username).orElseThrow();
        List<Long> talks = talkRepository.findAll().stream().filter(t -> t.getParticipants().contains(participantProfile))
                .map(Talk::getId).toList();

        if (! talks.contains(form.getRegistrationId())){

            bindingResult.rejectValue("registrationId", "registrationId.invalid", "Select one of your registered talks");
            return;
        }

        Talk talk = talkRepository.findById(form.getRegistrationId()).orElseThrow();


        participantProfile.removeTalk(talk.getId());
        talk.removeParticipant(participantProfile);
    }
}
