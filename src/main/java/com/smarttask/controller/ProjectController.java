package com.smarttask.controller;

import com.smarttask.dto.CreateProjectRequest;
import com.smarttask.dto.ProjectDTO;
import com.smarttask.service.ProjectService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/projects")
public class ProjectController {

    @Autowired
    private ProjectService projectService;

    // Sab projects (Admin)
    @GetMapping("/all")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<ProjectDTO>>
        getAllProjects() {
        return ResponseEntity.ok(
            projectService.getAllProjects());
    }

    // Manager ke projects
    @GetMapping
    @PreAuthorize("hasRole('MANAGER')")
    public ResponseEntity<List<ProjectDTO>>
        getManagerProjects(
            Authentication authentication) {
        String email =
            authentication.getName();
        return ResponseEntity.ok(
            projectService
                .getManagerProjects(email));
    }

    // Project banao
    @PostMapping
    @PreAuthorize("hasRole('MANAGER')")
    public ResponseEntity<ProjectDTO>
        createProject(
            @RequestBody
            CreateProjectRequest request,
            Authentication authentication) {
        String email =
            authentication.getName();
        return ResponseEntity.ok(
            projectService
                .createProject(
                    request, email));
    }

    // Project update karo
    @PutMapping("/{id}")
    @PreAuthorize("hasRole('MANAGER')")
    public ResponseEntity<ProjectDTO>
        updateProject(
            @PathVariable Long id,
            @RequestBody
            CreateProjectRequest request) {
        return ResponseEntity.ok(
            projectService
                .updateProject(id, request));
    }

    // Project delete karo
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('MANAGER')")
    public ResponseEntity<String>
        deleteProject(
            @PathVariable Long id) {
        return ResponseEntity.ok(
            projectService
                .deleteProject(id));
    }
}