package com.its.issue.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.its.issue.dto.UpdateIssueDTO;
import com.its.issue.entity.Issue;
import com.its.issue.exceptions.InvalidIssueDetailException;
import com.its.issue.exceptions.IssueNotFoundException;
import com.its.issue.feign.ProjectFeign;
import com.its.issue.repository.IssueRepository;

import feign.FeignException;

@Service
public class IssueServiceImpl implements IssueService {

	private IssueRepository issueRepository;
	private final ProjectFeign projectFeign;

	public IssueServiceImpl(IssueRepository issueRepository, ProjectFeign projectFeign) {
		this.issueRepository = issueRepository;
		this.projectFeign = projectFeign;
	}

	@Override
	public Optional<Issue> createNewIssue(Issue issue) throws InvalidIssueDetailException {
		if (issue == null)
			return Optional.empty();
		if (issue.getProjectId() < 0)
			throw new InvalidIssueDetailException("Project Id must be greater than zero");

		if (issue.getSummary() == null || issue.getSummary().isBlank() || issue.getPriority() == null
				|| issue.getStatus() == null || issue.getType() == null)
			return Optional.empty();
		try {
			projectFeign.getProjectById(issue.getProjectId());
		} catch (FeignException e) {
			throw new InvalidIssueDetailException("Project " + issue.getProjectId() + " does not exist");
		} 
		return Optional.of(issueRepository.save(issue));
	}

	@Override
	public List<Issue> getAllIssues() {
		return issueRepository.findAll();
	}

	@Override
	public boolean updateIssueById(Integer issueId, UpdateIssueDTO issue) throws IssueNotFoundException {
		Issue existing = issueRepository.findById(issueId)
				.orElseThrow(() -> new IssueNotFoundException("Issue with id " + issueId + " not found"));

		existing.setAssigneeId(issue.getAssigneeId());
		existing.setStatus(issue.getStatus());
		issueRepository.save(existing);
		return true;
	}

	@Override
	public Optional<Issue> getIssueById(Integer issueId) {
		return issueRepository.findById(issueId);
	}

	@Override
	public List<Issue> getIssuesByAssigneeId(int userId) {
		return issueRepository.findByAssigneeId(userId);
	}

	@Override
	public List<Issue> getIssuesByProjectId(int projectId) {
		return issueRepository.findByProjectId(projectId);
	}
	
	@Override
	public List<Issue> getIssuesByOwnerId(int ownerId) {
	  return issueRepository.findByCreatedBy(ownerId);
	}
}
