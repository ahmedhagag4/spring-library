package com.example.library.controllers;

import com.example.library.models.dtos.requests.LoanRequest;
import com.example.library.models.dtos.responses.LoanResponse;
import com.example.library.services.LoanService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/loans")
@Validated
public class LoanController {
    private final LoanService service;

    public LoanController(LoanService service) {
        this.service = service;
    }

    @GetMapping
    public List<LoanResponse> all() {
        return service.all();
    }

    @GetMapping("/{id}")
    public LoanResponse get(@PathVariable @Positive Long id) {
        return service.get(id);
    }

    @PostMapping
    public ResponseEntity<LoanResponse> create(@Valid @RequestBody LoanRequest r) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.borrow(r));
    }

    @PutMapping("/{id}/return")
    public LoanResponse returnBook(@PathVariable @Positive Long id) {
        return service.returnBook(id);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable @Positive Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
