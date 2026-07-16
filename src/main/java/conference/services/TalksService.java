package conference.services;


import conference.domain.Room;
import conference.domain.SpeakerProfile;
import conference.domain.Talk;
import conference.domain.Track;
import conference.repositories.RoomRepository;
import conference.repositories.SpeakerProfileRepository;
import conference.repositories.TalkRepository;
import conference.repositories.TrackRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import conference.forms.TalksForm;

import java.util.*;

@Service
public class TalksService {
    private final TalkRepository talkRepository;
    private final SpeakerProfileRepository speakerProfileRepository;
    private final TrackRepository trackRepository;
    private final RoomRepository roomRepository;

    public TalksService(TalkRepository talkRepository,
                        SpeakerProfileRepository speakerProfileRepository,
                        TrackRepository trackRepository,
                        RoomRepository roomRepository){
        this.talkRepository = talkRepository;
        this.speakerProfileRepository = speakerProfileRepository;
        this.trackRepository = trackRepository;
        this.roomRepository = roomRepository;
    }



    public Optional<Talk> findById(Long id){return talkRepository.findById(id);}
    public List<Talk> getTalks(){
        return talkRepository.findAllByOrderByIdAsc();
    }

    @Transactional
    public Talk registerTalk(TalksForm form){

        Track track = trackRepository.findById(form.getTrackId()).orElseThrow();

        Room room = roomRepository.findById(form.getRoomId()).orElseThrow();


        Talk talk = new Talk(
                track,
                room,
                form.getName()
                );
        for (Long id : form.getSpeakerIds()){
            SpeakerProfile speakerProfile = speakerProfileRepository.findById(id).orElseThrow();
            talk.getSpeakers().add(speakerProfile);
            talkRepository.save(talk);
            speakerProfile.getTalks().add(talk);
            speakerProfileRepository.save(speakerProfile);
        }

        track.addTalk(talk);
        room.addTalk(talk);


        trackRepository.save(track);
        roomRepository.save(room);
        talkRepository.save(talk);

        return talk;
    }

    @Transactional
    public Talk editTalk(TalksForm form, Long id){
        Track track = trackRepository.findById(form.getTrackId()).orElseThrow();

        Room room = roomRepository.findById(form.getRoomId()).orElseThrow();

        Talk talk = talkRepository.findById(id).orElseThrow();

        talk.setName(form.getName());

        Set<SpeakerProfile> speakers = new LinkedHashSet<>();



        for (SpeakerProfile old : talk.getSpeakers()){
            old.getTalks().remove(talk);
            speakerProfileRepository.save(old);
        }


        for (Long speakerId : form.getSpeakerIds()){
            SpeakerProfile speakerProfile = speakerProfileRepository.findById(speakerId).orElseThrow();
            speakers.add(speakerProfile);
            speakerProfile.getTalks().add(talk);
            speakerProfileRepository.save(speakerProfile);
        }



        talk.setSpeakers(speakers);


        talk.setTrack(track);
        talk.setRooms(room);
        talkRepository.save(talk);

        track.addTalk(talk);
        room.addTalk(talk);


        trackRepository.save(track);
        roomRepository.save(room);
        talkRepository.save(talk);

        return talk;


    }
}
