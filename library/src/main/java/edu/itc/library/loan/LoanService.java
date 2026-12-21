package edu.itc.library.loan;

import edu.itc.library.notification.NotificationService;
import edu.itc.library.payment.Card;
import edu.itc.library.payment.PaymentDto;
import edu.itc.library.reservation.ReservationRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Clock;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
public class LoanService {
    static final int LOAN_DAYS = 14;

    private final MemberRepository members;
    private final CopyRepository copies;
    private final LoanRepository loans;
    private final ReservationRepository reservations;
    private final NotificationService notifications;
    private final Clock clock;

    public LoanService(MemberRepository members, CopyRepository copies,
                       LoanRepository loans, ReservationRepository reservations,
                       NotificationService notifications, Clock clock) {
        this.members = members;
        this.copies = copies;
        this.loans = loans;
        this.reservations = reservations;
        this.notifications = notifications;
        this.clock = clock;
    }

    @Transactional
    public List<LoanDto> borrow(Long memberId, List<String> barcodes) {
        Member member = members.findById(memberId)
                .orElseThrow(() -> new MemberNotFoundException(memberId));
        if (member.activeLoans() >= member.maxLoans()) {
            throw new LoanLimitExceededException(memberId, member.maxLoans());
        }
        LocalDate due = LocalDate.now(clock).plusDays(LOAN_DAYS);
        var result = new ArrayList<LoanDto>();
        for (String barcode : barcodes) {
            Copy copy = copies.findByBarcode(barcode)
                    .orElseThrow(() -> new CopyNotFoundException(barcode));
            if (!copy.isAvailable()) {
                throw new CopyNotAvailableException(barcode);
            }
            copy.markBorrowed();
            Loan loan = loans.save(new Loan(member, copy, due));
            result.add(new LoanDto(loan.getId(), barcode, loan.getDueDate()));
            reservations.findActiveByCopy(copy)
                    .ifPresent(notifications::notifyReservationCancelled);
        }
        return result;
    }

    public ReturnDto returnCopy(String barcode) { throw new UnsupportedOperationException("TODO"); }
    public PaymentDto payFine(Long fineId, Card card) { throw new UnsupportedOperationException("TODO"); }
    public void onFinePaid(String ref) { throw new UnsupportedOperationException("TODO"); }
}
