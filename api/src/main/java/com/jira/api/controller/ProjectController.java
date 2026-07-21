package com.jira.api.controller;

import com.jira.api.auth.UserContext;
import com.jira.api.dto.JiraDto;
import com.jira.api.entity.Project;
import com.jira.api.exception.EntityNotFoundException;
import com.jira.api.repository.ProjectRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/project")
public class ProjectController {

    private final ProjectRepository projectRepository;

    public ProjectController(ProjectRepository projectRepository) {
        this.projectRepository = projectRepository;
    }

    @GetMapping
    public JiraDto.ProjectResponse getProjectWithUsersAndIssues() {
        Long projectId = UserContext.getCurrentUser().getProjectId();
        if (projectId == null) {
            throw new EntityNotFoundException("Project");
        }
        Project project = projectRepository.findById(projectId)
                .orElseThrow(() -> new EntityNotFoundException("Project"));

        List<JiraDto.IssuePartial> partialIssues = project.getIssues().stream()
                .map(issue -> JiraDto.IssuePartial.builder()
                        .id(issue.getId())
                        .title(issue.getTitle())
                        .type(issue.getType())
                        .status(issue.getStatus())
                        .priority(issue.getPriority())
                        .listPosition(issue.getListPosition())
                        .createdAt(issue.getCreatedAt())
                        .updatedAt(issue.getUpdatedAt())
                        .userIds(issue.getUserIds())
                        .build())
                .toList();

        JiraDto.ProjectDetail detail = JiraDto.ProjectDetail.builder()
                .id(project.getId())
                .name(project.getName())
                .url(project.getUrl())
                .description(project.getDescription())
                .category(project.getCategory())
                .createdAt(project.getCreatedAt())
                .updatedAt(project.getUpdatedAt())
                .users(project.getUsers())
                .issues(partialIssues)
                .build();

        return new JiraDto.ProjectResponse(detail);
    }

    @PutMapping
    public JiraDto.ProjectUpdateResponse updateProject(@RequestBody JiraDto.ProjectUpdateRequest request) {
        Long projectId = UserContext.getCurrentUser().getProjectId();
        if (projectId == null) {
            throw new EntityNotFoundException("Project");
        }
        Project project = projectRepository.findById(projectId)
                .orElseThrow(() -> new EntityNotFoundException("Project"));

        if (request.getName() != null) project.setName(request.getName());
        if (request.getUrl() != null) project.setUrl(request.getUrl());
        if (request.getDescription() != null) project.setDescription(request.getDescription());
        if (request.getCategory() != null) project.setCategory(request.getCategory());

        Project updatedProject = projectRepository.save(project);
        return new JiraDto.ProjectUpdateResponse(updatedProject);
    }
}
