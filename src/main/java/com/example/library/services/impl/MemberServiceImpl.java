package com.example.library.services.impl;

import com.example.library.errors.exceptions.NotFoundException;
import com.example.library.models.dtos.requests.MemberRequest;
import com.example.library.models.dtos.responses.LoanResponse;
import com.example.library.models.dtos.responses.MemberResponse;
import com.example.library.models.entities.Member;
import com.example.library.repositories.LoanRepository;
import com.example.library.repositories.MemberRepository;
import com.example.library.services.MemberService;
import com.example.library.utils.mappers.DtoMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
@Transactional
public class MemberServiceImpl implements MemberService {
    private final MemberRepository repo;
    private final LoanRepository loans;

    public MemberServiceImpl(MemberRepository repo, LoanRepository loans) {
        this.repo = repo;
        this.loans = loans;
    }

    private Member find(Long id) {
        return repo.findById(id).orElseThrow(() -> new NotFoundException("Member " + id + " not found"));
    }

    public List<MemberResponse> all() {
        return repo.findAll().stream().map(DtoMapper::toResponse).toList();
    }

    public MemberResponse get(Long id) {
        return DtoMapper.toResponse(find(id));
    }

    public MemberResponse create(MemberRequest r) {
        Member m = new Member();
        m.setJoinedOn(LocalDate.now());
        apply(m, r);
        return DtoMapper.toResponse(repo.save(m));
    }

    public MemberResponse update(Long id, MemberRequest r) {
        Member m = find(id);
        apply(m, r);
        return DtoMapper.toResponse(m);
    }

    private void apply(Member m, MemberRequest r) {
        m.setName(r.name());
        m.setEmail(r.email());
    }

    public void delete(Long id) {
        repo.delete(find(id));
    }

    public List<LoanResponse> loans(Long id) {
        find(id);
        return loans.findByMemberId(id).stream().map(DtoMapper::toResponse).toList();
    }
}
