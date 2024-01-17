package uk.ac.cf.spring.Group13Project1.forgottenPassword;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import uk.ac.cf.spring.Group13Project1.email.EmailDetails;
import uk.ac.cf.spring.Group13Project1.models.User;
import uk.ac.cf.spring.Group13Project1.registration.UserRepository;

@Service
public class ForgottenPasswordServiceImpl implements ForgottenPasswordService {

    @Autowired
    private JavaMailSender javaMailSender;
    @Autowired
    private UserRepository userRepository;

    @Value("${spring.mail.username}")
    private String sender;

    private PasswordEncoder passwordEncoder;

    @Autowired
    public ForgottenPasswordServiceImpl(PasswordEncoder passwordEncoder) {
        this.passwordEncoder = passwordEncoder;
    }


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
            return "Mail Sent Successfully";
        }
        catch (Exception e) {
            return "Error while Sending Mail";
        }
    }

    public User getUserByEmail(String email) { return userRepository.findUserByEmail(email); }


    public void saveResetToken(User user, String resetToken) {
        user.setResetToken(resetToken);

        userRepository.updateUser(user);
    }

//    encodes the password and sets the reset-token to null once password is updated
    public boolean resetPassword(String resetToken, String newPassword) {
        User user = userRepository.findUserByResetToken(resetToken);

        String encodedPassword = passwordEncoder.encode(newPassword);
        user.setPassword(encodedPassword);

        // Clear the reset token
        user.setResetToken(null);

        userRepository.updateUser(user);

        return true;
    }

}