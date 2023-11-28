package uk.ac.cf.spring.Group13Project1.checklist;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;
import uk.ac.cf.spring.Group13Project1.models.Employee;
import uk.ac.cf.spring.Group13Project1.models.Item;
import uk.ac.cf.spring.Group13Project1.models.ItemForm;

import java.io.BufferedReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
public class ChecklistController {

    private final ChecklistService checklistService;

    public ChecklistController(ChecklistService checklistService) { this.checklistService = checklistService; }

    @GetMapping("/employees/checklist/{id}")
    public ModelAndView checklist(@PathVariable("id") Long id) {
        ModelAndView modelAndView = new ModelAndView("checklist/viewChecklist");
        List<Item> checklistItems = checklistService.getItemsByEmployee(id);
        Employee employee = checklistService.getEmployeeById(id);
        modelAndView.addObject("checklistItems", checklistItems);
        modelAndView.addObject("employee", employee);
        modelAndView.addObject("itemForm", new ItemForm(checklistItems));

        return modelAndView;
    }

    @PostMapping("item/check")
    public ModelAndView updateItem(@ModelAttribute("checklistItems") List<Item> checklistItems) {
        ModelAndView modelAndView = new ModelAndView("redirect:/employees/viewEmployees");
        System.out.println(Arrays.toString(checklistItems.toArray()));
        return modelAndView;
    }

}
