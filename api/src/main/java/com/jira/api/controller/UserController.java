package com.jira.api.controller;

import com.jira.api.auth.UserContext;
import com.jira.api.dto.JiraDto;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {

    @GetMapping("/currentUser")
    public JiraDto.CurrentUserResponse getCurrentUser() {
        return new JiraDto.CurrentUserResponse(UserContext.getCurrentUser());
    }
}
