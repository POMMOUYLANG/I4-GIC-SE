package edu.itc.library;

import java.time.LocalDate;

public record Loan(Member member, Copy copy, LocalDate borrowedOn, LocalDate dueOn) {}
