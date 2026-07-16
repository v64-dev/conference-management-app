package conference.forms;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.LinkedHashSet;
import java.util.Set;

public class TalksForm {

    @NotNull
    private Long trackId;

    @NotNull
    private Long roomId;

    @NotBlank
    private String name;
    private Set<Long> speakerIds = new LinkedHashSet<>();




    public Set<Long> getSpeakerIds() {
        return speakerIds;
    }

    public void setSpeakerIds(Set<Long> speakerIds) {
        this.speakerIds = speakerIds;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }


    public Long getTrackId() {
        return trackId;
    }

    public void setTrackId(Long trackId) {
        this.trackId = trackId;
    }

    public Long getRoomId() {
        return roomId;
    }

    public void setRoomId(Long roomId) {
        this.roomId = roomId;
    }
}
