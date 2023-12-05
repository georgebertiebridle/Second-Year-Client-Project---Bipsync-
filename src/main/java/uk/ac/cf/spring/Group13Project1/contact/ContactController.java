package uk.ac.cf.spring.Group13Project1.contact;

import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;
import uk.ac.cf.spring.Group13Project1.models.Contact;
import uk.ac.cf.spring.Group13Project1.models.ContactForm;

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
        modelAndView.addObject("contacts", Contacts);
        return modelAndView;
    }

    @GetMapping("/contacts/{id}")
    public ModelAndView getContacts(@PathVariable Long id) {
        ModelAndView modelAndView = new ModelAndView("contact/ContactDetails");
        Contact Contact = ContactService.getContactByID(id);
        modelAndView.addObject("contact", Contact);
        return modelAndView;
    }

    @GetMapping("/contacts/create")
    public ModelAndView addContact() {
        ModelAndView modelAndView = new ModelAndView("contact/AddContactForm");
        ContactForm emptyContactForm = new ContactForm();
        modelAndView.addObject("contact", emptyContactForm);
        return modelAndView;
    }

    @GetMapping("/contacts/{id}/edit")
    public ModelAndView editContact(@PathVariable("id") Long id) {
        ModelAndView modelAndView = new ModelAndView("contact/AddContactForm");

        Contact contactToUpdate = ContactService.getContactByID(id);

        ContactForm contactForm = new ContactForm(contactToUpdate.getId(),contactToUpdate.getName(),contactToUpdate.getRole(),contactToUpdate.getEmail(),contactToUpdate.getPhone_number());

        modelAndView.addObject("contact", contactForm);
        return modelAndView;
    }

    @PostMapping({"/contacts","/contacts/{id}/edit"})
    public ModelAndView addContact(@PathVariable(value = "id", required = false) Long id,
                                   @Valid @ModelAttribute("contact") ContactForm Contact,
                                   BindingResult bindingResult,
                                   Model model) {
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
