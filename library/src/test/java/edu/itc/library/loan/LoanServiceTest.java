package edu.itc.library.loan;

import edu.itc.library.notification.NotificationService;
import edu.itc.library.reservation.ReservationRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InOrder;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.Clock;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.inOrder;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class LoanServiceTest {
    @Mock MemberRepository members;
    @Mock CopyRepository copies;
    @Mock LoanRepository loans;
    @Mock ReservationRepository reservations;
    @Mock NotificationService notifications;
    Clock clock = Clock.fixed(Instant.parse("2026-09-25T10:00:00Z"), ZoneOffset.UTC);
    LoanService service;

    @BeforeEach
    void setUp() {
        service = new LoanService(members, copies, loans, reservations, notifications, clock);
    }

    @Test
    void borrowsInDiagramOrder() {
        Member member = member(1L, 0, 5);
        Copy copy = availableCopy("C-100");
        when(members.findById(1L)).thenReturn(Optional.of(member));
        when(copies.findByBarcode("C-100")).thenReturn(Optional.of(copy));
        when(loans.save(any(Loan.class))).thenAnswer(inv -> inv.getArgument(0));
        when(reservations.findActiveByCopy(copy)).thenReturn(Optional.empty());

        List<LoanDto> dtos = service.borrow(1L, List.of("C-100"));

        InOrder seq = inOrder(members, copies, loans, reservations, notifications);
        seq.verify(members).findById(1L);
        seq.verify(copies).findByBarcode("C-100");
        seq.verify(loans).save(any(Loan.class));
        seq.verify(reservations).findActiveByCopy(copy);
        seq.verifyNoMoreInteractions();
        assertThat(dtos).hasSize(1);
        assertThat(dtos.getFirst().dueDate()).isEqualTo(LocalDate.of(2026, 10, 9));
        assertThat(copy.isAvailable()).isFalse();
    }

    @Test
    void rejectsMemberOverLimit() {
        when(members.findById(1L)).thenReturn(Optional.of(member(1L, 5, 5)));

        assertThatThrownBy(() -> service.borrow(1L, List.of("C-100")))
                .isInstanceOf(LoanLimitExceededException.class);

        verify(members).findById(1L);
        verifyNoInteractions(copies, loans, reservations, notifications);
    }

    @Test
    void rejectsUnavailableCopy() {
        Member member = member(1L, 0, 5);
        Copy copy = borrowedCopy("C-100");
        when(members.findById(1L)).thenReturn(Optional.of(member));
        when(copies.findByBarcode("C-100")).thenReturn(Optional.of(copy));

        assertThatThrownBy(() -> service.borrow(1L, List.of("C-100")))
                .isInstanceOf(CopyNotAvailableException.class)
                .hasMessageContaining("C-100");

        InOrder seq = inOrder(members, copies);
        seq.verify(members).findById(1L);
        seq.verify(copies).findByBarcode("C-100");
        verifyNoInteractions(loans, reservations, notifications);
    }

    private static Member member(Long id, int active, int max) {
        Member m = new Member(id, "m" + id + "@itc.edu.kh", max);
        for (int i = 0; i < active; i++) m.addLoanForTest();
        return m;
    }

    private static Copy availableCopy(String barcode) { return new Copy(barcode, CopyStatus.AVAILABLE); }
    private static Copy borrowedCopy(String barcode)  { return new Copy(barcode, CopyStatus.BORROWED); }
}
