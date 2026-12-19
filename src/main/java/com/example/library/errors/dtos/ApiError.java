    package com.example.library.errors.dtos;

    import java.util.Map;
    import java.time.Instant;

    public record ApiError(Instant timestamp, int status, String error, String message, Map<String, String> fields) {
    }
