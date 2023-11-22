package uk.ac.cf.spring.Group13Project1.employees;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class EmployeeServiceImpl implements EmployeesService {

    private final EmployeesRepository employeesRepository;

    @Autowired
    public EmployeeServiceImpl(EmployeesRepository employeesRepository) {
        this.employeesRepository = employeesRepository;
    }

    @Override
    public Employees getEmployeeById(Long id) {
        return employeesRepository.getEmployee(id);
    }

    @Override
    public void updateEmployee(Employees updatedEmployee) {
        employeesRepository.update(updatedEmployee);
    }

}
