package uk.ac.cf.spring.Group13Project1.itemTemplates;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.ModelAndView;
import uk.ac.cf.spring.Group13Project1.employees.EmployeeService;
import uk.ac.cf.spring.Group13Project1.items.ItemService;
import uk.ac.cf.spring.Group13Project1.models.Item;
import uk.ac.cf.spring.Group13Project1.models.ItemForm;
import uk.ac.cf.spring.Group13Project1.models.Template;
import uk.ac.cf.spring.Group13Project1.models.TemplateWrapper;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Controller
public class TemplatesController {

    private final ItemService itemService;
    private final TemplatesService templatesService;

    @Autowired
    public TemplatesController(ItemService itemService, TemplatesService templatesService) {
        this.itemService = itemService;
        this.templatesService = templatesService;
    }

    @GetMapping("/templates/create")
    public ModelAndView createTemplate() {
        Template newTemplate = new Template();
        newTemplate.setTemplateName("Template name");
        newTemplate = templatesService.saveTemplate(newTemplate);
        String redirectUrl = "redirect:/templates/create/" + newTemplate.getTemplateId();
        ModelAndView modelAndView = new ModelAndView(redirectUrl);
        return modelAndView;
    }

//    @GetMapping("/templates/create/{templateId}")
//    public ModelAndView createTemplateForm(@PathVariable String templateId) {
//        ModelAndView modelAndView = new ModelAndView("itemTemplates/createTemplate");
//        TemplateWrapper templateWrapper = new TemplateWrapper();
//        List<Item> allItems = templatesService.getItemsByOwner("tmp" + templateId);
//        Template template = templatesService.getTemplateById(templateId);
//        templateWrapper.setTemplate(template);
//        templateWrapper.setItemList(allItems);
//        modelAndView.addObject("templateWrapper", templateWrapper);
//        return modelAndView;
//    }

    @GetMapping("/templates/create/{templateId}")
    public ModelAndView createTemplateForm(@PathVariable String templateId) {
        ModelAndView modelAndView = new ModelAndView("itemTemplates/createTemplate");
        Template template = templatesService.getTemplateById(templateId);
        List<Item> allItems = templatesService.getItemsByOwner("tmp" + templateId);
        modelAndView.addObject("template", template);
        return modelAndView;
    }

    @GetMapping("/templates/{templateId}/addItem")
    public ModelAndView addTemplateItem(@PathVariable String templateId) {
        ModelAndView modelAndView = new ModelAndView("/items/createItem");
        String fullTemplateId = "tmp" + templateId;
        modelAndView.addObject("item", new Item(0L, "", "", null, false, fullTemplateId, null));
        return modelAndView;
    }

    @PostMapping("templates/create")
    public ModelAndView saveTemplate(@ModelAttribute("templateWrapper") TemplateWrapper templateWrapper) {
        ModelAndView modelAndView = new ModelAndView("redirect:/employees");
        Template template = templateWrapper.getTemplate();
        List<Item> itemList = templateWrapper.getItemList();
        template = templatesService.saveTemplate(template);
        return modelAndView;
    }

}
