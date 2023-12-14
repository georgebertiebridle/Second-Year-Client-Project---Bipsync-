package uk.ac.cf.spring.Group13Project1.models;

import lombok.Data;

@Data
public class User {

    private boolean enabled;
    private Long id;
    private String username;
    private String password;
    private Long roleId;
    private Long assignedId;

    public User(){

    }

    public User(Long id, String username, String password, boolean enabled, Long roleId, Long assignedId)
    {
        this.id = id;
        this.username = username;
        this.password = password;
        this.enabled = enabled;
        this.roleId = roleId;
        this.assignedId = assignedId;

    }

}