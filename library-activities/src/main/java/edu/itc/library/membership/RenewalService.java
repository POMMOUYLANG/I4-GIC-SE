package edu.itc.library.membership;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.concurrent.StructuredTaskScope;

public class RenewalService {
    private final MembershipRepository memberships;
    private final FineService fines;
    private final PaymentProvider payments;
    private final ReceiptService receipts;
    private final Mailer mailer;

    public RenewalService(
            MembershipRepository memberships,
            FineService fines,
            PaymentProvider payments,
            ReceiptService receipts,
            Mailer mailer) {
        this.memberships = memberships;
        this.fines = fines;
        this.payments = payments;
        this.receipts = receipts;
        this.mailer = mailer;
    }

    public RenewalResult renew(RenewalRequest req) throws InterruptedException {
        // Request renewal: req comes from the Member
        Membership m = memberships.load(req.memberId());              // Load membership
        if (m.isSuspended()) {                                        // [account suspended]
            return new RenewalResult.Refused("account suspended");    // Refuse renewal -> eRej
        }
        try {
            BigDecimal owed = fines.outstanding(m);
            if (owed.signum() > 0) {                                  // [outstanding fines > 0]
                payments.collect(req.card(), owed);                   // Pay outstanding fines
                fines.clear(m);
            }                                                         // merge m1
            BigDecimal fee = switch (m.type()) {                      // decision 3 (exhaustive)
                case STUDENT  -> new BigDecimal("5.00");              // Apply student fee
                case STAFF    -> BigDecimal.ZERO;                     // Apply staff fee
                case EXTERNAL -> new BigDecimal("25.00");             // Apply external fee
            };                                                        // merge m2
            if (fee.signum() > 0) {                                   // [fee > 0]
                payments.collect(req.card(), fee);                    // Collect payment
            }                                                         // merge m3
            LocalDate newExpiry = m.expiry().plusMonths(12);
            try (var scope = StructuredTaskScope.open()) {            // fork
                scope.fork(() -> { memberships.extend(m, newExpiry); return null; }); // Extend expiry
                scope.fork(() -> { receipts.issue(m, fee); return null; });           // Issue receipt
                scope.fork(() -> { mailer.confirm(m, newExpiry); return null; });     // Send confirmation email
                scope.join();                                         // join
            }
            return new RenewalResult.Renewed(newExpiry, fee);         // eOk (renewed)
        } catch (PaymentDeclinedException e) {                        // exception handler
            return new RenewalResult.Refused("payment declined");     // Refuse renewal -> eRej
        }
    }
}
