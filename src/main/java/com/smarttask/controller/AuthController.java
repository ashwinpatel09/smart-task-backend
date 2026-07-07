package com.smarttask.controller;

import com.smarttask.dto.LoginRequest;
import com.smarttask.dto.RegisterRequest;
import com.smarttask.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private AuthService authService;

    // Register API
    @PostMapping("/register")
    public ResponseEntity<String> register(
        @RequestBody RegisterRequest request) {

        String response =
            authService.register(request);
        return ResponseEntity.ok(response);
    }

    // Login API
    @PostMapping("/login")
    public ResponseEntity<String> login(
        @RequestBody LoginRequest request) {

        String token =
            authService.login(request);
        return ResponseEntity.ok(token);
    }
}
