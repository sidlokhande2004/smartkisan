package com.smartkisan.controller;

import com.smartkisan.model.User;
import com.smartkisan.service.UserService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
public class HomeController {
    private final UserService users;
    public HomeController(UserService users){this.users=users;}
    @GetMapping("/") public String home(){return "index";}
    @GetMapping("/login") public String login(){return "login";}
    @GetMapping("/register") public String register(Model m){m.addAttribute("user",new User());return "register";}
    @PostMapping("/register")
    public String register(@Valid @ModelAttribute("user") User user,BindingResult result,Model m){
        if(result.hasErrors()) return "register";
        try{users.registerFarmer(user);return "redirect:/login?registered=true";}
        catch(IllegalArgumentException e){m.addAttribute("registrationError",e.getMessage());return "register";}
    }
    @GetMapping("/dashboard") public String dashboard(){return "redirect:/farmer/dashboard";}
}
