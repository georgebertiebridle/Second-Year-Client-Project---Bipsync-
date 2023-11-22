package uk.ac.cf.spring.Group13Project1.employees;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.core.simple.SimpleJdbcInsert;
import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.Map;

@Repository
public class EmployeesRepositoryImpl implements EmployeesRepository{

    private JdbcTemplate jdbc;
    private RowMapper<Employees> employeesRowMapper;

    public EmployeesRepositoryImpl(JdbcTemplate aJdbc) {
        this.jdbc = aJdbc;
        setEmployeesRowMapper();
    }
    private void setEmployeesRowMapper() {

        employeesRowMapper = (rs, i) -> new Employees(
                rs.getLong("id"),
                rs.getString("name"),
                rs.getString("role"),
                rs.getString("email"),
                rs.getDate("start_date")

        );
    }

    public Employees getEmployee(Long id) {
        String sql = "select * from employees where id = ?";
        return jdbc.queryForObject(sql, employeesRowMapper, id);
    }
    public void update(Employees employees) {
        String sql = "update employees set name = ?, role = ?, email = ?, start_date = ? where id = ?";
        System.out.println("Executing SQL query: " + sql);

        try {
            jdbc.update(sql,
                    employees.getName(),
                    employees.getRole(),
                    employees.getEmail(),
                    employees.getStartDate(),
                    employees.getId()
            );
            System.out.println("Update successful for employee with ID: " + employees.getId());
        } catch (Exception e) {
            System.err.println("Error updating employee with ID: " + employees.getId());
            e.printStackTrace(); // Print the stack trace for the exception
            throw e; // Rethrow the exception to propagate it up the stack
        }
    }

}
