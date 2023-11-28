package uk.ac.cf.spring.Group13Project1.checklist;

import uk.ac.cf.spring.Group13Project1.models.Employee;
import uk.ac.cf.spring.Group13Project1.models.Item;

import java.util.List;

public interface ChecklistService {

    List<Item> getItemsByEmployee(Long employeeId);

    Employee getEmployeeById(Long id);

}
