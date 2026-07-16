package conference.domain;


import jakarta.persistence.*;
import jakarta.validation.constraints.Size;

import java.util.LinkedList;
import java.util.List;

@Entity
public class Room {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Size(min=1)
    private String number;

    public Room(){}
    public Room(String number){this.number = number;}

    @OneToMany(mappedBy = "rooms")
    private List<Talk> talks = new LinkedList<>();


    public void addTalk(Talk talk){this.talks.add(talk);}

    public String getNumber() {
        return number;
    }

    public void setNumber(String number) {
        this.number = number;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public List<Talk> getTalks() {
    return talks;
}

public void setTalks(List<Talk> talks) {
    this.talks = talks;
}}


