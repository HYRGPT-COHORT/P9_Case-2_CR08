package com.its.project.dto;

import java.time.LocalDate;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class UpdateProjectDTO {
	@NotBlank
	@Size(min = 3, max = 100)
	private String projectName;

	@NotNull
	private LocalDate startDate;

	@NotNull
	private LocalDate endDate;
	
	public UpdateProjectDTO()
	{
		super();
	}

	public UpdateProjectDTO(String projectName, LocalDate startDate, LocalDate endDate) {
		super();
		this.projectName = projectName;
		this.startDate = startDate;
		this.endDate = endDate;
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
		return "UpdateProjectDTO [projectName=" + projectName + ", startDate=" + startDate + ", endDate=" + endDate
				+ "]";
	}
	
	
	
}
