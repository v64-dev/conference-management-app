package conference.forms;

import jakarta.validation.constraints.Size;

public class SpeakerChangeBioForm {
    @Size(max = 1000, message = "Bio must be 1000 characters or fewer")
    private  String bio;
    public SpeakerChangeBioForm(String bio){
        this.bio = bio;
    }

    public SpeakerChangeBioForm(){}

    public String getBio() {
        return bio;
    }

    public void setBio(String bio) {
        this.bio = bio;
    }
}
