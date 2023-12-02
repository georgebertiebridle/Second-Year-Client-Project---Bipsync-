package uk.ac.cf.spring.Group13Project1.employees;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import uk.ac.cf.spring.Group13Project1.Repositories.EmployeeDao;
import uk.ac.cf.spring.Group13Project1.models.Employee;
import uk.ac.cf.spring.Group13Project1.models.Item;

import java.util.List;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    @Autowired
    EmployeeDao employeeDao;

    @Override
    public List<Employee> getEmployees() {
        return employeeDao.getEmployees();
    }

    @Override
    public Employee getEmployeeById(Long id) {
        return employeeDao.getEmployeeById(id);
    }

    @Override
    public void updateEmployee(Employee updatedEmployee) {
        employeeDao.updateEmployee(updatedEmployee);
    }

    @Override
    public List<Item> getItems() {
        return employeeDao.getItems();
    }

    @Override
    public Item getItemById(Long id) {
        return employeeDao.getItemById(id);
    }

    @Override
    public void updateItem(Item updatedItem) {
        employeeDao.updateItem(updatedItem);
    }

    @Override
    public Item save(Item item){
        employeeDao.save(item);
        return item;
    }

    @Override
    public List<Item> getItemByEmployee(Long employeeId) {
        return employeeDao.getItemByEmployee(employeeId);
    }

    @Override
    public Boolean isChecklistComplete(Employee employee) {

        List<Item> employeeItems = this.getItemByEmployee(employee.getId());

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
