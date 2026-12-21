package edu.itc.library.loan;

import java.time.LocalDate;

public record LoanDto(Long loanId, String barcode, LocalDate dueDate) { }
