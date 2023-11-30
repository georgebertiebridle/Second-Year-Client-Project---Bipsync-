package uk.ac.cf.spring.Group13Project1.Contact;

import java.util.List;

public interface ContactRepository {
    List<Contact> getContacts();
    Contact getContactbyID(Long id);
    void save(Contact contact);


}
