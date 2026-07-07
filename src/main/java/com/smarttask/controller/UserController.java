package com.smarttask.controller;

import com.smarttask.dto.UserDTO;
import com.smarttask.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserService userService;

    // Sab users lo
    // Sirf ADMIN!
    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<UserDTO>>
        getAllUsers() {
        return ResponseEntity.ok(
            userService.getAllUsers());
    }

    // ID se user lo
    @GetMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<UserDTO>
        getUserById(
            @PathVariable Long id) {
        return ResponseEntity.ok(
            userService.getUserById(id));
    }

    // User delete karo
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<String>
        deleteUser(
            @PathVariable Long id) {
        return ResponseEntity.ok(
            userService.deleteUser(id));
    }

    // Role update karo
    @PutMapping("/{id}/role")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<UserDTO>
        updateUserRole(
            @PathVariable Long id,
            @RequestParam String role) {
        return ResponseEntity.ok(
            userService
                .updateUserRole(id, role));
    }
    
 // Sirf Developers
 // Manager ke liye!
 @GetMapping("/developers")
 @PreAuthorize("hasRole('MANAGER')")
 public ResponseEntity<List<UserDTO>>
     getDevelopers() {
     return ResponseEntity.ok(
         userService.getDevelopers());
 }
}