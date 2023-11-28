package uk.ac.cf.spring.Group13Project1.employees;

import uk.ac.cf.spring.Group13Project1.employees.models.Employee;
import uk.ac.cf.spring.Group13Project1.employees.models.Item;

import java.util.List;

public interface EmployeeDao {

    List<Employee> getEmployees();
    Employee getEmployeeById(Long id);
    List<Item> getItems();
    Item getItemById(Long id);
    List<Item> getItemByEmployee(Long employeeId);
    void updateEmployee(Employee employees);
    void updateItem(Item item);
    Item save(Item item);

}
