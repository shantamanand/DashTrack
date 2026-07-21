package com.jira.api.exception;

import java.util.Map;

public class BadUserInputException extends CustomException {
    public BadUserInputException(Map<String, Object> errorFields) {
        super("There were validation errors.", "BAD_USER_INPUT", 400, Map.of("fields", errorFields));
    }
}
