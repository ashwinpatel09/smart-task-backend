package com.smarttask.repository;

import com.smarttask.entity.Task;
import com.smarttask.entity.TaskAssignment;
import com.smarttask.entity.User;

import jakarta.transaction.Transactional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface TaskAssignmentRepository
    extends JpaRepository<
        TaskAssignment, Long> {

    // Developer ke saare tasks
    List<TaskAssignment>
        findByDeveloper(User developer);

    // Task ke saare assignments
    List<TaskAssignment>
        findByTask(Task task);

    // Already assigned hai?
    Boolean existsByTaskAndDeveloper(
        Task task, User developer);

    // Assignment delete karo
    @Transactional
    void deleteByTaskAndDeveloper(
        Task task, User developer);
}