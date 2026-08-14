
package com.deloitte.project.service;

import java.time.LocalDate;
import java.util.List;
import java.util.Locale;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.MessageSource;
import org.springframework.stereotype.Service;

import com.deloitte.project.dto.ProjectAddRequestDTO;
import com.deloitte.project.dto.UpdateProjectRequestDTO;
import com.deloitte.project.entity.Project;
import com.deloitte.project.exceptions.ProjectAlreadyExistsException;
import com.deloitte.project.exceptions.ProjectNotFoundException;
import com.deloitte.project.repository.ProjectRepository;

/**
 * Service implementation for project operations.
 */
@Service
public class ProjectServiceImpl implements ProjectService {

    private static final Logger log = LoggerFactory.getLogger(ProjectServiceImpl.class);
    private final ProjectRepository projectRepo;
    private final MessageSource messageSource;

    public ProjectServiceImpl(ProjectRepository projectRepo, MessageSource messageSource) {
        this.projectRepo = projectRepo;
        this.messageSource = messageSource;
    }

    @Override
    public List<Project> getAllProjects() {
        return projectRepo.findAll();
    }

    @Override
    public List<Project> getProjectByOwner(int id) {
        return projectRepo.findProjectByProjectOwner(id);
    }

    @Override
    public Optional<Project> getProjectById(int id) {
        return projectRepo.findById(id);
    }

    @Override
    public Optional<Project> getProjectByName(String name) {
        return projectRepo.findProjectByName(name);
    }

    @Override
    public Project addProject(ProjectAddRequestDTO dto) {
        // Bug 3 fix: reject duplicate names (needs the repo lookup you already have)
        log.info("Adding new project with name: {}", dto.getName());
        projectRepo.findProjectByName(dto.getName()).ifPresent(p -> {
            log.warn("Project creation failed: project already exists with name: {}", dto.getName());
            throw new ProjectAlreadyExistsException(
                    messageSource.getMessage("error.project.already.exists", new Object[]{dto.getName()}, Locale.getDefault()));
        });

        LocalDate startDate = LocalDate.now();
        LocalDate endDate = startDate.plusMonths(dto.getDuration());

        Project project = new Project();
        project.setName(dto.getName());
        project.setProjectOwner(dto.getProjectOwner());   // Bug 3 fix: was never set
        project.setStartDate(startDate);
        project.setEndDate(endDate);

        Project savedProject = projectRepo.save(project);
        log.info("Project created successfully with id: {}", savedProject.getId());
        return savedProject;
    }

    @Override
    public Project updateProject(UpdateProjectRequestDTO dto, int id) {
        Project project = projectRepo.findById(id)
                .orElseThrow(() -> new ProjectNotFoundException(
                        messageSource.getMessage("error.project.not.found", new Object[]{id}, Locale.getDefault())));   // Bug 1 fix
        project.setName(dto.getName());
        return projectRepo.save(project);
    }

    @Override
    public void deleteProject(int id) {
        if (!projectRepo.existsById(id)) {                  // Bug 2 fix
            throw new ProjectNotFoundException(
                    messageSource.getMessage("error.project.not.found", new Object[]{id}, Locale.getDefault()));
        }
        projectRepo.deleteById(id);
    }
}
