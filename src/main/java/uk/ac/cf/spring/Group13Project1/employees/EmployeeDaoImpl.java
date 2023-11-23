package uk.ac.cf.spring.Group13Project1.employees;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.core.support.JdbcDaoSupport;
import org.springframework.stereotype.Repository;
import uk.ac.cf.spring.Group13Project1.employees.models.Employee;
import uk.ac.cf.spring.Group13Project1.employees.models.Item;

import javax.sql.DataSource;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

@Repository
public class EmployeeDaoImpl extends JdbcDaoSupport implements EmployeeDao {

    @Autowired
    DataSource datasource;

    @PostConstruct
    private void initialise() {
        setDataSource(datasource);
    }


    @Override
    public List<Employee> getEmployees(){
        String sql = "SELECT * FROM employees";
        List<Map<String, Object>> rows = getJdbcTemplate().queryForList(sql);

        List<Employee> result = new ArrayList<Employee>();
        for(Map<String, Object> row:rows){
            Employee employee = new Employee();
            employee.setId((Long)row.get("id"));
            employee.setName((String)row.get("name"));
            employee.setRole((String)row.get("role"));
            employee.setEmail((String)row.get("email"));
            employee.setStart_date((Date)row.get("start_date"));
            result.add(employee);
        }

        return result;
    }

    @Override
    public Employee getEmployeeById(Long id) {
        String sql = "SELECT * FROM employees WHERE id = ?";
        return (Employee) getJdbcTemplate().queryForObject(sql, new Object[]{id}, new RowMapper<Employee>(){
            @Override
            public Employee mapRow(ResultSet rs, int rwNumber) throws SQLException {
                Employee employee = new Employee();
                employee.setId(rs.getLong("id"));
                employee.setName(rs.getString("name"));
                employee.setRole(rs.getString("role"));
                employee.setEmail(rs.getString("email"));
                employee.setStart_date(rs.getDate("start_date"));
                return employee;
            }
        });
    }

    @Override
    public List<Item> getItems() {
        String sql = "SELECT * FROM items";
        List<Map<String, Object>> rows = getJdbcTemplate().queryForList(sql);

        List<Item> result = new ArrayList<Item>();
        for(Map<String, Object> row:rows){
            Item item = new Item();
            item.setId((Long)row.get("id"));
            item.setTitle((String)row.get("title"));
            item.setDescription((String)row.get("description"));
            item.setDue_date((Date)row.get("due_date"));
            item.setIs_complete((Boolean)row.get("is_complete"));
            item.setEmployee_id((Long)row.get("employee_id"));
            item.setContacts_id((Long)row.get("contacts_id"));
            result.add(item);
        }

        return result;
    }

    @Override
    public Item getItemById(Long id) {
        String sql = "SELECT * FROM items WHERE id = ?";
        return (Item) getJdbcTemplate().queryForObject(sql, new Object[]{id}, new RowMapper<Item>(){
            @Override
            public Item mapRow(ResultSet rs, int rwNumber) throws SQLException {
                Item item = new Item();
                item.setId(rs.getLong("id"));
                item.setTitle(rs.getString("title"));
                item.setDescription(rs.getString("description"));
                item.setDue_date(rs.getDate("due_date"));
                item.setIs_complete(rs.getBoolean("is_complete"));
                item.setEmployee_id(rs.getLong("employee_id"));
                item.setContacts_id(rs.getLong("contacts_id"));
                return item;
            }
        });
    }

    @Override
    public List<Item> getItemByEmployee(Long employeeId) {
        String sql = "SELECT * FROM items WHERE employee_id = ?";
        List<Map<String, Object>> rows = getJdbcTemplate().queryForList(sql, new Object[]{employeeId});

        List<Item> result = new ArrayList<Item>();
        for(Map<String, Object> row:rows){
            Item item = new Item();
            item.setId((Long)row.get("id"));
            item.setTitle((String)row.get("title"));
            item.setDescription((String)row.get("description"));
            item.setDue_date((Date)row.get("due_date"));
            item.setIs_complete((Boolean)row.get("is_complete"));
            item.setEmployee_id((Long)row.get("employee_id"));
            item.setContacts_id((Long)row.get("contacts_id"));
            result.add(item);
        }

        return result;
    }

}
