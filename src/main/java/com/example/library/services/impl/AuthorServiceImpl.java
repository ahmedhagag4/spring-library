package com.example.library.services.impl;

import com.example.library.errors.exceptions.NotFoundException;
import com.example.library.models.dtos.requests.AuthorRequest;
import com.example.library.models.dtos.responses.AuthorResponse;
import com.example.library.models.dtos.responses.BookResponse;
import com.example.library.models.entities.Author;
import com.example.library.repositories.AuthorRepository;
import com.example.library.repositories.BookRepository;
import com.example.library.services.AuthorService;
import com.example.library.utils.mappers.DtoMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class AuthorServiceImpl implements AuthorService {
    private final AuthorRepository repo;
    private final BookRepository books;

    public AuthorServiceImpl(AuthorRepository repo, BookRepository books) {
        this.repo = repo;
        this.books = books;
    }

    private Author find(Long id) {
        return repo.findById(id).orElseThrow(() -> new NotFoundException("Author " + id + " not found"));
    }

    public List<AuthorResponse> all() {
        return repo.findAll().stream().map(DtoMapper::toResponse).toList();
    }

    public AuthorResponse get(Long id) {
        return DtoMapper.toResponse(find(id));
    }

    public AuthorResponse create(AuthorRequest r) {
        Author a = new Author();
        a.setName(r.name());
        a.setCountry(r.country());
        return DtoMapper.toResponse(repo.save(a));
    }

    public AuthorResponse update(Long id, AuthorRequest r) {
        Author a = find(id);
        a.setName(r.name());
        a.setCountry(r.country());
        return DtoMapper.toResponse(a);
    }

    public void delete(Long id) {
        repo.delete(find(id));
    }

    public List<BookResponse> books(Long id) {
        find(id);
        return books.findByAuthorId(id).stream().map(DtoMapper::toResponse).toList();
    }
}
