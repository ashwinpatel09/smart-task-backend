package com.smarttask.service;

import com.smarttask.dto.DashboardStatsDTO;
import com.smarttask.entity.Task;
import com.smarttask.entity.User;
import com.smarttask.repository.ProjectRepository;
import com.smarttask.repository.TaskRepository;
import com.smarttask.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DashboardService {

    @Autowired
    private ProjectRepository projectRepository;

    @Autowired
    private TaskRepository taskRepository;

    @Autowired
    private UserRepository userRepository;

    // Admin Stats
    public DashboardStatsDTO getAdminStats() {
        Long totalProjects =
            projectRepository.count();
        Long totalTasks =
            taskRepository.count();
        Long completedTasks =
            taskRepository.countByStatus(
                Task.TaskStatus.COMPLETED);
        Long pendingTasks =
            taskRepository.countByStatus(
                Task.TaskStatus.TODO);
        Long inProgressTasks =
            taskRepository.countByStatus(
                Task.TaskStatus.IN_PROGRESS);
        Long totalMembers =
            userRepository.count();

        return new DashboardStatsDTO(
            totalProjects,
            totalTasks,
            completedTasks,
            pendingTasks,
            inProgressTasks,
            totalMembers
        );
    }

    // Manager Stats
    public DashboardStatsDTO getManagerStats(
            String email) {

        User manager = userRepository
            .findByEmail(email)
            .orElseThrow(() ->
                new RuntimeException(
                    "User not found!"));

        Long totalProjects =
            projectRepository
                .countByManager(manager);
        Long totalTasks =
            taskRepository
                .countByManager(manager);
        Long completedTasks =
            taskRepository
                .countByManagerAndStatus(
                    manager,
                    Task.TaskStatus.COMPLETED);
        Long pendingTasks =
            taskRepository
                .countByManagerAndStatus(
                    manager,
                    Task.TaskStatus.TODO);
        Long inProgressTasks =
            taskRepository
                .countByManagerAndStatus(
                    manager,
                    Task.TaskStatus.IN_PROGRESS);

        return new DashboardStatsDTO(
            totalProjects,
            totalTasks,
            completedTasks,
            pendingTasks,
            inProgressTasks,
            0L
        );
    }

    // Developer Stats
    public DashboardStatsDTO getDeveloperStats(
            String email) {

        User developer = userRepository
            .findByEmail(email)
            .orElseThrow(() ->
                new RuntimeException(
                    "User not found!"));

        Long totalTasks =
            taskRepository
                .countByManager(developer);
        Long completedTasks =
            taskRepository
                .countByManagerAndStatus(
                    developer,
                    Task.TaskStatus.COMPLETED);
        Long pendingTasks =
            taskRepository
                .countByManagerAndStatus(
                    developer,
                    Task.TaskStatus.TODO);
        Long inProgressTasks =
            taskRepository
                .countByManagerAndStatus(
                    developer,
                    Task.TaskStatus.IN_PROGRESS);

        return new DashboardStatsDTO(
            0L,
            totalTasks,
            completedTasks,
            pendingTasks,
            inProgressTasks,
            0L
        );
    }
}
