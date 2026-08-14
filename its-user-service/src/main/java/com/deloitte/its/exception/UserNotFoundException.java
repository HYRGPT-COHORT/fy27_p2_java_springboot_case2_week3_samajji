package com.deloitte.its.exception;

/**
 * Exception thrown when user is not found.
 */
public class UserNotFoundException extends RuntimeException {
	private static final long serialVersionUID = 1L;

	public UserNotFoundException(String message) {
		super(message);
	}

}


