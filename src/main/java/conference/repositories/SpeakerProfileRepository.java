package conference.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import conference.domain.SpeakerProfile;

import java.util.Optional;

public interface SpeakerProfileRepository extends JpaRepository<SpeakerProfile, Long> {
    Optional<SpeakerProfile> findByUserUsername(String username);
}
