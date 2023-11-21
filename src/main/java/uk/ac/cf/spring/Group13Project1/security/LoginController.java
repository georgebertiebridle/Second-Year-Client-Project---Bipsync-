package uk.ac.cf.spring.Group13Project1.security;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class LoginController {
    @GetMapping("/login")
    String login() {
        System.out.println("Logging in to the system");

        return "/security/login";
    }

    @GetMapping("/logout")
    String logout() {
        return "/security/login";
    }
}