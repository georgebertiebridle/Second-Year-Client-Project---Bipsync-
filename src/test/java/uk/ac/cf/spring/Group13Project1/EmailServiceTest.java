package uk.ac.cf.spring.Group13Project1;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.mail.javamail.JavaMailSender;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.slf4j.Logger;


@ExtendWith(MockitoExtension.class)
public class EmailServiceTest {

    @Mock
    private JavaMailSender mydependency;

    @InjectMocks
    private EmailService yourService;

    @Test
    public void testProcessData() {

    }

    @Service
    public class MyClass {

        private static final Logger LOG = LoggerFactory.getLogger(MyClass.class);

        public void hello() {
            // more logic...
            LOG.trace("Mail sent to newstarterbipsync@gmail.com");
        }
    }
}