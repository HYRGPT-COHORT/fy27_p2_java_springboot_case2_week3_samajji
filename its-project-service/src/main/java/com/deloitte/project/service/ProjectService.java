package com.deloitte.project.service;

import java.util.List;
import java.util.Optional;

import com.deloitte.project.dto.ProjectAddRequestDTO;
import com.deloitte.project.dto.UpdateProjectRequestDTO;
import com.deloitte.project.entity.Project;

/**
 * Service interface for project operations.
 */
public interface ProjectService {
	
	/**
	 * Get all projects.
	 * @return list of all projects
	 */
	public List<Project> getAllProjects();
	
	/**
	 * Get projects by owner.
	 * @param id owner id
	 * @return list of projects owned by the user
	 */
	public List<Project> getProjectByOwner(int id);
	
	public Optional<Project> getProjectById(int id);
		
	public Optional<Project> getProjectByName(String name);
	
	public Project updateProject(UpdateProjectRequestDTO dto, int id);
	
	public Project addProject(ProjectAddRequestDTO dto);
	
	public void deleteProject(int id);
}
