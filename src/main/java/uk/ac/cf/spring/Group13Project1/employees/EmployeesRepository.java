package uk.ac.cf.spring.Group13Project1.employees;

public interface EmployeesRepository {

    Employees getEmployee(Long id);
    void update(Employees employees);

}
