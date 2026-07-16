package conference.services;

import conference.domain.*;
import conference.repositories.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;


import java.util.LinkedList;
import java.util.List;

import static conference.domain.UserRoles.*;


@Component
public class InitialSeedService implements CommandLineRunner {

    private  final ConferenceRepository conferenceRepository;
    private  final TalkRepository talkRepository;
    private  final TrackRepository trackRepository;
    private  final SpeakerProfileRepository speakerProfileRepository;
    private  final ParticipantProfileRepository participantProfileRepository;
    private  final RoomRepository roomRepository;
    private final AppUserRepository appUserRepository;
    private final PasswordEncoder passwordEncoder;

    public InitialSeedService(ConferenceRepository conferenceRepository,
                              TalkRepository talkRepository,
                              TrackRepository trackRepository,
                              SpeakerProfileRepository speakerProfileRepository,
                              ParticipantProfileRepository participantProfileRepository,
                              RoomRepository roomRepository,
                              AppUserRepository appUserRepository,
                              PasswordEncoder passwordEncoder){
        this.conferenceRepository = conferenceRepository;
        this.participantProfileRepository = participantProfileRepository;
        this.talkRepository = talkRepository;
        this.trackRepository = trackRepository;
        this.speakerProfileRepository = speakerProfileRepository;
        this.roomRepository = roomRepository;
        this.appUserRepository = appUserRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    public void run(String... args){
            for (int i=1; i<9; i++){
                AppUser user = new AppUser("speaker"  + i, passwordEncoder.encode("password" + i), SPEAKER);
                SpeakerProfile speakerProfile = new SpeakerProfile();

                user.setSpeakerProfile(speakerProfile);
                speakerProfile.setUser(user);

                speakerProfile.setEmail("speaker" + i + "@example.com");
                speakerProfile.setBio("Demo speaker profile for local development.");

                appUserRepository.save(user);
                speakerProfileRepository.save(speakerProfile);
            }

            for (int i=1; i<9; i++){
                AppUser user = new AppUser("participant"  + i, passwordEncoder.encode("password" + i), PARTICIPANT);
                ParticipantProfile profile = new ParticipantProfile();
                user.setParticipantProfile(profile);
                profile.setUser(user);

                profile.setEmail("participant" + i + "@example.com");

                appUserRepository.save(user);
                participantProfileRepository.save(profile);

            }

        for (int i=1; i<6; i++){
            appUserRepository.save(new AppUser("event_manager"  + i, passwordEncoder.encode("password" + i), EVENT_MANAGER));
        }

        for (int i=1; i<6; i++){
            appUserRepository.save(new AppUser("admin"  + i, passwordEncoder.encode("password" + i), ADMIN));
        }

        List<String> conferenceNames = List.of(
                "Backend Engineering Summit",
                "Cloud Native Forum",
                "Modern Java Days",
                ".NET Developer Meetup",
                "Software Architecture Conference",
                "Web Platform Sessions",
                "Data Engineering Exchange",
                "Testing and Delivery Forum",
                "Developer Experience Day",
                "Open Source Community Meetup"
        );
        List<String> trackNames = List.of(
                "Spring and Java",
                "Cloud Platforms",
                "Backend Architecture",
                ".NET and C#",
                "System Design",
                "Web Applications",
                "Data and Persistence",
                "Quality Engineering",
                "Developer Tools",
                "Open Source"
        );
        List<String> talkNames = List.of(
                "Building Maintainable Spring Services",
                "Deploying Applications with Confidence",
                "Practical REST API Design",
                "Reliable Background Processing in .NET",
                "Choosing Clear Service Boundaries",
                "Accessible Server-Rendered Interfaces",
                "Transactions and Data Consistency",
                "Testing Web Applications End to End",
                "Improving the Local Development Loop",
                "Contributing to an Existing Codebase"
        );

        List<Track> tracks = new LinkedList<>();
        for (int i = 0; i < conferenceNames.size(); i++){
            Conference conference = new Conference(conferenceNames.get(i));
            conferenceRepository.save(conference);

            Track track = new Track(trackNames.get(i), conference);
            conference.addTrack(track);

            tracks.add(track);
            conferenceRepository.save(conference);
            trackRepository.save(track);
        }

        List<Room> rooms = new LinkedList<>();
        for (int i = 1; i<6; i++){
            Room room = roomRepository.save(new Room("A" + i));
            rooms.add(room);

        }

        for (int i = 0; i < talkNames.size(); i++){
            Track track = tracks.get(i);
            Room room = rooms.get(i % rooms.size());
            Talk talk = new Talk(track, room, talkNames.get(i));
            talkRepository.save(talk);

            for (int j = 0; j < 3; j++){
                long participantId = ((i + j) % 8) + 1L;
                ParticipantProfile participantProfile = participantProfileRepository.findById(participantId).orElseThrow();
                participantProfile.getTalks().add(talk);
                participantProfileRepository.save(participantProfile);
            }

            for (int j = 0; j < 2; j++){
                long speakerId = ((i + j) % 8) + 1L;
                SpeakerProfile speakerProfile = speakerProfileRepository.findById(speakerId).orElseThrow();
                speakerProfile.getTalks().add(talk);
                speakerProfileRepository.save(speakerProfile);
            }


            talk.setRooms(room);
            room.addTalk(talk);

            roomRepository.save(room);

            track.addTalk(talk);
            talk.setTrack(track);
            trackRepository.save(track);
            talkRepository.save(talk);
        }


    }
}
