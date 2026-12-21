package edu.itc.library.loan;

import edu.itc.library.notification.NotificationService;
import edu.itc.library.reservation.ReservationRepository;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.mockito.stubbing.Answer;

import java.io.IOException;
import java.io.PrintWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Clock;
import java.time.Instant;
import java.time.ZoneOffset;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.withSettings;

class LoanServiceTracingTest {

    @Test
    void generatesMermaidSequenceDiagram() throws IOException {
        Path outPath = Path.of("target/generated-diagrams/borrow.mmd");
        Files.createDirectories(outPath.getParent());

        try (PrintWriter out = new PrintWriter(Files.newBufferedWriter(outPath))) {
            out.println("sequenceDiagram");

            MemberRepository members = tracingMock(MemberRepository.class, "MemberRepository", out);
            CopyRepository copies = tracingMock(CopyRepository.class, "CopyRepository", out);
            LoanRepository loans = tracingMock(LoanRepository.class, "LoanRepository", out);
            ReservationRepository reservations = tracingMock(ReservationRepository.class, "ReservationRepository", out);
            NotificationService notifications = tracingMock(NotificationService.class, "NotificationService", out);

            Member member = new Member(1L, "m1@itc.edu.kh", 5);
            Copy copy = new Copy("C-100", CopyStatus.AVAILABLE);
            when(members.findById(1L)).thenReturn(Optional.of(member));
            when(copies.findByBarcode("C-100")).thenReturn(Optional.of(copy));
            when(loans.save(any(Loan.class))).thenAnswer(inv -> inv.getArgument(0));
            when(reservations.findActiveByCopy(copy)).thenReturn(Optional.empty());

            Clock clock = Clock.fixed(Instant.parse("2026-09-25T10:00:00Z"), ZoneOffset.UTC);
            LoanService service = new LoanService(members, copies, loans, reservations, notifications, clock);

            out.println("  Test->>+LoanService: borrow(Long, List(1))");
            List<LoanDto> result = service.borrow(1L, List.of("C-100"));
            out.printf("  LoanService-->>-Test: %s%n", describe(result));

            assertThat(result).hasSize(1);
        }

        assertThat(Files.readString(outPath)).contains("sequenceDiagram", "LoanService->>+MemberRepository");
    }

    private static <T> T tracingMock(Class<T> type, String name, PrintWriter out) {
        Answer<Object> answer = inv -> {
            String args = Arrays.stream(inv.getArguments())
                    .map(LoanServiceTracingTest::describe)
                    .collect(Collectors.joining(", "));
            out.printf("  LoanService->>+%s: %s(%s)%n", name, inv.getMethod().getName(), args);
            Object ret = Mockito.RETURNS_DEFAULTS.answer(inv);
            out.printf("  %s-->>-LoanService: %s%n", name, describe(ret));
            return ret;
        };
        return Mockito.mock(type, withSettings().defaultAnswer(answer));
    }

    private static String describe(Object o) {
        if (o == null) return "void";
        if (o instanceof Optional<?> opt) {
            return opt.map(v -> "Optional[" + describe(v) + "]").orElse("empty");
        }
        if (o instanceof Collection<?> c) return "List(" + c.size() + ")";
        return o.getClass().getSimpleName();
    }
}
