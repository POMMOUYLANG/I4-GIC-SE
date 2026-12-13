package edu.itc.shop.service;

import java.math.BigDecimal;
import java.util.List;

import edu.itc.shop.domain.Money;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.tuple;
import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

@DisplayName("PricingService")
class PricingServiceTest {

    private static TaxTable taxTable;

    private PricingService pricingService;

    @BeforeAll
    static void loadTaxTable() {
        taxTable = TaxTable.load("eu-2026");
    }

    @BeforeEach
    void setUp() {
        pricingService = new PricingService(taxTable);
    }

    @AfterEach
    void tearDown() {
        pricingService = null;
    }

    @Test
    @DisplayName("gross(10.00, DE) is 11.90 EUR and breakdown has 3 lines")
    void grossForGermanyAndBreakdownSize() {
        Money net = Money.of("10.00");
        Money gross = pricingService.gross(net, "DE");
        List<PriceLine> lines = pricingService.breakdown(net, "DE");

        assertAll("gross",
                () -> assertEquals(new BigDecimal("11.90"), gross.amount()),
                () -> assertEquals(Money.EUR, gross.currency()),
                () -> assertEquals(3, lines.size()));
    }

    @Test
    @DisplayName("breakdown(100.00, FR) returns net, VAT 20 %, and gross lines")
    void breakdownForFrance() {
        List<PriceLine> lines = pricingService.breakdown(Money.of("100.00"), "FR");

        assertThat(lines)
            .extracting(
                line -> java.util.Objects.requireNonNull(line).label(),
                line -> java.util.Objects.requireNonNull(line).amount())
                .containsExactly(
                        tuple("net", Money.of("100.00")),
                        tuple("VAT 20 %", Money.of("20.00")),
                        tuple("gross", Money.of("120.00")));
    }

    @Nested
    @DisplayName("when country is unknown")
    class WhenCountryIsUnknown {

        @Test
        @DisplayName("unknown country XX throws IllegalArgumentException mentioning XX")
        void throwsForUnknownCountry() {
            IllegalArgumentException ex = assertThrows(
                    IllegalArgumentException.class,
                    () -> pricingService.gross(Money.of("10.00"), "XX"));

            assertTrue(ex.getMessage().contains("XX"));
        }
    }
}
