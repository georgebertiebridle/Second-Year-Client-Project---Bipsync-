package uk.ac.cf.spring.Group13Project1.Repositories;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;
import uk.ac.cf.spring.Group13Project1.models.Contact;

import java.util.List;

@Repository
public class ContactRepositoryImpl implements ContactRepository {
    private JdbcTemplate jdbc;

    private RowMapper<Contact> contactMapper;

    public ContactRepositoryImpl(JdbcTemplate aJdbc) {
        this.jdbc = aJdbc;
        setMenuItemMapper();
    }

    private void setMenuItemMapper() {
        contactMapper = (rs, i) -> new Contact(
                rs.getLong("id"),
                rs.getString("name"),
                rs.getString("role"),
                rs.getString("email"),
                rs.getLong("phone_number")
        );
    }


    @Override
    public List<Contact> getContacts() {
        String sql = "select * from contacts";
        return jdbc.query(sql, contactMapper);
    }

    @Override
    public Contact getContactbyID(Long id) {
        String sql = "select * from contacts where id = ?";
        return jdbc.queryForObject(sql, contactMapper, id);
    }

    @Override
    public void save(Contact aContact) {
        if (aContact.isNew()) {
            insert(aContact);
        } else {
            update(aContact);
        }
    }

    private void update(Contact aContact) {
        String contactsInsertSql =
                "update contacts set name = ?, set role = ?, set email = ?, set phone_number = ?, where id = ?";
        jdbc.update(contactsInsertSql,
                aContact.getId(),
                aContact.getName(),
                aContact.getRole(),
                aContact.getEmail(),
                aContact.getPhone_number()
        );
    }

    private void insert(Contact aContact) {
        String contactsInsertSql =
                "insert into contacts " +
                        "(name, role, email, phone_number)" +
                        " values (?,?,?,?)";
        jdbc.update(contactsInsertSql,
                aContact.getName(),
                aContact.getRole(),
                aContact.getEmail(),
                aContact.getPhone_number()
        );
    }
}
