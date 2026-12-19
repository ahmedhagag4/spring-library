package com.example.library.services;

import com.example.library.models.dtos.requests.AuthorRequest;
import com.example.library.models.dtos.responses.AuthorResponse;
import com.example.library.models.dtos.responses.BookResponse;

import java.util.List;

public interface AuthorService {
    List<AuthorResponse> all();

    AuthorResponse get(Long id);

    AuthorResponse create(AuthorRequest r);

    AuthorResponse update(Long id, AuthorRequest r);

    void delete(Long id);

    List<BookResponse> books(Long id);
}
