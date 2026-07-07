package com.smarttask.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "projects")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Project {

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
    private ProjectStatus status =
        ProjectStatus.ACTIVE;

    @Column
    private LocalDate deadline;

    @ManyToOne
    @JoinColumn(
        name = "manager_id",
        nullable = false)
    private User manager;

    @CreationTimestamp
    private LocalDateTime createdAt;

    public enum ProjectStatus {
        ACTIVE,
        COMPLETED,
        ON_HOLD
    }
}