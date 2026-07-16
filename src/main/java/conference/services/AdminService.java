package conference.services;


import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import conference.domain.AppUser;
import conference.domain.ParticipantProfile;
import conference.domain.SpeakerProfile;
import conference.domain.UserRoles;
import conference.repositories.AppUserRepository;
import conference.repositories.ParticipantProfileRepository;
import conference.repositories.SpeakerProfileRepository;

import java.util.Arrays;
import java.util.List;

@Service
public class AdminService {
    private final AppUserRepository appUserRepository;
    private final ParticipantProfileRepository participantProfileRepository;
    private final SpeakerProfileRepository speakerProfileRepository;

    public AdminService(AppUserRepository appUserRepository,
                        ParticipantProfileRepository participantProfileRepository,
                        SpeakerProfileRepository speakerProfileRepository){
        this.appUserRepository = appUserRepository;
        this.participantProfileRepository = participantProfileRepository;
        this.speakerProfileRepository = speakerProfileRepository;
    }

    public List<AppUser> listAllUsers(){
        return appUserRepository.findAll();
    }

    public boolean checkUserExistsById(long id){
        return appUserRepository.existsById(id);
    }

    @Transactional
    public void changeRole(long id, UserRoles role){
        AppUser user = appUserRepository.findById(id).orElseThrow();

        if (role == UserRoles.PARTICIPANT && user.getParticipantProfile() == null){
            ParticipantProfile profile = new ParticipantProfile(user);
            participantProfileRepository.save(profile);
            user.setParticipantProfile(profile);
        }

        if (role == UserRoles.SPEAKER && user.getSpeakerProfile() == null){
            SpeakerProfile profile = new SpeakerProfile(user, "", null);
            speakerProfileRepository.save(profile);
            user.setSpeakerProfile(profile);
        }

        user.setRole(role);
        appUserRepository.save(user);
    }

    public List<UserRoles> getRoles(){
        return Arrays.stream(UserRoles.values()).toList();
    }
}
