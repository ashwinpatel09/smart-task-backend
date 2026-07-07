package com.smarttask.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data
.domain.Page;
import org.springframework.data
.domain.PageRequest;
import org.springframework.data
.domain.Pageable;
import org.springframework.data
.domain.Sort;
import org.springframework.stereotype.Service;

import com.smarttask.dto.CreateTaskRequest;
import com.smarttask.dto.TaskDTO;
import com.smarttask.entity.Project;
import com.smarttask.entity.Task;
import com.smarttask.entity.User;
import com.smarttask.repository.ProjectRepository;
import com.smarttask.repository.TaskRepository;
import com.smarttask.repository.UserRepository;

@Service
public class TaskService {

    @Autowired
    private TaskRepository taskRepository;

    @Autowired
    private ProjectRepository projectRepository;

    @Autowired
    private UserRepository userRepository;

    // Sab tasks lo (Admin)
    public Page<TaskDTO> getAllTasks(
            int page, int size) {

        Pageable pageable =
            PageRequest.of(
                page, size,
                Sort.by("createdAt")
                    .descending());

        return taskRepository
            .findAll(pageable)
            .map(this::convertToDTO);
    }

    // Manager ke tasks
    public Page<TaskDTO> getManagerTasks(
            String email,
            int page, int size) {

        User manager = userRepository
            .findByEmail(email)
            .orElseThrow(() ->
                new RuntimeException(
                    "User not found!"));

        Pageable pageable =
            PageRequest.of(
                page, size,
                Sort.by("createdAt")
                    .descending());

        return taskRepository
            .findByManager(
                manager, pageable)
            .map(this::convertToDTO);
    }

    // Task banao
    public TaskDTO createTask(
            CreateTaskRequest request,
            String managerEmail) {

        User manager = userRepository
            .findByEmail(managerEmail)
            .orElseThrow(() ->
                new RuntimeException(
                    "User not found!"));

        Project project = projectRepository
            .findById(request.getProjectId())
            .orElseThrow(() ->
                new RuntimeException(
                    "Project not found!"));

        Task task = new Task();
        task.setName(request.getName());
        task.setDescription(
            request.getDescription());
        task.setPriority(
            Task.TaskPriority.valueOf(
                request.getPriority()
                    .toUpperCase()));
        task.setDeadline(
            request.getDeadline());
        task.setManager(manager);
        task.setProject(project);
        task.setStatus(
            Task.TaskStatus.TODO);

        taskRepository.save(task);
        return convertToDTO(task);
    }

    // Status update karo
    public TaskDTO updateTaskStatus(
            Long id, String status) {
        Task task = taskRepository
            .findById(id)
            .orElseThrow(() ->
                new RuntimeException(
                    "Task not found!"));

        task.setStatus(
            Task.TaskStatus.valueOf(
                status.toUpperCase()));
        taskRepository.save(task);
        return convertToDTO(task);
    }

    // Task delete karo
    public String deleteTask(Long id) {
        taskRepository.deleteById(id);
        return "Task deleted!";
    }

    // Entity to DTO
    private TaskDTO convertToDTO(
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