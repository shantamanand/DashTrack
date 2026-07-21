package com.jira.api.exception;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.util.HashMap;
import java.util.Map;

@ControllerAdvice
public class GlobalExceptionHandler {

    @Getter
    @AllArgsConstructor
    public static class ErrorResponse {
        private final ClientError error;
    }

    @Getter
    @AllArgsConstructor
    public static class ClientError {
        private final String message;
        private final String code;
        private final int status;
        private final Map<String, Object> data;
    }

    @ExceptionHandler(CustomException.class)
    public ResponseEntity<ErrorResponse> handleCustomException(CustomException ex) {
        ClientError clientError = new ClientError(
                ex.getMessage(),
                ex.getCode(),
                ex.getStatus(),
                ex.getData()
        );
        return ResponseEntity.status(ex.getStatus()).body(new ErrorResponse(clientError));
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handleValidationException(MethodArgumentNotValidException ex) {
        Map<String, Object> fields = new HashMap<>();
        for (FieldError fieldError : ex.getBindingResult().getFieldErrors()) {
            fields.put(fieldError.getField(), fieldError.getDefaultMessage());
        }
        
        Map<String, Object> data = Map.of("fields", fields);
        ClientError clientError = new ClientError(
                "There were validation errors.",
                "BAD_USER_INPUT",
                400,
                data
        );
        return ResponseEntity.status(400).body(new ErrorResponse(clientError));
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleGenericException(Exception ex) {
        ex.printStackTrace();
        ClientError clientError = new ClientError(
                "Something went wrong, please contact our support.",
                "INTERNAL_ERROR",
                500,
                new HashMap<>()
        );
        return ResponseEntity.status(500).body(new ErrorResponse(clientError));
    }
}
