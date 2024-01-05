package uk.ac.cf.spring.Group13Project1.forgottenPassword;


import uk.ac.cf.spring.Group13Project1.email.EmailDetails;
import uk.ac.cf.spring.Group13Project1.models.User;

public interface ForgottenPasswordService {

    String objectSendMail(EmailDetails details);
    User getUserByEmail(String email);
    void saveResetToken(User user, String resetToken);
    boolean resetPassword(String resetToken, String newPassword);
}