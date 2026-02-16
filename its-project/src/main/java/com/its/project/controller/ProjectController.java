package com.its.project.controller;

import java.util.List;
import java.util.Optional;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.its.project.dto.ProjectResponseDTO;
import com.its.project.dto.UpdateProjectDTO;
import com.its.project.entity.Project;
import com.its.project.exceptions.DuplicateProjectException;
import com.its.project.exceptions.IncompleteProjectDetailsException;
import com.its.project.exceptions.ProjectNotFoundException;
import com.its.project.service.ProjectService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/projects")
public class ProjectController {

	private ProjectService projectService;

	public ProjectController(ProjectService projectService) {
		this.projectService = projectService;
	}

	@Autowired
	private ModelMapper modelMapper;

	// 1.Create a new Project
	@PostMapping("/add")
	public ResponseEntity<?> createProject(@RequestBody @Valid Project project)
			throws IncompleteProjectDetailsException, DuplicateProjectException {
		Optional<Project> createProject = projectService.createProject(project);
		if (createProject.isPresent()) {
			Project created = createProject.get();
			ProjectResponseDTO projectResponseDTO = modelMapper.map(created, ProjectResponseDTO.class);
			return ResponseEntity.ok(projectResponseDTO);
		} else {
			return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid Project Details");
		}
	}

	// 2. Get all projects
	@GetMapping("/all")
	public ResponseEntity<?> getAllProjects() {
		List<Project> project = projectService.getAllProject();
		if (project.isEmpty()) {
			return ResponseEntity.status(HttpStatus.NO_CONTENT).body("No users found");
		}
		return ResponseEntity.ok(project);
	}

	// 3. Get details of a specific project by project id
	@GetMapping("/{projectId}")
	public ResponseEntity<?> getProjectById(@PathVariable Integer projectId) throws ProjectNotFoundException {
		Optional<Project> project = projectService.getProjectById(projectId);
		if (project.isPresent()) {
			Project allProjects = project.get();
			ProjectResponseDTO projectResponseDTO = modelMapper.map(allProjects, ProjectResponseDTO.class);
			return ResponseEntity.ok(projectResponseDTO);
		} else {
			throw new ProjectNotFoundException("Project with id" + projectId + " not found");
		}
	}

	// 4. update a project by project id
	@PutMapping("/{projectId}")
	public ResponseEntity<?> updateProjectById(@PathVariable Integer projectId, @RequestBody @Valid UpdateProjectDTO dto)
			throws DuplicateProjectException {
		Optional<Project> updatedProject = projectService.updateProjectById(projectId, dto);
		if (updatedProject.isEmpty()) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("No project with " + projectId + " not found");
		} else {
			return ResponseEntity.ok(updatedProject);
		}
	}

	// 5.delete project by projectid
	@DeleteMapping("/{projectId}")
	public ResponseEntity<?> deleteProjectById(@PathVariable Integer projectId) {
		Optional<Project> deletedProject = projectService.deleteProjectById(projectId);
		if (deletedProject.isEmpty()) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("No project with " + projectId + " not found");
		} else {
			return ResponseEntity.ok(deletedProject);
		}
	}

	// 6.Retrieve issues within a specific project by project ID. – Inter service
	// communication
	@GetMapping("/{projectId}/issues")
	public ResponseEntity<?> getIssuesByProjectId(@PathVariable Integer projectId) throws ProjectNotFoundException {
		return ResponseEntity.ok(projectService.getIssuesByProjectId(projectId));
	}

	// 7.Retrieve issues within a specific project by project name. – Inter service
	// communication
	@GetMapping("/projectName/{projectName}/issues")
	public ResponseEntity<?> getIssuesByProjectName(@PathVariable String projectName) throws ProjectNotFoundException {
		return ResponseEntity.ok(projectService.getIssuesByProjectName(projectName));
	}

	// 8.Retrieve projects owned by a specific user by owner ID.
	 @GetMapping("/owner/{ownerId}")
	  public ResponseEntity<?> getProjectsByOwnerId(@PathVariable int ownerId) throws ProjectNotFoundException {
	    return ResponseEntity.ok(projectService.getProjectsByOwnerId(ownerId));
	  }

}
