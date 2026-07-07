package com.smarttask.service;

import com.smarttask.dto.TaskDTO;
import com.smarttask.entity.Task;
import com.smarttask.entity.TaskAssignment;
import com.smarttask.entity.User;
import com.smarttask.repository.TaskAssignmentRepository;
import com.smarttask.repository.TaskRepository;
import com.smarttask.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;


@Service
public class TaskAssignmentService {

    @Autowired
    private TaskAssignmentRepository
        taskAssignmentRepository;

    @Autowired
    private TaskRepository taskRepository;

    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private NotificationService
        notificationService;

    // Task assign karo
    public String assignTask(
            Long taskId,
            Long developerId) {

        Task task = taskRepository
            .findById(taskId)
            .orElseThrow(() ->
                new RuntimeException(
                    "Task not found!"));

        User developer = userRepository
            .findById(developerId)
            .orElseThrow(() ->
                new RuntimeException(
                    "Developer not found!"));

        // Already assigned?
        if (taskAssignmentRepository
            .existsByTaskAndDeveloper(
                task, developer)) {
            throw new RuntimeException(
                "Already assigned!");
        }

        // Assignment banao
        TaskAssignment assignment =
            new TaskAssignment();
        assignment.setTask(task);
        assignment.setDeveloper(developer);

        taskAssignmentRepository
            .save(assignment);
        
        notificationService
        .createNotification(
            developer,
            task,
            "New task assigned to you: "
            + task.getName());

        return "Task assigned to " +
            developer.getName() +
            " successfully!";
    }

    // Assignment hatao
    public String unassignTask(
            Long taskId,
            Long developerId) {

        Task task = taskRepository
            .findById(taskId)
            .orElseThrow(() ->
                new RuntimeException(
                    "Task not found!"));

        User developer = userRepository
            .findById(developerId)
            .orElseThrow(() ->
                new RuntimeException(
                    "Developer not found!"));

        taskAssignmentRepository
            .deleteByTaskAndDeveloper(
                task, developer);

        return "Task unassigned!";
    }

    // Developer ke tasks lo
    public List<TaskDTO>
        getDeveloperTasks(String email) {

        User developer = userRepository
            .findByEmail(email)
            .orElseThrow(() ->
                new RuntimeException(
                    "User not found!"));

        return taskAssignmentRepository
            .findByDeveloper(developer)
            .stream()
            .map(assignment ->
                convertToTaskDTO(
                    assignment.getTask()))
            .collect(Collectors.toList());
    }

    // Task ke developers lo
    public List<String>
        getTaskDevelopers(Long taskId) {

        Task task = taskRepository
            .findById(taskId)
            .orElseThrow(() ->
                new RuntimeException(
                    "Task not found!"));

        return taskAssignmentRepository
            .findByTask(task)
            .stream()
            .map(assignment ->
                assignment.getDeveloper()
                          .getName())
            .collect(Collectors.toList());
    }

    // Task to DTO
    private TaskDTO convertToTaskDTO(
            Task task) {
        return new TaskDTO(
            task.getId(),
            task.getName(),
            task.getDescription(),
            task.getStatus().name(),
            task.getPriority().name(),
            task.getDeadline(),
            task.getProject().getName(),
            task.getManager().getName(),
            task.getCreatedAt()
        );
    }
}