package com.jira.api.controller;

import com.jira.api.auth.JwtService;
import com.jira.api.dto.JiraDto;
import com.jira.api.entity.User;
import com.jira.api.service.SeedingService;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/test")
public class TestController {

    private final SeedingService seedingService;
    private final JwtService jwtService;

    public TestController(SeedingService seedingService, JwtService jwtService) {
        this.seedingService = seedingService;
        this.jwtService = jwtService;
    }

    @PostMapping("/create-account")
    public JiraDto.AuthResponse createAccount() {
        User user = seedingService.createTestAccount();
        String token = jwtService.signToken(user.getId());
        return new JiraDto.AuthResponse(token);
    }

    @DeleteMapping("/reset-database")
    public Map<String, String> resetDatabase() {
        seedingService.resetDatabase();
        return Map.of("message", "Database reset successfully");
    }
}
