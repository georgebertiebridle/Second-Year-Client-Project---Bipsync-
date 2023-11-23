package uk.ac.cf.spring.Group13Project1.employees.models;

import lombok.Getter;
import lombok.Setter;

import java.util.Date;



@Getter
@Setter
public class Item {

    private Long id;
    private String title;
    private String description;
    private Date due_date;
    private Boolean is_complete;
    private Long employee_id;
    private Long contacts_id;

    @Override
    public String toString() {
        return "Employee [id=" + id + "," +
                " title=" + id + "," +
                " description=" + description + "," +
                " due_date=" + due_date + "," +
                " is_complete=" + is_complete + "," +
                " employee_id=" + employee_id + "," +
                " contacts_id=" + contacts_id + "]";
    }

}
