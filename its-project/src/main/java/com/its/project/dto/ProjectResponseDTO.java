package com.its.project.dto;

import java.time.LocalDate;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class ProjectResponseDTO{
	
	@NotNull
	private int projectId;
	@NotNull
	private int ownerId;

	@NotBlank
	@Size(min = 3, max = 100)
	private String projectName;

	@NotNull
	private LocalDate startDate;

	@NotNull
	private LocalDate endDate;
	
	
	public ProjectResponseDTO()
	{
		super();
	}
	
	


	public ProjectResponseDTO(int projectId, int ownerId, String projectName, LocalDate startDate, LocalDate endDate) {
		super();
		this.projectId = projectId;
		this.ownerId = ownerId;
		this.projectName = projectName;
		this.startDate = startDate;
		this.endDate = endDate;
	}




	public int getProjectId() {
		return projectId;
	}


	public void setProjectId(int projectId) {
		this.projectId = projectId;
	}


	public int getOwnerId() {
		return ownerId;
	}


	public void setOwnerId(int ownerId) {
		this.ownerId = ownerId;
	}


	public String getProjectName() {
		return projectName;
	}


	public void setProjectName(String projectName) {
		this.projectName = projectName;
	}


	public LocalDate getStartDate() {
		return startDate;
	}


	public void setStartDate(LocalDate startDate) {
		this.startDate = startDate;
	}


	public LocalDate getEndDate() {
		return endDate;
	}


	public void setEndDate(LocalDate endDate) {
		this.endDate = endDate;
	}




	@Override
	public String toString() {
		return "ProjectResponseDTO [projectId=" + projectId + ", ownerId=" + ownerId + ", projectName=" + projectName
				+ ", startDate=" + startDate + ", endDate=" + endDate + "]";
	}
	
	
	
	
}

