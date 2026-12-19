package com.example.library.models.dtos.requests;

import jakarta.validation.constraints.*;

public record BookRequest(
        @NotBlank(message = "must not be blank")
        @Size(max = 255)
        String title,

        @NotBlank(message = "must not be blank")
        @Size(max = 20)
        String isbn,

        @NotNull
        @Min(1450)
        @Max(2100)
        Integer publishedYear,

        @NotNull
        @Min(1)
        Integer copies,

        @NotNull
        @Positive
        Long authorId) {
}
