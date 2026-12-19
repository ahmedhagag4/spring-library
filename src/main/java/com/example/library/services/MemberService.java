package com.example.library.services;

import com.example.library.models.dtos.requests.MemberRequest;
import com.example.library.models.dtos.responses.LoanResponse;
import com.example.library.models.dtos.responses.MemberResponse;

import java.util.List;

public interface MemberService {
    List<MemberResponse> all();

    MemberResponse get(Long id);

    MemberResponse create(MemberRequest r);

    MemberResponse update(Long id, MemberRequest r);

    void delete(Long id);

    List<LoanResponse> loans(Long id);
}
