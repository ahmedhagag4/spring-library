package com.example.library.controllers;

import com.example.library.models.dtos.requests.AuthorRequest;
import com.example.library.models.dtos.responses.AuthorResponse;
import com.example.library.models.dtos.responses.BookResponse;
import com.example.library.services.AuthorService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/authors")
@Validated
public class AuthorController {

    private final AuthorService service;

    public AuthorController(AuthorService service) {
        this.service = service;
    }

    @GetMapping
    public List<AuthorResponse> all() {
        return service.all();
    }

    @GetMapping("/{id}")
    public AuthorResponse get(@PathVariable @Positive Long id) {
        return service.get(id);
    }

    @GetMapping("/{id}/books")
    public List<BookResponse> books(@PathVariable @Positive Long id) {
        return service.books(id);
    }

    @PostMapping
    public ResponseEntity<AuthorResponse> create(@Valid @RequestBody AuthorRequest r) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(r));
    }

    @PutMapping("/{id}")
    public AuthorResponse update(@PathVariable @Positive Long id, @Valid @RequestBody AuthorRequest r) {
        return service.update(id, r);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable @Positive Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
