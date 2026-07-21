package com.jira.api.entity;

import com.fasterxml.jackson.annotation.JsonValue;

public enum IssueType {
    TASK("task"),
    BUG("bug"),
    STORY("story");

    private final String value;

    IssueType(String value) {
        this.value = value;
    }

    @JsonValue
    public String getValue() {
        return value;
    }
}
