package src.application.service;

import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import src.application.model.User;
import src.application.repository.UserRepository;

import java.util.List;

@Service
public class PasswordHashingService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Transactional
    public void hashExistingPasswords() {
        //get all users
        List<User> users = userRepository.findAll();

        for (User user : users) {
            String plainTextPassword = user.getPassword();
            if (!plainTextPassword.startsWith("$2a$")) {
                String hashedPassword = passwordEncoder.encode(plainTextPassword);
                user.setPassword(hashedPassword);
                userRepository.save(user);
            }
        }
    }
}
