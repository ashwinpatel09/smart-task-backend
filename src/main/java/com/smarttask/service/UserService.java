package com.smarttask.service;

import com.smarttask.dto.UserDTO;
import com.smarttask.entity.User;
import com.smarttask.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    // Sab users lo
    public List<UserDTO> getAllUsers() {
        return userRepository.findAll()
            .stream()
            .map(this::convertToDTO)
            .collect(Collectors.toList());
    }

    // ID se user lo
    public UserDTO getUserById(Long id) {
        User user = userRepository
            .findById(id)
            .orElseThrow(() ->
                new RuntimeException(
                    "User not found!"));
        return convertToDTO(user);
    }

    // User delete karo
    public String deleteUser(Long id) {
        userRepository.deleteById(id);
        return "User deleted successfully!";
    }

    // Role update karo
    public UserDTO updateUserRole(
            Long id, String role) {
        User user = userRepository
            .findById(id)
            .orElseThrow(() ->
                new RuntimeException(
                    "User not found!"));
        
        if (user.getRole() ==
        	    User.Role.ADMIN) {
        	    throw new RuntimeException(
        	        "Cannot change Admin role!");
        	}

        user.setRole(
            User.Role.valueOf(
                role.toUpperCase()));
        userRepository.save(user);

        return convertToDTO(user);
    }
    
 // Sirf Developers lo
    public List<UserDTO> getDevelopers() {
        return userRepository
            .findByRole(User.Role.DEVELOPER)
            .stream()
            .map(this::convertToDTO)
            .collect(Collectors.toList());
    }

    // Entity to DTO
    private UserDTO convertToDTO(User user) {
        return new UserDTO(
            user.getId(),
            user.getName(),
            user.getEmail(),
            user.getRole().name(),
            user.getCreatedAt()
        );
    }
}