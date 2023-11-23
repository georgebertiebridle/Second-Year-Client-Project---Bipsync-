package uk.ac.cf.spring.Group13Project1.employees.models;

import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Getter
@Setter
public class Employee {

    private Long id;
    private String name;
    private String role;
    private String email;
    private Date start_date;

    @Override
    public String toString() {
        return "Employee [id=" + id + "," +
                " name=" + name + "," +
                " role=" + role + "," +
                " email=" + email + "," +
                " start_date=" + start_date + "]";
    }

}
