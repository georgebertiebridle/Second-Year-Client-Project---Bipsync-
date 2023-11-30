package uk.ac.cf.spring.Group13Project1.Contact;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.Date;

@Data
@AllArgsConstructor
public class Contact {
    private Long id;
    private String name;
    private String role;
    private String email;
    private Long phone_number;

    public boolean isNew() {
        return this.id == 0;
    }
}
