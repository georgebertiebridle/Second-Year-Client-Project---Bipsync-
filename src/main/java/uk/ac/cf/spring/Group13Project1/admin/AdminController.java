package uk.ac.cf.spring.Group13Project1.admin;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.ModelAndView;
import uk.ac.cf.spring.Group13Project1.employee.Employee;

import java.util.List;

@Controller
public class AdminController {

    @GetMapping("/addEmployee")
    public ModelAndView addEmployee() {
        ModelAndView modelAndView = new ModelAndView("admin/AddEmployeeForm");
        return modelAndView;
    }

    @PostMapping("/Employees")
    public ModelAndView addEmployee(Employee Employee) {
        System.out.println(Employee);
        ModelAndView modelAndView = new ModelAndView("redirect:/AddEmployeeForm");
        return modelAndView;
    }
}
