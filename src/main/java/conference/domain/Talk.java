package conference.domain;

import jakarta.persistence.*;
import jakarta.validation.constraints.Size;

import java.util.LinkedHashSet;
import java.util.Set;

@Entity
public class Talk {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Size(min=3)
    private String name;



    @ManyToMany(mappedBy = "talks")
    Set<SpeakerProfile> speakers = new LinkedHashSet<>();

    @ManyToMany(mappedBy = "talks")
    Set<ParticipantProfile> participants = new LinkedHashSet<>();

    @ManyToOne
    private Track track;

    @ManyToOne
    private Room rooms;

    public Talk(){}


    public Talk(Track track, Room room, String name){
        this.name = name;
        this.track = track;
        this.rooms = room;
    }

    public void removeParticipant(ParticipantProfile participantProfile){
        this.participants.removeIf(participantProfile1 -> participantProfile1.equals(participantProfile));
    }

    public void addParticipant(ParticipantProfile participantProfile){
        this.participants.add(participantProfile);
        participantProfile.addTalk(this);
    }



    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }


    public Room getRooms() {
        return rooms;
    }

    public void setRooms(Room rooms) {
        this.rooms = rooms;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Track getTrack() {
        return track;
    }

    public void setTrack(Track track) {
        this.track = track;
    }

    public Set<ParticipantProfile> getParticipants() {
    return participants;}


    public void setParticipants(Set<ParticipantProfile> participants) {
    this.participants = participants;
    }

    public Set<SpeakerProfile> getSpeakers() {
    return speakers;
}
    public void setSpeakers(Set<SpeakerProfile> speakers) {
    this.speakers = speakers;
}}


