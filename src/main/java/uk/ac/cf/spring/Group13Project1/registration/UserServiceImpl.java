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
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        return userRepository.save(user);
    }

//  the password encoder is used to encrypt the password before saving it to the database

    @Override
    public User getUserByUsername(String username){
        return userRepository.findUserByUsername(username);
    }

    @Override
    public User getUserById(Long id){
        return userRepository.findUserById(id);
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

    public boolean updatePassword(Long userId, String newPassword) {
        // Retrieve the user from the database
        User user = userRepository.findUserById(userId);

        String encodedPassword = passwordEncoder.encode(newPassword);

        user.setPassword(encodedPassword);

        userRepository.updateUser(user);

        return true;
    }
}
