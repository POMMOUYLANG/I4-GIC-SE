package edu.itc.library.fine;

import java.math.BigDecimal;
import java.util.Objects;

public record Money(BigDecimal value) {
    public Money {
        Objects.requireNonNull(value);
    }
}
