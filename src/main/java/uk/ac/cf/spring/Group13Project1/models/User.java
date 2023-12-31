package uk.ac.cf.spring.Group13Project1.models;

import lombok.Data;

@Data
public class User {

    private boolean enabled;
    private Long id;
    private String email;
    private String username;
    private String password;
    private Long roleId;
    private Long assignedId;
    private String resetToken;

    public User(){

    }

    public User(Long id, String email, String username, String password, boolean enabled, Long roleId, String resetToken)
    {
        this.id = id;
        this.email = email;
        this.username = username;
        this.password = password;
        this.enabled = enabled;
        this.roleId = roleId;
        this.resetToken = resetToken;
    }

}