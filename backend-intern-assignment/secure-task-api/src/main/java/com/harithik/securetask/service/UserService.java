package com.harithik.securetask.service;

import com.harithik.securetask.model.User;
import com.harithik.securetask.repository.UserRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {

    private static final Logger log = LoggerFactory.getLogger(UserService.class);

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository,
                       PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public Optional<User> findByEmail(String email) {
        return userRepository.findByEmail(email);
    }

    public User saveUser(User user) {
        log.info("Registering new user with email: {}", user.getEmail());

        user.setPassword(passwordEncoder.encode(user.getPassword()));

        user.setRole("USER");

        User saved = userRepository.save(user);

        log.info("User registered successfully with id: {}", saved.getId());
        return saved;
    }
}
