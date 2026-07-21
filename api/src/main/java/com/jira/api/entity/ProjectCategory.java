package com.jira.api.entity;

import com.fasterxml.jackson.annotation.JsonValue;

public enum ProjectCategory {
    SOFTWARE("software"),
    MARKETING("marketing"),
    BUSINESS("business");

    private final String value;

    ProjectCategory(String value) {
        this.value = value;
    }

    @JsonValue
    public String getValue() {
        return value;
    }
}
