package uk.ac.cf.spring.Group13Project1.employees;

import uk.ac.cf.spring.Group13Project1.models.Employee;
import uk.ac.cf.spring.Group13Project1.models.Item;

import java.util.List;

public interface EmployeeService {

    List<Employee> getEmployees();
    Employee getEmployeeById(Long id);
    void updateEmployee(Employee employee);
    Item save(Item item);
    List<Item> getItems();
    List<Item> getItemByEmployee(String employeeId);
    Employee saveEmployee(Employee employee);

    Boolean isChecklistComplete(Employee employee);

}
