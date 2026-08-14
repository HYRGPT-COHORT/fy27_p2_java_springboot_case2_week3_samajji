
package com.deloitte.project.controller;

import java.util.List;

import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.deloitte.project.client.IssueClint;
import com.deloitte.project.client.dto.IssueDTO;
import com.deloitte.project.dto.ProjectAddRequestDTO;
import com.deloitte.project.dto.ProjectDeleteResponseDTO;
import com.deloitte.project.dto.UpdateProjectRequestDTO;
import com.deloitte.project.entity.Project;
import com.deloitte.project.exceptions.ProjectNotFoundException;
import com.deloitte.project.service.ProjectService;

/**
 * REST controller for project management endpoints.
 */
@RequestMapping("/api/v1/projects")
@RestController
public class ProjectController {

    private static final Logger log = LoggerFactory.getLogger(ProjectController.class);
    private final ProjectService projectService;
    private final IssueClint issueClient;

    public ProjectController(ProjectService projectService, IssueClint issueClient) {
        this.projectService = projectService;
        this.issueClient = issueClient;
    }

    @GetMapping("/all")
    public List<Project> getAllProjects() {
        log.info("API call: GET /api/v1/projects/all - retrieving all projects");
        List<Project> projects = projectService.getAllProjects();
        log.debug("Retrieved {} projects", projects.size());
        return projects;
    }
    
    @GetMapping("/{id}")
    public Project getProjectById(@PathVariable int id){
    	 return projectService.getProjectById(id).orElseThrow(() -> new ProjectNotFoundException(id));
    }

    @GetMapping("/owner/{id}")
    public List<Project> getProjectsByOwner(@PathVariable int id) {
        return projectService.getProjectByOwner(id);
    }

    @GetMapping("/{projectId}/issues")
    public List<IssueDTO> getIssuesByProjectId(@PathVariable int projectId) {
        return issueClient.getIssuesByProjectId(projectId);
    }

    @GetMapping("/projectName/{projectName}/issues")
    public List<IssueDTO> getIssuesByProjectName(@PathVariable String projectName) {
        Project p = projectService.getProjectByName(projectName)
                .orElseThrow(() -> new ProjectNotFoundException(projectName));
        
        return issueClient.getIssuesByProjectId(p.getId());
    }

    @PostMapping("/add")
    public ResponseEntity<Project> addProject(@Valid @RequestBody ProjectAddRequestDTO dto) {
        return new ResponseEntity<>(projectService.addProject(dto), HttpStatus.CREATED);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<Project> updateProject(@Valid @RequestBody UpdateProjectRequestDTO dto,
                                                 @PathVariable int id) {
        return new ResponseEntity<>(projectService.updateProject(dto, id), HttpStatus.OK);
    }

    @DeleteMapping("delete/{id}")
    public ResponseEntity<ProjectDeleteResponseDTO> deleteProject(@PathVariable int id) {
        projectService.deleteProject(id);
        return new ResponseEntity<>(new ProjectDeleteResponseDTO("Successfully Deleted", id), HttpStatus.OK);
    }
}
