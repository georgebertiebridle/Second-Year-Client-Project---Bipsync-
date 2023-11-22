package uk.ac.cf.spring.Group13Project1.employees;

public interface EmployeesService {

    Employees getEmployeeById(Long Id);

    void updateEmployee(Employees employees);
}
