package com.smarttask.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations
    .CreationTimestamp;
import java.time.LocalDateTime;

@Entity
@Table(name = "task_assignments")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class TaskAssignment {

    @Id
    @GeneratedValue(
        strategy =
            GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(
        name = "task_id",
        nullable = false)
    private Task task;

    @ManyToOne
    @JoinColumn(
        name = "developer_id",
        nullable = false)
    private User developer;

    @CreationTimestamp
    private LocalDateTime assignedAt;
}