package uk.ac.cf.spring.Group13Project1.employees;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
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
    @Cacheable(value = "employees")
    public List<Employee> getEmployees() {
        return employeeRepository.getEmployees();
    }

    @Override
    @Cacheable(value = "employees", key = "#id")
    public Employee getEmployeeById(Long id) {
        return employeeRepository.getEmployeeById(id);
    }

    @Override
    @CacheEvict(value = "employees", allEntries = true)
    public void updateEmployee(Employee updatedEmployee) {
        employeeRepository.updateEmployee(updatedEmployee);
    }

    @Override
    @CacheEvict(value = "employees", allEntries = true)
    public Employee saveEmployee(Employee employee){
        System.out.println("Saving employee: " + employee);
        return employeeRepository.saveEmployee(employee);
    }

    @Override
    public List<Item> getItems() {
        return itemRepository.getItems();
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
    @Cacheable(value = "checklistStatus", key = "#employee.getId()")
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
