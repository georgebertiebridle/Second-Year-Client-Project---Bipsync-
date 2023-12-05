package uk.ac.cf.spring.Group13Project1.models;

import lombok.Data;

import java.sql.Date;

@Data
public class Item {

    private Long id;
    private String title;
    private String description;
    private Date dueDate;
    private Boolean isComplete;
    private Long employeeId;
    private Long contactsId;

    public Item() {}

    public Item(Long id, String title, String description, Date dueDate, Boolean isComplete, Long employeeId, Long contactsId) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.dueDate = dueDate;
        this.isComplete = isComplete;
        this.employeeId = employeeId;
        this.contactsId = contactsId;
    }
}
