package uk.ac.cf.spring.Group13Project1.employees;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;
import uk.ac.cf.spring.Group13Project1.employees.models.Employee;
import uk.ac.cf.spring.Group13Project1.employees.models.Item;

import java.util.List;

@Repository
public class EmployeeDaoImpl implements EmployeeDao {

    private JdbcTemplate jdbc;
    private RowMapper<Employee> employeeRowMapper;
    private RowMapper<Item> itemRowMapper;


    public EmployeeDaoImpl(JdbcTemplate aJdbc) {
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

    public List<Employee> getEmployees() {
        String sql = "SELECT * FROM employees";
        return jdbc.query(sql, employeeRowMapper);
    }

    public void updateEmployee(Employee employees) {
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
            e.printStackTrace();
            throw e;
        }
    }

    public void updateItem(Item items) {
        String sql = "update items set title = ?, description = ?, due_date = ?, contacts_id = ? where id = ?";
        System.out.println("Executing SQL query: " + sql);

        try {
            jdbc.update(sql,
                    items.getTitle(),
                    items.getDescription(),
                    items.getDueDate(),
                    items.getContactsId(),
                    items.getId()
            );
            System.out.println("Update successful for item with ID: " + items.getId());
        } catch (Exception e) {
            System.err.println("Error updating item with ID: " + items.getId());
            e.printStackTrace();
            throw e;
        }
    }

    public List<Item> getItems() {
        String sql = "SELECT * FROM items";
        return jdbc.query(sql, itemRowMapper);
    }

    public Item getItemById(Long id) {
        String sql = "select * from items where id = ?";
        return jdbc.queryForObject(sql, itemRowMapper, id);
    }

    public List<Item> getItemByEmployee(Long employeeId) {
        String sql = "SELECT * FROM items WHERE employee_id = ?";
        return jdbc.query(sql, itemRowMapper, employeeId);
    }

}
