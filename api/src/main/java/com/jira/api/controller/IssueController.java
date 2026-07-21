package com.jira.api.controller;

import com.jira.api.auth.UserContext;
import com.jira.api.dto.JiraDto;
import com.jira.api.entity.*;
import com.jira.api.exception.EntityNotFoundException;
import com.jira.api.repository.IssueRepository;
import com.jira.api.repository.UserRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/issues")
public class IssueController {

    private final IssueRepository issueRepository;
    private final UserRepository userRepository;

    public IssueController(IssueRepository issueRepository, UserRepository userRepository) {
        this.issueRepository = issueRepository;
        this.userRepository = userRepository;
    }

    @GetMapping
    public JiraDto.IssuesListResponse getProjectIssues(@RequestParam(value = "searchTerm", required = false) String searchTerm) {
        Long projectId = UserContext.getCurrentUser().getProjectId();
        if (projectId == null) {
            throw new EntityNotFoundException("Project");
        }
        
        String search = (searchTerm == null || searchTerm.trim().isEmpty()) ? null : searchTerm.trim();
        List<Issue> issues = issueRepository.searchIssues(projectId, search);
        return new JiraDto.IssuesListResponse(issues);
    }

    @GetMapping("/{issueId}")
    public JiraDto.IssueDetailResponse getIssueWithUsersAndComments(@PathVariable("issueId") Long issueId) {
        Issue issue = issueRepository.findById(issueId)
                .orElseThrow(() -> new EntityNotFoundException("Issue"));
        
        return new JiraDto.IssueDetailResponse(mapToIssueDetail(issue));
    }

    @PostMapping
    public JiraDto.IssueResponse createIssue(@RequestBody JiraDto.IssueCreateRequest request) {
        Double listPosition = calculateListPosition(request.getProjectId(), request.getStatus());
        
        Issue issue = Issue.builder()
                .title(request.getTitle())
                .type(request.getType())
                .status(request.getStatus())
                .priority(request.getPriority())
                .description(request.getDescription())
                .reporterId(request.getReporterId())
                .projectId(request.getProjectId())
                .listPosition(listPosition)
                .build();

        if (request.getUserIds() != null && !request.getUserIds().isEmpty()) {
            List<User> users = userRepository.findAllById(request.getUserIds());
            issue.setUsers(users);
        }

        Issue savedIssue = issueRepository.save(issue);
        return new JiraDto.IssueResponse(savedIssue);
    }

    @PutMapping("/{issueId}")
    public JiraDto.IssueResponse updateIssue(@PathVariable("issueId") Long issueId,
                                             @RequestBody Map<String, Object> payload) {
        Issue issue = issueRepository.findById(issueId)
                .orElseThrow(() -> new EntityNotFoundException("Issue"));

        if (payload.containsKey("title")) issue.setTitle((String) payload.get("title"));
        if (payload.containsKey("type")) issue.setType(parseIssueType((String) payload.get("type")));
        if (payload.containsKey("status")) issue.setStatus(parseIssueStatus((String) payload.get("status")));
        if (payload.containsKey("priority")) issue.setPriority(parseIssuePriority((String) payload.get("priority")));
        if (payload.containsKey("description")) issue.setDescription((String) payload.get("description"));
        
        if (payload.containsKey("estimate")) issue.setEstimate(parseInteger(payload.get("estimate")));
        if (payload.containsKey("timeSpent")) issue.setTimeSpent(parseInteger(payload.get("timeSpent")));
        if (payload.containsKey("timeRemaining")) issue.setTimeRemaining(parseInteger(payload.get("timeRemaining")));
        if (payload.containsKey("reporterId")) issue.setReporterId(parseLong(payload.get("reporterId")));
        if (payload.containsKey("listPosition")) issue.setListPosition(parseDouble(payload.get("listPosition")));

        if (payload.containsKey("userIds")) {
            List<Long> userIds = parseLongList(payload.get("userIds"));
            if (userIds != null && !userIds.isEmpty()) {
                List<User> users = userRepository.findAllById(userIds);
                issue.setUsers(users);
            } else {
                issue.getUsers().clear();
            }
        }

        Issue updatedIssue = issueRepository.save(issue);
        return new JiraDto.IssueResponse(updatedIssue);
    }

    @DeleteMapping("/{issueId}")
    public JiraDto.IssueResponse deleteIssue(@PathVariable("issueId") Long issueId) {
        Issue issue = issueRepository.findById(issueId)
                .orElseThrow(() -> new EntityNotFoundException("Issue"));

        issueRepository.delete(issue);
        return new JiraDto.IssueResponse(issue);
    }

    private Double calculateListPosition(Long projectId, IssueStatus status) {
        List<Issue> issues = issueRepository.findByProjectIdAndStatus(projectId, status);
        if (issues.isEmpty()) {
            return 1.0;
        }
        double minPosition = issues.stream()
                .mapToDouble(Issue::getListPosition)
                .min()
                .orElse(1.0);
        return minPosition - 1.0;
    }

    private JiraDto.IssueDetail mapToIssueDetail(Issue issue) {
        return JiraDto.IssueDetail.builder()
                .id(issue.getId())
                .title(issue.getTitle())
                .type(issue.getType())
                .status(issue.getStatus())
                .priority(issue.getPriority())
                .listPosition(issue.getListPosition())
                .description(issue.getDescription())
                .descriptionText(issue.getDescriptionText())
                .estimate(issue.getEstimate())
                .timeSpent(issue.getTimeSpent())
                .timeRemaining(issue.getTimeRemaining())
                .createdAt(issue.getCreatedAt())
                .updatedAt(issue.getUpdatedAt())
                .reporterId(issue.getReporterId())
                .projectId(issue.getProjectId())
                .users(issue.getUsers())
                .comments(issue.getComments())
                .userIds(issue.getUserIds())
                .build();
    }

    private IssueType parseIssueType(String value) {
        if (value == null) return null;
        for (IssueType type : IssueType.values()) {
            if (type.getValue().equalsIgnoreCase(value)) return type;
        }
        return null;
    }

    private IssueStatus parseIssueStatus(String value) {
        if (value == null) return null;
        for (IssueStatus status : IssueStatus.values()) {
            if (status.getValue().equalsIgnoreCase(value)) return status;
        }
        return null;
    }

    private IssuePriority parseIssuePriority(String value) {
        if (value == null) return null;
        for (IssuePriority priority : IssuePriority.values()) {
            if (priority.getValue().equalsIgnoreCase(value)) return priority;
        }
        return null;
    }

    private Integer parseInteger(Object val) {
        if (val == null) return null;
        if (val instanceof Number) {
            return ((Number) val).intValue();
        }
        return null;
    }

    private Double parseDouble(Object val) {
        if (val == null) return null;
        if (val instanceof Number) {
            return ((Number) val).doubleValue();
        }
        return null;
    }

    private Long parseLong(Object val) {
        if (val == null) return null;
        if (val instanceof Number) {
            return ((Number) val).longValue();
        }
        return null;
    }

    private List<Long> parseLongList(Object val) {
        if (val == null) return null;
        if (val instanceof List<?>) {
            return ((List<?>) val).stream()
                    .filter(Number.class::isInstance)
                    .map(n -> ((Number) n).longValue())
                    .toList();
        }
        return null;
    }
}
