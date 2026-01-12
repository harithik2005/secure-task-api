package com.harithik.securetask.controller;

import com.harithik.securetask.model.User;
import com.harithik.securetask.security.JwtUtil;
import com.harithik.securetask.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final UserService userService;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    public AuthController(UserService userService,
                          PasswordEncoder passwordEncoder,
                          JwtUtil jwtUtil) {
        this.userService = userService;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
    }

@PostMapping("/register")
public ResponseEntity<?> register(@RequestBody Map<String, String> payload) {

    String email = payload.get("email");
    String password = payload.get("password");

    if (email == null || password == null) {
        return ResponseEntity.badRequest().body("Invalid data");
    }

    if (userService.findByEmail(email).isPresent()) {
        return ResponseEntity.badRequest().body("Email already exists");
    }

    User user = new User();
    user.setEmail(email);
    user.setPassword(password);
    user.setRole("USER");

    userService.saveUser(user);

    return ResponseEntity.ok("Registration successful");
}

    @PostMapping("/login")
public ResponseEntity<?> login(@RequestBody Map<String, String> payload) {

    String email = payload.get("email");
    String password = payload.get("password");

    if (email == null || password == null) {
        return ResponseEntity.badRequest().body("Invalid credentials");
    }

    Optional<User> optionalUser = userService.findByEmail(email);

    if (optionalUser.isEmpty()) {
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                .body("Invalid email or password");
    }

    User user = optionalUser.get();

    if (!passwordEncoder.matches(password, user.getPassword())) {
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                .body("Invalid email or password");
    }

    String token = jwtUtil.generateToken(user.getEmail(), user.getRole());

    Map<String, String> response = new HashMap<>();
    response.put("token", token);

    return ResponseEntity.ok(response);
}

}
