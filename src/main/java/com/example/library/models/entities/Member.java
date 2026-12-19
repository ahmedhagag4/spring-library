package com.example.library.models.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "members")
@Getter
@Setter
@NoArgsConstructor
public class Member {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @Column(length = 255)
    private String email;

    @Column(name = "joined_on")
    private LocalDate joinedOn;

    @OneToMany(mappedBy = "member")
    private List<Loan> loans = new ArrayList<>();
}