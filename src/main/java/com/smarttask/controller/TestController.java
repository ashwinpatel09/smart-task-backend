package com.smarttask.controller;

import org.springframework.security
    .access.prepost.PreAuthorize;
import org.springframework.web.bind
    .annotation.GetMapping;
import org.springframework.web.bind
    .annotation.RequestMapping;
import org.springframework.web.bind
    .annotation.RestController;

@RestController
@RequestMapping("/api/test")
public class TestController {

    // Sirf ADMIN access!
    @GetMapping("/admin")
    @PreAuthorize("hasRole('ADMIN')")
    public String adminOnly() {
        return "Hello Admin!";
    }

    // Sirf MANAGER access!
    @GetMapping("/manager")
    @PreAuthorize("hasRole('MANAGER')")
    public String managerOnly() {
        return "Hello Manager!";
    }

    // Sirf DEVELOPER access!
    @GetMapping("/developer")
    @PreAuthorize("hasRole('DEVELOPER')")
    public String developerOnly() {
        return "Hello Developer!";
    }

    // Sab access kar sakte!
    @GetMapping("/all")
    public String allAccess() {
        return "Hello Everyone!";
    }
}