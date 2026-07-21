package com.jira.api.dto;

import com.jira.api.entity.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.List;

public class JiraDto {

    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    public static class AuthResponse {
        private String authToken;
    }

    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    public static class CurrentUserResponse {
        private User currentUser;
    }

    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    public static class ProjectResponse {
        private ProjectDetail project;
    }

    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    public static class ProjectUpdateResponse {
        private Project project;
    }

    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    public static class ProjectUpdateRequest {
        private String name;
        private String url;
        private String description;
        private ProjectCategory category;
    }

    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class ProjectDetail {
        private Long id;
        private String name;
        private String url;
        private String description;
        private ProjectCategory category;
        private LocalDateTime createdAt;
        private LocalDateTime updatedAt;
        private List<User> users;
        private List<IssuePartial> issues;
    }

    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class IssuePartial {
        private Long id;
        private String title;
        private IssueType type;
        private IssueStatus status;
        private IssuePriority priority;
        private Double listPosition;
        private LocalDateTime createdAt;
        private LocalDateTime updatedAt;
        private List<Long> userIds;
    }

    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    public static class IssuesListResponse {
        private List<Issue> issues;
    }

    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    public static class IssueResponse {
        private Issue issue;
    }

    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    public static class IssueDetailResponse {
        private IssueDetail issue;
    }

    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class IssueDetail {
        private Long id;
        private String title;
        private IssueType type;
        private IssueStatus status;
        private IssuePriority priority;
        private Double listPosition;
        private String description;
        private String descriptionText;
        private Integer estimate;
        private Integer timeSpent;
        private Integer timeRemaining;
        private LocalDateTime createdAt;
        private LocalDateTime updatedAt;
        private Long reporterId;
        private Long projectId;
        private List<User> users;
        private List<Comment> comments;
        private List<Long> userIds;
    }

    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    public static class IssueCreateRequest {
        private String title;
        private IssueType type;
        private IssueStatus status;
        private IssuePriority priority;
        private String description;
        private Long reporterId;
        private Long projectId;
        private List<Long> userIds;
    }

    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    public static class IssueUpdateRequest {
        private String title;
        private IssueType type;
        private IssueStatus status;
        private IssuePriority priority;
        private String description;
        private Integer estimate;
        private Integer timeSpent;
        private Integer timeRemaining;
        private List<Long> userIds;
        private Long reporterId;
    }

    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    public static class CommentResponse {
        private Comment comment;
    }

    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    public static class CommentCreateRequest {
        private String body;
        private Long issueId;
        private Long userId;
    }

    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    public static class CommentUpdateRequest {
        private String body;
    }
}
