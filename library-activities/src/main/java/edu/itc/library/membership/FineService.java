package edu.itc.library.membership;

import java.math.BigDecimal;

public interface FineService {
    BigDecimal outstanding(Membership membership);
    void clear(Membership membership);
}
