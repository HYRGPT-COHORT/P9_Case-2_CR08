package com.its.issue.dto;

import com.its.issue.entity.Status;
import jakarta.validation.constraints.NotNull;

public class UpdateIssueDTO {

	@NotNull
	private Integer assigneeId;

	@NotNull
	private Status status;

	public UpdateIssueDTO() {
		super();
	}

	public UpdateIssueDTO(Integer assigneeId, Status status) {
		super();
		this.assigneeId = assigneeId;
		this.status = status;
	}

	public Integer getAssigneeId() {
		return assigneeId;
	}

	public void setAssigneeId(Integer assigneeId) {
		this.assigneeId = assigneeId;
	}

	public Status getStatus() {
		return status;
	}

	public void setStatus(Status status) {
		this.status = status;
	}

}