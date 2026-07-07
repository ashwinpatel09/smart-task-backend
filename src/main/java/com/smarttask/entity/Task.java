package com.smarttask.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "tasks")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Task {

    @Id
    @GeneratedValue(
        strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column
    private String description;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TaskStatus status =
        TaskStatus.TODO;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TaskPriority priority =
        TaskPriority.MEDIUM;

    @Column
    private LocalDate deadline;

    @ManyToOne
    @JoinColumn(
        name = "manager_id",
        nullable = false)
    private User manager;

    @ManyToOne
    @JoinColumn(
        name = "project_id",
        nullable = false)
    private Project project;

    @CreationTimestamp
    private LocalDateTime createdAt;

    public enum TaskStatus {
        TODO,
        IN_PROGRESS,
        IN_REVIEW,
        COMPLETED,
        CANCELLED
    }

    public enum TaskPriority {
        LOW,
        MEDIUM,
        HIGH
    }
}