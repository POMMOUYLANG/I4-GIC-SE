package edu.itc.library.domain;

public class FlatFeePolicy extends FeePolicy {
    private static final Money FLAT = Money.of("5.00");

    @Override
    protected Money fee(long daysLate) {
        return FLAT;
    }

    @Override
    protected Money cap() {
        return FLAT;
    }
}
