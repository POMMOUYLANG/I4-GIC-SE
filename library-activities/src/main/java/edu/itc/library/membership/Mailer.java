package edu.itc.library.membership;

import java.time.LocalDate;

public interface Mailer {
    void confirm(Membership membership, LocalDate newExpiry);
}
