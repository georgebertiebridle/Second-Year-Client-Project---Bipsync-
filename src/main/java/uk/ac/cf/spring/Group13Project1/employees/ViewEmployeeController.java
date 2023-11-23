package uk.ac.cf.spring.Group13Project1.employees;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.ModelAndView;
import uk.ac.cf.spring.Group13Project1.employees.models.Employee;
import uk.ac.cf.spring.Group13Project1.employees.models.Item;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@RestController
public class ViewEmployeeController {

    @Autowired
    private final EmployeeService employeeService;

    ViewEmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @GetMapping("/employees/viewEmployees")
    public ModelAndView landing() {
        ModelAndView modelAndView = new ModelAndView("employees/viewEmployees");

        List<Employee> allEmployees = employeeService.getEmployees();
        List<Employee> completeEmployees = new ArrayList<>();
        List<Employee> openEmployees = new ArrayList<>();

        for (int i = 0; i < allEmployees.size(); i++) {
            Boolean isComplete = employeeService.isChecklistComplete(allEmployees.get(i));
            if (isComplete) {
                completeEmployees.add(allEmployees.get(i));
            } else {
                openEmployees.add(allEmployees.get(i));
            }
        }
        modelAndView.addObject("openEmployees", openEmployees);
        modelAndView.addObject("completeEmployees", completeEmployees);
        return modelAndView;
    }

}
