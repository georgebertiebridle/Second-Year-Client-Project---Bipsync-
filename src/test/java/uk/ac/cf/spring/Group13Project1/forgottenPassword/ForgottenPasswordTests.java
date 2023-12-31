package uk.ac.cf.spring.Group13Project1.forgottenPassword;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
 import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;
import uk.ac.cf.spring.Group13Project1.email.EmailDetails;
import uk.ac.cf.spring.Group13Project1.email.EmailService;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.setup.SharedHttpSessionConfigurer.sharedHttpSession;

@SpringBootTest
@AutoConfigureMockMvc
public class ForgottenPasswordTests {

        @Autowired
        private MockMvc mvc;

        @Autowired
        private ForgottenPasswordService forgottenPasswordService;

        @Autowired
        private WebApplicationContext webApplicationContext;

        @BeforeEach
        public void setUp() {
            this.mvc = MockMvcBuilders
                    .webAppContextSetup(this.webApplicationContext)
                    .apply(sharedHttpSession())
                    .build();
        }

        @Test
        public void shouldGetForgotPasswordPage() throws Exception {
            mvc
                    .perform(get("/forgot-password"))
                    .andDo(print())
                    .andExpect(status().isOk())
                    .andDo(print());
        }

        @Test
        public void objectSendForgottenMailReturnsSuccess() throws Exception {

            EmailDetails emailDetails = new EmailDetails();

            emailDetails.setSubject("Email test");
            emailDetails.setRecipient("bipsync134@gmail.com");
            emailDetails.setMsgBody("Email test");

            String emailResult = forgottenPasswordService.objectSendMail(emailDetails);

            assertEquals("Mail Sent Successfully", emailResult);
        }

    @Test
    public void objectSendForgottenMailReturnsError() throws Exception {

        EmailDetails emailDetails = new EmailDetails();

        emailDetails.setSubject("Email test");
        emailDetails.setRecipient(" ");
        emailDetails.setMsgBody("Email test");

        String emailResult = forgottenPasswordService.objectSendMail(emailDetails);

        assertEquals("Error while Sending Mail", emailResult);
    }


        @Test
        public void emailIsSentAfterEmailIsSubmitted() throws Exception {

            mvc.perform(post("/forgot-password")
                            .param("email", "bipsync134@gmail.com")
                            .with(csrf()))
                    .andExpect(status().is3xxRedirection())
                    .andExpect(MockMvcResultMatchers.redirectedUrl("/security/login"))
                    .andDo(print());

        }

    }

