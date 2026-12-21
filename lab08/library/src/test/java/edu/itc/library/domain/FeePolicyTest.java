package edu.itc.library.domain;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;
import java.util.UUID;
import org.junit.jupiter.api.Test;

class FeePolicyTest {
    static final LocalDate BORROWED = LocalDate.of(2026, 9, 1);
    static final LocalDate DUE = BORROWED.plusDays(14);

    final FeePolicy daily = new DailyFeePolicy();
    final FeePolicy flat = new FlatFeePolicy();
    final Loan loan = studentLoan();

    private static Loan studentLoan() {
        Member ann = new Student(UUID.randomUUID(), "Ann", new Email("ann@itc.edu"), "S-1001");
        Copy copy = new Book("978-0134685991", "Effective Java").addCopy("BC-1", "A1");
        return switch (ann.borrow(copy, BORROWED)) {
            case Borrowed b -> b.loan();
            case Rejected r -> fail(r.reason());
        };
    }

    @Test
    void threeDaysLateCostsOneFiftyWithDailyPolicy() {
        assertEquals(Money.of("1.50"), daily.compute(loan, DUE.plusDays(3)));
    }

    @Test
    void threeDaysLateCostsFiveWithFlatPolicy() {
        assertEquals(Money.of("5.00"), flat.compute(loan, DUE.plusDays(3)));
    }

    @Test
    void hundredDaysLateIsCappedAtTwenty() {
        assertEquals(Money.of("20.00"), daily.compute(loan, DUE.plusDays(100)));
    }

    @Test
    void onTimeReturnCostsNothingWithBothPolicies() {
        assertEquals(Money.ZERO, daily.compute(loan, DUE));
        assertEquals(Money.ZERO, flat.compute(loan, DUE));
    }
}
