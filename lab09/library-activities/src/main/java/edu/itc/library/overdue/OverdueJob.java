package edu.itc.library.overdue;

import java.time.LocalDate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component   // needs @EnableScheduling on a @Configuration class
public class OverdueJob {
    private final LoanRepository loans;
    private final Notifier notifier;
    private final FineService fines;
    private final MembershipService memberships;

    public OverdueJob(
            LoanRepository loans,
            Notifier notifier,
            FineService fines,
            MembershipService memberships) {
        this.loans = loans;
        this.notifier = notifier;
        this.fines = fines;
        this.memberships = memberships;
    }

    // accept time event: every day at 06:00
    @Scheduled(cron = "0 0 6 * * *", zone = "Asia/Phnom_Penh")
    public void run() {
        LocalDate today = LocalDate.now();
        for (Loan loan : loans.findOpenOverdue()) {                       // «iterative»
            long d = loan.daysOverdue(today);
            switch (Stage.of(d)) {
                case NONE -> { }                                          // [d < 3]
                case REMIND -> {                                          // [3 <= d < 7]
                    if (loan.reminderSentOn() == null) {
                        notifier.overdueReminder(loan);
                        loan.markReminderSent(today);
                    }
                }
                case FINE -> {                                            // [7 <= d < 30]
                    if (loan.fineStartedOn() == null) {
                        fines.startDaily(loan);
                        loan.markFineStarted(today);
                    }
                }
                case SUSPEND -> {                                         // [d >= 30]
                    if (loan.suspendedOn() == null) {
                        memberships.suspend(loan.member());
                        fines.issueLostBookInvoice(loan);
                        loan.markSuspended(today);
                    }
                }
            }
            loans.save(loan);
        }
    }

    enum Stage {
        NONE, REMIND, FINE, SUSPEND;
        static Stage of(long d) {
            if (d < 3)  return NONE;
            if (d < 7)  return REMIND;
            if (d < 30) return FINE;
            return SUSPEND;
        }
    }
}
