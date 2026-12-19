package com.example.library.models.dtos.requests;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record AuthorRequest(
        @NotBlank(message = "must not be blank")
        @Size(max = 255) String name,
        @Size(max = 60) String country
) {
}
