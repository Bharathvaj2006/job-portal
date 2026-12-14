
package com.jobportal.controller;

import com.jobportal.dto.RecruiterDashboardResponse;
import com.jobportal.entity.User;
import com.jobportal.repository.UserRepository;
import com.jobportal.service.RecruiterDashboardService;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/recruiter")
public class RecruiterDashboardController {

    private final RecruiterDashboardService dashboardService;
    private final UserRepository userRepository;

    public RecruiterDashboardController(
            RecruiterDashboardService dashboardService,
            UserRepository userRepository) {

        this.dashboardService = dashboardService;
        this.userRepository = userRepository;
    }

    @GetMapping("/dashboard")
    @PreAuthorize("hasRole('RECRUITER')")
    public ResponseEntity<RecruiterDashboardResponse> getDashboard(
            Authentication authentication) {

        String email = authentication.getName();

        User recruiter = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Authenticated user not found"
                        ));

        RecruiterDashboardResponse response =
                dashboardService.getDashboard(recruiter);

        return ResponseEntity.ok(response);
    }
}
