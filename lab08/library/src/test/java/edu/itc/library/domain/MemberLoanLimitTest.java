package edu.itc.library.domain;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;
import java.util.UUID;
import org.junit.jupiter.api.Test;

class MemberLoanLimitTest {
    final LocalDate today = LocalDate.of(2026, 9, 25);
    final Book book = new Book("978-0134685991", "Effective Java");

    @Test
    void studentCannotExceedFiveLoans() {
        Member ann = new Student(UUID.randomUUID(), "Ann", new Email("ann@itc.edu"), "S-1001");
        for (int i = 0; i < 5; i++) {
            assertInstanceOf(Borrowed.class, ann.borrow(book.addCopy("BC-" + i, "A1"), today));
        }
        BorrowResult sixth = ann.borrow(book.addCopy("BC-6", "A1"), today);
        switch (sixth) {
            case Rejected r -> assertEquals("loan limit 5 reached", r.reason());
            case Borrowed b -> fail("sixth loan must be rejected");
        }
    }

    @Test
    void staffMayHoldMoreThanFiveLoans() {
        Member bob = new Staff(UUID.randomUUID(), "Bob", new Email("bob@itc.edu"), "Computer Science");
        for (int i = 0; i < 5; i++) {
            bob.borrow(book.addCopy("ST-" + i, "B2"), today);
        }
        switch (bob.borrow(book.addCopy("ST-5", "B2"), today)) {
            case Borrowed b -> assertEquals(6, bob.activeLoans().size());
            case Rejected r -> fail("staff limit is 10, got: " + r.reason());
        }
    }

    @Test
    void studentDueDateIsFourteenDays() {
        Member ann = new Student(UUID.randomUUID(), "Ann", new Email("ann@itc.edu"), "S-1001");
        switch (ann.borrow(book.addCopy("BC-14", "A1"), today)) {
            case Borrowed b -> assertEquals(today.plusDays(14), b.loan().dueOn());
            case Rejected r -> fail(r.reason());
        }
    }

    @Test
    void copyOnLoanIsRejectedForAnyone() {
        Copy copy = book.addCopy("BC-X", "A1");
        Member ann = new Student(UUID.randomUUID(), "Ann", new Email("ann@itc.edu"), "S-1001");
        Member bob = new Staff(UUID.randomUUID(), "Bob", new Email("bob@itc.edu"), "CS");
        assertInstanceOf(Borrowed.class, ann.borrow(copy, today));
        switch (bob.borrow(copy, today)) {
            case Rejected r -> assertEquals("copy not available", r.reason());
            case Borrowed b -> fail("a copy on loan must be rejected");
        }
    }
}
