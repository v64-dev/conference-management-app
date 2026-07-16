package conference.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import conference.domain.ParticipantProfile;

import java.util.Optional;

public interface ParticipantProfileRepository extends JpaRepository<ParticipantProfile, Long> {

    @Query("select distinct p from ParticipantProfile  p join fetch p.user where p.user.username = :username")
    Optional<ParticipantProfile> findByUserUsername(String username);


}
