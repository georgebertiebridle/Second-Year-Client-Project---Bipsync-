package uk.ac.cf.spring.Group13Project1.registration;

import uk.ac.cf.spring.Group13Project1.models.User;

import java.util.List;

public interface UserRepository {

    User save(User user);
    User findUserByUsername(String username);
    List<User> findEnabledUsers();
    List<User> findUsers();
    void disableUser(Long userId);
    void enableUser(Long userId);
    void deleteUser(Long userId);
}