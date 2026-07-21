package com.jira.api.repository;

import com.jira.api.entity.Issue;
import com.jira.api.entity.IssueStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface IssueRepository extends JpaRepository<Issue, Long> {
    
    @Query("SELECT i FROM Issue i WHERE i.projectId = :projectId AND " +
           "(:searchTerm IS NULL OR LOWER(i.title) LIKE LOWER(CONCAT('%', :searchTerm, '%')) OR LOWER(i.descriptionText) LIKE LOWER(CONCAT('%', :searchTerm, '%')))")
    List<Issue> searchIssues(@Param("projectId") Long projectId, @Param("searchTerm") String searchTerm);

    List<Issue> findByProjectIdAndStatus(Long projectId, IssueStatus status);
}
