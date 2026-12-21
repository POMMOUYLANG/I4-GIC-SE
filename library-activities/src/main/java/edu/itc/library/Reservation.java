package edu.itc.library;

import java.time.LocalDate;

public record Reservation(String id, Member member, String bookTitle, LocalDate reservedOn) {}
