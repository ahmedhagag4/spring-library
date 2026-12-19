package com.example.library.services;

import com.example.library.models.dtos.requests.BookRequest;
import com.example.library.models.dtos.responses.BookResponse;

import java.util.List;

public interface BookService {
    List<BookResponse> all();

    BookResponse get(Long id);

    BookResponse create(BookRequest r);

    BookResponse update(Long id, BookRequest r);

    void delete(Long id);
}
