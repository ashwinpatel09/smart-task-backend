package com.smarttask.controller;

import com.smarttask.dto.TaskDTO;
import com.smarttask.service.TaskAssignmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/assignments")
public class TaskAssignmentController {

    @Autowired
    private TaskAssignmentService
        taskAssignmentService;

    // Task assign karo
    @PostMapping("/assign")
    @PreAuthorize("hasRole('MANAGER')")
    public ResponseEntity<String>
        assignTask(
            @RequestParam Long taskId,
            @RequestParam Long developerId) {
        return ResponseEntity.ok(
            taskAssignmentService
                .assignTask(
                    taskId, developerId));
    }

    // Task unassign karo
    @DeleteMapping("/unassign")
    @PreAuthorize("hasRole('MANAGER')")
    public ResponseEntity<String>
        unassignTask(
            @RequestParam Long taskId,
            @RequestParam Long developerId) {
        return ResponseEntity.ok(
            taskAssignmentService
                .unassignTask(
                    taskId, developerId));
    }

    // Developer ke tasks
    @GetMapping("/my-tasks")
    @PreAuthorize("hasRole('DEVELOPER')")
    public ResponseEntity<List<TaskDTO>>
        getDeveloperTasks(
            Authentication authentication) {
        String email =
            authentication.getName();
        return ResponseEntity.ok(
            taskAssignmentService
                .getDeveloperTasks(email));
    }

    // Task ke developers
    @GetMapping("/task/{taskId}/developers")
    @PreAuthorize("hasRole('MANAGER')")
    public ResponseEntity<List<String>>
        getTaskDevelopers(
            @PathVariable Long taskId) {
        return ResponseEntity.ok(
            taskAssignmentService
                .getTaskDevelopers(taskId));
    }
}