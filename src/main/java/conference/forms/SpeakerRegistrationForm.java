package conference.forms;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class SpeakerRegistrationForm {

    @NotBlank
    private String username;

    @NotBlank
    @Size(min = 8, message = "Password must be min. 8 characters long")
    private String password;


    @Size(max = 1000, message = "Bio must be 1000 characters or fewer")
    private String bio;

    @NotBlank
    @Email
    private String email;


    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getBio() {
        return bio;
    }

    public void setBio(String bio) {
        this.bio = bio;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
