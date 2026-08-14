
package com.deloitte.project.exceptions;

public class ProjectAlreadyExistsException extends RuntimeException {

    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public ProjectAlreadyExistsException(String name) {
        super("A project already exists with name: " + name);
    }
}
