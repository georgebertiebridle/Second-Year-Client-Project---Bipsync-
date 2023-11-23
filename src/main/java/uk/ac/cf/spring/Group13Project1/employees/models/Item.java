package uk.ac.cf.spring.Group13Project1.employees.models;

import lombok.Data;

import java.util.Date;



@Data
public class Item {

    private Long id;
    private String title;
    private String description;
    private Date due_date;
    private Boolean is_complete;
    private Long employeeId;
    private Long contactsId;

    public Item(Long id, String title, String description, Date due_date, Boolean is_complete, Long employeeId, Long contactsId) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.due_date = due_date;
        this.is_complete = is_complete;
        this.employeeId = employeeId;
        this.contactsId = contactsId;
    }
    @Override
    public String toString() {
        return "Employee [id=" + id + "," +
                " title=" + id + "," +
                " description=" + description + "," +
                " due_date=" + due_date + "," +
                " is_complete=" + is_complete + "," +
                " employee_id=" + employeeId + "," +
                " contacts_id=" + contactsId + "]";
    }

}
