package uk.ac.cf.spring.Group13Project1.Repositories;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;
import uk.ac.cf.spring.Group13Project1.models.Employee;
import uk.ac.cf.spring.Group13Project1.models.Item;

import java.util.List;

@Repository
public class ChecklistDaoImpl implements ChecklistDao{

    private JdbcTemplate jdbc;
    private RowMapper<Employee> employeeRowMapper;
    private RowMapper<Item> itemRowMapper;

    public ChecklistDaoImpl(JdbcTemplate aJdbc) {
        this.jdbc = aJdbc;
        setEmployeeRowMapper();
        setItemRowMapper();
    }

    private void setEmployeeRowMapper() {
        employeeRowMapper = (rs, i) -> new Employee(
                rs.getLong("id"),
                rs.getString("name"),
                rs.getString("role"),
                rs.getString("email"),
                rs.getDate("start_date")

        );
    }

    private void setItemRowMapper() {
        itemRowMapper = (rs, i) -> new Item(
                rs.getLong("id"),
                rs.getString("title"),
                rs.getString("description"),
                rs.getDate("due_date"),
                rs.getBoolean("is_complete"),
                rs.getLong("employee_id"),
                rs.getLong("contacts_id")
        );
    }

    public Employee getEmployeeById(Long id) {
        String sql = "select * from employees where id = ?";
        return jdbc.queryForObject(sql, employeeRowMapper, id);
    }

    public List<Item> getItemsByEmployee(Long employeeId) {
        String sql = "SELECT * FROM items WHERE employee_id = ?";
        return jdbc.query(sql, itemRowMapper, employeeId);
    }

}
