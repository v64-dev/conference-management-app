package conference.forms;

import jakarta.validation.constraints.NotNull;

public class ParticipantRegisterTalkForm {
    @NotNull
    private Long talkId;



    public Long getTalkId() {
        return talkId;
    }

    public void setTalkId(Long talkId) {
        this.talkId = talkId;
    }


}
