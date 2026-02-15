package com.example.petvora;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    // Register user
    public User register(User user) {
        if (userRepository.existsByEmail(user.getEmail()) || userRepository.existsByUsername(user.getUsername())) {
            throw new RuntimeException("User already exists!");
        }
        return userRepository.save(user);
    }

    // Login user
    public boolean loginByEmail(String email, String password) {
        return userRepository.findByEmail(email)
                .filter(user -> user.getPassword().equals(password))
                .isPresent();
    }

    public boolean existsByEmail(String email) {
        return userRepository.existsByEmail(email);
    }
}
