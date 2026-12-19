package com.example.library.services;

import com.example.library.models.dtos.requests.LoanRequest;
import com.example.library.models.dtos.responses.LoanResponse;

import java.util.List;

public interface LoanService {
    List<LoanResponse> all();

    LoanResponse get(Long id);

    LoanResponse borrow(LoanRequest r);

    void delete(Long id);

    LoanResponse returnBook(Long id);
}
