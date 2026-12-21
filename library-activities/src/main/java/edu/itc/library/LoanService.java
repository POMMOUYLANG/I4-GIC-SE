package edu.itc.library;

import java.time.Clock;
import java.time.LocalDate;

public class LoanService {
    static final int LOAN_DAYS = 14;
    private final LoanRepository loans;
    private final Clock clock;

    public LoanService(LoanRepository loans, Clock clock) {
        this.loans = loans;
        this.clock = clock;
    }

    public BorrowResult borrow(Member member, Copy copy) {
        // Scan member card / Scan book copy: already done by the caller
        // Check copy availability (decision)
        if (!copy.isAvailable()) {
            // [copy on loan] -> Offer reservation
            return BorrowResult.onLoan();
        }
        // [copy available] -> Register loan
        LocalDate today = LocalDate.now(clock);
        LocalDate due = today.plusDays(LOAN_DAYS);
        Loan loan = loans.save(new Loan(member, copy, today, due));
        // Print due-date slip
        return BorrowResult.borrowed(loan, "Due on " + due);
        // merge: both branches return to the caller
    }
}
