package edu.itc.library.membership;

import java.time.LocalDate;

public interface MembershipRepository {
    Membership load(String memberId);
    void extend(Membership membership, LocalDate newExpiry);
}
