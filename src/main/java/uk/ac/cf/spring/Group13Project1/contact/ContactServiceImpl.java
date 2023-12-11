package uk.ac.cf.spring.Group13Project1.contact;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import uk.ac.cf.spring.Group13Project1.Repositories.contact.ContactRepository;
import uk.ac.cf.spring.Group13Project1.models.Contact;

import java.util.List;

@Service
public class ContactServiceImpl implements ContactService {

    @Autowired
    ContactRepository contactRepository;

    public List<Contact> getContacts(){return contactRepository.getContacts();}
    public Contact getContactByID(Long id){return contactRepository.getContactByID(id);}
    public void save(Contact contact){contactRepository.saveContact(contact);}
    public void updateContact(Contact contact){
        contactRepository.update(contact);
    }

}
