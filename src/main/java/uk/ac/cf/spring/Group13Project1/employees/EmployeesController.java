package uk.ac.cf.spring.Group13Project1.employees;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;
import uk.ac.cf.spring.Group13Project1.models.Employee;
import uk.ac.cf.spring.Group13Project1.models.Item;

import java.util.ArrayList;
import java.util.List;

@RestController
public class EmployeesController {

    private final EmployeeService employeeService;

    @Autowired
    public EmployeesController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @GetMapping("/employees/{id}/edit")
    public ModelAndView showEditEmployeeForm(@PathVariable Long id) {
        Employee employee = employeeService.getEmployeeById(id);

        ModelAndView modelAndView = new ModelAndView("/employees/editEmployee");
        modelAndView.addObject("employee", employee);

        return modelAndView;
    }

    @PostMapping("/employees/update")
    public ModelAndView updateEmployee(@ModelAttribute @Valid Employee updatedEmployee) {
        employeeService.updateEmployee(updatedEmployee);

        ModelAndView modelAndView = new ModelAndView("redirect:/employees/viewEmployees");
        modelAndView.addObject("message", "Successfully updated");

        return modelAndView;
    }

//    @GetMapping("/items/edit/{id}")
//    public ModelAndView showEditItemForm(@PathVariable Long id) {
//        Item item = employeeService.getItemById(id);
//        ModelAndView modelAndView = new ModelAndView("/items/editItem");
//        modelAndView.addObject("item", item);
//        return modelAndView;
//    }

//    @PostMapping("/items/update")
//    public ModelAndView updateItem(@ModelAttribute @Valid Item updatedItem) {
//        employeeService.updateItem(updatedItem);
//
//        ModelAndView modelAndView = new ModelAndView("redirect:/employees/viewEmployees");
//        modelAndView.addObject("message", "Successfully updated");
//
//        return modelAndView;
//    }

//    @GetMapping("/items/create/{employeeId}")
//    public ModelAndView showCreateItemForm(@PathVariable Long employeeId) {
//        ModelAndView modelAndView = new ModelAndView("/items/createItem");
//        Long employee = employeeService.getEmployeeById(employeeId).getId();
//
//        modelAndView.addObject("item", new Item(0L, "", "", null, false, employee, null));
//        modelAndView.addObject("employee", employee);
//        return modelAndView;
//    }
//
//    @PostMapping("/items/create")
//    public ModelAndView createItem(@ModelAttribute("item") Item item) {
//        System.out.println("Received employeeId: " + item.getEmployeeId());
//        Long employeeId = item.getEmployeeId();
//
//        item.setEmployeeId(employeeId);
//
//        employeeService.save(item);
//
//        ModelAndView modelAndView = new ModelAndView("redirect:/employees/viewEmployees");
//        modelAndView.addObject("message", "Successfully created");
//
//        return modelAndView;
//    }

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

//    @GetMapping("/item/{id}")
//    public ModelAndView getItem(@PathVariable Long id) {
//        ModelAndView modelAndView = new ModelAndView("items/viewItem");
//
//        Item item = employeeService.getItemById(id);
//        modelAndView.addObject("item", item);
//        return modelAndView;
//    }


}
