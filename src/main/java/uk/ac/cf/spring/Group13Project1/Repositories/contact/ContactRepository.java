package uk.ac.cf.spring.Group13Project1.Repositories.contact;

import uk.ac.cf.spring.Group13Project1.models.Contact;

import java.util.List;

public interface ContactRepository {

    List<Contact> getContacts();
    Contact getContactByID(Long id);
    void saveContact(Contact contact);
    void update(Contact contact);

}
