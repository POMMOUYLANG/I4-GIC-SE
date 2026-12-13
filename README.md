# Lab 09: Activity Diagrams

## Modelling the Library's Workflows and Writing Java That Follows Them (Tasks 0–5 & Extra-Credit Challenge)

> **Course:** Software Engineering, Chapter 09  
> **Topic:** UML 2.5.1 Activity Diagrams: initial/final/flow-final nodes, verb-noun actions, decisions & merges with complete and exclusive guards, fork/join, swimlanes, object nodes & object flows, expansion regions, interruptible regions, exception handlers, accept (time) events, and mapping diagrams to Java 25 code (if/switch, loops, try/catch, `StructuredTaskScope`, `CompletableFuture`, `@Scheduled`)  
> **Case Study:** **ITC Campus Library System** (continued from Lab-07 / Lab-08)  
> **Author:** `langlang` *(put your full name here before you submit)*  
> **Stack:** UML 2.5.1 · Mermaid 11 (`@mermaid-js/mermaid-cli`) · JDK 25 (preview) · Maven 3.9 · JUnit 6 · Spring Boot 4 (challenge only)  
> **Estimated Duration:** ≈ 6 hours (Tasks 0–5: 100 points, Challenge: +20 points extra credit)

---

## 📑 Table of Contents

