package edu.itc.library;

public sealed interface BorrowResult permits BorrowResult.Borrowed, BorrowResult.OnLoan {
    record Borrowed(Loan loan, String slip) implements BorrowResult {}
    record OnLoan() implements BorrowResult {}

    static BorrowResult borrowed(Loan loan, String slip) {
        return new Borrowed(loan, slip);
    }

    static BorrowResult onLoan() {
        return new OnLoan();
    }
}
