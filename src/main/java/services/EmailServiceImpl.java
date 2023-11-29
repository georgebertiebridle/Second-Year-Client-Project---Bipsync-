package services;

import controller.EmailRequest;
import controller.EmailService;
import controller.JavaMailSender;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class EmailServiceImpl extends EmailService {

    @Autowired
    private JavaMailSender javaMailSender;

    @Override
    public void sendEmail(EmailRequest emailRequest) {

        SimpleMailMessage mailMessage = new SimpleMailMessage() {
            @Override
            public void setFrom(String s) {

            }

            @Override
            public void setText(Object msgBody) {

            }

            @Override
            public void setSubject(Object subject) {

            }
        };
        mailMessage.setFrom("abc@xyz");
        mailMessage.setFrom(emailRequest.getRecipient());
        mailMessage.setText(emailRequest.getMsgBody());
        mailMessage.setSubject(emailRequest.getSubject());
        javaMailSender.send(mailMessage);
    }
}