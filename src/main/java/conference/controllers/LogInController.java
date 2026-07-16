package conference.controllers;


import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import conference.forms.LoginForm;

@Controller
public class LogInController {

    @GetMapping("/login")
    public String login(@RequestParam(required = false) String error, Model model){
        model.addAttribute("loginForm", new LoginForm());
        if (error != null) {
            model.addAttribute("globalError", "Invalid username or password.");
        }
        return "login";
    }

}
