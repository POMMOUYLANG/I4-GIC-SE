package edu.itc.library.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.fail;

import edu.itc.library.domain.*;
import java.time.LocalDate;
import java.util.Optional;
import java.util.UUID;
import org.junit.jupiter.api.Test;

class FineServiceTest {
    static final LocalDate BORROWED = LocalDate.of(2026, 9, 1);
    static final LocalDate DUE = BORROWED.plusDays(14);

    final FeePolicy fake = new FeePolicy() {
        @Override
        protected Money fee(long daysLate) {
            return Money.of("7.00");
        }

        @Override
        protected Money cap() {
            return Money.of("7.00");
        }
    };
    final PaymentGateway unusedGateway = (amount, token) -> {
        throw new AssertionError("not used");
    };
    final FineService service = new FineService(fake, unusedGateway, null);

    private static Loan studentLoan() {
        Member ann = new Student(UUID.randomUUID(), "Ann", new Email("ann@itc.edu"), "S-1001");
        Copy copy = new Book("978-0134685991", "Effective Java").addCopy("BC-1", "A1");
        return switch (ann.borrow(copy, BORROWED)) {
            case Borrowed b -> b.loan();
            case Rejected r -> fail(r.reason());
        };
    }

    @Test
    void assessDelegatesToPolicy() {
        Optional<Fine> fine = service.assess(studentLoan(), DUE.plusDays(3));
        assertEquals(Money.of("7.00"), fine.orElseThrow().amount());
    }

    @Test
    void onTimeLoanProducesNoFine() {
        assertEquals(Optional.empty(), service.assess(studentLoan(), DUE));
    }
}
