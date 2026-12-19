package com.example.library.models.dtos.responses;

import java.time.LocalDate;

public record LoanResponse(Long id, Long bookId, Long memberId, LocalDate borrowedOn, LocalDate dueOn,
                           Boolean returned) {
}
