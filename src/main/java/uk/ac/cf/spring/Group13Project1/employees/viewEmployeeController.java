package uk.ac.cf.spring.Group13Project1.employees;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.ModelAndView;

@RestController
public class viewEmployeeController {

    @GetMapping("/employees/viewEmployees")
    public ModelAndView landing() {
        ModelAndView modelAndView = new ModelAndView("employees/viewEmployees");
        return modelAndView;
    }

}
