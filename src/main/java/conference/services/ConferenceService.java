package conference.services;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import conference.domain.Conference;
import conference.domain.Talk;
import conference.domain.Track;
import conference.forms.CreateConferenceForm;
import conference.repositories.ConferenceRepository;
import conference.repositories.TrackRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class ConferenceService {
    private final ConferenceRepository conferenceRepository;
    private final TrackRepository trackRepository;
    public ConferenceService(ConferenceRepository conferenceRepository,
                             TrackRepository trackRepository){
        this.conferenceRepository = conferenceRepository;
        this.trackRepository = trackRepository;
    }

    public List<Conference> findAll(){
        return conferenceRepository.findAll();
    }

    public Optional<Conference> findById(Long id) {
        return conferenceRepository.findById(id);
    }



    @Transactional
    public List<Talk> getConferenceTalks(Long id){

        List<Track> tracks = trackRepository.findAllByConferenceId(id);
        List<Talk> talks = new ArrayList<>();
        for (Track track : tracks){
            talks.addAll(track.getTalks());
        }
        return talks;


    }


    @Transactional
    public Conference createConference(CreateConferenceForm form){
        Conference conference = new Conference(form.getName());
        for (Long id : form.getTrackIds()){
            Track track = trackRepository.findById(id).orElseThrow();
            conference.getTracks().add(track);

            if (track.getConference() != null){
                track.getConference().getTracks().remove(track);
            }

            track.setConference(conference);
            trackRepository.save(track);
        }

        return conferenceRepository.save(conference);


    }
}
