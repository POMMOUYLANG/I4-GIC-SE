package edu.itc.library.membership;

import java.math.BigDecimal;

public interface ReceiptService {
    void issue(Membership membership, BigDecimal feePaid);
}
