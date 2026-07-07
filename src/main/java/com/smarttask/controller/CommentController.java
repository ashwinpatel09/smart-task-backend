package com.smarttask.controller;

import com.smarttask.dto.CommentDTO;
import com.smarttask.service.CommentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/comments")
public class CommentController {

    @Autowired
    private CommentService commentService;

    // Comment add karo
    @PostMapping("/task/{taskId}")
    @PreAuthorize(
        "hasRole('MANAGER') or " +
        "hasRole('DEVELOPER')")
    public ResponseEntity<CommentDTO>
        addComment(
            @PathVariable Long taskId,
            @RequestParam String content,
            Authentication authentication) {
        String email =
            authentication.getName();
        return ResponseEntity.ok(
            commentService.addComment(
                taskId, content, email));
    }

    // Task ke comments lo
    @GetMapping("/task/{taskId}")
    @PreAuthorize(
        "hasRole('MANAGER') or " +
        "hasRole('DEVELOPER')")
    public ResponseEntity<List<CommentDTO>>
        getTaskComments(
            @PathVariable Long taskId) {
        return ResponseEntity.ok(
            commentService
                .getTaskComments(taskId));
    }

    // Comment delete karo
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('MANAGER')")
    public ResponseEntity<String>
        deleteComment(
            @PathVariable Long id) {
        return ResponseEntity.ok(
            commentService
                .deleteComment(id));
    }
}