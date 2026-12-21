package edu.itc.library;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;

class FinePolicyTest {
    private final FinePolicy p = new FinePolicy();
    private final LocalDate due = LocalDate.of(2026, 12, 1);
    private final BigDecimal price = new BigDecimal("20.00");

    private BigDecimal fineAfter(long days) {
        return p.fineFor(due, due.plusDays(days), price);
    }

    @Test void returnedEarlyHasNoFine()      { assertEquals(0, fineAfter(-5).signum()); }
    @Test void returnedOnTimeHasNoFine()     { assertEquals(0, fineAfter(0).signum()); }
    @Test void overdue1DayCosts0_25()        { assertEquals(new BigDecimal("0.25"), fineAfter(1)); }
    @Test void overdue10DaysCosts2_50()      { assertEquals(new BigDecimal("2.50"), fineAfter(10)); }
    @Test void overdue30DaysCosts7_50()      { assertEquals(new BigDecimal("7.50"), fineAfter(30)); }
    @Test void overdue31DaysIsLostBook()     { assertEquals(new BigDecimal("27.50"), fineAfter(31)); }

    @ParameterizedTest
    @ValueSource(longs = {-5, 0, 1, 15, 30, 31, 60})
    void exactlyOneGuardIsTrue(long days) {
        int trueGuards = (p.onTime(days) ? 1 : 0)
                       + (p.overdueWithin30(days) ? 1 : 0)
                       + (p.lost(days) ? 1 : 0);
        assertEquals(1, trueGuards, "guards must be complete and exclusive");
    }
}
