package edu.itc.library.membership;

import java.time.LocalDate;

public record Membership(String memberId, MembershipType type, LocalDate expiry, boolean suspended) {
    public boolean isSuspended() {
        return suspended;
    }
}
