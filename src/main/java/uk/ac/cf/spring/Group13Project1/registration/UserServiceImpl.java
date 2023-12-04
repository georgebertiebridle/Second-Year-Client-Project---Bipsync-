package uk.ac.cf.spring.Group13Project1.registration;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import uk.ac.cf.spring.Group13Project1.models.User;

import java.util.List;

@Service
public class UserServiceImpl implements UserService {
    private UserRepository userRepository;
    private PasswordEncoder passwordEncoder;

    @Autowired
    public UserServiceImpl(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public User registerUser(User user) {
        System.out.println("Entering registerUser method");

        user.setPassword(passwordEncoder.encode(user.getPassword()));

        System.out.println("Exiting registerUser method");

        return userRepository.save(user);
    }

    @Override
    public User getUserByUsername(String username){
        return userRepository.findUserByUsername(username);
    }

    @Override
    public List<User> getEnabledUsers(){
        return userRepository.findEnabledUsers();
    }

    @Override
    public List<User> getUsers(){
        return userRepository.findUsers();
    }

    @Override
    public void disableUser(Long userId){
        userRepository.disableUser(userId);
    }

    @Override
    public void enableUser(Long userId){
        userRepository.enableUser(userId);
    }

    @Override
    public void deleteUser(Long userId){
        userRepository.deleteUser(userId);
    }

}
