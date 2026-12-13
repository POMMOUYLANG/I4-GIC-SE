package edu.itc.shop.domain;

import java.math.BigDecimal;
import java.util.Currency;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

@DisplayName("Money")
class MoneyTest {

    @Test
    @DisplayName("Money.of(\"10.00\") keeps scale 2")
    void keepsScaleTwo() {
        Money money = Money.of("10.00");

        assertEquals(2, money.amount().scale());
        assertEquals(new BigDecimal("10.00"), money.amount());
        assertEquals(Money.EUR, money.currency());
    }

    @Test
    @DisplayName("plus adds two amounts in the same currency")
    void plusAddsTwoAmounts() {
        Money sum = Money.of("10.00").plus(Money.of("5.50"));

        assertEquals(Money.of("15.50"), sum);
    }

    @Test
    @DisplayName("times(3) multiplies the amount by 3")
    void timesMultipliesByFactor() {
        Money tripled = Money.of("12.50").times(3);

        assertEquals(Money.of("37.50"), tripled);
    }

    @Test
    @DisplayName("Money.of(\"-1.00\") throws IllegalArgumentException mentioning negative")
    void rejectsNegativeAmount() {
        IllegalArgumentException ex = assertThrows(
                IllegalArgumentException.class,
                () -> Money.of("-1.00"));

        assertTrue(ex.getMessage().contains("negative"));
    }

    @Test
    @DisplayName("adding two different currencies throws IllegalArgumentException")
    void rejectsAddingDifferentCurrencies() {
        Money eur = Money.of("10.00");
        Money usd = new Money(new BigDecimal("10.00"), Currency.getInstance("USD"));

        assertThrows(IllegalArgumentException.class, () -> eur.plus(usd));
    }

    @Nested
    @DisplayName("rounding")
    class Rounding {

        @Test
        @DisplayName("Money.of(\"10.005\") rounds half-up to 10.01")
        void roundsHalfUp() {
            assertEquals(Money.of("10.01"), Money.of("10.005"));
        }

        @Test
        @DisplayName("percentOff(Percent.of(15)) on 100.00 gives 85.00")
        void percentOffGivesReducedAmount() {
            Money discounted = Money.of("100.00").percentOff(Percent.of(15));

            assertEquals(Money.of("85.00"), discounted);
        }
    }
}
