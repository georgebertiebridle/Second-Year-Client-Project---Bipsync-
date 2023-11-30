package uk.ac.cf.spring.Group13Project1.Contact;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ContactServiceImpl implements ContactService {

    private ContactRepository ContactRepository;

    public ContactServiceImpl(ContactRepository aContactRepository) {
        this.ContactRepository = aContactRepository;
    }

    public List<Contact> getContacts(){return ContactRepository.getContacts();}
    public Contact getContactByID(Long id){return ContactRepository.getContactbyID(id);}
    public void save(Contact contact){ContactRepository.save(contact);}

}
