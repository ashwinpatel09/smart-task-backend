package com.smarttask.service;

import com.smarttask.dto.ProfileDTO;
import com.smarttask.dto.UpdateProfileRequest;
import com.smarttask.entity.User;
import com.smarttask.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class ProfileService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    // Profile lo
    public ProfileDTO getProfile(
            String email) {

        User user = userRepository
            .findByEmail(email)
            .orElseThrow(() ->
                new RuntimeException(
                    "User not found!"));

        return convertToDTO(user);
    }

    // Profile update karo
    public ProfileDTO updateProfile(
            String email,
            UpdateProfileRequest request) {

        User user = userRepository
            .findByEmail(email)
            .orElseThrow(() ->
                new RuntimeException(
                    "User not found!"));

        // Name update karo
        if (request.getName() != null &&
            !request.getName().isEmpty()) {
            user.setName(request.getName());
        }

        // Password update karo
        if (request.getNewPassword() != null
            && !request.getNewPassword()
                       .isEmpty()) {

            // Current password check!
            if (!passwordEncoder.matches(
                    request.getCurrentPassword(),
                    user.getPassword())) {
                throw new RuntimeException(
                    "Current password " +
                    "is incorrect!");
            }

            user.setPassword(
                passwordEncoder.encode(
                    request.getNewPassword()));
        }

        userRepository.save(user);
        return convertToDTO(user);
    }

    // Entity to DTO
    private ProfileDTO convertToDTO(
            User user) {
        return new ProfileDTO(
            user.getId(),
            user.getName(),
            user.getEmail(),
            user.getRole().name(),
            user.getCreatedAt()
        );
    }
}