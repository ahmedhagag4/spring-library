package com.example.library.controllers;

import com.example.library.models.dtos.requests.MemberRequest;
import com.example.library.models.dtos.responses.LoanResponse;
import com.example.library.models.dtos.responses.MemberResponse;
import com.example.library.services.MemberService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/members")
@Validated
public class MemberController {
    private final MemberService service;

    public MemberController(MemberService service) {
        this.service = service;
    }

    @GetMapping
    public List<MemberResponse> all() {
        return service.all();
    }

    @GetMapping("/{id}")
    public MemberResponse get(@PathVariable @Positive Long id) {
        return service.get(id);
    }

    @GetMapping("/{id}/loans")
    public List<LoanResponse> loans(@PathVariable @Positive Long id) {
        return service.loans(id);
    }

    @PostMapping
    public ResponseEntity<MemberResponse> create(@Valid @RequestBody MemberRequest r) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(r));
    }

    @PutMapping("/{id}")
    public MemberResponse update(@PathVariable @Positive Long id, @Valid @RequestBody MemberRequest r) {
        return service.update(id, r);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable @Positive Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
