package edu.itc.library.service;

import edu.itc.library.domain.*;
import java.time.Clock;
import java.time.LocalDate;
import java.util.UUID;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class LoanService {
    private final MemberRepository members;
    private final CopyRepository copies;
    private final LoanRepository loans;
    private final Clock clock;

    public LoanService(
            MemberRepository members,
            CopyRepository copies,
            LoanRepository loans,
            Clock clock) {
        this.members = members;
        this.copies = copies;
        this.loans = loans;
        this.clock = clock;
    }

    public BorrowResult borrow(UUID memberId, String barcode) {
        Member member = members.findById(memberId).orElseThrow();
        Copy copy = copies.findById(barcode).orElseThrow();
        BorrowResult result = member.borrow(copy, LocalDate.now(clock));
        if (result instanceof Borrowed(Loan loan)) {
            loans.save(loan);
        }
        return result;
    }
}
