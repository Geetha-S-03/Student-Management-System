
package com.example.studentmanagementsystem.exception;

import jakarta.servlet.http.HttpServletRequest;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;

import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.server.ResponseStatusException;

import java.util.LinkedHashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    private static final Logger log =
            LoggerFactory.getLogger(GlobalExceptionHandler.class);

    // Common error response format
    private Map<String, Object> createErrorResponse(
            HttpStatus status,
            String message) {

        Map<String, Object> errorResponse = new LinkedHashMap<>();

        errorResponse.put("status", status.value());
        errorResponse.put("error", status.getReasonPhrase());
        errorResponse.put("message", message);

        return errorResponse;
    }

    // Student Not Found - 404
    @ExceptionHandler(StudentNotFoundException.class)
    public ResponseEntity<Map<String, Object>> handleStudentNotFound(
            StudentNotFoundException ex,
            HttpServletRequest request) {

        log.error(
                "Student not found | Method: {} | URL: {} | Error: {}",
                request.getMethod(),
                request.getRequestURI(),
                ex.getMessage(),
                ex
        );

        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(createErrorResponse(
                        HttpStatus.NOT_FOUND,
                        ex.getMessage()
                ));
    }

    // Response Status Exception - 400, 401, 404, 409
    @ExceptionHandler(ResponseStatusException.class)
    public ResponseEntity<Map<String, Object>> handleResponseStatusException(
            ResponseStatusException ex,
            HttpServletRequest request) {

        HttpStatus status = HttpStatus.valueOf(
                ex.getStatusCode().value()
        );

        String message = ex.getReason() != null
                ? ex.getReason()
                : status.getReasonPhrase();

        log.warn(
                "Request error | Method: {} | URL: {} | Status: {} | Error: {}",
                request.getMethod(),
                request.getRequestURI(),
                status.value(),
                message
        );

        return ResponseEntity.status(status)
                .body(createErrorResponse(status, message));
    }

    // Invalid JSON Request Body - 400
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<Map<String, Object>> handleInvalidRequest(
            HttpMessageNotReadableException ex,
            HttpServletRequest request) {

        log.warn(
                "Invalid JSON | Method: {} | URL: {}",
                request.getMethod(),
                request.getRequestURI()
        );

        return ResponseEntity.badRequest()
                .body(createErrorResponse(
                        HttpStatus.BAD_REQUEST,
                        "Invalid JSON request body. Please check the request format."
                ));
    }

    // DTO Validation Errors - 400
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, Object>> handleValidationException(
            MethodArgumentNotValidException ex,
            HttpServletRequest request) {

        String fieldName = "unknown";
        String errorMessage = "Validation failed.";

        if (ex.getBindingResult().getFieldError() != null) {

            fieldName = ex.getBindingResult()
                    .getFieldError()
                    .getField();

            errorMessage = ex.getBindingResult()
                    .getFieldError()
                    .getDefaultMessage();
        }

        log.warn(
                "Validation failed | Method: {} | URL: {} | Field: {} | Error: {}",
                request.getMethod(),
                request.getRequestURI(),
                fieldName,
                errorMessage
        );

        Map<String, Object> errorResponse =
                createErrorResponse(
                        HttpStatus.BAD_REQUEST,
                        errorMessage
                );

        errorResponse.put("field", fieldName);

        return ResponseEntity.badRequest().body(errorResponse);
    }

    // Unsupported HTTP Method - 405
    @ExceptionHandler(HttpRequestMethodNotSupportedException.class)
    public ResponseEntity<Map<String, Object>> handleMethodNotAllowed(
            HttpRequestMethodNotSupportedException ex,
            HttpServletRequest request) {

        log.warn(
                "Method not allowed | Method: {} | URL: {}",
                request.getMethod(),
                request.getRequestURI()
        );

        return ResponseEntity.status(HttpStatus.METHOD_NOT_ALLOWED)
                .body(createErrorResponse(
                        HttpStatus.METHOD_NOT_ALLOWED,
                        "HTTP method " + request.getMethod()
                                + " is not supported for this endpoint."
                ));
    }

    // Database Conflict - 409
    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<Map<String, Object>> handleDatabaseConflict(
            DataIntegrityViolationException ex,
            HttpServletRequest request) {

        log.error(
                "Database conflict | Method: {} | URL: {}",
                request.getMethod(),
                request.getRequestURI(),
                ex
        );

        return ResponseEntity.status(HttpStatus.CONFLICT)
                .body(createErrorResponse(
                        HttpStatus.CONFLICT,
                        "Database conflict. The requested data may already exist or violate a constraint."
                ));
    }

    // Unexpected Exception - 500
    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String, Object>> handleGeneralException(
            Exception ex,
            HttpServletRequest request) {

        log.error(
                "Unexpected error | Method: {} | URL: {} | Error: {}",
                request.getMethod(),
                request.getRequestURI(),
                ex.getMessage(),
                ex
        );

        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(createErrorResponse(
                        HttpStatus.INTERNAL_SERVER_ERROR,
                        "Something went wrong. Please try again later."
                ));
    }
}
