package uk.ac.cf.spring.Group13Project1.email;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import uk.ac.cf.spring.Group13Project1.models.Contact;
import uk.ac.cf.spring.Group13Project1.models.Item;

@RestController
public class EmailController {

    @Autowired private EmailService emailService;


    @GetMapping("/email/{itemId}")
    public String testMail(@PathVariable Long itemID) {

        Item item = emailService.getItemById(itemID);
        Contact contact = emailService.getContactById(item.getContactsId());

        EmailDetails emailDetails = new EmailDetails();
        emailDetails.setRecipient(contact.getEmail());
        emailDetails.setSubject("Wink wink");
        emailDetails.setMsgBody("Hello good friend ;)");
        emailService.sendSimpleMail(emailDetails);

        return "Done something";
    }


}