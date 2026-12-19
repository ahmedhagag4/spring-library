package com.example.library.services.impl;

import com.example.library.errors.exceptions.ConflictException;
import com.example.library.errors.exceptions.NotFoundException;
import com.example.library.models.dtos.requests.LoanRequest;
import com.example.library.models.dtos.responses.LoanResponse;
import com.example.library.models.entities.Book;
import com.example.library.models.entities.Loan;
import com.example.library.models.entities.Member;
import com.example.library.repositories.BookRepository;
import com.example.library.repositories.LoanRepository;
import com.example.library.repositories.MemberRepository;
import com.example.library.services.LoanService;
import com.example.library.utils.mappers.DtoMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
@Transactional
public class LoanServiceImpl implements LoanService {
    private final LoanRepository repo;
    private final BookRepository books;
    private final MemberRepository members;

    public LoanServiceImpl(LoanRepository repo, BookRepository books, MemberRepository members) {
        this.repo = repo;
        this.books = books;
        this.members = members;
    }

    private Loan find(Long id) {
        return repo.findById(id).orElseThrow(() -> new NotFoundException("Loan " + id + " not found"));
    }

    public List<LoanResponse> all() {
        return repo.findAll().stream().map(DtoMapper::toResponse).toList();
    }

    public LoanResponse get(Long id) {
        return DtoMapper.toResponse(find(id));
    }

    public LoanResponse borrow(LoanRequest r) {
        Book b = books.findById(r.bookId()).orElseThrow(() -> new NotFoundException("Book " + r.bookId() + " not found"));
        Member m = members.findById(r.memberId()).orElseThrow(() -> new NotFoundException("Member " + r.memberId() + " not found"));
        if (repo.existsByBookIdAndMemberIdAndReturnedFalse(b.getId(), m.getId()))
            throw new ConflictException("This member already has an active loan for this book");
        if (repo.countByBookIdAndReturnedFalse(b.getId()) >= b.getCopies())
            throw new ConflictException("All copies of this book are currently borrowed");
        LocalDate today = LocalDate.now();
        Loan l = new Loan();
        l.setBook(b);
        l.setMember(m);
        l.setBorrowedOn(today);
        l.setDueOn(today.plusDays(14));
        l.setReturned(false);
        return DtoMapper.toResponse(repo.save(l));
    }

    public void delete(Long id) {
        repo.delete(find(id));
    }

    public LoanResponse returnBook(Long id) {
        Loan l = find(id);
        if (Boolean.TRUE.equals(l.getReturned())) throw new ConflictException("This loan has already been returned");
        l.setReturned(true);
        return DtoMapper.toResponse(l);
    }
}
