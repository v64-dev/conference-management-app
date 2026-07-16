package conference.repositories;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import conference.domain.Track;

import java.util.List;

public interface TrackRepository extends JpaRepository<Track, Long> {

    @EntityGraph(attributePaths = "conference")
    List<Track> findAllByConferenceId(Long id);

    @EntityGraph(attributePaths = {"talks", "conference"})
    public List<Track> findAll();
}
