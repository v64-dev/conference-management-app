package conference.repositories;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import conference.domain.Conference;

import java.util.Optional;

public interface ConferenceRepository extends JpaRepository<Conference, Long> {

    @EntityGraph("tracks")
    Optional<Conference> findById(Long id);



}
