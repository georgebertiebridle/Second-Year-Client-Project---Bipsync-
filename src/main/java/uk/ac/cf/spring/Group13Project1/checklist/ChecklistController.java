package uk.ac.cf.spring.Group13Project1.checklist;

import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;
import uk.ac.cf.spring.Group13Project1.models.Employee;
import uk.ac.cf.spring.Group13Project1.models.Item;
import uk.ac.cf.spring.Group13Project1.models.ItemForm;

import java.util.Arrays;
import java.util.List;

@RestController
public class ChecklistController {

    private final ChecklistService checklistService;

    public ChecklistController(ChecklistService checklistService) { this.checklistService = checklistService; }

    @GetMapping("/employees/{id}/checklist")
    public ModelAndView checklist(@PathVariable("id") Long id) {
        ModelAndView modelAndView = new ModelAndView("checklist/viewChecklist");
        List<Item> checklistItems = checklistService.getItemsByEmployee(id);
        Employee employee = checklistService.getEmployeeById(id);
        ItemForm itemForm = new ItemForm();
        itemForm.setItemList(checklistItems);
        modelAndView.addObject("employee", employee);
        modelAndView.addObject("itemForm", itemForm);
        return modelAndView;
    }

    @PostMapping("/items/check")
    public ModelAndView updateItem(@ModelAttribute("itemForm") ItemForm itemForm) {
        ModelAndView modelAndView = new ModelAndView("redirect:/employees");
        List<Item> itemList = itemForm.getItemList();
        for (Item item : itemList) {
            checklistService.updateItem(item);
            Item update = checklistService.getItemById(item.getId());
            System.out.println("PI: " + item.toString());
            System.out.println("DB: " + update.toString());
        }
        return modelAndView;
    }

}
