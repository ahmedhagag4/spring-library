package com.example.library.models.dtos.responses;

public record BookResponse(Long id, String title, String isbn, Integer publishedYear, Integer copies, Long authorId) {
}
