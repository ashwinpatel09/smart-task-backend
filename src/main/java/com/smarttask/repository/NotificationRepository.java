package com.smarttask.repository;

import com.smarttask.entity.Notification;
import com.smarttask.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface NotificationRepository
    extends JpaRepository<
        Notification, Long> {

    // User ki notifications
    List<Notification>
        findByUserOrderByCreatedAtDesc(
            User user);

    // Unread count
    Long countByUserAndIsRead(
        User user, Boolean isRead);
}