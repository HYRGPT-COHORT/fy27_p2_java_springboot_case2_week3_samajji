package com.deloitte.project.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.deloitte.project.entity.Project;

/**
 * Repository for Project entity operations.
 */
public interface ProjectRepository extends JpaRepository<Project, Integer> {

    /**
     * Find projects by project owner.
     * @param id owner id
     * @return list of projects owned by the user
     */
    public List<Project> findProjectByProjectOwner(int id);
    
    /**
     * Find project by name.
     * @param name project name
     * @return optional containing the project if found
     */
    public Optional<Project> findProjectByName(String name);

}
