package uk.ac.cf.spring.Group13Project1.employees;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

@RestController
public class EmployeesController {

    private final EmployeesService employeesService;

    @Autowired
    public EmployeesController(EmployeesService employeesService) {
        this.employeesService = employeesService;
    }

    @GetMapping("/employees/edit/{id}")
    public ModelAndView showEditForm(@PathVariable Long id) {
        Employees employee = employeesService.getEmployeeById(id);

        ModelAndView modelAndView = new ModelAndView("/employees/editEmployee");
        modelAndView.addObject("employee", employee);

        return modelAndView;
    }

    @PostMapping("/employees/update")
    public String updateEmployee(@ModelAttribute Employees updatedEmployee) {
        employeesService.updateEmployee(updatedEmployee);
        return "successfully updated";
    }


}
