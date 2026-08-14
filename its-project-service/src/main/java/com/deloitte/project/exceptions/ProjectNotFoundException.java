package com.deloitte.project.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

/**
 * Exception thrown when project is not found.
 */
@ResponseStatus(HttpStatus.NOT_FOUND)
public class ProjectNotFoundException extends RuntimeException {

    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public ProjectNotFoundException(String projectName) {
        super("No project found with name: " + projectName);
    }

    public ProjectNotFoundException(int id) {          // added
        super("No project found with id: " + id);
    }
}