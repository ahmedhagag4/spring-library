package com.example.library.models.dtos.requests;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record MemberRequest(

        @NotBlank(message = "must not be blank")
        @Size(max = 255)
        String name,

        @NotBlank
        @Email
        @Size(max = 255)
        String email
) {
}
