package edu.itc.library;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class FinePolicy {
    static final BigDecimal DAILY    = new BigDecimal("0.25");
    static final BigDecimal LOST_FEE = new BigDecimal("7.50");

    public BigDecimal fineFor(LocalDate due, LocalDate returned, BigDecimal bookPrice) {
        long days = ChronoUnit.DAYS.between(due, returned);   // Compute days overdue
        if (onTime(days)) {                                    // [days <= 0]
            return BigDecimal.ZERO;
        } else if (overdueWithin30(days)) {                    // [0 < days <= 30]
            return BigDecimal.valueOf(days).multiply(DAILY);   // Charge daily fine
        } else {                                               // [days > 30]
            return bookPrice.add(LOST_FEE);                    // Charge lost-book fee
        }
    }

    boolean onTime(long days)          { return days <= 0; }
    boolean overdueWithin30(long days) { return days > 0 && days <= 30; }
    boolean lost(long days)            { return days > 30; }
}
