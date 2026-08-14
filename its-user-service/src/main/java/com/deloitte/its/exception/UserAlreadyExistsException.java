package com.deloitte.its.exception;

/**
 * Exception thrown when user already exists.
 */
public class UserAlreadyExistsException extends RuntimeException {
    private static final long serialVersionUID = 1L;
    public UserAlreadyExistsException(String message) { super(message); }
}
