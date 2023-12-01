package uk.ac.cf.spring.Group13Project1.registration;

import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.core.simple.SimpleJdbcInsert;
import org.springframework.stereotype.Repository;
import uk.ac.cf.spring.Group13Project1.models.Employee;
import uk.ac.cf.spring.Group13Project1.models.User;

import java.util.HashMap;
import java.util.Map;

@Repository
public class UserRepositoryImpl implements UserRepository {

    private JdbcTemplate jdbc;
    private RowMapper<User> userItemMapper;
    public UserRepositoryImpl(JdbcTemplate jdbcTemplate) {
        this.jdbc = jdbcTemplate;
        setUserItemMapper();
    }

    private void setUserItemMapper() {

        userItemMapper = (rs, i) -> new User(
                rs.getLong("id"),
                rs.getString("username"),
                rs.getString("password"),
                rs.getBoolean("enabled"),
                rs.getLong("role_id"),
                rs.getLong("assigned_id")
        );
    }

    @Override
    public User save(User user) {
        SimpleJdbcInsert jdbcInsert = new SimpleJdbcInsert(jdbc)
                .withTableName("users")
                .usingGeneratedKeyColumns("id");

        Map<String, Object> parameters = new HashMap<>();
        parameters.put("username", user.getUsername());
        parameters.put("password", user.getPassword());
        parameters.put("enabled", user.isEnabled());
        parameters.put("role_id", user.getRoleId());
        parameters.put("assigned_id", user.getAssignedId());

        Number newUserId = jdbcInsert.executeAndReturnKey(parameters);
        user.setId(newUserId.longValue());

        return user;
    }

//    public User findUserByUsername(String username){
//        String sql = "select * from users where username = ?";
//        return jdbc.queryForObject(sql, userItemMapper, username);
//    }
public User findUserByUsername(String username) {
    String sql = "SELECT * FROM users WHERE username = ?";
    try {
        User user = jdbc.queryForObject(sql, userItemMapper, username);
        System.out.println("Found user: " + user.getUsername() + ", assignedId: " + user.getAssignedId());
        return user;
    } catch (EmptyResultDataAccessException e) {
        System.out.println("User not found for username: " + username);
        e.printStackTrace();
        return null; // Or throw a custom exception if preferred
    }
}

}
