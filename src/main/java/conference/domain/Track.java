package conference.domain;


import jakarta.persistence.*;
import jakarta.validation.constraints.Size;

import java.util.ArrayList;
import java.util.List;

@Entity
public class Track {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Size(min=3)
    private String name;


    @OneToMany(mappedBy = "track")
    private List<Talk> talks = new ArrayList<>();

    @ManyToOne
    private Conference conference;


    public Track(){}
    public Track(String name, Conference conference){
        this.name = name;
        this.conference = conference;
    }


    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Conference getConference() {
        return conference;
    }

    public void setConference(Conference conference) {
        this.conference = conference;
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


    public void addTalk(Talk talk){
        this.talks.add(talk);
        talk.setTrack(this);
    }

    public void setTalks(List<Talk> talks) {
        this.talks = talks;
    }
}
