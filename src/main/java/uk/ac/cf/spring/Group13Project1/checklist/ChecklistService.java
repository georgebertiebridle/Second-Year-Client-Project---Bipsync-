package uk.ac.cf.spring.Group13Project1.checklist;

import uk.ac.cf.spring.Group13Project1.models.Contact;
import uk.ac.cf.spring.Group13Project1.models.Employee;
import uk.ac.cf.spring.Group13Project1.models.Item;
import uk.ac.cf.spring.Group13Project1.models.Template;

import java.util.List;

public interface ChecklistService {

    List<Item> getItemsByEmployee(String employeeId);
    void updateItem(Item item);
    Contact getContactById(Long id);

    Employee getEmployeeById(Long id);

    Item getItemById(Long id);

    List<Template> getTemplates();

}
