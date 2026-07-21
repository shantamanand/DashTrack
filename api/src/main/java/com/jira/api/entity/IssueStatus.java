package com.jira.api.entity;

import com.fasterxml.jackson.annotation.JsonValue;

public enum IssueStatus {
    BACKLOG("backlog"),
    SELECTED("selected"),
    INPROGRESS("inprogress"),
    DONE("done");

    private final String value;

    IssueStatus(String value) {
        this.value = value;
    }

    @JsonValue
    public String getValue() {
        return value;
    }
}
