package edu.itc.library;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.StructuredTaskScope;

public class ReservationService {
    private final ReservationRepository reservations;
    private final Notifier notifier;
    private final Catalogue catalogue;
    private final EventLog log;
    private final HoldShelf holdShelf;

    public ReservationService(
            ReservationRepository reservations,
            Notifier notifier,
            Catalogue catalogue,
            EventLog log,
            HoldShelf holdShelf) {
        this.reservations = reservations;
        this.notifier = notifier;
        this.catalogue = catalogue;
        this.log = log;
        this.holdShelf = holdShelf;
    }

    /** Version 1: structured concurrency (JDK 25 preview). */
    public void fulfil(Copy copy) throws InterruptedException {
        Reservation r = reservations.oldestFor(copy.title()).orElseThrow(); // Match returned copy
        try (var scope = StructuredTaskScope.open()) {                       // fork
            scope.fork(() -> { notifier.pickupReady(r); return null; });     // Send pickup notification
            scope.fork(() -> { catalogue.setStatus(copy, Status.ON_HOLD); return null; }); // Set ON_HOLD
            scope.fork(() -> { log.fulfilled(r, copy); return null; });      // Log fulfilment event
            scope.join();                                                    // join (throws FailedException)
        }
        holdShelf.place(copy, r);                                            // Place copy on hold shelf
    }

    /** Version 2: CompletableFuture.allOf with an explicit executor. */
    public void fulfilWithFutures(Copy copy, ExecutorService executor) {
        Reservation r = reservations.oldestFor(copy.title()).orElseThrow(); // Match returned copy
        CompletableFuture.allOf(                                             // fork
                CompletableFuture.runAsync(() -> notifier.pickupReady(r), executor),
                CompletableFuture.runAsync(() -> catalogue.setStatus(copy, Status.ON_HOLD), executor),
                CompletableFuture.runAsync(() -> log.fulfilled(r, copy), executor)
        ).join();                                                            // join (throws CompletionException)
        holdShelf.place(copy, r);                                            // Place copy on hold shelf
    }
}
