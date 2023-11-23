package uk.ac.cf.spring.Group13Project1.employees;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class EmployeesServiceImpl implements EmployeesService {

    private final EmployeesRepository employeesRepository;

    @Autowired
    public EmployeesServiceImpl(EmployeesRepository employeesRepository) {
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