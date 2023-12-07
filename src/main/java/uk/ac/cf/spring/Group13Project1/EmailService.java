//package uk.ac.cf.spring.Group13Project1;
//
//
//import jakarta.annotation.PostConstruct;
//import jakarta.mail.MessagingException;
//import jakarta.mail.internet.MimeMessage;
//import org.springframework.core.io.FileSystemResource;
//import org.springframework.mail.javamail.JavaMailSender;
//import org.springframework.mail.javamail.MimeMessageHelper;
//import org.springframework.stereotype.Service;
//
//import java.io.File;
//import java.util.Date;
//import java.util.Objects;
//
//
//@Service
//public class EmailService {
//
//
//    private final JavaMailSender javaMailSender;
//
//
//    public EmailService(JavaMailSender javaMailSender) {
//        this.javaMailSender = javaMailSender;
//    }
//    @PostConstruct
//    public void sendEmailWithAttachment() throws MessagingException {
//        MimeMessage mimeMessage = javaMailSender.createMimeMessage();
//
//        MimeMessageHelper mimeMessageHelper = new MimeMessageHelper(mimeMessage, true);
//
//        mimeMessageHelper.setFrom("benjones127777@gmail.com");
//        mimeMessageHelper.setTo("newstarterbipsync@gmail.com");
//        mimeMessageHelper.setText("Hello, I am Ben (Head of IT). I have enrolled you as a new employee onto our Employee Database, please go to attached link where you will be taken to a form page to fill out all specific information before your first day with us very soon. Glad to have you on the team and, I hope you enjoy your time at Bipsync. See you soon, Ben");
//        mimeMessageHelper.setSubject("Welcome to Bipsync!");
//        if (mimeMessage.getSentDate() == null) {
//            mimeMessage.setSentDate(new Date());
//        }
//            FileSystemResource fileSystemResource = new FileSystemResource(new File("C:\\Users\\c21065983\\Degree\\Year 2- Client Project (Actual Project)\\ase-year-2-group-13-project-1\\src\\main\\resources\\static\\images\\BipSyncLogo.png"));
//
//            mimeMessageHelper.addAttachment(Objects.requireNonNull(fileSystemResource.getFilename()), fileSystemResource);
//
//            javaMailSender.send(mimeMessage);
//
//        System.out.println("Mail sent to newstarterbipsync@gmail.com");
//    }
//}
//
