package com.smarttask.service;

import com.smarttask.dto.CommentDTO;
import com.smarttask.entity.Comment;
import com.smarttask.entity.Task;
import com.smarttask.entity.User;
import com.smarttask.repository.CommentRepository;
import com.smarttask.repository.TaskRepository;
import com.smarttask.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class CommentService {

    @Autowired
    private CommentRepository
        commentRepository;

    @Autowired
    private TaskRepository taskRepository;

    @Autowired
    private UserRepository userRepository;

    // Comment add karo
    public CommentDTO addComment(
            Long taskId,
            String content,
            String userEmail) {

        Task task = taskRepository
            .findById(taskId)
            .orElseThrow(() ->
                new RuntimeException(
                    "Task not found!"));

        User user = userRepository
            .findByEmail(userEmail)
            .orElseThrow(() ->
                new RuntimeException(
                    "User not found!"));

        Comment comment = new Comment();
        comment.setContent(content);
        comment.setTask(task);
        comment.setUser(user);

        commentRepository.save(comment);
        return convertToDTO(comment);
    }

    // Task ke comments lo
    public List<CommentDTO>
        getTaskComments(Long taskId) {

        Task task = taskRepository
            .findById(taskId)
            .orElseThrow(() ->
                new RuntimeException(
                    "Task not found!"));

        return commentRepository
            .findByTaskOrderByCreatedAtDesc(
                task)
            .stream()
            .map(this::convertToDTO)
            .collect(Collectors.toList());
    }

    // Comment delete karo
    public String deleteComment(Long id) {
        commentRepository.deleteById(id);
        return "Comment deleted!";
    }

    // Entity to DTO
    private CommentDTO convertToDTO(
            Comment comment) {
        return new CommentDTO(
            comment.getId(),
            comment.getContent(),
            comment.getUser().getName(),
            comment.getUser()
                   .getRole().name(),
            comment.getTask().getId(),
            comment.getCreatedAt()
        );
    }
}