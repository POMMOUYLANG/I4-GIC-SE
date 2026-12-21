package edu.itc.library;

import static org.junit.jupiter.api.Assertions.assertTrue;

import edu.itc.library.domain.Book;
import edu.itc.library.domain.Copy;
import edu.itc.library.service.*;
import java.util.Arrays;
import java.util.List;
import org.junit.jupiter.api.Test;

class AdrComplianceTest {
    @Test
    void adr0001AndAdr0002AreHonoured() {
        assertTrue(
                Arrays.stream(Copy.class.getDeclaredFields()).noneMatch(f -> f.getType() == Book.class),
                "ADR-0001: Copy must not reference Book");
        for (Class<?> s : List.of(
                LoanService.class,
                ReturnService.class,
                MemberService.class,
                FineService.class,
                NotificationService.class)) {
            assertTrue(
                    Arrays.stream(s.getDeclaredFields())
                            .noneMatch(f -> f.getType().getName().startsWith("org.springframework.mail")),
                    "ADR-0002: " + s.getSimpleName() + " must not see JavaMailSender");
        }
    }
}
