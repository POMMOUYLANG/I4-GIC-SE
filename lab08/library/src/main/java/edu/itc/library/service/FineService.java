package edu.itc.library.service;

import edu.itc.library.domain.*;
import java.time.LocalDate;
import java.util.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class FineService {
    private final FeePolicy policy;
    private final PaymentGateway gateway;
    private final FineRepository fines;

    public FineService(FeePolicy policy, PaymentGateway gateway, FineRepository fines) {
        this.policy = policy;
        this.gateway = gateway;
        this.fines = fines;
    }

    /** Pure delegation: the amount comes from the injected FeePolicy. */
    public Optional<Fine> assess(Loan loan, LocalDate today) {
        Money amount = policy.compute(loan, today);
        return amount.isPositive()
                ? Optional.of(new Fine(UUID.randomUUID(), loan, amount, today))
                : Optional.empty();
    }

    @Transactional
    public Optional<Fine> issue(Loan loan, LocalDate today) {
        return assess(loan, today).map(fine -> {
            loan.member().addFine(fine);
            return fines.save(fine);
        });
    }

    @Transactional
    public Fine pay(UUID fineId, String cardToken) {
        Fine fine = fines.findById(fineId)
                .orElseThrow(() -> new NoSuchElementException("fine " + fineId));
        gateway.charge(fine.amount(), cardToken);
        fine.markPaid();
        return fines.save(fine);
    }
}
