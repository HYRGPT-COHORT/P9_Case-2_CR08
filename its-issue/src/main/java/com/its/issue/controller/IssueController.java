package com.its.issue.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.its.issue.dto.UpdateIssueDTO;
import com.its.issue.entity.Issue;
import com.its.issue.exceptions.InvalidIssueDetailException;
import com.its.issue.exceptions.IssueNotFoundException;
import com.its.issue.service.IssueService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/issues")
public class IssueController {

	private IssueService issueService;

	public IssueController(IssueService issueService) {
		this.issueService = issueService;
	}

	// 1. create issue
	@PostMapping("/add")
	public ResponseEntity<?> createNewIssue(@RequestBody @Valid Issue issue) throws InvalidIssueDetailException {
		Optional<Issue> createIssue = issueService.createNewIssue(issue);
		if (createIssue.isEmpty()) {
			return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Inavlid Issue details");
		}
		return ResponseEntity.ok(createIssue);
	}

	// 2. retrieve all issues
	@GetMapping("/all")
	public ResponseEntity<?> getAllIssues() {
		List<Issue> issue = issueService.getAllIssues();
		if (issue.isEmpty()) {
			return ResponseEntity.status(HttpStatus.NO_CONTENT).body("No issues found");
		}
		return ResponseEntity.ok(issue);
	}

	// 3. Update details of a specific issue by issue ID
	@PutMapping("/{issueId}")
	public ResponseEntity<?> updateIssueById(@PathVariable Integer issueId, @RequestBody @Valid UpdateIssueDTO updateIssueDTO)
			throws IssueNotFoundException {
		if (issueService.updateIssueById(issueId, updateIssueDTO)) {
			return ResponseEntity.ok("updated successfully");
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("No project with " + issueId + " not found");
		}
	}

	// 4. Retrieve details of a specific issue by issue ID.
	@GetMapping("/{issueId}")
	public ResponseEntity<?> getIssueById(@PathVariable Integer issueId) throws IssueNotFoundException {
		Optional<Issue> issue = issueService.getIssueById(issueId);
		if (issue.isPresent()) {
			return ResponseEntity.ok(issue);
		} else {
			throw new IssueNotFoundException("Project with id " + issueId + " not found");
		}
	}

	// 5. Retrieve issues within a specific project by project – Inter service
	// communication ID
	@GetMapping("/project/{projectId}")
	public ResponseEntity<List<Issue>> getIssuesByProject(@PathVariable int projectId) {
		return ResponseEntity.ok(issueService.getIssuesByProjectId(projectId));
	}

	// 6. Retrieve issues owned by a specific user by owner – Inter service
	// communication ID
	@GetMapping("/owner/{ownerId}")
	public ResponseEntity<List<Issue>> getIssuesByOwner(@PathVariable int ownerId) {
		return ResponseEntity.ok(issueService.getIssuesByOwnerId(ownerId));
	}

	// 7.Retrieve issues assigned to a specific user by – Inter service
	// communication assignee ID
	@GetMapping("/assignee/{assigneeId}")
	public ResponseEntity<List<Issue>> getIssuesByAssignee(@PathVariable int assigneeId) {
		return ResponseEntity.ok(issueService.getIssuesByAssigneeId(assigneeId));
	}
}
