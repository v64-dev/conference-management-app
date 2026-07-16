package conference.services;


import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import conference.domain.Room;
import conference.repositories.RoomRepository;

import java.util.List;

@Service
public class RoomsService {
    private final RoomRepository  roomRepository;
    public  RoomsService(RoomRepository roomRepository){
        this.roomRepository = roomRepository;
    }

    @Transactional
    public List<Room> findAll(){
        return roomRepository.findAll();
    }
}
