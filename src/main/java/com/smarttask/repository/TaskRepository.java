package com.smarttask.repository;

import com.smarttask.entity.Task;
import com.smarttask.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import org.springframework.data
.domain.Page;
import org.springframework.data
.domain.Pageable;

@Repository
public interface TaskRepository
    extends JpaRepository<Task, Long> {

    Long countByStatus(
        Task.TaskStatus status);

    Long countByManager(User manager);

    Long countByManagerAndStatus(
        User manager,
        Task.TaskStatus status);

    List<Task> findByManager(User manager);
    
    Page<Task> findAll(
    	    Pageable pageable);

    	Page<Task> findByManager(
    	    User manager,
    	    Pageable pageable);
}