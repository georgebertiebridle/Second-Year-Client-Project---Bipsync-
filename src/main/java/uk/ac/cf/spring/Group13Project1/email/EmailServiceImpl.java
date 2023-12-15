package uk.ac.cf.spring.Group13Project1.email;

import java.io.File;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.FileSystemResource;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;
import uk.ac.cf.spring.Group13Project1.Repositories.contact.ContactRepository;
import uk.ac.cf.spring.Group13Project1.Repositories.employee.EmployeeRepository;
import uk.ac.cf.spring.Group13Project1.Repositories.item.ItemRepository;
import uk.ac.cf.spring.Group13Project1.models.Contact;
import uk.ac.cf.spring.Group13Project1.models.Employee;
import uk.ac.cf.spring.Group13Project1.models.Item;

@Service
public class EmailServiceImpl implements EmailService {

    @Autowired private JavaMailSender javaMailSender;
    @Autowired private ItemRepository itemRepository;
    @Autowired private ContactRepository contactRepository;
    @Autowired private EmployeeRepository employeeRepository;

    @Value("${spring.mail.username}") private String sender;

    public String objectSendMail(EmailDetails details)
    {
        try {
            SimpleMailMessage mailMessage
                    = new SimpleMailMessage();
            mailMessage.setFrom(sender);
            mailMessage.setTo(details.getRecipient());
            mailMessage.setText(details.getMsgBody());
            mailMessage.setSubject(details.getSubject());

            javaMailSender.send(mailMessage);
            return "Mail Sent Successfully...";
        }
        catch (Exception e) {
            return "Error while Sending Mail";
        }
    }

    public EmailDetails bindEmailDetails(String recipient, String subject, String body) {
        EmailDetails emailDetails = new EmailDetails();
        emailDetails.setRecipient(recipient);
        emailDetails.setSubject(subject);
        emailDetails.setMsgBody(body);
        return emailDetails;
    }



    public Item getItemById(Long id) { return itemRepository.getItemById(id); }
    public Contact getContactById(Long id) { return contactRepository.getContactByID(id); }
    public Employee getEmployeeById(Long id) { return employeeRepository.getEmployeeById(id); }

}