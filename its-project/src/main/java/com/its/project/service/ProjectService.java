package com.its.project.service;

import java.util.List;
import java.util.Optional;

import com.its.project.dto.IssueDTO;
import com.its.project.dto.UpdateProjectDTO;
import com.its.project.entity.Project;
import com.its.project.exceptions.DuplicateProjectException;
import com.its.project.exceptions.IncompleteProjectDetailsException;
import com.its.project.exceptions.ProjectNotFoundException;

public interface ProjectService {

	Optional<Project> createProject(Project project)
			throws IncompleteProjectDetailsException, DuplicateProjectException;

	List<Project> getAllProject();

	Optional<Project> getProjectById(Integer id);

	Optional<Project> updateProjectById(Integer projectId, UpdateProjectDTO dto) throws DuplicateProjectException;

	Optional<Project> deleteProjectById(Integer projectId);

	List<IssueDTO> getIssuesByProjectId(Integer projectId) throws ProjectNotFoundException;

	List<IssueDTO> getIssuesByProjectName(String projectName) throws ProjectNotFoundException;
	
	List<Project> getProjectsByOwnerId(int ownerId) throws ProjectNotFoundException;

}
