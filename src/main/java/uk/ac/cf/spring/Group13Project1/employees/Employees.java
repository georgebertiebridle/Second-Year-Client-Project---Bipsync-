package uk.ac.cf.spring.Group13Project1.employees;

import lombok.Data;

import java.sql.Date;

@Data
public class Employees {

    private Long id;
    private String name;
    private String role;
    private String email;
    private Date startDate;

    public Employees(Long id, String name, String role, String email, Date startDate) {
        this.id = id;
        this.name = name;
        this.role = role;
        this.email = email;
        this.startDate = startDate;
    }
}
