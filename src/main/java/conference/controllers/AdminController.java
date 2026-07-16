package conference.controllers;


import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import conference.domain.AppUser;
import conference.domain.UserRoles;
import conference.services.AdminService;

import java.util.List;

@Controller
public class AdminController {

    private final AdminService adminService;
    public AdminController(AdminService adminService){
        this.adminService = adminService;
    }

    @GetMapping("/users")
    public String users(Model model){
        List<AppUser> users = adminService.listAllUsers();
        model.addAttribute("users", users);
        model.addAttribute("roles", adminService.getRoles());
        return "users";
    }

    @PostMapping("/change-role/{id}")
    public String users(@PathVariable Long id, Model model, @RequestParam("role") UserRoles role){
        if (! adminService.checkUserExistsById(id)){
            model.addAttribute("errorMessage", "User with such Id does not exist");
            model.addAttribute("roles", adminService.getRoles());
            return "error";
        }

        adminService.changeRole(id, role);
        return "redirect:/users";
    }
}
