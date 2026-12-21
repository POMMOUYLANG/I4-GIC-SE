package edu.itc.library.membership;

import java.math.BigDecimal;
import java.time.LocalDate;

public sealed interface RenewalResult permits RenewalResult.Renewed, RenewalResult.Refused {
    record Renewed(LocalDate newExpiry, BigDecimal feePaid) implements RenewalResult {}
    record Refused(String reason) implements RenewalResult {}
}
