package conference.domain;


import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

import java.util.LinkedHashSet;
import java.util.Set;

@Entity
public class Conference {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    private String name;


    @OneToMany(mappedBy = "conference")
    private Set<Track> tracks = new LinkedHashSet<>();


    public Conference(){}
    public Conference(String name){
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Set<Track> getTracks() {
        return tracks;
    }

    public void addTrack(Track track){this.tracks.add(track);
    track.setConference(this);}

    public void setTracks(Set<Track> tracks) {
        this.tracks = tracks;
    }
}
