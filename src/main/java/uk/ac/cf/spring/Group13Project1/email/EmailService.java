package uk.ac.cf.spring.Group13Project1.email;

import uk.ac.cf.spring.Group13Project1.models.Contact;
import uk.ac.cf.spring.Group13Project1.models.Employee;
import uk.ac.cf.spring.Group13Project1.models.Item;

public interface EmailService {

    String sendSimpleMail(EmailDetails details);
    String sendMailWithAttachment(EmailDetails details);

    Item getItemById(Long id);
    Contact getContactById(Long id);
    Employee getEmployeeById(Long id);

}