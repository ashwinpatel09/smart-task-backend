package com.smarttask.controller;

import com.smarttask.dto.ProfileDTO;
import com.smarttask.dto.UpdateProfileRequest;
import com.smarttask.service.ProfileService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/profile")
public class ProfileController {

    @Autowired
    private ProfileService profileService;

    // Profile lo
    @GetMapping
    public ResponseEntity<ProfileDTO>
        getProfile(
            Authentication authentication) {
        String email =
            authentication.getName();
        return ResponseEntity.ok(
            profileService
                .getProfile(email));
    }

    // Profile update karo
    @PutMapping
    public ResponseEntity<ProfileDTO>
        updateProfile(
            Authentication authentication,
            @RequestBody
            UpdateProfileRequest request) {
        String email =
            authentication.getName();
        return ResponseEntity.ok(
            profileService.updateProfile(
                email, request));
    }
}