package com.its.issue.entity;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

@Entity
public class Issue {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int issueId;

	@NotNull
	private int projectId;

	@NotBlank
	@Size(min = 3, max = 100)
	private String summary;

	@NotBlank
	@Size(min = 5, max = 1000)
	private String description;

	@Enumerated(EnumType.STRING)
	private Priority priority;

	@NotNull
	private int assigneeId;

	@Enumerated(EnumType.STRING)
	private Status status;

	@NotNull
	private int createdBy;

	private LocalDate createdOn;

	private LocalDate lastUpdated;

	@Enumerated(EnumType.STRING)
	private Tag tag;

	@Size(max = 50)
	private String sprint;

	@NotNull
	private int storyPoint;

	@Enumerated(EnumType.STRING)
	private Type type;

	public Issue() {
		super();
	}

	public Issue(int issueId, String summary, int projectId, String description, Priority priority, int assigneeId,
			Status status, int createdBy, LocalDate createdOn, LocalDate lastUpdated, Tag tag, String sprint,
			int storyPoint, Type type) {
		super();
		this.issueId = issueId;
		this.summary = summary;
		this.projectId = projectId;
		this.description = description;
		this.priority = priority;
		this.assigneeId = assigneeId;
		this.status = status;
		this.createdBy = createdBy;
		this.createdOn = createdOn;
		this.lastUpdated = lastUpdated;
		this.tag = tag;
		this.sprint = sprint;
		this.storyPoint = storyPoint;
		this.type = type;
	}

	public int getIssueId() {
		return issueId;
	}

	public void setIssueId(int issueId) {
		this.issueId = issueId;
	}

	public String getSummary() {
		return summary;
	}

	public void setSummary(String summary) {
		this.summary = summary;
	}

	public int getProjectId() {
		return projectId;
	}

	public void setProjectId(int projectId) {
		this.projectId = projectId;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public Priority getPriority() {
		return priority;
	}

	public void setPriority(Priority priority) {
		this.priority = priority;
	}

	public int getAssigneeId() {
		return assigneeId;
	}

	public void setAssigneeId(int assigneeId) {
		this.assigneeId = assigneeId;
	}

	public Status getStatus() {
		return status;
	}

	public void setStatus(Status status) {
		this.status = status;
	}

	public LocalDate getCreatedOn() {
		return createdOn;
	}

	public void setCreatedOn(LocalDate createdOn) {
		this.createdOn = createdOn;
	}

	public LocalDate getLastUpdated() {
		return lastUpdated;
	}

	public void setLastUpdated(LocalDate lastUpdated) {
		this.lastUpdated = lastUpdated;
	}

	public Tag getTag() {
		return tag;
	}

	public void setTag(Tag tag) {
		this.tag = tag;
	}

	public String getSprint() {
		return sprint;
	}

	public void setSprint(String sprint) {
		this.sprint = sprint;
	}

	public int getStoryPoint() {
		return storyPoint;
	}

	public void setStoryPoint(int storyPoint) {
		this.storyPoint = storyPoint;
	}

	public Type getType() {
		return type;
	}

	public void setType(Type type) {
		this.type = type;
	}

	public int getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(int createdBy) {
		this.createdBy = createdBy;
	}

	@Override
	public String toString() {
		return "Issue [issueId=" + issueId + ", summary=" + summary + ", projectId=" + projectId + ", description="
				+ description + ", priority=" + priority + ", assigneeId=" + assigneeId + ", status=" + status
				+ ", createdOn=" + createdOn + ", lastUpdated=" + lastUpdated + ", tag=" + tag + ", sprint=" + sprint
				+ ", storyPoint=" + storyPoint + ", type=" + type + "]";
	}

}
