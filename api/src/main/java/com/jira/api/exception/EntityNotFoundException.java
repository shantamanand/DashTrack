package com.jira.api.exception;

public class EntityNotFoundException extends CustomException {
    public EntityNotFoundException(String entityName) {
        super(entityName + " not found.", "ENTITY_NOT_FOUND", 404);
    }
}
