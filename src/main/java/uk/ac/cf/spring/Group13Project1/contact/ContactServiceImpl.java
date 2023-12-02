package uk.ac.cf.spring.Group13Project1.contact;

import org.springframework.stereotype.Service;
import uk.ac.cf.spring.Group13Project1.Repositories.ContactRepository;
import uk.ac.cf.spring.Group13Project1.models.Contact;

import java.util.List;

@Service
public class ContactServiceImpl implements ContactService {

    private uk.ac.cf.spring.Group13Project1.Repositories.ContactRepository ContactRepository;

    public ContactServiceImpl(ContactRepository aContactRepository) {
        this.ContactRepository = aContactRepository;
    }

    public List<Contact> getContacts(){return ContactRepository.getContacts();}
    public Contact getContactByID(Long id){return ContactRepository.getContactbyID(id);}
    public void save(Contact contact){ContactRepository.save(contact);}

}
