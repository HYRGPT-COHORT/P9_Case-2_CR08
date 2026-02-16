package com.its.issue.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.its.issue.entity.Issue;

public interface IssueRepository extends JpaRepository<Issue, Integer>{

	Optional<Issue> findByProjectIdAndSummary(int targetProjectId, String summary);

	List<Issue> findByAssigneeId(int userId);

	List<Issue> findByProjectId(int projectId);
	
	List<Issue> findByCreatedBy(int ownerId);
}
