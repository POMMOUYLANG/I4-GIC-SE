package edu.itc.library.membership;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class RenewalServiceTest {
    private final LocalDate baseExpiry = LocalDate.of(2026, 12, 31);

    private RenewalService serviceWith(
            Membership m,
            BigDecimal outstandingFine,
            boolean declinePayments,
            List<BigDecimal> charges) {
        var memberships = new InMemoryMemberships(m);
        var fines = new FakeFines(outstandingFine);
        PaymentProvider payments = (card, amount) -> {
            if (declinePayments) throw new PaymentDeclinedException("declined");
            charges.add(amount);
        };
        ReceiptService receipts = (mem, fee) -> {};
        Mailer mailer = (mem, exp) -> {};
        return new RenewalService(memberships, fines, payments, receipts, mailer);
    }

    @Test
    void suspendedAccountIsRefused() throws Exception {
        var m = new Membership("M1", MembershipType.STUDENT, baseExpiry, true);
        var svc = serviceWith(m, BigDecimal.ZERO, false, new ArrayList<>());
        assertEquals(new RenewalResult.Refused("account suspended"), svc.renew(new RenewalRequest("M1", "4111")));
    }

    @Test
    void finesArePaidBeforeStudentRenewal() throws Exception {
        var charges = new ArrayList<BigDecimal>();
        var m = new Membership("M2", MembershipType.STUDENT, baseExpiry, false);
        var svc = serviceWith(m, new BigDecimal("3.00"), false, charges);
        var res = svc.renew(new RenewalRequest("M2", "4111"));
        assertEquals(new RenewalResult.Renewed(baseExpiry.plusMonths(12), new BigDecimal("5.00")), res);
        assertEquals(List.of(new BigDecimal("3.00"), new BigDecimal("5.00")), charges);
    }

    @Test
    void staffRenewsWithoutPayment() throws Exception {
        var charges = new ArrayList<BigDecimal>();
        var m = new Membership("M3", MembershipType.STAFF, baseExpiry, false);
        var svc = serviceWith(m, BigDecimal.ZERO, false, charges);
        var res = svc.renew(new RenewalRequest("M3", "4111"));
        assertEquals(new RenewalResult.Renewed(baseExpiry.plusMonths(12), BigDecimal.ZERO), res);
        assertTrue(charges.isEmpty());
    }

    @Test
    void externalMemberPaysByCard() throws Exception {
        var charges = new ArrayList<BigDecimal>();
        var m = new Membership("M4", MembershipType.EXTERNAL, baseExpiry, false);
        var svc = serviceWith(m, BigDecimal.ZERO, false, charges);
        var res = svc.renew(new RenewalRequest("M4", "4111"));
        assertEquals(new RenewalResult.Renewed(baseExpiry.plusMonths(12), new BigDecimal("25.00")), res);
        assertEquals(List.of(new BigDecimal("25.00")), charges);
    }

    @Test
    void declinedPaymentRefusesRenewal() throws Exception {
        var m = new Membership("M5", MembershipType.EXTERNAL, baseExpiry, false);
        var svc = serviceWith(m, BigDecimal.ZERO, true, new ArrayList<>());
        assertEquals(new RenewalResult.Refused("payment declined"), svc.renew(new RenewalRequest("M5", "4111")));
    }

    static class InMemoryMemberships implements MembershipRepository {
        private final Map<String, Membership> store = new HashMap<>();

        InMemoryMemberships(Membership m) {
            store.put(m.memberId(), m);
        }

        @Override
        public Membership load(String memberId) {
            return store.get(memberId);
        }

        @Override
        public void extend(Membership membership, LocalDate newExpiry) {
            store.put(membership.memberId(), new Membership(
                    membership.memberId(), membership.type(), newExpiry, membership.suspended()));
        }
    }

    static class FakeFines implements FineService {
        private BigDecimal owed;

        FakeFines(BigDecimal owed) {
            this.owed = owed;
        }

        @Override
        public BigDecimal outstanding(Membership membership) {
            return owed;
        }

        @Override
        public void clear(Membership membership) {
            owed = BigDecimal.ZERO;
        }
    }
}
