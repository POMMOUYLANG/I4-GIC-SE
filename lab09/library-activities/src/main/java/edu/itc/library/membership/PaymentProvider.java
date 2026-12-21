package edu.itc.library.membership;

import java.math.BigDecimal;

public interface PaymentProvider {
    void collect(String card, BigDecimal amount);
}
