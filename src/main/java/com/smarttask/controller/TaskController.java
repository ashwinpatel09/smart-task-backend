package com.smarttask.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data
.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.smarttask.dto.CreateTaskRequest;
import com.smarttask.dto.TaskDTO;
import com.smarttask.service.TaskService;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    @Autowired
    private TaskService taskService;

    // Sab tasks (Admin)
    @GetMapping("/all")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Page<TaskDTO>>
        getAllTasks(
            @RequestParam(
                defaultValue = "0")
                int page,
            @RequestParam(
                defaultValue = "10")
                int size) {
        return ResponseEntity.ok(
            taskService.getAllTasks(
                page, size));
    }

    // Manager ke tasks
    @GetMapping
    @PreAuthorize("hasRole('MANAGER')")
    public ResponseEntity<Page<TaskDTO>>
        getManagerTasks(
            Authentication authentication,
            @RequestParam(
                defaultValue = "0")
                int page,
            @RequestParam(
                defaultValue = "10")
                int size) {
        String email =
            authentication.getName();
        return ResponseEntity.ok(
            taskService.getManagerTasks(
                email, page, size));
    }

    // Task banao
    @PostMapping
    @PreAuthorize("hasRole('MANAGER')")
    public ResponseEntity<TaskDTO>
        createTask(
            @RequestBody
            CreateTaskRequest request,
            Authentication authentication) {
        String email =
            authentication.getName();
        return ResponseEntity.ok(
            taskService.createTask(
                request, email));
    }

    // Status update
    @PutMapping("/{id}/status")
    @PreAuthorize(
        "hasRole('MANAGER') or " +
        "hasRole('DEVELOPER')")
    public ResponseEntity<TaskDTO>
        updateStatus(
            @PathVariable Long id,
            @RequestParam String status) {
        return ResponseEntity.ok(
            taskService.updateTaskStatus(
                id, status));
    }

    // Task delete
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('MANAGER')")
    public ResponseEntity<String>
        deleteTask(
            @PathVariable Long id) {
        return ResponseEntity.ok(
            taskService.deleteTask(id));
    }
}