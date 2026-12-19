package com.example.library.services.impl;

import com.example.library.errors.exceptions.ConflictException;
import com.example.library.errors.exceptions.NotFoundException;
import com.example.library.models.dtos.requests.BookRequest;
import com.example.library.models.dtos.responses.BookResponse;
import com.example.library.models.entities.Author;
import com.example.library.models.entities.Book;
import com.example.library.repositories.AuthorRepository;
import com.example.library.repositories.BookRepository;
import com.example.library.services.BookService;
import com.example.library.utils.mappers.DtoMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class BookServiceImpl implements BookService {
    private final BookRepository repo;
    private final AuthorRepository authors;

    public BookServiceImpl(BookRepository repo, AuthorRepository authors) {
        this.repo = repo;
        this.authors = authors;
    }

    private Book find(Long id) {
        return repo.findById(id).orElseThrow(() -> new NotFoundException("Book " + id + " not found"));
    }

    private Author author(Long id) {
        return authors.findById(id).orElseThrow(() -> new NotFoundException("Author " + id + " not found"));
    }

    private void unique(String isbn, Long id) {
        if (id == null ? repo.existsByIsbn(isbn) : repo.existsByIsbnAndIdNot(isbn, id))
            throw new ConflictException("A book with ISBN '" + isbn + "' already exists");
    }

    public List<BookResponse> all() {
        return repo.findAll().stream().map(DtoMapper::toResponse).toList();
    }

    public BookResponse get(Long id) {
        return DtoMapper.toResponse(find(id));
    }

    public BookResponse create(BookRequest r) {
        unique(r.isbn(), null);
        Book b = new Book();
        apply(b, r);
        return DtoMapper.toResponse(repo.save(b));
    }

    public BookResponse update(Long id, BookRequest r) {
        Book b = find(id);
        unique(r.isbn(), id);
        apply(b, r);
        return DtoMapper.toResponse(b);
    }

    private void apply(Book b, BookRequest r) {
        b.setTitle(r.title());
        b.setIsbn(r.isbn());
        b.setPublishedYear(r.publishedYear());
        b.setCopies(r.copies());
        b.setAuthor(author(r.authorId()));
    }

    public void delete(Long id) {
        repo.delete(find(id));
    }
}
