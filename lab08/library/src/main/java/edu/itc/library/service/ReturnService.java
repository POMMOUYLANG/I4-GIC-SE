package edu.itc.library.service;

import edu.itc.library.domain.Loan;
import edu.itc.library.domain.LoanRepository;
import java.time.Clock;
import java.time.LocalDate;
import java.util.UUID;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class ReturnService {
    private final LoanRepository loans;
    private final FineService fines;
    private final NotificationService notifications;
    private final Clock clock;

    public ReturnService(
            LoanRepository loans,
            FineService fines,
            NotificationService notifications,
            Clock clock) {
        this.loans = loans;
        this.fines = fines;
        this.notifications = notifications;
        this.clock = clock;
    }

    public Loan giveBack(UUID loanId) {
        LocalDate today = LocalDate.now(clock);
        Loan loan = loans.findById(loanId).orElseThrow();
        loan.close(today);
        fines.issue(loan, today);
        notifications.notifyNextReservation(loan.copy());
        return loans.save(loan);
    }
}
