package com.jira.api.entity;

import com.fasterxml.jackson.annotation.JsonValue;

public enum IssuePriority {
    HIGHEST("5"),
    HIGH("4"),
    MEDIUM("3"),
    LOW("2"),
    LOWEST("1");

    private final String value;

    IssuePriority(String value) {
        this.value = value;
    }

    @JsonValue
    public String getValue() {
        return value;
    }
}
