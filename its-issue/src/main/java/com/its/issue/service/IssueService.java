package com.its.issue.service;

import java.util.List;
import java.util.Optional;

import com.its.issue.dto.UpdateIssueDTO;
import com.its.issue.entity.Issue;
import com.its.issue.exceptions.InvalidIssueDetailException;
import com.its.issue.exceptions.IssueNotFoundException;

public interface IssueService {

	Optional<Issue> createNewIssue(Issue issue) throws InvalidIssueDetailException;

	List<Issue> getAllIssues();

	boolean updateIssueById(Integer issueId, UpdateIssueDTO issue) throws IssueNotFoundException;

	Optional<Issue> getIssueById(Integer issueId);

	List<Issue> getIssuesByAssigneeId(int userId);
	
	List<Issue> getIssuesByProjectId(int projectId);
	
	List<Issue> getIssuesByOwnerId(int ownerId);

}
