package uk.ac.cf.spring.Group13Project1.Contact;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

import java.text.DecimalFormat;
import java.util.List;

@Controller
@RestController
public class ContactController {


    private ContactService ContactService;

    public ContactController(ContactService aContactService) {
        this.ContactService = aContactService;
    }

    @GetMapping("/contacts")
    public ModelAndView getContacts() {
        ModelAndView modelAndView = new ModelAndView("contact/ContactList");
        List<Contact> Contacts = ContactService.getContacts();
        modelAndView.addObject("Contacts", Contacts);
        return modelAndView;
    }

    @GetMapping("/contacts/{id}")
    public ModelAndView getContacts(@PathVariable Long id) {
        ModelAndView modelAndView = new ModelAndView("contact/ContactList");
        Contact Contact = ContactService.getContactByID(id);
        modelAndView.addObject("Contact", Contact);
        return modelAndView;
    }

    @GetMapping("/addContact")
    public ModelAndView addContact() {
        ModelAndView modelAndView = new ModelAndView("contact/AddContactForm");
        ContactForm emptyContactForm = new ContactForm();
        modelAndView.addObject("menuItem", emptyContactForm);
        return modelAndView;
    }

    @PostMapping({"/Contacts","/Contacts/edit/{id}"})
    public ModelAndView addContact(@PathVariable(value = "id", required = false) Long id, @Valid @ModelAttribute("Contact") ContactForm Contact, BindingResult bindingResult, Model model) {

        if (bindingResult.hasErrors()) {
            ModelAndView modelAndView = new ModelAndView("contact/AddContactForm", model.asMap());
            return modelAndView;
        } else {
            Contact newContact = new Contact(Contact.getId(), Contact.getName(),Contact.getRole(),Contact.getEmail(),Contact.getPhone_number());
            ContactService.save(newContact);
            ModelAndView modelAndView = new ModelAndView("redirect:/contacts");
            return modelAndView;
        }
    }

}
