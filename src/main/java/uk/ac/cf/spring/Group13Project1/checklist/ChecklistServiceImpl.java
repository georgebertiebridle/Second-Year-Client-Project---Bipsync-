package uk.ac.cf.spring.Group13Project1.checklist;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import uk.ac.cf.spring.Group13Project1.employees.EmployeeDao;
import uk.ac.cf.spring.Group13Project1.models.Employee;
import uk.ac.cf.spring.Group13Project1.models.Item;

import java.util.List;

@Service
public class ChecklistServiceImpl implements ChecklistService {

    @Autowired
    ChecklistDao checklistDao;

    @Override
    public List<Item> getItemsByEmployee(Long employeeId) {
        return checklistDao.getItemsByEmployee(employeeId);
    }

    @Override
    public Employee getEmployeeById(Long id) { return checklistDao.getEmployeeById(id); }

    @Override
    public void updateItem(Item updatedItem) {
        checklistDao.updateItem(updatedItem);
    }


}
