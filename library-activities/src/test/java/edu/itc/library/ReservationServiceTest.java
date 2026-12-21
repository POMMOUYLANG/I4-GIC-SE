package edu.itc.library;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.StructuredTaskScope;

import static org.junit.jupiter.api.Assertions.*;

class ReservationServiceTest {
    private final Member member = new Member("M1", "Sokha");
    private final Copy copy = new Copy("C1", "Clean Code", false);
    private final Reservation reservation = new Reservation("R1", member, "Clean Code", LocalDate.of(2026, 12, 1));

    private final FakeNotifier notifier = new FakeNotifier();
    private final FakeCatalogue catalogue = new FakeCatalogue();
    private final FakeEventLog log = new FakeEventLog();
    private final FakeHoldShelf shelf = new FakeHoldShelf();
    private final ExecutorService executor = Executors.newFixedThreadPool(3);

    private final ReservationService service = new ReservationService(
            title -> Optional.of(reservation),
            notifier,
            catalogue,
            log,
            shelf
    );

    @AfterEach
    void shutdown() {
        executor.shutdownNow();
    }

    @Test
    void branchesRunOnDifferentThreads() throws Exception {
        service.fulfil(copy);
        assertEquals(3, Set.of(notifier.thread, catalogue.thread, log.thread).size());
    }

    @Test
    void shelfIsPlacedOnlyAfterAllThreeBranches() throws Exception {
        service.fulfil(copy);
        long lastBranch = Math.max(notifier.at, Math.max(catalogue.at, log.at));
        assertTrue(shelf.at >= lastBranch);
    }

    @Test
    void shelfIsNotUpdatedWhenABranchFails() {
        notifier.failNext = true;
        assertThrows(StructuredTaskScope.FailedException.class, () -> service.fulfil(copy));
        assertFalse(shelf.placed);
    }

    @Test
    void futuresVariantRunsBranchesAndPlacesShelf() {
        service.fulfilWithFutures(copy, executor);
        assertEquals(3, Set.of(notifier.thread, catalogue.thread, log.thread).size());
        assertTrue(shelf.placed);
    }

    static class FakeNotifier implements Notifier {
        volatile String thread;
        volatile long at;
        volatile boolean failNext;

        @Override
        public void pickupReady(Reservation r) {
            if (failNext) throw new RuntimeException("SMTP down");
            thread = Thread.currentThread().toString();
            at = System.nanoTime();
        }
    }

    static class FakeCatalogue implements Catalogue {
        volatile String thread;
        volatile long at;

        @Override
        public void setStatus(Copy c, Status s) {
            thread = Thread.currentThread().toString();
            at = System.nanoTime();
        }
    }

    static class FakeEventLog implements EventLog {
        volatile String thread;
        volatile long at;

        @Override
        public void fulfilled(Reservation r, Copy c) {
            thread = Thread.currentThread().toString();
            at = System.nanoTime();
        }
    }

    static class FakeHoldShelf implements HoldShelf {
        volatile boolean placed;
        volatile long at;

        @Override
        public void place(Copy c, Reservation r) {
            placed = true;
            at = System.nanoTime();
        }
    }
}
