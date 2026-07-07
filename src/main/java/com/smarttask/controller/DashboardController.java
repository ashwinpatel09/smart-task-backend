package com.smarttask.controller;

import com.smarttask.dto.DashboardStatsDTO;
import com.smarttask.service.DashboardService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/dashboard")
public class DashboardController {

    @Autowired
    private DashboardService dashboardService;

    // Admin Stats
    @GetMapping("/admin/stats")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<DashboardStatsDTO>
        getAdminStats() {
        return ResponseEntity.ok(
            dashboardService.getAdminStats());
    }

    // Manager Stats
    @GetMapping("/manager/stats")
    @PreAuthorize("hasRole('MANAGER')")
    public ResponseEntity<DashboardStatsDTO>
        getManagerStats(
            Authentication authentication) {
        String email =
            authentication.getName();
        return ResponseEntity.ok(
            dashboardService
                .getManagerStats(email));
    }

    // Developer Stats
    @GetMapping("/developer/stats")
    @PreAuthorize("hasRole('DEVELOPER')")
    public ResponseEntity<DashboardStatsDTO>
        getDeveloperStats(
            Authentication authentication) {
        String email =
            authentication.getName();
        return ResponseEntity.ok(
            dashboardService
                .getDeveloperStats(email));
    }
}