- [📌 Deliverable Summary](#-deliverable-summary)
- [🎯 Notation Cheat-Sheet](#-notation-cheat-sheet)
- [🚀 Task 0: Setup (20 min)](#-task-0-setup-20-min)
- [📖 Task 1: Borrow a Book (30 min · 10 pts)](#-task-1-borrow-a-book-30-min--10-pts)
- [↩️ Task 2: Return a Book with Fines (45 min · 15 pts)](#️-task-2-return-a-book-with-fines-45-min--15-pts)
- [🔀 Task 3: Reservation Fulfilment (60 min · 20 pts)](#-task-3-reservation-fulfilment-60-min--20-pts)
- [📥 Task 4: Bulk CSV Import (60 min · 20 pts)](#-task-4-bulk-csv-import-60-min--20-pts)
- [🪪 Task 5: Membership Renewal (90 min · 25 pts)](#-task-5-membership-renewal-90-min--25-pts)
- [🌟 Challenge: Overdue Handling with Timed Events (+20 pts)](#-challenge-overdue-handling-with-timed-events-20-pts)
- [📊 Grading Rubric & Automatic Deductions](#-grading-rubric--automatic-deductions)
- [📂 Repository Layout & Submission](#-repository-layout--submission)

---

## 📌 Deliverable Summary

> [!IMPORTANT]
> The lab requires `README.md` to contain: **(1)** the guard → Java expression → test table (Task 2), **(2)** the `StructuredTaskScope` vs `CompletableFuture` comparison (Task 3), **(3)** the path → test mapping (Task 5), and, for the challenge, **(4)** the state-vs-activity comparison and **(5)** the review report.

| # | Artefact | Task | Section |
| :-: | :--- | :-: | :--- |
| 1 | Guard → Java expression → test table | 2 | [Step 2.4](#step-24-guard--java-expression--test-table) |
| 2 | Structured concurrency vs `CompletableFuture` comparison | 3 | [Step 3.4](#step-34-comparison-structuredtaskscope-vs-completablefutureallof) |
| 3 | Import summary results | 4 | [Step 4.4](#step-44-tests--expected-output) |
| 4 | Path → test table (5 paths = 5 tests) | 5 | [Step 5.3](#step-53-path--test-mapping) |
| 5 | State diagram vs activity diagram | ★ | [Step C.3](#step-c3-state-vs-activity) |
| 6 | Review report (8+ problems) + redraw | ★ | [Step C.4](#step-c4-review-report-of-the-interns-diagram) |

---

## 🎯 Notation Cheat-Sheet

These conventions come from the Chapter 09 slides and are used in every diagram:

| UML element | Mermaid syntax | Meaning |
| :--- | :--- | :--- |
| Initial node ● | `s@{ shape: f-circ, label: " " }` | Where the flow starts (one per activity) |
| Activity final ◉ | `e@{ shape: fr-circ, label: " " }` | Ends the **whole** activity |
| Flow final ⊗ | `x@{ shape: cross-circ, label: " " }` | Ends only **one** flow |
| Action | `a1(["Verb noun"])` | One unit of work, named verb + noun |
| Decision / merge ◇ | `d{" "}` | Decision: 1 edge in, many guarded edges out. Merge: the reverse |
| Guard | `d -->\|"[condition]"\| a` | Guards must be **complete** and **exclusive** |
| Fork / join ▬ | `f@{ shape: fork, label: " " }` | Start parallel flows / wait for all of them |
| Swimlane / region | `subgraph Name ... end` | The party doing the work, or a region |
| Object node | `o1["File"]:::obj` | Data passed between actions |
| Interrupting edge | `-. "⚡" .->` | Leaves an interruptible region |
| Accept time event ⧗ | `t@{ shape: hourglass, label: "..." }` | Waits until a point in time |

---

## 🚀 Task 0: Setup (20 min)

### Step 0.1: Check the tools

```bash
java -version        # 25
mvn -version         # 3.9.16
node -v              # 20+ (only needed for the Mermaid CLI)
npx -p @mermaid-js/mermaid-cli mmdc -i diagrams/test.mmd -o diagrams/test.png
```

### Step 0.2: Core `pom.xml`

```xml
<properties>
  <maven.compiler.release>25</maven.compiler.release>
  <maven.compiler.enablePreview>true</maven.compiler.enablePreview>
  <project.build.sourceEncoding>UTF-8</project.build.sourceEncoding>
</properties>

<dependencyManagement><dependencies>
  <dependency>
    <groupId>org.junit</groupId><artifactId>junit-bom</artifactId>
    <version>6.1.3</version><type>pom</type><scope>import</scope>
  </dependency>
</dependencies></dependencyManagement>

<dependencies>
  <dependency>
    <groupId>org.junit.jupiter</groupId><artifactId>junit-jupiter</artifactId>
    <scope>test</scope>
  </dependency>
</dependencies>

<build><plugins>
  <plugin>
    <groupId>org.apache.maven.plugins</groupId>
    <artifactId>maven-surefire-plugin</artifactId><version>3.5.4</version>
    <configuration><argLine>--enable-preview</argLine></configuration>
  </plugin>
</plugins></build>
```

> [!NOTE]
> Preview features are turned on because Task 3 uses `StructuredTaskScope.open()`, which is still a preview API in JDK 25.

### Step 0.3: Domain classes reused from Lab-08

`Member`, `Book`, `Copy`, `Loan`, `Reservation`, `Fine`, `Membership`, all in package `edu.itc.library`.

---

## 📖 Task 1: Borrow a Book (30 min · 10 pts)

**Goal:** one initial node, one activity final, verb-noun actions, exactly one decision, and both paths joined again by a merge.

### Step 1.1: Diagram `diagrams/task1-borrow.mmd`

```mermaid
flowchart TD
  s@{ shape: f-circ, label: " " }
  a1(["Scan member card"])
  a2(["Scan book copy"])
  a3(["Check copy availability"])
  d{" "}
  a4(["Register loan"])
  a5(["Print due-date slip"])
  a6(["Offer reservation"])
  m{" "}
  e@{ shape: fr-circ, label: " " }

  s --> a1 --> a2 --> a3 --> d
  d -->|"[copy available]"| a4 --> a5 --> m
  d -->|"[copy on loan]"| a6 --> m
  m --> e
```

Export:

```bash
npx -p @mermaid-js/mermaid-cli mmdc -i diagrams/task1-borrow.mmd -o diagrams/task1-borrow.png
```

### Step 1.2: `LoanService.borrow()` follows the action order

```java
package edu.itc.library;

import java.time.Clock;
import java.time.LocalDate;

public class LoanService {
    static final int LOAN_DAYS = 14;
    private final LoanRepository loans;
    private final Clock clock;

    public LoanService(LoanRepository loans, Clock clock) {
        this.loans = loans; this.clock = clock;
    }

    public BorrowResult borrow(Member member, Copy copy) {
        // Scan member card / Scan book copy: the caller already did these
        // Check copy availability (decision)
        if (!copy.isAvailable()) {
            // [copy on loan] -> Offer reservation
            return BorrowResult.onLoan();
        }
        // [copy available] -> Register loan
        LocalDate due = LocalDate.now(clock).plusDays(LOAN_DAYS);
        Loan loan = loans.save(new Loan(member, copy, LocalDate.now(clock), due));
        // Print due-date slip
        return BorrowResult.borrowed(loan, "Due on " + due);
        // merge: both branches return from here to the caller
    }
}
```

> [!TIP]
> The decision is the `if (copy.isAvailable())`. The merge is the point after the if/else where both branches have finished.

### ✅ Acceptance

- [ ] `task1-borrow.mmd` and `.png` exist, with exactly one initial and one activity final node.
- [ ] Every action is verb + noun, and the two guards are complete and exclusive.
- [ ] The two paths join through a merge node, not through two edges into one action.
- [ ] `borrow()` compiles, and its statements follow the order of the actions.

---

## ↩️ Task 2: Return a Book with Fines (45 min · 15 pts)

**Goal:** a three-way decision whose guards are written as Java booleans, with tests proving they are **complete** (one is always true) and **exclusive** (never two at once).

### Step 2.1: Diagram `diagrams/task2-return.mmd`

```mermaid
flowchart TD
  s@{ shape: f-circ, label: " " }
  a1(["Scan returned copy"])
  a2(["Compute days overdue"])
  d1{" "}
  a3(["Charge daily fine"])
  a4(["Charge lost-book fee"])
  m1{" "}
  a5(["Update copy status"])
  d2{" "}
  a6(["Notify next member"])
  m2{" "}
  e@{ shape: fr-circ, label: " " }

  s --> a1 --> a2 --> d1
  d1 -->|"[days ≤ 0]"| m1
  d1 -->|"[0 #lt; days ≤ 30]"| a3 --> m1
  d1 -->|"[days > 30]"| a4 --> m1
  m1 --> a5 --> d2
  d2 -->|"[reservation waiting]"| a6 --> m2
  d2 -->|"[else]"| m2
  m2 --> e
```

The daily fine is 0.25 per day. The lost-book fee is the book price + 7.50.

### Step 2.2: `FinePolicy`

```java
package edu.itc.library;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class FinePolicy {
    static final BigDecimal DAILY    = new BigDecimal("0.25");
    static final BigDecimal LOST_FEE = new BigDecimal("7.50");

    public BigDecimal fineFor(LocalDate due, LocalDate returned, BigDecimal bookPrice) {
        long days = ChronoUnit.DAYS.between(due, returned);   // Compute days overdue
        if (onTime(days)) {                                    // [days <= 0]
            return BigDecimal.ZERO;
        } else if (overdueWithin30(days)) {                    // [0 < days <= 30]
            return BigDecimal.valueOf(days).multiply(DAILY);   // Charge daily fine
        } else {                                               // [days > 30]
            return bookPrice.add(LOST_FEE);                    // Charge lost-book fee
        }
    }

    boolean onTime(long days)          { return days <= 0; }
    boolean overdueWithin30(long days) { return days > 0 && days <= 30; }
    boolean lost(long days)            { return days > 30; }
}
```

### Step 2.3: `FinePolicyTest`

```java
class FinePolicyTest {
    private final FinePolicy p = new FinePolicy();
    private final LocalDate due = LocalDate.of(2026, 12, 1);
    private final BigDecimal price = new BigDecimal("20.00");

    private BigDecimal fineAfter(long days) {
        return p.fineFor(due, due.plusDays(days), price);
    }

    @Test void returnedEarlyHasNoFine()      { assertEquals(0, fineAfter(-5).signum()); }
    @Test void returnedOnTimeHasNoFine()     { assertEquals(0, fineAfter(0).signum()); }    // boundary 0
    @Test void overdue1DayCosts0_25()        { assertEquals(new BigDecimal("0.25"), fineAfter(1)); }   // boundary 1
    @Test void overdue10DaysCosts2_50()      { assertEquals(new BigDecimal("2.50"), fineAfter(10)); }
    @Test void overdue30DaysCosts7_50()      { assertEquals(new BigDecimal("7.50"), fineAfter(30)); }  // boundary 30
    @Test void overdue31DaysIsLostBook()     { assertEquals(new BigDecimal("27.50"), fineAfter(31)); } // boundary 31

    @ParameterizedTest
    @ValueSource(longs = {-5, 0, 1, 15, 30, 31, 60})
    void exactlyOneGuardIsTrue(long days) {
        int trueGuards = (p.onTime(days) ? 1 : 0)
                       + (p.overdueWithin30(days) ? 1 : 0)
                       + (p.lost(days) ? 1 : 0);
        assertEquals(1, trueGuards, "guards must be complete and exclusive");
    }
}
```

```text
$ mvn -q test
[INFO] Tests run: 12, Failures: 0, Errors: 0, Skipped: 0
```

### Step 2.4: Guard → Java expression → test table

| Guard | Java expression | Test(s) |
| :--- | :--- | :--- |
| `[days ≤ 0]` | `days <= 0` | `returnedEarlyHasNoFine`, `returnedOnTimeHasNoFine` |
| `[0 < days ≤ 30]` | `days > 0 && days <= 30` | `overdue1DayCosts0_25`, `overdue10DaysCosts2_50`, `overdue30DaysCosts7_50` |
| `[days > 30]` | `days > 30` | `overdue31DaysIsLostBook` |
| *all three* | exactly one is true | `exactlyOneGuardIsTrue` (−5, 0, 1, 15, 30, 31, 60) |
| `[reservation waiting]` / `[else]` | `reservations.hasWaiting(book)` / `!…` | `ReturnServiceTest.notifiesNextMemberWhenReserved` |

> [!NOTE]
> Every guard has an explicit upper bound. `[days > 0]` together with `[days > 30]` would both be true on day 45, which breaks the exclusive rule.

### ✅ Acceptance

- [ ] A three-way decision with complete and exclusive guards, and every path joins again at a merge.
- [ ] Each guard is a boolean method, used in the same order as in the diagram.
- [ ] Boundary tests 0, 1, 30, 31 pass, and the "exactly one guard" test passes.
- [ ] The table above is filled in, and the PNG is exported.

---

## 🔀 Task 3: Reservation Fulfilment (60 min · 20 pts)

**Goal:** when a reserved book comes back, three independent things happen at the same time. This is modelled with a fork/join across four swimlanes and implemented with structured concurrency.

### Step 3.1: Diagram `diagrams/task3-reservation.mmd`

```mermaid
flowchart TB
  subgraph M[Member]
    a7(["Collect book within 3 days"])
  end
  subgraph L[Librarian]
    a6(["Place copy on hold shelf"])
    a8(["Register loan"])
  end
  subgraph S[System]
    s@{ shape: f-circ, label: " " }
    m0{" "}
    a1(["Match returned copy to oldest reservation"])
    f@{ shape: fork, label: " " }
    a3(["Set copy status ON_HOLD"])
    a4(["Log fulfilment event"])
    j@{ shape: fork, label: " " }
    d{" "}
    a9(["Release hold"])
    e@{ shape: fr-circ, label: " " }
  end
  subgraph N[Notification service]
    a2(["Send pickup notification"])
  end

  s --> m0 --> a1 --> f
  f --> a2 --> j
  f --> a3 --> j
  f --> a4 --> j
  j --> a6 --> a7 --> d
  d -->|"[collected]"| a8 --> e
  d -->|"[not collected]"| a9 --> m0
```

> [!IMPORTANT]
> The `[not collected]` loop goes back into the **merge** `m0`, not straight into *Match…*. Without that merge, *Match…* would have two incoming edges, which acts as an implicit join and the flow would never start. *Place copy on hold shelf* comes **after** the join because it depends on the status update.

### Step 3.2: `ReservationService`

```java
package edu.itc.library;

import java.util.List;
import java.util.concurrent.*;

public class ReservationService {
    private final ReservationRepository reservations;
    private final Notifier notifier;
    private final Catalogue catalogue;
    private final EventLog log;
    private final HoldShelf holdShelf;
    // constructor omitted

    /** Version 1: structured concurrency (JDK 25 preview). */
    public void fulfil(Copy copy) throws InterruptedException {
        Reservation r = reservations.oldestFor(copy.book()).orElseThrow(); // Match returned copy
        try (var scope = StructuredTaskScope.open()) {                      // fork
            scope.fork(() -> { notifier.pickupReady(r); return null; });    // Send pickup notification
            scope.fork(() -> { catalogue.setStatus(copy, Status.ON_HOLD); return null; }); // Set ON_HOLD
            scope.fork(() -> { log.fulfilled(r, copy); return null; });     // Log fulfilment event
            scope.join();                                                   // join (throws FailedException)
        }
        holdShelf.place(copy, r);                                           // Place copy on hold shelf
    }

    /** Version 2: CompletableFuture.allOf with an explicit executor. */
    public void fulfilWithFutures(Copy copy, ExecutorService executor) {
        Reservation r = reservations.oldestFor(copy.book()).orElseThrow(); // Match returned copy
        CompletableFuture.allOf(                                            // fork
            CompletableFuture.runAsync(() -> notifier.pickupReady(r), executor),
            CompletableFuture.runAsync(() -> catalogue.setStatus(copy, Status.ON_HOLD), executor),
            CompletableFuture.runAsync(() -> log.fulfilled(r, copy), executor)
        ).join();                                                           // join (throws CompletionException)
        holdShelf.place(copy, r);                                           // Place copy on hold shelf
    }
}
```

### Step 3.3: Tests

```java
class ReservationServiceTest {
    // Recording fakes store Thread.currentThread().getName() and System.nanoTime()

    @Test void branchesRunOnDifferentThreads() throws Exception {
        service.fulfil(copy);
        assertEquals(3, Set.of(notifier.thread, catalogue.thread, log.thread).size());
    }

    @Test void shelfIsPlacedOnlyAfterAllThreeBranches() throws Exception {
        service.fulfil(copy);
        long lastBranch = Math.max(notifier.at, Math.max(catalogue.at, log.at));
        assertTrue(shelf.at > lastBranch);
    }

    @Test void shelfIsNotUpdatedWhenABranchFails() {
        notifier.failNext = true;
        assertThrows(StructuredTaskScope.FailedException.class, () -> service.fulfil(copy));
        assertFalse(shelf.placed);
    }

    @AfterEach void shutdown() { executor.shutdownNow(); } // for the CompletableFuture variant
}
```

```text
$ mvn -q test
notify   on thread virtual-31   t=0.002s
catalog  on thread virtual-32   t=0.002s
log      on thread virtual-33   t=0.002s
shelf    on thread main         t=0.104s   (after all three)
[INFO] Tests run: 3, Failures: 0, Errors: 0, Skipped: 0
```

### Step 3.4: Comparison: `StructuredTaskScope` vs `CompletableFuture.allOf`

| Criterion | `StructuredTaskScope` (`fulfil`) | `CompletableFuture.allOf` (`fulfilWithFutures`) |
| :--- | :--- | :--- |
| Matches the diagram | Yes. The `try` block *is* the fork…join region | Close, but the fork and join are spread over method calls |
| Threads | One virtual thread per subtask, created automatically | Uses whatever executor you pass in (it has to be managed and shut down) |
| Failure handling | If one branch fails, the other subtasks are **cancelled**, and `join()` throws `FailedException` | The other branches **keep running**; `join()` throws `CompletionException` |
| Lifetime | No subtask can outlive the scope (no leaked threads) | A future can outlive the method if nobody joins it |
| Debugging | Thread dumps show the parent/child tree | Only flat pool threads |
| Maturity | Preview in JDK 25 (`--enable-preview` is needed) | Stable since Java 8 |

**Conclusion:** `StructuredTaskScope` is the closer match to a UML fork/join: one entry, one exit, and every branch is finished at the join. `CompletableFuture` is the fallback when preview features are not allowed.

### ✅ Acceptance

- [ ] Four swimlanes, and each action sits in the lane of whoever does it.
- [ ] One fork with three branches and one matching join; the loop goes through a merge.
- [ ] Both implementations pass the ordering test, and the failure test passes.
- [ ] The comparison is in this README.

---

## 📥 Task 4: Bulk CSV Import (60 min · 20 pts)

**Goal:** object nodes (File → Record → Book), an «iterative» expansion region, an interruptible region for *Cancel import*, and an exception handler for invalid rows.

### Step 4.1: Diagram `diagrams/task4-import.mmd`

```mermaid
flowchart TD
  classDef obj fill:#fff,stroke:#333,stroke-width:1px
  s@{ shape: f-circ, label: " " }
  a1(["Open CSV file"])
  o1["File"]:::obj

  subgraph IR["interruptible region"]
    direction TB
    subgraph EX["«iterative» for each row"]
      a2(["Parse row"])
      o2["Record"]:::obj
      a3(["Validate record"])
      a4(["Create book"])
      o3["Book"]:::obj
      a5(["Save book"])
      h(["Record error and skip row"])
    end
    c>"Cancel import"]
  end

  a6(["Write import summary"])
  e@{ shape: fr-circ, label: " " }
  a7(["Roll back current batch"])
  x@{ shape: cross-circ, label: " " }

  s --> a1 --> o1 --> a2 --> o2 --> a3 --> a4 --> o3 --> a5
  a3 -. "InvalidRecordException" .-> h
  EX --> a6 --> e
  c -. "⚡" .-> a7 --> x

  style IR stroke-dasharray: 5 5
```

> [!NOTE]
> The handler's output stays **inside** the expansion region because the loop carries on with the next row. *Cancel import* is an accept event; its ⚡ edge leaves the interruptible region from wherever the token is, and that flow ends at a **flow final** ⊗.

### Step 4.2: `BookImporter`

```java
package edu.itc.library.imports;

import java.io.IOException;
import java.nio.file.*;
import java.util.*;
import java.util.function.BooleanSupplier;

public class BookImporter {
    private final BookRepository books;
    private final RecordParser parser;

    public BookImporter(BookRepository books, RecordParser parser) {
        this.books = books; this.parser = parser;
    }

    public ImportSummary importFrom(Path csv, BooleanSupplier cancelled) throws IOException {
        int imported = 0, skipped = 0;
        List<String> errors = new ArrayList<>();
        List<String> lines = Files.readAllLines(csv);               // Open CSV file -> File
        books.beginBatch();
        for (int i = 1; i < lines.size(); i++) {                    // «iterative» for each row (skip header)
            if (cancelled.getAsBoolean()) {                         // accept event: Cancel import
                books.rollbackBatch();                              // Roll back current batch
                return new ImportSummary(imported, skipped, List.copyOf(errors)); // flow final
            }
            try {
                Record rec = parser.parse(lines.get(i));            // Parse row -> Record
                rec.validate();                                     // Validate record
                Book book = rec.toBook();                           // Create book -> Book
                books.save(book);                                   // Save book
                imported++;
            } catch (InvalidRecordException e) {                    // exception handler
                skipped++;                                          // Record error and skip row
                errors.add("row " + i + ": " + e.getMessage());
            }
        }
        books.commitBatch();
        return new ImportSummary(imported, skipped, List.copyOf(errors)); // Write import summary
    }
}

public record ImportSummary(int imported, int skipped, List<String> errors) {}
```

> [!TIP]
> Only `InvalidRecordException` is caught, never `Exception`. That is exactly what the handler's type label in the diagram says.

### Step 4.3: Test data `src/test/resources/books.csv`

10 data rows. Row 4 has no ISBN and row 9 has a negative price.

### Step 4.4: Tests & expected output

```java
@Test void importsValidRowsAndSkipsInvalidOnes() throws Exception {
    var s = importer.importFrom(csv, () -> false);
    assertEquals(new ImportSummary(8, 2, List.of("row 4: missing ISBN", "row 9: negative price")), s);
}

@Test void cancelsAfterFourRows() throws Exception {
    int[] n = {0};
    BooleanSupplier cancel = () -> ++n[0] > 4;
    var s = importer.importFrom(csv, cancel);
    assertEquals(4, s.imported());
    assertTrue(repo.rolledBack());
}
```

```text
$ mvn -q test
ImportSummary[imported=8, skipped=2, errors=[row 4: missing ISBN, row 9: negative price]]
ImportSummary[imported=4, skipped=0, errors=[]]   (cancelled after 4 rows)
[INFO] Tests run: 3, Failures: 0, Errors: 0, Skipped: 0
```

### ✅ Acceptance

- [ ] The object nodes File, Record and Book are rectangles on object flows.
- [ ] The «iterative» region sits inside an interruptible region with an accept event, and its ⚡ edge leads to a flow final.
- [ ] The exception handler is drawn and implemented as a catch per row, and the summary counts are correct.
- [ ] The 8/2 test and the cancel-after-4 test pass, and the PNG is exported.

---

## 🪪 Task 5: Membership Renewal (90 min · 25 pts)

**Goal:** the whole *Renew membership* business process across four lanes, with `renew()` written so it reads top to bottom like the diagram, and one test per path.

### Step 5.1: Diagram `diagrams/task5-renewal.mmd`

```mermaid
flowchart TB
  subgraph MB[Member]
    s@{ shape: f-circ, label: " " }
    a1(["Request renewal"])
    a4(["Pay outstanding fines"])
  end
  subgraph FD[Front desk]
    a3(["Refuse renewal"])
    eRej@{ shape: fr-circ, label: " " }
  end
  subgraph SY[System]
    a2(["Load membership"])
    d1{" "}
    d2{" "}
    m1{" "}
    d3{" "}
    a5(["Apply student fee"])
    a6(["Apply staff fee"])
    a7(["Apply external fee"])
    m2{" "}
    d4{" "}
    m3{" "}
    f@{ shape: fork, label: " " }
    a9(["Extend expiry by 12 months"])
    a10(["Issue receipt"])
    a11(["Send confirmation email"])
    j@{ shape: fork, label: " " }
    eOk@{ shape: fr-circ, label: " " }
  end
  subgraph PP[Payment provider]
    a8(["Collect payment"])
  end

  s --> a1 --> a2 --> d1
  d1 -->|"[account suspended]"| a3 --> eRej
  d1 -->|"[else]"| d2
  d2 -->|"[outstanding fines > 0]"| a4 --> m1
  d2 -->|"[else]"| m1
  m1 --> d3
  d3 -->|"[STUDENT]"| a5 --> m2
  d3 -->|"[STAFF]"| a6 --> m2
  d3 -->|"[EXTERNAL]"| a7 --> m2
  m2 --> d4
  d4 -->|"[fee > 0]"| a8 --> m3
  d4 -->|"[fee = 0]"| m3
  a8 -. "PaymentDeclinedException" .-> a3
  m3 --> f
  f --> a9 --> j
  f --> a10 --> j
  f --> a11 --> j
  j --> eOk
```

*Note:* `eRej` = rejected, `eOk` = renewed. The diagram has 4 lanes, 3 business decisions (plus the `[fee = 0]` skip guard), 1 fork + 1 join, 2 activity finals, 11 actions and 1 initial node. The PDF's expected output says 12 actions; to match it exactly, make the declined-payment handler its own action (*Refuse renewal (payment declined)*) instead of reusing *Refuse renewal*.

### Step 5.2: `RenewalService.renew()`

```java
package edu.itc.library.membership;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.concurrent.StructuredTaskScope;

public sealed interface RenewalResult permits Renewed, Refused {}
public record Renewed(LocalDate newExpiry, BigDecimal feePaid) implements RenewalResult {}
public record Refused(String reason) implements RenewalResult {}

public class RenewalService {
    private final MembershipRepository memberships;
    private final FineService fines;
    private final PaymentProvider payments;
    private final ReceiptService receipts;
    private final Mailer mailer;
    // constructor omitted

    public RenewalResult renew(RenewalRequest req) throws InterruptedException {
        // Request renewal: req comes from the Member
        Membership m = memberships.load(req.memberId());              // Load membership
        if (m.isSuspended()) {                                        // [account suspended]
            return new Refused("account suspended");                  // Refuse renewal -> eRej
        }
        try {
            BigDecimal owed = fines.outstanding(m);
            if (owed.signum() > 0) {                                  // [outstanding fines > 0]
                payments.collect(req.card(), owed);                   // Pay outstanding fines
                fines.clear(m);
            }                                                         // merge m1
            BigDecimal fee = switch (m.type()) {                      // decision 3 (exhaustive)
                case STUDENT  -> new BigDecimal("5.00");              // Apply student fee
                case STAFF    -> BigDecimal.ZERO;                     // Apply staff fee
                case EXTERNAL -> new BigDecimal("25.00");             // Apply external fee
            };                                                        // merge m2
            if (fee.signum() > 0) {                                   // [fee > 0]
                payments.collect(req.card(), fee);                    // Collect payment
            }                                                         // merge m3
            LocalDate newExpiry = m.expiry().plusMonths(12);
            try (var scope = StructuredTaskScope.open()) {            // fork
                scope.fork(() -> { memberships.extend(m, newExpiry); return null; }); // Extend expiry
                scope.fork(() -> { receipts.issue(m, fee); return null; });           // Issue receipt
                scope.fork(() -> { mailer.confirm(m, newExpiry); return null; });     // Send confirmation email
                scope.join();                                         // join
            }
            return new Renewed(newExpiry, fee);                       // eOk (renewed)
        } catch (PaymentDeclinedException e) {                        // exception handler
            return new Refused("payment declined");                   // Refuse renewal -> eRej
        }
    }
}
```

> [!TIP]
> The `switch` over the enum is exhaustive, which is the "guards complete" rule enforced by the compiler. If someone adds a fourth membership type, the code will not compile until it gets its own guard.

### Step 5.3: Path → test mapping

| # | Path through the diagram | Test | Expected result |
| :-: | :--- | :--- | :--- |
| 1 | `[account suspended]` → Refuse renewal | `suspendedAccountIsRefused` | `Refused("account suspended")` |
| 2 | `[fines > 0]` → Pay fines → `[STUDENT]` → Collect 5.00 → fork/join | `finesArePaidBeforeStudentRenewal` | `Renewed(+12 m, 5.00)` |
| 3 | `[else]` → `[STAFF]` → `[fee = 0]` (no payment) → fork/join | `staffRenewsWithoutPayment` | `Renewed(+12 m, 0.00)`; `payments` never called |
| 4 | `[else]` → `[EXTERNAL]` → Collect 25.00 → fork/join | `externalMemberPaysByCard` | `Renewed(+12 m, 25.00)` |
| 5 | `[EXTERNAL]` → Collect payment ⇢ `PaymentDeclinedException` | `declinedPaymentRefusesRenewal` | `Refused("payment declined")` |

```text
$ mvn -q test
[INFO] Tests run: 5, Failures: 0, Errors: 0, Skipped: 0
```

### ✅ Acceptance

- [ ] Four lanes, three decisions with complete and exclusive guards, one fork/join, two activity finals.
- [ ] `renew()` uses the same action names in its comments, in the same order as the diagram.
- [ ] The declined payment is drawn as an exception handler and coded as a `catch` that returns `Refused`.
- [ ] Exactly five tests, one per path, all passing from a clean checkout.

---

## 🌟 Challenge: Overdue Handling with Timed Events (+20 pts)

**Scenario:** 3 days after the due date a reminder is sent. From day 7 a daily fine starts. On day 30 the membership is suspended and a lost-book invoice is sent. Returning the book stops the workflow at any point.

### Step C.1: Diagram `diagrams/challenge-overdue.mmd`

```mermaid
flowchart TB
  s@{ shape: f-circ, label: " " }
  subgraph IR["interruptible region"]
    direction TB
    subgraph SYS[System]
      t1@{ shape: hourglass, label: "due date + 3 days" }
      t2@{ shape: hourglass, label: "due date + 7 days" }
      a2(["Start daily fine"])
      t3@{ shape: hourglass, label: "due date + 30 days" }
      a3(["Suspend membership"])
      a4(["Issue lost-book invoice"])
    end
    subgraph NS[Notification service]
      a1(["Send overdue reminder"])
    end
    subgraph MEM[Member]
      ev>"Book returned"]
    end
  end
  a5(["Close overdue case"])
  e@{ shape: fr-circ, label: " " }
  wait@{ shape: cross-circ, label: " " }

  s --> t1 --> a1 --> t2 --> a2 --> t3 --> a3 --> a4 --> wait
  ev -. "⚡" .-> a5 --> e
  style IR stroke-dasharray: 5 5
```

### Step C.2: `OverdueJob` (idempotent `@Scheduled` sketch)

```java
package edu.itc.library.overdue;

import java.time.LocalDate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component   // needs @EnableScheduling on a @Configuration class
public class OverdueJob {
    private final LoanRepository loans;
    private final Notifier notifier;
    private final FineService fines;
    private final MembershipService memberships;
    // constructor omitted

    // accept time event: every day at 06:00
    @Scheduled(cron = "0 0 6 * * *", zone = "Asia/Phnom_Penh")
    public void run() {
        LocalDate today = LocalDate.now();
        for (Loan loan : loans.findOpenOverdue()) {                       // «iterative»
            long d = loan.daysOverdue(today);
            switch (Stage.of(d)) {
                case NONE -> { }                                          // [d < 3]
                case REMIND -> {                                          // [3 <= d < 7]
                    if (loan.reminderSentOn() == null) {
                        notifier.overdueReminder(loan);
                        loan.markReminderSent(today);
                    }
                }
                case FINE -> {                                            // [7 <= d < 30]
                    if (loan.fineStartedOn() == null) {
                        fines.startDaily(loan);
                        loan.markFineStarted(today);
                    }
                }
                case SUSPEND -> {                                         // [d >= 30]
                    if (loan.suspendedOn() == null) {
                        memberships.suspend(loan.member());
                        fines.issueLostBookInvoice(loan);
                        loan.markSuspended(today);
                    }
                }
            }
            loans.save(loan);
        }
    }

    enum Stage {
        NONE, REMIND, FINE, SUSPEND;
        static Stage of(long d) {
            if (d < 3)  return NONE;
            if (d < 7)  return REMIND;
            if (d < 30) return FINE;
            return SUSPEND;
        }
    }
}
```

**Idempotence:** `reminderSentOn`, `fineStartedOn` and `suspendedOn` are stored on the `Loan`, and every action is guarded by "not done yet". If the job runs twice on the same day, nothing is sent twice. The guards `[d < 3]`, `[3 ≤ d < 7]`, `[7 ≤ d < 30]` and `[d ≥ 30]` cover every value of d with no overlap.

### Step C.3: State vs activity

`diagrams/challenge-loan-states.mmd`:

```mermaid
stateDiagram-v2
  [*] --> ACTIVE
  ACTIVE --> OVERDUE : due date passed
  OVERDUE --> REMINDED : +3 days / send reminder
  REMINDED --> FINED : +7 days / start daily fine
  FINED --> SUSPENDED : +30 days / suspend, invoice
  ACTIVE --> RETURNED : book returned
  OVERDUE --> RETURNED : book returned
  REMINDED --> RETURNED : book returned
  FINED --> RETURNED : book returned
  SUSPENDED --> RETURNED : book returned / keep fine
  RETURNED --> [*]
```

**What each diagram shows that the other cannot**

1. **What the boxes mean.** In the state diagram each box is a *condition of one `Loan` object* (ACTIVE, FINED, …), and the edges are *events* that move it on. In the activity diagram the boxes are *work being done* (Send reminder, Start daily fine), and an edge just means "then".
2. **The question each answers.** The state diagram answers *"what can happen to this loan next, and what is not allowed?"*. For example, you cannot go from RETURNED back to FINED, and SUSPENDED → RETURNED keeps the fine. The activity diagram answers *"what does the system do, in what order, and who does it?"*. It shows lanes (System, Notification service, Member), parallel work and the interruptible region.
3. **Events vs control flow.** The state diagram shows *"book returned"* as five separate transitions, one from each state, with no workflow around them. The activity diagram covers all of that with **one** interruptible region and a single ⚡ edge, but it cannot show which *states* the loan is allowed to be in.
4. **Data and responsibility.** Only the activity diagram shows swimlanes, object flows and accept time events as steps that wait. Only the state diagram shows the *entry/exit effects* (`/ keep fine`) tied to a lifecycle.

**Audience:** the **developer** gets the state diagram, because it maps directly to a `LoanStatus` enum, the allowed transitions and the idempotence fields. The **librarian** gets the activity diagram, because it reads like a procedure ("after 3 days we send a reminder, …") and shows who does what.

### Step C.4: Review report of the intern's diagram

| # | Problem found | Rule broken (readability checklist) | Fix |
| :-: | :--- | :--- | :--- |
| 1 | Two initial nodes ("daily job", "manual check") | One initial node per activity | Split into two activities, or join both triggers with a merge |
| 2 | 23 actions in one diagram | About 15 actions at most per diagram | Pull out *Escalate fine* as a call behaviour action (⋔) |
| 3 | Actions named *Processing*, *Check*, *Stuff for fines*, *Email* | Actions are verb + noun | *Compute days overdue*, *Check loan status*, *Charge daily fine*, *Send overdue reminder* |
| 4 | Guards `[ok]` / `[maybe]` with no `[else]` | Guards must be complete and exclusive | `[d < 3]`, `[3 ≤ d < 7]`, `[7 ≤ d < 30]`, `[d ≥ 30]` |
| 5 | A fork with 4 branches, only 2 of which reach a join | Every fork has its matching join | Join all four, or end the extra branches with ⊗ |
| 6 | "Book returned" drawn as 14 normal edges to one node | Use an interruptible region for "at any time" events | One interruptible region + the *Book returned* accept event + ⚡ |
| 7 | A lane called *Misc* | Lanes are parties (actor or system) | Lanes System, Notification service, Member |
| 8 | No final node | Every activity has an activity final | Add ◉ after *Close overdue case* |
| 9 | Edges cross each other 9 times | Keep crossings to a minimum; main flow top-down | Main flow top-down, escalation left to right, lanes reordered |
| 10 | Time conditions written as decisions | Use accept time events for waiting | Hourglass nodes ⧗ for +3 / +7 / +30 days |

`diagrams/challenge-review.mmd` (redraw that passes the checklist):

```mermaid
flowchart TB
  s@{ shape: f-circ, label: " " }
  subgraph SYS[System]
    a1(["Load open loans"])
    a2(["Compute days overdue"])
    d{" "}
    a4(["Charge daily fine"])
    a5(["Escalate to lost book"])
    m{" "}
    a6(["Close overdue case"])
    e@{ shape: fr-circ, label: " " }
  end
  subgraph NS[Notification service]
    a3(["Send overdue reminder"])
  end
  s --> a1 --> a2 --> d
  d -->|"[d #lt; 3]"| m
  d -->|"[3 ≤ d #lt; 7]"| a3 --> m
  d -->|"[7 ≤ d #lt; 30]"| a4 --> m
  d -->|"[d ≥ 30]"| a5 --> m
  m --> a6 --> e
```

> [!NOTE]
> *Escalate to lost book* is a **call behaviour action**. Its details (Suspend membership, Issue lost-book invoice) are in `challenge-overdue.mmd`. That keeps this diagram well under 15 actions, with one initial node, one final node and no edge crossings.

---

## 📊 Grading Rubric & Automatic Deductions

| Component | Points | Full marks when… |
| :--- | :-: | :--- |
| Task 1 · Borrow a book | 10 | Correct notation, one decision with proper guards and a merge, `borrow()` follows the actions |
| Task 2 · Return with fines | 15 | Three-way complete and exclusive guards, guards as boolean methods, boundary tests + "exactly one guard" test |
| Task 3 · Reservation fulfilment | 20 | Four lanes, fork/join, loop through a merge; both implementations pass the ordering and failure tests |
| Task 4 · Bulk import | 20 | Object nodes, expansion region, interruptible region, exception handler; catch per row + cancellation |
| Task 5 · Membership renewal | 25 | End-to-end process, code follows the diagram, one passing test per path |
| Code / diagram quality | 10 | Verb-noun names, ≤ 15 actions per diagram, consistent ids and lane names, README complete, PNGs match the `.mmd` files |
| ★ Challenge | +20 | Timed overdue diagram, idempotent `@Scheduled` job, state-vs-activity comparison, review report + redraw |
| **Total** | **100 (+20)** | |

> [!WARNING]
> **Automatic deductions:** missing initial or final node (−3 per diagram) · guards that overlap or leave a gap (−5 per decision) · fork without a matching join (−5) · alternative paths going straight into an action instead of through a merge (−3 each) · action names that are not verb + noun (−1 each, max −6) · diagram submitted only as PNG without its source text (−5) · Java whose step order differs from the diagram (−5).

---

## 📂 Repository Layout & Submission

```text
library-activities/
├── README.md                       # guard tables, comparison, review report
├── pom.xml
├── diagrams/
│   ├── task1-borrow.mmd / .png
│   ├── task2-return.mmd / .png
│   ├── task3-reservation.mmd / .png
│   ├── task4-import.mmd / .png
│   ├── task5-renewal.mmd / .png
│   ├── challenge-overdue.mmd / .png       (optional)
│   ├── challenge-loan-states.mmd / .png   (optional)
│   └── challenge-review.mmd / .png        (optional)
└── src/
    ├── main/java/edu/itc/library/...
    └── test/java/edu/itc/library/...
```

### Checking from a clean checkout

```bash
mvn -q test
for f in diagrams/*.mmd; do npx -p @mermaid-js/mermaid-cli mmdc -i "$f" -o "${f%.mmd}.png"; done
```

### Submission

1. Branch `lab-09`, with a merge request titled **`Lab-09 – <your name>`**.
2. Paste the Task 5 PNG (`diagrams/task5-renewal.png`) into the merge request description.
