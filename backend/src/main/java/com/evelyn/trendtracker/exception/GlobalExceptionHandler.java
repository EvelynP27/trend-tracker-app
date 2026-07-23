package com.evelyn.trendtracker.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.time.Instant;
import java.util.Map;

/**
 * Provides centralized exception handling for REST API requests.
 *
 * Converts application exceptions into consistent HTTP responses
 * for frontend clients.
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(Exception.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public Map<String, Object> handleException(
            Exception ex
    ) {

        return Map.of(
                "timestamp", Instant.now(),
                "status", 500,
                "error", ex.getMessage()
        );
    }
}