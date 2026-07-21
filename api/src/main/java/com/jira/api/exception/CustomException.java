package com.jira.api.exception;

import lombok.Getter;
import java.util.HashMap;
import java.util.Map;

@Getter
public class CustomException extends RuntimeException {
    private final String code;
    private final int status;
    private final Map<String, Object> data;

    public CustomException(String message, String code, int status) {
        super(message);
        this.code = code;
        this.status = status;
        this.data = new HashMap<>();
    }

    public CustomException(String message, String code, int status, Map<String, Object> data) {
        super(message);
        this.code = code;
        this.status = status;
        this.data = data;
    }
}
