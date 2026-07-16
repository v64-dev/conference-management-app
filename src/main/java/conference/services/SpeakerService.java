package conference.services;

import conference.domain.AppUser;
import conference.domain.SpeakerProfile;
import conference.domain.Talk;
import conference.domain.UserRoles;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.BindingResult;
import conference.forms.SpeakerRegistrationForm;
import conference.repositories.AppUserRepository;
import conference.repositories.SpeakerProfileRepository;

import java.util.List;
import java.util.Set;

@Service
public class SpeakerService {

    private final SpeakerProfileRepository speakerProfileRepository;
    private final AppUserRepository appUserRepository;
    private final PasswordEncoder passwordEncoder;

    SpeakerService(SpeakerProfileRepository repository,
                   AppUserRepository appUserRepository,
                   PasswordEncoder passwordEncoder){
        this.speakerProfileRepository = repository;
        this.appUserRepository = appUserRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public List<SpeakerProfile> findAll(){
        return speakerProfileRepository.findAll();
    }



    public SpeakerProfile findByUserUsername(String username){
        return speakerProfileRepository.findByUserUsername(username).orElseThrow();
    }
    public String getBioByUsername(String username){
        SpeakerProfile speakerProfile = speakerProfileRepository.findByUserUsername(username).orElseThrow();
        return speakerProfile.getBio();
    }

    @Transactional
    public SpeakerProfile changeBioByUsername(String username, String bio){
        SpeakerProfile speakerProfile = speakerProfileRepository.findByUserUsername(username).orElseThrow();
        speakerProfile.setBio(bio);
        return speakerProfileRepository.save(speakerProfile);

    }

    public Set<Talk> speakerViewTalks(String username){
        SpeakerProfile speakerProfile = speakerProfileRepository.findByUserUsername(username).orElseThrow();
        return speakerProfile.getTalks();
    }



    @Transactional
    public void registerSpeaker(SpeakerRegistrationForm form, BindingResult bindingResult){


        if (appUserRepository.existsByUsername(form.getUsername())){
            bindingResult.rejectValue("username", "speaker.username", "Provided username is occupied");
            return;
        }


        AppUser user = new AppUser(
                form.getUsername(),
                passwordEncoder.encode(form.getPassword()),
                UserRoles.SPEAKER
        );

        SpeakerProfile speakerProfile = new SpeakerProfile();
        user.setSpeakerProfile(speakerProfile);
        speakerProfile.setUser(user);


        speakerProfile.setEmail(form.getEmail());
        speakerProfile.setBio(form.getBio());
        appUserRepository.save(user);
        speakerProfileRepository.save(speakerProfile);

    }



}
