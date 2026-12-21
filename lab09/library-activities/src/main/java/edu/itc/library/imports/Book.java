package edu.itc.library.imports;

import java.math.BigDecimal;

public record Book(String isbn, String title, BigDecimal price) {}
