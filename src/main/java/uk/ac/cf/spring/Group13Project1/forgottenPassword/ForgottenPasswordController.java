package uk.ac.cf.spring.Group13Project1.forgottenPassword;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;
import uk.ac.cf.spring.Group13Project1.email.EmailDetails;
import uk.ac.cf.spring.Group13Project1.models.User;

import java.util.UUID;

@RestController
public class ForgottenPasswordController {

    @Autowired
    private ForgottenPasswordService forgottenPasswordService;

// handleForgotPasswordForm triggers when an email account has been submitted.
// it sends an email with a link to reset the user's password.
// the resetToken is randomly generated and appended to the link
    @PostMapping("/forgot-password")
    public ModelAndView handleForgotPasswordForm(@RequestParam("email") String email) {

        if (email != null && !email.isEmpty()) {
            User user = forgottenPasswordService.getUserByEmail(email);

            if (user != null) {
                String resetToken = generateResetToken();

                forgottenPasswordService.saveResetToken(user, resetToken);

                EmailDetails emailDetails = new EmailDetails();
                emailDetails.setRecipient(user.getEmail());

                String messageBody = "";
                String subject = "Forgotten password email";


                String resetPasswordLink = "https://localhost:8443/reset-password?token=" + resetToken;

                messageBody +=
                        "\n     Hi " + user.getUsername() + "," +
                        "\n      " +
                        "\n     Forgot your password?  " +
                        "\n     We received a request to reset the password for your account. " +
                        "\n      " +
                        "\n     Click here to reset your password: " + resetPasswordLink;

                emailDetails.setMsgBody(messageBody);
                emailDetails.setSubject(subject);
                forgottenPasswordService.objectSendMail(emailDetails);

                ModelAndView modelAndView = new ModelAndView("redirect:/security/login");
                return modelAndView;
            }
        }
        return null;
    }

    private String generateResetToken() {
        return UUID.randomUUID().toString();
    }


    @GetMapping("/reset-password")
    public ModelAndView showResetPasswordForm(@RequestParam(name = "token") String resetToken) {
        ModelAndView modelAndView = new ModelAndView("security/resetPassword");
        System.out.println("Received resetToken: " + resetToken);

        modelAndView.addObject("resetToken", resetToken);
        return modelAndView;
    }


    @PostMapping("/reset-password")
    public ModelAndView handleResetPasswordForm(@RequestParam(name = "token") String resetToken,
                                          @RequestParam(name = "newPassword") String newPassword) {

        ModelAndView modelAndView = new ModelAndView("security/login");

        boolean passwordResetSuccessful = forgottenPasswordService.resetPassword(resetToken, newPassword);

        if (passwordResetSuccessful) {
            return modelAndView;
        }
        return null;
    }

    @GetMapping("/forgot-password")
    public ModelAndView showForgotPasswordForm() {
        ModelAndView modelAndView = new ModelAndView("security/forgottenPassword");

        return modelAndView;
    }


}