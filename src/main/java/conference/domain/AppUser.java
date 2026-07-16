package conference.domain;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Entity
public class AppUser {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column
    @NotBlank
    private String username;

    @Column
    @NotBlank
    private String password;

    @Column
    @NotNull
    private UserRoles role;

    @OneToOne
    private SpeakerProfile speakerProfile;

    @OneToOne
    private ParticipantProfile participantProfile;


    public AppUser(){}

    public AppUser(String username, String password, UserRoles role){
        this.username = username;
        this.password = password;
        this.role = role;


    }

    public UserRoles getRole() {
        return role;
    }

    public void setRole(UserRoles role) {
        this.role = role;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public SpeakerProfile getSpeakerProfile() {
        return speakerProfile;
    }

    public void setSpeakerProfile(SpeakerProfile speakerProfile) {
        this.speakerProfile = speakerProfile;
    }

    public ParticipantProfile getParticipantProfile() {
        return participantProfile;
    }

    public void setParticipantProfile(ParticipantProfile participantProfile) {
        this.participantProfile = participantProfile;
    }
}
