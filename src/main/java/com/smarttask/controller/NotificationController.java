package com.smarttask.controller;

import com.smarttask.dto.NotificationDTO;
import com.smarttask.service.NotificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/notifications")
public class NotificationController {

    @Autowired
    private NotificationService notificationService;

    // Notifications lo
    @GetMapping
    public ResponseEntity<List<NotificationDTO>>
        getNotifications(
            Authentication authentication) {

        String email = authentication.getName();
        List<NotificationDTO> notifications =
            notificationService
                .getUserNotifications(email);
        return ResponseEntity.ok(notifications);
    }

    // Unread count
    @GetMapping("/unread-count")
    public ResponseEntity<Long>
        getUnreadCount(
            Authentication authentication) {

        String email = authentication.getName();
        Long count =
            notificationService
                .getUnreadCount(email);
        return ResponseEntity.ok(count);
    }

    // Mark as read
    @PutMapping("/{id}/read")
    public ResponseEntity<String>
        markAsRead(
            @PathVariable Long id) {

        notificationService.markAsRead(id);
        return ResponseEntity.ok(
            "Marked as read!");
    }

    // Sab mark as read
    @PutMapping("/read-all")
    public ResponseEntity<String>
        markAllAsRead(
            Authentication authentication) {

        String email = authentication.getName();
        notificationService.markAllAsRead(email);
        return ResponseEntity.ok(
            "All marked as read!");
    }
}