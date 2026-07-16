package conference.forms;

import jakarta.validation.constraints.NotBlank;

import java.util.LinkedHashSet;
import java.util.Set;

public class CreateConferenceForm {

    @NotBlank
    private String name;
    private Set<Long> trackIds = new LinkedHashSet<>();





    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }


    public Set<Long> getTrackIds() {
        return trackIds;
    }

    public void setTrackIds(Set<Long> trackIds) {
        this.trackIds = trackIds;
    }
}
