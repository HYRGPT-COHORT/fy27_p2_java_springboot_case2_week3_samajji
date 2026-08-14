package com.deloitte.issue.exceptions;

/**
 * Exception thrown when issue is not found.
 */
public class IssueNotFoundException extends RuntimeException {
    public IssueNotFoundException(int id) {
        super("Issue not found with id: " + id);
    }

    public IssueNotFoundException(String message) {
        super(message);
    }
}