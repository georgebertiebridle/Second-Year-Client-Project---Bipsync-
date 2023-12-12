package uk.ac.cf.spring.Group13Project1.checklist;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import uk.ac.cf.spring.Group13Project1.Repositories.employee.EmployeeRepository;
import uk.ac.cf.spring.Group13Project1.Repositories.item.ItemRepository;
import uk.ac.cf.spring.Group13Project1.Repositories.itemTemplates.TemplatesRepository;
import uk.ac.cf.spring.Group13Project1.models.Employee;
import uk.ac.cf.spring.Group13Project1.models.Item;
import uk.ac.cf.spring.Group13Project1.models.Template;

import java.util.List;

@Service
public class ChecklistServiceImpl implements ChecklistService {

    @Autowired
    EmployeeRepository employeeRepository;

    @Autowired
    ItemRepository itemRepository;

    @Autowired
    TemplatesRepository templatesRepository;

    @Override
    public List<Item> getItemsByEmployee(String employeeId) {
        return itemRepository.getItemsByEmployee(employeeId);
    }

    @Override
    public Employee getEmployeeById(Long id) { return employeeRepository.getEmployeeById(id); }

    @Override
    public void updateItem(Item updatedItem) {
        itemRepository.updateItem(updatedItem);
    }

    @Override
    public Item getItemById(Long id) {
        return itemRepository.getItemById(id);
    }

    @Override
    public List<Template> getTemplates() { return templatesRepository.getTemplates(); }



}
