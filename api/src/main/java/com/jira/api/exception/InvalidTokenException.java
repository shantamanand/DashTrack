package com.jira.api.exception;

public class InvalidTokenException extends CustomException {
    public InvalidTokenException() {
        super("Authentication token is invalid.", "INVALID_TOKEN", 401);
    }
    
    public InvalidTokenException(String message) {
        super(message, "INVALID_TOKEN", 401);
    }
}
