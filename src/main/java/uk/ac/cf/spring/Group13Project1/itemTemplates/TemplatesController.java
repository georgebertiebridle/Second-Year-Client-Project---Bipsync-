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

import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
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

    @GetMapping("/templates")
    public ModelAndView viewTemplates() {
        ModelAndView modelAndView = new ModelAndView("itemTemplates/viewTemplates");
        List<Template> templates = templatesService.getTemplates();
        System.out.println(templates.toString());
        modelAndView.addObject("templates", templates);
        return modelAndView;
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

    @GetMapping("/templates/create/{templateId}")
    public ModelAndView createTemplateForm(@PathVariable String templateId) {
        ModelAndView modelAndView = new ModelAndView("itemTemplates/createTemplate");
        Template template = templatesService.getTemplateById(templateId);
        List<Item> allItems = templatesService.getItemsByOwner("tmp" + templateId);
        modelAndView.addObject("items", allItems);
        modelAndView.addObject("template", template);
        return modelAndView;
    }

    @GetMapping("/templates/{templateId}/{templateName}/addItem")
    public ModelAndView addTemplateItem(@PathVariable Long templateId, @PathVariable String templateName) {
        ModelAndView modelAndView = new ModelAndView("/items/createItem");
        Template template = new Template();
        template.setTemplateId(templateId);
        template.setTemplateName(templateName);
        templatesService.updateTemplate(template);
        String fullTemplateId = "tmp" + templateId;
        java.sql.Date dueDate = new java.sql.Date(0L);
        modelAndView.addObject("item", new Item(0L, "", "", dueDate, false, fullTemplateId, null));
        return modelAndView;
    }

    @PostMapping("templates/create")
    public ModelAndView saveTemplate(@ModelAttribute("template") Template template) {

        System.out.println("TEMPLATE ID: " + template.getTemplateId());
        System.out.println("TEMPLATE NAME: " + template.getTemplateName());

        Template newTemplate = new Template();
        newTemplate.setTemplateId(template.getTemplateId());
        newTemplate.setTemplateName(template.getTemplateName());

        System.out.println("TEMPLATE 2 ID: " + newTemplate.getTemplateId());
        System.out.println("TEMPLATE 2 NAME: " + newTemplate.getTemplateName());

        template = templatesService.updateTemplate(newTemplate);

        System.out.println("RETURNED TEMPLATE: " + template.toString());

        ModelAndView modelAndView = new ModelAndView("redirect:/templates");
        return modelAndView;
    }

}
