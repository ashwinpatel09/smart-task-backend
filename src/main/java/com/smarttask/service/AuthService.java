package com.smarttask.service;

import com.smarttask.dto.LoginRequest;
import com.smarttask.dto.RegisterRequest;
import com.smarttask.entity.User;
import com.smarttask.repository.UserRepository;
import com.smarttask.security.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtUtil jwtUtil;

    // Register Method
    public String register(RegisterRequest request) {

        // Email already exists?
        if (userRepository.existsByEmail(
                request.getEmail())) {
            throw new RuntimeException(
                "Email already registered!");
        }
        
     // ADMIN register nahi kar sakta!
        if (request.getRole()
                   .equalsIgnoreCase("ADMIN")) {
        	throw new IllegalArgumentException(
        		    "Cannot register as ADMIN!");
        }

        // User banao
        User user = new User();
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(
                request.getPassword()));
        user.setRole(User.Role.valueOf(
                request.getRole().toUpperCase()));

        // Database mein save karo
        userRepository.save(user);

        return "User registered successfully!";
    }

    // Login Method
    public String login(LoginRequest request) {

        // Email se user dhundo
        User user = userRepository
                .findByEmail(request.getEmail())
                .orElseThrow(() ->
                    new RuntimeException(
                        "User not found!"));

        // Password check karo
        if (!passwordEncoder.matches(
                request.getPassword(),
                user.getPassword())) {
            throw new RuntimeException(
                "Invalid password!");
        }

        // JWT Token generate karo
        return jwtUtil.generateToken(
                user.getEmail(),
                user.getRole().name());
    }
}