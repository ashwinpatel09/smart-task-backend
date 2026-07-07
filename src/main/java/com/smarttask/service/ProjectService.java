package com.smarttask.service;

import com.smarttask.dto.CreateProjectRequest;
import com.smarttask.dto.ProjectDTO;
import com.smarttask.entity.Project;
import com.smarttask.entity.User;
import com.smarttask.repository.ProjectRepository;
import com.smarttask.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProjectService {

    @Autowired
    private ProjectRepository
        projectRepository;

    @Autowired
    private UserRepository userRepository;

    // Sab projects lo (Admin)
    public List<ProjectDTO>
        getAllProjects() {
        return projectRepository
            .findAll()
            .stream()
            .map(this::convertToDTO)
            .collect(Collectors.toList());
    }

    // Manager ke projects lo
    public List<ProjectDTO>
        getManagerProjects(String email) {
        User manager = userRepository
            .findByEmail(email)
            .orElseThrow(() ->
                new RuntimeException(
                    "User not found!"));
        return projectRepository
            .findByManager(manager)
            .stream()
            .map(this::convertToDTO)
            .collect(Collectors.toList());
    }

    // Project banao
    public ProjectDTO createProject(
            CreateProjectRequest request,
            String managerEmail) {

        User manager = userRepository
            .findByEmail(managerEmail)
            .orElseThrow(() ->
                new RuntimeException(
                    "User not found!"));

        Project project = new Project();
        project.setName(request.getName());
        project.setDescription(
            request.getDescription());
        project.setDeadline(
            request.getDeadline());
        project.setManager(manager);
        project.setStatus(
            Project.ProjectStatus.ACTIVE);

        projectRepository.save(project);
        return convertToDTO(project);
    }

    // Project update karo
    public ProjectDTO updateProject(
            Long id,
            CreateProjectRequest request) {

        Project project = projectRepository
            .findById(id)
            .orElseThrow(() ->
                new RuntimeException(
                    "Project not found!"));

        project.setName(request.getName());
        project.setDescription(
            request.getDescription());
        project.setDeadline(
            request.getDeadline());

        projectRepository.save(project);
        return convertToDTO(project);
    }

    // Project delete karo
    public String deleteProject(Long id) {
        projectRepository.deleteById(id);
        return "Project deleted!";
    }

    // Entity to DTO
    private ProjectDTO convertToDTO(
            Project project) {
        return new ProjectDTO(
            project.getId(),
            project.getName(),
            project.getDescription(),
            project.getStatus().name(),
            project.getDeadline(),
            project.getManager().getName(),
            project.getManager().getEmail(),
            project.getCreatedAt()
        );
    }
}