package uk.ac.cf.spring.Group13Project1.registration;

import uk.ac.cf.spring.Group13Project1.models.User;

import java.util.List;

public interface UserService {

    User registerUser(User user);
    User getUserByUsername(String username);
    User getUserById(Long id);
    List<User> getEnabledUsers();
    List<User> getUsers();
    void disableUser(Long userId);
    void enableUser(Long userId);
    void deleteUser(Long userId);


}
