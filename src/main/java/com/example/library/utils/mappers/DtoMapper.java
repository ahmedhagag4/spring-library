package com.example.library.utils.mappers;

import com.example.library.models.dtos.responses.AuthorResponse;
import com.example.library.models.dtos.responses.BookResponse;
import com.example.library.models.dtos.responses.LoanResponse;
import com.example.library.models.dtos.responses.MemberResponse;
import com.example.library.models.entities.Author;
import com.example.library.models.entities.Book;
import com.example.library.models.entities.Loan;
import com.example.library.models.entities.Member;

public final class DtoMapper {
    private DtoMapper() {
    }

    public static AuthorResponse toResponse(Author a) {
        return new AuthorResponse(a.getId(), a.getName(), a.getCountry());
    }

    public static BookResponse toResponse(Book b) {
        return new BookResponse(b.getId(), b.getTitle(), b.getIsbn(), b.getPublishedYear(), b.getCopies(), b.getAuthor().getId());
    }

    public static MemberResponse toResponse(Member m) {
        return new MemberResponse(m.getId(), m.getName(), m.getEmail(), m.getJoinedOn());
    }

    public static LoanResponse toResponse(Loan l) {
        return new LoanResponse(l.getId(), l.getBook().getId(), l.getMember().getId(), l.getBorrowedOn(), l.getDueOn(), l.getReturned());
    }
}
