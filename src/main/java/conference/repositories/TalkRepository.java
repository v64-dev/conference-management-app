package conference.repositories;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import conference.domain.Talk;

import java.util.List;
import java.util.Optional;

public interface TalkRepository extends JpaRepository<Talk, Long> {


    @EntityGraph(attributePaths =  {"speakers", "participants", "track", "rooms"})
    List<Talk> findAll();

    @Override
    @EntityGraph(attributePaths =  {"speakers", "participants", "track", "rooms"})
    Optional<Talk> findById(Long aLong);


    @EntityGraph(attributePaths = "speakers")
    List<Talk> findAllByOrderByIdAsc();




}

