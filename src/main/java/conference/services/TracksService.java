package conference.services;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import conference.domain.Track;
import conference.repositories.TrackRepository;

import java.util.List;

@Service
public class TracksService {
    private final TrackRepository trackRepository;
    public TracksService(TrackRepository trackRepository){
        this.trackRepository = trackRepository;
    }

    @Transactional
    public List<Track> findAll(){
        return trackRepository.findAll();
    }
}
