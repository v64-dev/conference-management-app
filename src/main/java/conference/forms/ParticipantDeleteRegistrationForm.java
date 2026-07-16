package conference.forms;

import jakarta.validation.constraints.NotNull;

public class ParticipantDeleteRegistrationForm {
    @NotNull
    public Long registrationId;

    public Long getRegistrationId() {
        return registrationId;
    }

    public void setRegistrationId(Long registrationId) {
        this.registrationId = registrationId;
    }
}
