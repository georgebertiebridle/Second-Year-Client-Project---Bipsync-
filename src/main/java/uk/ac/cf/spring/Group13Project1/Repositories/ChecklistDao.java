package uk.ac.cf.spring.Group13Project1.Repositories;

import uk.ac.cf.spring.Group13Project1.models.Employee;
import uk.ac.cf.spring.Group13Project1.models.Item;

import java.util.List;


public interface ChecklistDao {

    List<Item> getItemsByEmployee(Long employeeId);

    Employee getEmployeeById(Long id);

}
