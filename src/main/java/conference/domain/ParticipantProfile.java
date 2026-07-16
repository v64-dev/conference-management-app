package conference.domain;


import jakarta.persistence.*;

import java.util.*;

@Entity
public class ParticipantProfile {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToMany
    private Set<Talk> talks = new LinkedHashSet<>();

    @OneToOne(mappedBy = "participantProfile")
    private AppUser user;

    private String email;



    public ParticipantProfile(){}

    public ParticipantProfile(AppUser user){
        this.user = user;
    }

    public void removeTalk(Long talkId){this.talks.removeIf(t -> Objects.equals(t.getId(), talkId));}


    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void addTalk(Talk talk){
        this.talks.add(talk);
    }

    public AppUser getUser() {
        return user;
    }

    public void setUser(AppUser user) {
        this.user = user;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }


    public Set<Talk> getTalks() {
        return talks;
    }

    public void setTalks(Set<Talk> talks) {
        this.talks = talks;
    }
}
