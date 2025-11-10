package com.college.eventmanagement.service;

import com.college.eventmanagement.model.User;
import com.college.eventmanagement.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // ✅ Save (for signup)
    public void saveUser(User user) {
        userRepository.save(user);
    }

    // ✅ Check if email already exists
    public boolean existsByEmail(String email) {
        return userRepository.existsByEmail(email);
    }

    // ✅ Login check
    public User authenticate(String email, String password) {
        Optional<User> userOpt = userRepository.findByEmail(email);
        if (userOpt.isPresent() && userOpt.get().getPassword().equals(password)) {
            return userOpt.get();
        }
        return null;
    }

    // ✅ (NEW) Get user by email — useful for session management or profile
    public User getUserByEmail(String email) {
        return userRepository.findByEmail(email).orElse(null);
    }
}
