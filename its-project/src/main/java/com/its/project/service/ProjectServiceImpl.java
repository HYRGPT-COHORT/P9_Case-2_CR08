package com.its.project.service;

import java.util.List;
import java.util.Optional;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.its.project.dto.IssueDTO;
import com.its.project.dto.UpdateProjectDTO;
import com.its.project.entity.Project;
import com.its.project.exceptions.DuplicateProjectException;
import com.its.project.exceptions.IncompleteProjectDetailsException;
import com.its.project.exceptions.ProjectNotFoundException;
import com.its.project.issueFeign.IssueFeign;
import com.its.project.repository.ProjectRepository;

@Service
public class ProjectServiceImpl implements ProjectService {

	private ProjectRepository projectRepository;
	private final IssueFeign issueFeign;

	public ProjectServiceImpl(ProjectRepository projectRepository, IssueFeign issueFeign) {
		this.projectRepository = projectRepository;
		this.issueFeign = issueFeign;
	}

	@Autowired
	private ModelMapper modelMapper;

	@Override
	public Optional<Project> createProject(Project project)
			throws IncompleteProjectDetailsException, DuplicateProjectException {
		if (project.getProjectName() == null || project.getStartDate() == null || project.getEndDate() == null) {
			throw new IncompleteProjectDetailsException(
					"Project name, start date, end date, owner Id, project Id must not be null ");
		}
		if (projectRepository.findByProjectName(project.getProjectName()).isPresent()) {
			throw new DuplicateProjectException("Project with name " + project.getProjectName() + " already exists");
		}

		return Optional.of(projectRepository.save(project));
	}

	@Override
	public List<Project> getAllProject() {
		return projectRepository.findAll();
	}

	@Override
	public Optional<Project> getProjectById(Integer id) {
		return projectRepository.findById(id);
	}

	@Override
	public Optional<Project> updateProjectById(Integer projectId, UpdateProjectDTO dto)
			throws DuplicateProjectException {
		Optional<Project> existingOpt = projectRepository.findById(projectId);
		if (existingOpt.isEmpty())
			return Optional.empty();

		Project existing = existingOpt.get();
		if (dto.getProjectName() != null && !dto.getProjectName().isBlank()
				&& !dto.getProjectName().equals(existing.getProjectName())
				&& projectRepository.findByProjectName(dto.getProjectName()).isPresent()) {
			throw new DuplicateProjectException("Project with name " + dto.getProjectName() + " already exists");
		}
		modelMapper.map(dto, existing);
		return Optional.of(projectRepository.save(existing));
	}

	@Override
	public Optional<Project> deleteProjectById(Integer projectId) {
		Optional<Project> foundProject = projectRepository.findById(projectId);
		if (foundProject.isEmpty())
			return Optional.empty();

		Project existing = foundProject.get();
		projectRepository.delete(existing);
		return Optional.of(existing);
	}

	@Override
	public List<IssueDTO> getIssuesByProjectId(Integer projectId) throws ProjectNotFoundException {
		projectRepository.findById(projectId)
				.orElseThrow(() -> new ProjectNotFoundException("Project with id " + projectId + " not found"));
		return issueFeign.getIssuesByProjectId(projectId);
	}

	@Override
	public List<IssueDTO> getIssuesByProjectName(String projectName) throws ProjectNotFoundException {
		Project project = projectRepository.findByProjectName(projectName)
				.orElseThrow(() -> new ProjectNotFoundException("Project with name " + projectName + " not found"));
		return issueFeign.getIssuesByProjectId(project.getProjectId());
	}
	
	
	@Override
	public List<Project> getProjectsByOwnerId(int ownerId) throws ProjectNotFoundException {
	  List<Project> projects = projectRepository.findByOwnerId(ownerId);
	  if (projects.isEmpty()) {
	    throw new ProjectNotFoundException("No projects found for ownerId " + ownerId);
	  }
	  return projects;
	}

}
