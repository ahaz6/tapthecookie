package com.demo.tapthecookie.service;

import com.demo.tapthecookie.model.User;
import com.demo.tapthecookie.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public boolean register(String username, String password) {
        if (username == null || username.isBlank() || userRepository.existsByUsername(username)) {
            return false;
        }
        userRepository.save(new User(username, password));
        return true;
    }

    // Plaintext-Vergleich (kein BCrypt) - absichtlich fuer die Demo.
    public Optional<User> login(String username, String password) {
        return userRepository.findByUsername(username)
                .filter(u -> u.getPassword().equals(password));
    }
}
