package com.jira.api.controller;

import com.jira.api.dto.JiraDto;
import com.jira.api.entity.Comment;
import com.jira.api.exception.EntityNotFoundException;
import com.jira.api.repository.CommentRepository;
import com.jira.api.repository.UserRepository;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/comments")
public class CommentController {

    private final CommentRepository commentRepository;
    private final UserRepository userRepository;

    public CommentController(CommentRepository commentRepository, UserRepository userRepository) {
        this.commentRepository = commentRepository;
        this.userRepository = userRepository;
    }

    @PostMapping
    public JiraDto.CommentResponse createComment(@RequestBody JiraDto.CommentCreateRequest request) {
        Comment comment = Comment.builder()
                .body(request.getBody())
                .issueId(request.getIssueId())
                .userId(request.getUserId())
                .build();
        
        Comment savedComment = commentRepository.save(comment);
        savedComment.setUser(userRepository.findById(request.getUserId()).orElse(null));
        return new JiraDto.CommentResponse(savedComment);
    }

    @PutMapping("/{commentId}")
    public JiraDto.CommentResponse updateComment(@PathVariable("commentId") Long commentId,
                                                 @RequestBody JiraDto.CommentUpdateRequest request) {
        Comment comment = commentRepository.findById(commentId)
                .orElseThrow(() -> new EntityNotFoundException("Comment"));

        if (request.getBody() != null) {
            comment.setBody(request.getBody());
        }

        Comment updatedComment = commentRepository.save(comment);
        return new JiraDto.CommentResponse(updatedComment);
    }

    @DeleteMapping("/{commentId}")
    public JiraDto.CommentResponse deleteComment(@PathVariable("commentId") Long commentId) {
        Comment comment = commentRepository.findById(commentId)
                .orElseThrow(() -> new EntityNotFoundException("Comment"));

        commentRepository.delete(comment);
        return new JiraDto.CommentResponse(comment);
    }
}
