package uk.ac.cf.spring.Group13Project1.employees;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import uk.ac.cf.spring.Group13Project1.Repositories.employee.EmployeeRepository;
import uk.ac.cf.spring.Group13Project1.Repositories.item.ItemRepository;
import uk.ac.cf.spring.Group13Project1.models.Employee;
import uk.ac.cf.spring.Group13Project1.models.Item;

import java.util.List;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    @Autowired
    EmployeeRepository employeeRepository;

    @Autowired
    ItemRepository itemRepository;

    @Override
    public List<Employee> getEmployees() {
        return employeeRepository.getEmployees();
    }

    @Override
    public Employee getEmployeeById(Long id) {
        return employeeRepository.getEmployeeById(id);
    }

    @Override
    public void updateEmployee(Employee updatedEmployee) {
        employeeRepository.updateEmployee(updatedEmployee);
    }

    @Override
    public Employee saveEmployee(Employee employee){
        System.out.println("Saving employee: " + employee);
        return employeeRepository.saveEmployee(employee);
    }

    @Override
    public List<Item> getItems() {
        return itemRepository.getItems();
    }

    @Override
    public Item getItemById(Long id) {
        return itemRepository.getItemById(id);
    }

    @Override
    public void updateItem(Item updatedItem) {
        itemRepository.updateItem(updatedItem);
    }

    @Override
    public Item save(Item item){
        return itemRepository.saveItem(item);
    }

    @Override
    public List<Item> getItemByEmployee(String employeeId) {
        return itemRepository.getItemsByEmployee(employeeId);
    }

    @Override
    public Boolean isChecklistComplete(Employee employee) {
        List<Item> employeeItems = this.getItemByEmployee((employee.getId()).toString());
        if (employeeItems.isEmpty()) {
            System.out.println("List Empty");
            return false;
        }
        for (Item item : employeeItems) {
            if (!item.getIsComplete()) {
                System.out.println("Isn't complete");
                return false;
            }
        }
        return true;
    }

}
