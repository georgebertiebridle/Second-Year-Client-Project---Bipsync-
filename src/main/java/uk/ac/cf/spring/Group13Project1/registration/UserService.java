package uk.ac.cf.spring.Group13Project1.registration;

import uk.ac.cf.spring.Group13Project1.models.User;

public interface UserService {
    User registerUser(User user);

    User getUserByUsername(String username);

}
