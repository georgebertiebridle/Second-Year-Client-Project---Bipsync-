package uk.ac.cf.spring.Group13Project1.security;

import com.structurizr.annotation.UsedByPerson;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
@UsedByPerson(name = "Heather", description = "Admin with checklist",technology = "http(s)")
public class LoginController {
    @GetMapping("/login")
    ModelAndView login() {
        ModelAndView modelAndView = new ModelAndView("/security/login");
        return modelAndView;
    }

}