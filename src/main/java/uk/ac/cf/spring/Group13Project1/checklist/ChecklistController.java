package uk.ac.cf.spring.Group13Project1.checklist;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.http.MediaType;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;
import uk.ac.cf.spring.Group13Project1.models.Employee;
import uk.ac.cf.spring.Group13Project1.models.Item;
import uk.ac.cf.spring.Group13Project1.models.ItemForm;
import uk.ac.cf.spring.Group13Project1.models.User;
import uk.ac.cf.spring.Group13Project1.registration.UserService;


import java.io.BufferedReader;
import java.io.IOException;
import java.util.*;
import java.util.stream.Collectors;

@RestController
public class ChecklistController {

    private final ChecklistService checklistService;
    private UserService userService;

    public ChecklistController(ChecklistService checklistService, UserService userService) {
        this.checklistService = checklistService;
        this.userService = userService;
    }

    @GetMapping("/employees/checklist/{id}")
    public ModelAndView checklist(@PathVariable("id") Long id) {
        ModelAndView modelAndView = new ModelAndView("checklist/viewChecklist");
        List<Item> checklistItems = checklistService.getItemsByEmployee(id);
        Employee employee = checklistService.getEmployeeById(id);
        ItemForm itemForm = new ItemForm();
        itemForm.setItemList(checklistItems);
//        modelAndView.addObject("checklistItems", checklistItems);
        modelAndView.addObject("employee", employee);
        modelAndView.addObject("itemForm", itemForm);

        return modelAndView;
    }





//    @PostMapping("/item/check")
//    public ModelAndView updateItem(@ModelAttribute("itemForm") ItemForm itemForm, BindingResult result) {
//        ModelAndView modelAndView = new ModelAndView("redirect:/employees/viewEmployees");
//        System.out.println(itemForm.getItemList() != null ? itemForm.getItemList().size() : "null list");
//        return modelAndView;
//    }

}
