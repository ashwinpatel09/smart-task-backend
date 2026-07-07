package com.smarttask.service;

import com.smarttask.dto.NotificationDTO;
import com.smarttask.entity.Notification;
import com.smarttask.entity.Task;
import com.smarttask.entity.User;
import com.smarttask.repository.NotificationRepository;
import com.smarttask.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class NotificationService {

    @Autowired
    private NotificationRepository
        notificationRepository;

    @Autowired
    private UserRepository userRepository;

    // Notification create karo
    public void createNotification(
            User user,
            Task task,
            String message) {

        Notification notification =
            new Notification();
        notification.setUser(user);
        notification.setTask(task);
        notification.setMessage(message);
        notification.setIsRead(false);

        notificationRepository
            .save(notification);
    }

    // User ki notifications lo
    public List<NotificationDTO>
        getUserNotifications(
            String email) {

        User user = userRepository
            .findByEmail(email)
            .orElseThrow(() ->
                new RuntimeException(
                    "User not found!"));

        return notificationRepository
            .findByUserOrderByCreatedAtDesc(
                user)
            .stream()
            .map(this::convertToDTO)
            .collect(Collectors.toList());
    }

    // Unread count lo
    public Long getUnreadCount(
            String email) {

        User user = userRepository
            .findByEmail(email)
            .orElseThrow(() ->
                new RuntimeException(
                    "User not found!"));

        return notificationRepository
            .countByUserAndIsRead(
                user, false);
    }

    // Mark as read
    public void markAsRead(Long id) {
        Notification notification =
            notificationRepository
                .findById(id)
                .orElseThrow(() ->
                    new RuntimeException(
                        "Not found!"));

        notification.setIsRead(true);
        notificationRepository
            .save(notification);
    }

    // Sab mark as read
    public void markAllAsRead(
            String email) {

        User user = userRepository
            .findByEmail(email)
            .orElseThrow(() ->
                new RuntimeException(
                    "User not found!"));

        List<Notification> notifications =
            notificationRepository
                .findByUserOrderByCreatedAtDesc(
                    user);

        notifications.forEach(n ->
            n.setIsRead(true));

        notificationRepository
            .saveAll(notifications);
    }

    // Entity to DTO
    private NotificationDTO convertToDTO(
            Notification notification) {
        return new NotificationDTO(
            notification.getId(),
            notification.getMessage(),
            notification.getIsRead(),
            notification.getTask() != null
                ? notification.getTask()
                              .getId()
                : null,
            notification.getCreatedAt()
        );
    }
}