package conference.repositories;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import conference.domain.AppUser;

import java.util.List;
import java.util.Optional;

public interface AppUserRepository extends JpaRepository<AppUser, Long> {

    Optional<AppUser> findByUsername(String username);


    @EntityGraph(attributePaths = {"role", "speakerProfile", "participantProfile"})
    List<AppUser> findAll();

    boolean existsByUsername(String username);
}