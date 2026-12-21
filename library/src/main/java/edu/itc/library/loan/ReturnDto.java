package edu.itc.library.loan;

import java.math.BigDecimal;

public record ReturnDto(String barcode, BigDecimal fineAmount) { }
