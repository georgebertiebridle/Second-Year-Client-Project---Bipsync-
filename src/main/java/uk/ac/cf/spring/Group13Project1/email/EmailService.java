package uk.ac.cf.spring.Group13Project1.email;

import uk.ac.cf.spring.Group13Project1.models.Contact;
import uk.ac.cf.spring.Group13Project1.models.Employee;
import uk.ac.cf.spring.Group13Project1.models.Item;

public interface EmailService {

    String objectSendMail(EmailDetails details);
    EmailDetails bindEmailDetails(String recipient, String subject, String body);

    Item getItemById(Long id);
    Contact getContactById(Long id);
    Employee getEmployeeById(Long id);

}