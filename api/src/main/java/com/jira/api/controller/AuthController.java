package com.jira.api.controller;

import com.jira.api.auth.JwtService;
import com.jira.api.dto.JiraDto;
import com.jira.api.entity.User;
import com.jira.api.service.SeedingService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AuthController {

    private final SeedingService seedingService;
    private final JwtService jwtService;

    public AuthController(SeedingService seedingService, JwtService jwtService) {
        this.seedingService = seedingService;
        this.jwtService = jwtService;
    }

    @PostMapping("/authentication/guest")
    public JiraDto.AuthResponse createGuestAccount() {
        User user = seedingService.createGuestAccount();
        String token = jwtService.signToken(user.getId());
        return new JiraDto.AuthResponse(token);
    }
}
