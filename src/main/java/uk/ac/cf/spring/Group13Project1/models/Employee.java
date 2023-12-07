package uk.ac.cf.spring.Group13Project1.models;

import jakarta.validation.constraints.PastOrPresent;
import lombok.Data;

import java.sql.Date;


@Data
public class Employee {

    private Long id;
    private String name;
    private String role;
    private String email;
    @PastOrPresent(message = "Start date must be in the past or present")
    private Date startDate;

    public Employee(){
    }

    public Employee(Long id, String name, String role, String email, Date startDate) {
        this.id = id;
        this.name = name;
        this.role = role;
        this.email = email;
        this.startDate = startDate;
    }

}
