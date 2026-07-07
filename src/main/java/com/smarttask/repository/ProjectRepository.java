package com.smarttask.repository;

import com.smarttask.entity.Project;
import com.smarttask.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ProjectRepository
    extends JpaRepository<Project, Long> {

    Long countByManager(User manager);
    
    List<Project> findByManager(User manager);
    
    Long countByStatus(
        Project.ProjectStatus status);
}