package com.studenthub.common.error;

import com.fasterxml.jackson.annotation.JsonInclude;

import java.time.Instant;
import java.util.Map;

public record ApiError(
        int status,
        String error,
        String message,
        String path,
        Instant timestamp,
        @JsonInclude(JsonInclude.Include.NON_NULL) // if fieldErrors is null (404, 409) - don't show it in JSON answer
        Map<String, String> fieldErrors
) {
    public static ApiError of(int status, String error, String message, String path) {
        return new ApiError(status, error, message, path, Instant.now(), null);
    }

    public static ApiError validation(String path, Map<String, String> fieldErrors) {
        return new ApiError(400, "Bad Request", "Validation failed", path, Instant.now(), fieldErrors);
    }
}