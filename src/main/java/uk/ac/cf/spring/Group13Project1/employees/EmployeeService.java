package uk.ac.cf.spring.Group13Project1.employees;

import uk.ac.cf.spring.Group13Project1.models.Employee;
import uk.ac.cf.spring.Group13Project1.models.Item;

import java.util.List;

public interface EmployeeService {

    List<Employee> getEmployees();
    Employee getEmployeeById(Long id);
    void updateEmployee(Employee employee);
    Employee saveEmployee(Employee employee);
    void updateItem(Item item);
    Item save(Item item);
    List<Item> getItems();
    Item getItemById(Long id);
    List<Item> getItemByEmployee(Long employee_id);
    Boolean isChecklistComplete(Employee employee);

}
