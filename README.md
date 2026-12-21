# Lab 10: Sequence Diagrams

## Modelling Borrow & Return as Interactions and Deriving the API, Code and Tests from the Messages (Tasks 0–5 & Extra-Credit Challenge)

> **Course:** Software Engineering, Chapter 10  
> **Topic:** UML 2.5.1 Sequence Diagrams: lifelines, activation bars, synchronous / asynchronous messages and replies, create & destroy messages, combined fragments (`alt`, `opt`, `loop`, `par`, `break`, `critical`, `neg`, `ref`), found messages, time constraints, ECB stereotypes, deriving REST endpoints and Java signatures from messages, Mockito `InOrder` verification, `ProblemDetail` error flows and consistency with the class diagram  
> **Case Study:** **ITC Campus Library System** (continued from Lab-07 / Lab-08 / Lab-09)  
> **Author:** `langlang` *(put your full name here before you submit)*  
> **Stack:** UML 2.5.1 · Mermaid 11 (`@mermaid-js/mermaid-cli`) · JDK 25 · Maven 3.9 · Spring Boot 4.1.1 · JUnit 6.1 · Mockito 5.23  
> **Estimated Duration:** ≈ 5 hours (Tasks 0–5: 100 points, Challenge: +20 points extra credit)

---

## 📑 Table of Contents

- [📌 Deliverable Summary](#-deliverable-summary)
- [🎯 Notation Cheat-Sheet](#-notation-cheat-sheet)
- [🚀 Task 0: Setup (15 min)](#-task-0-setup-15-min)
- [📖 Task 1: Borrow a Book, the Happy Path (30 min · 10 pts)](#-task-1-borrow-a-book-the-happy-path-30-min--10-pts)
- [🔀 Task 2: Fragments `alt`, `loop` and `opt` (40 min · 15 pts)](#-task-2-fragments-alt-loop-and-opt-40-min--15-pts)
- [↩️ Task 3: Async Messages, Object Creation and Callbacks (45 min · 20 pts)](#️-task-3-async-messages-object-creation-and-callbacks-45-min--20-pts)
- [🧱 Task 4: ECB Analysis and API Design (60 min · 20 pts)](#-task-4-ecb-analysis-and-api-design-60-min--20-pts)
- [🚨 Task 5: Error Flows and Consistency (60 min · 25 pts)](#-task-5-error-flows-and-consistency-60-min--25-pts)
- [🌟 Challenge: Reservations with Timed Expiry & Generated Diagrams (+20 pts)](#-challenge-reservations-with-timed-expiry--generated-diagrams-20-pts)
- [📊 Grading Rubric & Automatic Deductions](#-grading-rubric--automatic-deductions)
- [📂 Repository Layout & Submission](#-repository-layout--submission)

---

## 📌 Deliverable Summary

> [!IMPORTANT]
> For **every** diagram both the source text (`.mmd`) **and** a PNG export are committed. Every task ends with a commit and a tag `task-N` (`challenge` for the extra credit).

| # | Artefact | Task | Location |
| :-: | :--- | :-: | :--- |
| 1 | `sd BorrowBook` happy path | 1 | `diagrams/10-sequence/t1-borrow-happy.mmd` / `.png` |
| 2 | Borrow with `alt` / `loop` / `opt` | 2 | `diagrams/10-sequence/t2-borrow-fragments.mmd` / `.png` |
| 3 | Return with fine, async notice, webhook callback | 3 | `diagrams/10-sequence/t3-return-with-fine.mmd` / `.png` |
| 4 | ECB-stereotyped borrow | 4 | `diagrams/10-sequence/t4-borrow-ecb.mmd` / `.png` |
| 5 | REST API + Java signatures + error table | 4, 5 | `docs/api-10.md` |
| 6 | `LoanService.borrow` + 3 Mockito `InOrder` tests | 4 | `library/src/.../loan/` |
| 7 | Three error flows to `ProblemDetail` | 5 | `diagrams/10-sequence/t5-borrow-errors.mmd` / `.png` |
| 8 | Message ↔ class-diagram consistency table | 5 | `docs/consistency-10.md` |
| 9 | Reservation expiry, payment retries, generated diagram | ★ | `challenge-*.mmd`, `target/generated-diagrams/borrow.mmd` |

---

## 🎯 Notation Cheat-Sheet

These conventions come from the Chapter 10 slides and are used in every diagram below:

| UML element | Mermaid syntax | Meaning |
| :--- | :--- | :--- |
| Actor (stick figure) | `actor M as Member` | Human or external system outside the boundary |
| Lifeline | `participant LS as LoanService` | One object / role; declared in **first-use order** |
| Synchronous call | `A->>+B: op(args)` | Solid line, filled head; `+` opens B's activation bar |
| Reply | `B-->>-A: value` | Dashed line back **to the caller**; `-` closes the activation |
| Asynchronous message | `A-)B: op(args)` | Open arrow head, **no reply** |
| Self-call | `A->>A: op()` | Operation on an object the lifeline already holds |
| Create message | `create participant F as fine : Fine` + `A->>F: new Fine(..)` | Lifeline starts at the moment of creation |
| Destroy message | `destroy R` + `A-xR: expire()` | Lifeline ends with ✕ |
| Alternatives | `alt guard ... else guard ... end` | Exactly one operand runs; guards are boolean |
| Option | `opt guard ... end` | Runs zero or one time |
| Loop | `loop for each x in xs ... end` | Repeats the operand |
| Parallel | `par ... and ... end` | Operands interleave freely |
| Break | `break guard ... end` | Runs instead of the rest of the enclosing fragment |
| Critical region | `critical label ... option ... end` | Atomic: no interleaving |
| `ref` / `neg` / time constraint | `Note over A,B: ref: ...` | Mermaid has no native syntax, so a Note is used |

> [!TIP]
> Mermaid adds the square brackets around a guard itself: write `alt copy.isAvailable()`, **not** `alt [copy.isAvailable()]`. `+`/`-` must balance per participant, otherwise Mermaid reports *"inactive participant"*.

---

## 🚀 Task 0: Setup (15 min)

### Step 0.1: Check the toolchain

```bash
java -version                         # 25
mvn -v                                # Apache Maven 3.9.x (or ./mvnw)
npx -y @mermaid-js/mermaid-cli -V     # Mermaid CLI 11.x
```

### Step 0.2: Folder for this lab

```text
lab10/                              (= the library-model repository)
├── diagrams/
│   ├── 08-classes/                 ← updated in Task 5, changes marked
│   └── 10-sequence/                ← this lab
├── docs/
│   ├── api-10.md                   ← Task 4/5: REST API derived from the messages
│   └── consistency-10.md           ← Task 5: consistency table
└── library/                        ← Spring Boot project (Task 3–5 code + tests)
```

### Step 0.3: Generate the Spring Boot project (same coordinates as Lab-06)

```bash
curl https://start.spring.io/starter.zip \
  -d type=maven-project -d language=java -d javaVersion=25 \
  -d bootVersion=4.1.1 -d groupId=edu.itc.se -d artifactId=library \
  -d packageName=edu.itc.library \
  -d dependencies=webmvc,validation,data-jpa,h2 \
  -o library.zip && unzip library.zip -d library
```

`spring-boot-starter-test` (JUnit 6.1, AssertJ, Mockito 5.23) is included automatically. For the challenge add `spring-boot-starter-aop` and `spring-boot-starter-mail`.

### Step 0.4: Classes from the Lab-08 class diagram used in this lab

| Class | Members used by the messages |
| :--- | :--- |
| `Member` | `id: Long`, `email: String`, `maxLoans: int`, `activeLoans(): int` |
| `Copy` | `barcode: String`, `status: CopyStatus`, `isAvailable(): boolean`, `markBorrowed()`, `markAvailable()` |
| `Loan` | `dueDate: LocalDate`, `Loan(member, copy, due)`, `close(returnedOn)`, `daysLate(): int` |
| `Fine` | `status: FineStatus`, `Fine(loan, amount: Money)`, `markPaid(ref: String)` |
| `Reservation` | `expiresAt: Instant`, `status: ReservationStatus` |
| `LoanService` | `borrow(memberId, barcode): LoanDto`, `returnCopy(barcode): ReturnDto` |
| Gateways | `BorrowController`, `CopyRepository`, `LoanRepository`, `MemberRepository`, `FineRepository`, `NotificationService`, `PaymentGateway` |

### Step 0.5: Render everything in one go

```bash
for f in diagrams/10-sequence/*.mmd; do
  npx -y @mermaid-js/mermaid-cli -i "$f" -o "${f%.mmd}.png" -b white
done
```

---

## 📖 Task 1: Borrow a Book, the Happy Path (30 min · 10 pts)

**Goal:** the main success scenario of **UC-2 Borrow a book** with correct lifelines, activation bars, synchronous calls and replies, and message names that are operations of the Lab-08 classes.

### Step 1.1: Main scenario of UC-2 (from Lab-07)

1. The member scans the member card and the copy.
2. The system checks the member.
3. The system checks that the copy is available.
4. The system records the loan and marks the copy as borrowed.
5. The system shows the due date.

### Step 1.2: Diagram `diagrams/10-sequence/t1-borrow-happy.mmd`

```mermaid
%% sd BorrowBook (UC-2 main scenario)
sequenceDiagram
  actor M as Member
  participant BC as BorrowController
  participant LS as LoanService
  participant MR as MemberRepository
  participant CR as CopyRepository
  participant LR as LoanRepository

  Note over M,LR: sd BorrowBook (UC-2 main scenario)
  M->>+BC: POST /api/loans (memberId, barcode)
  BC->>+LS: borrow(memberId, barcode)
  LS->>+MR: findById(memberId)
  MR-->>-LS: Optional[member]
  LS->>+CR: findByBarcode(barcode)
  CR-->>-LS: Optional[copy]
  LS->>LS: copy.isAvailable() = true
  LS->>LS: copy.markBorrowed()
  Note right of LS: copy is already held by the service,<br/>so its operations are self-calls<br/>(no copy : Copy lifeline needed)
  LS->>+LR: save(new Loan(member, copy, due))
  LR-->>-LS: loan
  LS-->>-BC: LoanDto(dueDate)
  BC-->>-M: 201 Created
```

### Step 1.3: Design decisions

| Decision | Reason |
| :--- | :--- |
| `copy.isAvailable()` / `copy.markBorrowed()` as **self-calls** on `LoanService` | The copy was already loaded by `findByBarcode`; it is not a collaborator the service talks to over the wire, and it keeps the diagram at 6 lifelines |
| No database lifeline | SQL is an implementation detail of the repository; the repository is the last lifeline |
| Replies of `findById` / `findByBarcode` are `Optional[...]` | Spring Data returns `Optional<T>`; this keeps the reply type consistent in Task 5 |
| `findByBarcode` added to `CopyRepository` | It was missing in Lab-08, recorded in `docs/consistency-10.md` |

✅ **Checklist:** participants in first-use order · actor is a stick figure · 4 activation bars, all closed · every reply goes back to its caller and carries a value (`Optional[member]`, `Optional[copy]`, `true`, `loan`, `LoanDto(dueDate)`, `201 Created`).

```bash
git add diagrams/10-sequence/t1-* && git commit -m "Lab 10 Task 1: borrow happy path" && git tag task-1
```

---

## 🔀 Task 2: Fragments `alt`, `loop` and `opt` (40 min · 15 pts)

**Goal:** extend the happy path with the UC-2 extensions: the member may be over the loan limit, a copy may not be available, several copies are borrowed in one visit, and a reservation holder may need to be notified.

### Step 2.1: Diagram `diagrams/10-sequence/t2-borrow-fragments.mmd`

```mermaid
%% sd BorrowBooks (UC-2 with extensions)
sequenceDiagram
  actor M as Member
  participant BC as BorrowController
  participant LS as LoanService
  participant MR as MemberRepository
  participant CR as CopyRepository
  participant LR as LoanRepository
  participant RR as ReservationRepository
  participant NS as NotificationService

  M->>+BC: POST /api/loans (memberId, barcodes[])
  BC->>+LS: borrow(memberId, barcodes)
  LS->>+MR: findById(memberId)
  MR-->>-LS: Optional[member]
  alt member.activeLoans() >= member.maxLoans
    LS-->>BC: throw LoanLimitExceededException
    BC-->>M: 409 Conflict
  else member.activeLoans() < member.maxLoans
    loop for each barcode in barcodes
      LS->>+CR: findByBarcode(barcode)
      CR-->>-LS: Optional[copy]
      alt copy.isAvailable()
        LS->>LS: copy.markBorrowed()
        LS->>+LR: save(new Loan(member, copy, due))
        LR-->>-LS: loan
      else !copy.isAvailable()
        LS-->>BC: throw CopyNotAvailableException(barcode)
        BC-->>M: 409 Conflict
      end
      LS->>+RR: findActiveByCopy(copy)
      RR-->>-LS: Optional[reservation]
      opt reservation.isPresent()
        LS-)NS: notifyReservationCancelled(reservation)
      end
    end
    LS-->>-BC: List of LoanDto
    BC-->>-M: 201 Created
  end
  Note over LS,LR: One unavailable copy ABORTS the whole request:<br/>@Transactional rolls back the loans already saved<br/>(same as the Lab-09 activity diagram)
```

### Step 2.2: Decisions documented

> [!NOTE]
> **Abort or skip?** One unavailable copy **aborts** the whole request. `borrow` is `@Transactional`, so loans saved for earlier barcodes are rolled back and the member gets one clear `409`. Strictly speaking, the inner `alt` is therefore a `break` (Chapter 10, Topic 9). `t5-borrow-errors.mmd` draws it as a `break`.

> [!NOTE]
> **Where the `opt` goes.** `findActiveByCopy(copy)` is called for **every** copy, so it sits inside the `loop` and *before* the `opt`. The `opt` guard is then a boolean the service can evaluate (`reservation.isPresent()`). This matches the Java `reservations.findActiveByCopy(copy).ifPresent(...)` exactly. `notifyReservationCancelled` is asynchronous, so it has no reply.

### Step 2.3: Fragments and guards

| Fragment | Guard(s) | Lab-09 decision node (UC-2) |
| :--- | :--- | :--- |
| `alt` | `[member.activeLoans() >= member.maxLoans]` / `[member.activeLoans() < member.maxLoans]` | *Check loan limit* → `[limit reached]` / `[within limit]` (renamed to the boolean expression in Lab-09) |
| `loop` | `[for each barcode in barcodes]` | Expansion region over *barcodes* |
| `alt` | `[copy.isAvailable()]` / `[!copy.isAvailable()]` | *Check copy availability* → `[copy available]` / `[copy on loan]` |
| `opt` | `[reservation.isPresent()]` | *Reservation exists?* |

The message count is 18, under the limit of 20. Both failure operands reach the Member with an HTTP status (`409`).

```bash
git commit -am "Lab 10 Task 2: alt, loop and opt fragments" && git tag task-2
```

---

## ↩️ Task 3: Async Messages, Object Creation and Callbacks (45 min · 20 pts)

**Goal:** model **UC-3 Return a copy** when the copy is late: a `Fine` is **created**, the member is notified **asynchronously**, the copy is released **in parallel**, and later the fine is paid online and the provider calls our **webhook**.

### Step 3.1: Diagram `diagrams/10-sequence/t3-return-with-fine.mmd`

```mermaid
%% sd ReturnWithFine (UC-3 late return + online payment)
sequenceDiagram
  actor M as Member
  participant RC as ReturnController
  participant LS as LoanService
  participant CR as CopyRepository
  participant LR as LoanRepository
  participant FR as FineRepository
  participant NS as NotificationService
  participant PG as PaymentGateway
  actor PP as Payment provider
  participant WH as PaymentWebhookController

  M->>+RC: POST /api/returns (barcode)
  RC->>+LS: returnCopy(barcode)
  LS->>+CR: findByBarcode(barcode)
  CR-->>-LS: Optional[copy]
  LS->>+LR: findOpenByCopy(copy)
  LR-->>-LS: Optional[loan]
  LS->>LS: loan.close(today)
  alt loan.daysLate() > 0
    create participant F as fine : Fine
    LS->>F: new Fine(loan, amount)
    LS->>+FR: save(fine)
    FR-->>-LS: fine
    par notify member
      LS-)NS: sendFineNotice(fine)
    and release copy
      LS->>LS: copy.markAvailable()
    end
  else loan.daysLate() == 0
    LS->>LS: copy.markAvailable()
  end
  LS-->>-RC: ReturnDto(fineAmount)
  RC-->>-M: 200 OK

  Note over M,WH: later, from the fine notice e-mail (duration constraint t < 24h)

  M->>+RC: POST /api/fines/7/pay (card)
  RC->>+LS: payFine(7, card)
  LS->>+PG: charge(card, amount)
  PG-->>-LS: PaymentResult(PENDING, ref)
  LS-->>-RC: PaymentDto(PENDING)
  RC-->>-M: 202 Accepted

  PP-)+WH: POST /webhooks/payments (ref, status)
  Note over WH: verify signature first<br/>idempotent per ref (providers retry)
  WH->>+LS: onFinePaid(ref)
  LS->>F: markPaid(ref)
  LS-->>-WH: void
  WH-->>-PP: 200 OK
```

> [!NOTE]
> - `copy.markAvailable()` is persisted by JPA dirty checking at commit, so no `save(copy)` message is drawn (the code must agree, see Task 4).
> - The payment endpoint is drawn on `ReturnController` to keep the lifeline count down; in code it lives in `FineController`.
> - The webhook is a **new message with its own activation**, not the reply of `charge`. It arrives minutes later on a different request thread.

### Step 3.2: Java that the arrows stand for

`library/src/main/java/edu/itc/library/fine/Fine.java` (**create** message `new Fine(loan, amount)`):

```java
package edu.itc.library.fine;

@Entity
public class Fine {
    @Id @GeneratedValue private Long id;
    @ManyToOne(optional = false) private Loan loan;
    private BigDecimal amount;
    @Enumerated(EnumType.STRING) private FineStatus status = FineStatus.OPEN;
    @Column(unique = true) private String paymentRef;

    protected Fine() { }                                  // for JPA

    public Fine(Loan loan, Money amount) {
        this.loan = Objects.requireNonNull(loan);
        this.amount = amount.value();
    }

    /** Idempotent: a retried webhook with the same ref does nothing. */
    public void markPaid(String ref) {
        if (status == FineStatus.PAID) {
            if (ref.equals(paymentRef)) return;
            throw new IllegalStateException("Fine " + id + " already paid with " + paymentRef);
        }
        this.paymentRef = ref;
        this.status = FineStatus.PAID;
    }

    public Long getId() { return id; }
    public BigDecimal getAmount() { return amount; }
    public FineStatus getStatus() { return status; }
}
```

`notification/NotificationService.java` (**asynchronous** message, open arrow head, no reply):

```java
package edu.itc.library.notification;

@Service
public class NotificationService {
    private final JavaMailSender mail;
    public NotificationService(JavaMailSender mail) { this.mail = mail; }

    @Async
    public CompletableFuture<Void> sendFineNotice(Fine fine) {
        var msg = new SimpleMailMessage();
        msg.setTo(fine.getLoan().getMember().getEmail());
        msg.setSubject("Library fine " + fine.getAmount() + " USD");
        msg.setText("Pay online: https://library.itc.edu.kh/fines/" + fine.getId());
        mail.send(msg);
        return CompletableFuture.completedFuture(null);
    }

    @Async
    public CompletableFuture<Void> notifyReservationCancelled(Reservation r) { /* same pattern */
        return CompletableFuture.completedFuture(null);
    }
}
```

`config/AsyncConfig.java` (without `@EnableAsync` the arrow would secretly be synchronous):

```java
@Configuration
@EnableAsync
@EnableScheduling            // used by the challenge
public class AsyncConfig {
    @Bean Clock clock() { return Clock.systemUTC(); }
}
```

`payment/PaymentWebhookController.java` (**callback**, a new message on a new request thread):

```java
package edu.itc.library.payment;

@RestController
@RequestMapping("/webhooks/payments")
public class PaymentWebhookController {
    private final LoanService loanService;
    private final WebhookSignatureVerifier verifier;

    public PaymentWebhookController(LoanService s, WebhookSignatureVerifier v) {
        this.loanService = s; this.verifier = v;
    }

    @PostMapping
    public ResponseEntity<Void> onEvent(@RequestBody PaymentEvent event,
                                        @RequestHeader("X-Signature") String sig) {
        if (!verifier.isValid(event, sig)) return ResponseEntity.status(401).build();
        if (event.status() == PaymentStatus.SUCCEEDED) loanService.onFinePaid(event.ref());
        return ResponseEntity.ok().build();
    }
}

public record PaymentEvent(String ref, PaymentStatus status) { }
```

✅ **Checklist:** `fine : Fine` is created at the right moment and the constructor exists · `sendFineNotice` is async with no reply, `@Async` and returns `CompletableFuture` · `par` separates notifying from releasing · the webhook has its own activation · `./mvnw -q compile` succeeds.

```bash
cd library && ./mvnw -q compile && cd .. && git add -A && git commit -m "Lab 10 Task 3: return with fine, async, callback" && git tag task-3
```

---

## 🧱 Task 4: ECB Analysis and API Design (60 min · 20 pts)

**Goal:** redraw the borrow scenario with «boundary», «control» and «entity» stereotypes, derive the REST API and Java signatures from the messages, implement `LoanService.borrow` and prove with Mockito `InOrder` that the code follows the diagram.

### Step 4.1: Diagram `diagrams/10-sequence/t4-borrow-ecb.mmd`

```mermaid
%% sd BorrowBooks (ECB view)
sequenceDiagram
  actor M as Member
  participant BC as «boundary» BorrowController
  participant LS as «control» LoanService
  participant MR as «entity» MemberRepository
  participant CR as «entity» CopyRepository
  participant LR as «entity» LoanRepository
  participant RR as «entity» ReservationRepository
  participant NS as «boundary» NotificationService

  M->>+BC: POST /api/loans (memberId, barcodes[])
  BC->>+LS: borrow(memberId, barcodes)
  LS->>+MR: findById(memberId)
  MR-->>-LS: Optional[member]
  alt member.activeLoans() >= member.maxLoans
    LS-->>BC: throw LoanLimitExceededException
    BC-->>M: 409 Conflict
  else member.activeLoans() < member.maxLoans
    loop for each barcode in barcodes
      LS->>+CR: findByBarcode(barcode)
      CR-->>-LS: Optional[copy]
      alt copy.isAvailable()
        LS->>LS: copy.markBorrowed()
        LS->>+LR: save(new Loan(member, copy, due))
        LR-->>-LS: loan
      else !copy.isAvailable()
        LS-->>BC: throw CopyNotAvailableException(barcode)
        BC-->>M: 409 Conflict
      end
      LS->>+RR: findActiveByCopy(copy)
      RR-->>-LS: Optional[reservation]
      opt reservation.isPresent()
        LS-)NS: notifyReservationCancelled(reservation)
      end
    end
    LS-->>-BC: List of LoanDto
    BC-->>-M: 201 Created
  end
```

**The three ECB rules hold:**

| Rule | Check |
| :--- | :--- |
| Actors talk only to boundaries | `Member → BorrowController` only ✔ |
| Boundaries talk only to controls (never to entities) | `BorrowController → LoanService` only ✔ |
| Entities talk only to controls (never to boundaries) | all repository replies go to `LoanService` ✔ |

`NotificationService` is a «boundary» because it is the system's interface to the outside mail server. Only the control sends it messages.

### Step 4.2: `docs/api-10.md`: REST API derived from the messages

| Message into boundary | Endpoint | Request body | Success | Failures |
| :--- | :--- | :--- | :--- | :--- |
| `borrow(memberId, barcodes)` | `POST /api/loans` | `memberId`, `barcodes[]` | `201` `[LoanDto]` | `400`, `404`, `409` |
| `returnCopy(barcode)` | `POST /api/returns` | `barcode` | `200` `ReturnDto` | `404`, `409` |
| `payFine(fineId, card)` | `POST /api/fines/{id}/pay` | `card` | `202` `PaymentDto` | `404`, `422`, `503` |
| `onFinePaid(ref)` | `POST /webhooks/payments` | `ref`, `status`, `sig` | `200` | `401` |
| `findById(id)` (query) | `GET /api/loans/{id}` | – | `200` `LoanDto` | `404` |

**Java signatures derived into `LoanService`** (every parameter comes from a message argument, every return type from a reply):

```java
List<LoanDto> borrow(Long memberId, List<String> barcodes);
ReturnDto     returnCopy(String barcode);
PaymentDto    payFine(Long fineId, Card card);
void          onFinePaid(String ref);
```

```java
public record LoanDto(Long loanId, String barcode, LocalDate dueDate) { }
public record ReturnDto(String barcode, BigDecimal fineAmount) { }
public record PaymentDto(PaymentStatus status, String ref) { }
```

### Step 4.3: `loan/LoanService.java` mirrors the diagram

```java
package edu.itc.library.loan;

@Service                                                    // «control»
public class LoanService {
    static final int LOAN_DAYS = 14;

    private final MemberRepository members;                 // «entity» gateways
    private final CopyRepository copies;
    private final LoanRepository loans;
    private final ReservationRepository reservations;
    private final NotificationService notifications;        // «boundary»
    private final Clock clock;

    public LoanService(MemberRepository members, CopyRepository copies,
                       LoanRepository loans, ReservationRepository reservations,
                       NotificationService notifications, Clock clock) {
        this.members = members; this.copies = copies; this.loans = loans;
        this.reservations = reservations;
        this.notifications = notifications; this.clock = clock;
    }

    @Transactional
    public List<LoanDto> borrow(Long memberId, List<String> barcodes) {
        Member member = members.findById(memberId)                          // findById(memberId)
                .orElseThrow(() -> new MemberNotFoundException(memberId));
        // alt member.activeLoans() >= member.maxLoans
        if (member.activeLoans() >= member.maxLoans()) {
            throw new LoanLimitExceededException(memberId, member.maxLoans());
        }
        LocalDate due = LocalDate.now(clock).plusDays(LOAN_DAYS);
        var result = new ArrayList<LoanDto>();
        // loop for each barcode in barcodes
        for (String barcode : barcodes) {
            Copy copy = copies.findByBarcode(barcode)                       // findByBarcode(barcode)
                    .orElseThrow(() -> new CopyNotFoundException(barcode));
            // alt copy.isAvailable()
            if (!copy.isAvailable()) {
                throw new CopyNotAvailableException(barcode);               // else operand
            }
            copy.markBorrowed();                                            // self-call
            Loan loan = loans.save(new Loan(member, copy, due));            // save(new Loan(...))
            result.add(new LoanDto(loan.getId(), barcode, loan.getDueDate()));
            // opt reservation.isPresent()
            reservations.findActiveByCopy(copy)                             // findActiveByCopy(copy)
                    .ifPresent(notifications::notifyReservationCancelled);  // async
        }
        return result;
    }

    public ReturnDto returnCopy(String barcode) { throw new UnsupportedOperationException("TODO"); }
    public PaymentDto payFine(Long fineId, Card card) { throw new UnsupportedOperationException("TODO"); }
    public void onFinePaid(String ref) { throw new UnsupportedOperationException("TODO"); }
}
```

> [!NOTE]
> The method contains **no HTTP and no persistence code**: `if` for each `alt`, `for` for the `loop`, `ifPresent` for the `opt`, and the collaborators are called in exactly the order of the arrows.

### Step 4.4: `LoanServiceTest`: one `InOrder.verify` per message

```java
package edu.itc.library.loan;

@ExtendWith(MockitoExtension.class)
class LoanServiceTest {
    @Mock MemberRepository members;          // one @Mock per lifeline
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
        verifyNoInteractions(copies, loans, reservations, notifications);  // no arrow in that operand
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

    // ---- test data ----
    private static Member member(Long id, int active, int max) {
        Member m = new Member(id, "m" + id + "@itc.edu.kh", max);
        for (int i = 0; i < active; i++) m.addLoanForTest();
        return m;
    }
    private static Copy availableCopy(String barcode) { return new Copy(barcode, CopyStatus.AVAILABLE); }
    private static Copy borrowedCopy(String barcode)  { return new Copy(barcode, CopyStatus.BORROWED); }
}
```

### Step 4.5: Expected output

```text
$ ./mvnw -q test
[INFO] Tests run: 3, Failures: 0, Errors: 0, Skipped: 0
```

**Mutation check:** after swapping `copies.findByBarcode(...)` and `members.findById(...)` in `borrow()`:

```text
[ERROR] borrowsInDiagramOrder  Wanted but not invoked: members.findById(1L)
        ... Wanted anywhere AFTER following interaction: copies.findByBarcode("C-100")
```

The order was restored afterwards, and the tests pass again.

> [!TIP]
> Mockito 5 uses **strict stubs**, so an unused `when(...)` fails with `UnnecessaryStubbingException`. That is why `rejectsUnavailableCopy` does **not** stub `loans.save` or `reservations.findActiveByCopy`: the diagram shows no arrow to them in that operand.

```bash
git add -A && git commit -m "Lab 10 Task 4: ECB view, API, LoanService + InOrder tests" && git tag task-4
```

---

## 🚨 Task 5: Error Flows and Consistency (60 min · 25 pts)

**Goal:** model three failure scenarios end to end, from the exception in the control to the `ProblemDetail` the member receives. Then cross-check every message of Tasks 1–4 against the Lab-08 class diagram and fix each mismatch on the correct side.

### Step 5.1: Diagram `diagrams/10-sequence/t5-borrow-errors.mmd`

```mermaid
%% sd BorrowErrors (UC-2 failure scenarios)
sequenceDiagram
  actor M as Member
  participant BC as BorrowController
  participant LS as LoanService
  participant MR as MemberRepository
  participant CR as CopyRepository
  participant EH as ApiExceptionHandler

  Note over BC,EH: exceptions travel BorrowController → DispatcherServlet → ApiExceptionHandler<br/>(@RestControllerAdvice), the controller has no try/catch
  M->>+BC: POST /api/loans (memberId, barcodes[])
  BC->>+LS: borrow(memberId, barcodes)
  LS->>+MR: findById(memberId)
  MR-->>-LS: Optional[member] or Optional.empty()

  break (a) memberOpt.isEmpty()
    LS-->>BC: throw MemberNotFoundException(memberId)
    BC->>+EH: handle(MemberNotFoundException)
    EH-->>-BC: ProblemDetail(404, "Member 42 not found")
    BC-->>M: 404 Not Found (application/problem+json)
  end

  break (c) member.activeLoans() >= member.maxLoans
    LS-->>BC: throw LoanLimitExceededException(memberId, maxLoans)
    BC->>+EH: handle(LoanLimitExceededException)
    EH-->>-BC: ProblemDetail(409, "Member 42 reached 5 loans")
    BC-->>M: 409 Conflict (application/problem+json)
  end

  LS->>+CR: findByBarcode(barcode)
  CR-->>-LS: Optional[copy]

  break (b) !copy.isAvailable()
    LS-->>BC: throw CopyNotAvailableException(barcode)
    BC->>+EH: handle(CopyNotAvailableException)
    EH-->>-BC: ProblemDetail(409, "Copy C-100 is not available")
    BC-->>M: 409 Conflict (application/problem+json)
  end

  LS-->>-BC: List of LoanDto
  BC-->>-M: 201 Created
```

> [!NOTE]
> Three `break` fragments in sequence read better than one `alt` with three guards, because each one **exits** the interaction at the moment the failure is detected. They appear in time order (a → c → b): the loan limit is checked before any copy is loaded.

### Step 5.2: Error table (added to `docs/api-10.md`)

| Scenario | Exception class | HTTP status | `title` | `detail` template | Extra properties |
| :--- | :--- | :-: | :--- | :--- | :--- |
| (a) member not found | `MemberNotFoundException` | `404` | Member not found | `Member {memberId} not found` | `memberId` |
| (b) copy not available | `CopyNotAvailableException` | `409` | Copy not available | `Copy {barcode} is not available` | `barcode` |
| (c) over the loan limit | `LoanLimitExceededException` | `409` | Loan limit reached | `Member {memberId} reached {maxLoans} loans` | `memberId`, `maxLoans` |

**Why 409 and not 422 for the limit:** the request is well-formed and could succeed later. It fails only because of the **current state** of the member (too many active loans), which is a state conflict, the same as a borrowed copy. Using 409 for both state conflicts keeps the client logic simple.

### Step 5.3: `web/ApiExceptionHandler.java`

```java
package edu.itc.library.web;

@RestControllerAdvice
public class ApiExceptionHandler {

    @ExceptionHandler(MemberNotFoundException.class)
    ProblemDetail memberNotFound(MemberNotFoundException ex) {
        var pd = ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND,
                "Member " + ex.memberId() + " not found");
        pd.setTitle("Member not found");
        pd.setProperty("memberId", ex.memberId());
        return pd;
    }

    @ExceptionHandler(CopyNotAvailableException.class)
    ProblemDetail copyNotAvailable(CopyNotAvailableException ex) {
        var pd = ProblemDetail.forStatusAndDetail(HttpStatus.CONFLICT,
                "Copy " + ex.barcode() + " is not available");
        pd.setTitle("Copy not available");
        pd.setProperty("barcode", ex.barcode());
        return pd;
    }

    @ExceptionHandler(LoanLimitExceededException.class)
    ProblemDetail loanLimit(LoanLimitExceededException ex) {
        var pd = ProblemDetail.forStatusAndDetail(HttpStatus.CONFLICT,
                "Member " + ex.memberId() + " reached " + ex.maxLoans() + " loans");
        pd.setTitle("Loan limit reached");
        pd.setProperty("memberId", ex.memberId());
        pd.setProperty("maxLoans", ex.maxLoans());
        return pd;
    }
}
```

`web/BorrowController.java` («boundary», no `try/catch`, no business rules):

```java
@RestController
@RequestMapping("/api/loans")
public class BorrowController {
    private final LoanService loanService;
    public BorrowController(LoanService loanService) { this.loanService = loanService; }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public List<LoanDto> borrow(@Valid @RequestBody BorrowRequest req) {
        return loanService.borrow(req.memberId(), req.barcodes());
    }
}

public record BorrowRequest(@NotNull Long memberId, @NotEmpty List<@NotBlank String> barcodes) { }
```

### Step 5.4: `BorrowControllerTest` (MockMvc, 409 + problem+json)

```java
@WebMvcTest(BorrowController.class)
@Import(ApiExceptionHandler.class)
class BorrowControllerTest {
    @Autowired MockMvc mvc;
    @MockitoBean LoanService loanService;            // Spring Boot 4: @MockitoBean, not @MockBean

    @Test
    void unavailableCopyReturns409ProblemDetail() throws Exception {
        when(loanService.borrow(1L, List.of("C-100")))
                .thenThrow(new CopyNotAvailableException("C-100"));

        mvc.perform(post("/api/loans")
                    .contentType(MediaType.APPLICATION_JSON)
                    .content("""
                        {"memberId":1,"barcodes":["C-100"]}"""))
           .andExpect(status().isConflict())
           .andExpect(content().contentType(MediaType.APPLICATION_PROBLEM_JSON))
           .andExpect(jsonPath("$.status").value(409))
           .andExpect(jsonPath("$.title").value("Copy not available"))
           .andExpect(jsonPath("$.barcode").value("C-100"));
    }
}
```

Expected response from the running app:

```text
$ curl -i -X POST localhost:8080/api/loans -H 'Content-Type: application/json' \
       -d '{"memberId":1,"barcodes":["C-100"]}'
HTTP/1.1 409
Content-Type: application/problem+json

{"type":"about:blank","title":"Copy not available","status":409,
 "detail":"Copy C-100 is not available","instance":"/api/loans","barcode":"C-100"}
```

### Step 5.5: `docs/consistency-10.md`: every message against the Lab-08 class diagram

Columns: **Op** = the operation exists in the receiver's class · **Reply** = the reply type equals the operation's return type · **Assoc** = an association or dependency sender → receiver exists.

| # | Diagram | Message → Receiver | Sender | Op | Reply | Assoc | Fix |
| :-: | :-: | :--- | :--- | :-: | :-: | :-: | :--- |
| 1 | t1 | `POST /api/loans` → BorrowController | Member | yes | yes | yes | – |
| 2 | t1 | `borrow(memberId, barcode)` → LoanService | BorrowController | yes | yes | yes | – |
| 3 | t1 | `findById(memberId)` → MemberRepository | LoanService | yes | no | yes | Reply written as `Optional[member]` (SD) |
| 4 | t1 | `findByBarcode(barcode)` → CopyRepository | LoanService | no | – | yes | Add `findByBarcode(String): Optional<Copy>` to CD |
| 5 | t1 | `copy.isAvailable()` → Copy | LoanService | yes | yes | no | Add `LoanService ..> Copy` dependency to CD |
| 6 | t1 | `copy.markBorrowed()` → Copy | LoanService | yes | yes | no | (fixed by #5) |
| 7 | t1 | `save(new Loan(...))` → LoanRepository | LoanService | yes | yes | yes | – |
| 8 | t2 | `borrow(memberId, barcodes)` → LoanService | BorrowController | no | no | yes | Change CD to `borrow(Long, List<String>): List<LoanDto>` |
| 9 | t2 | `member.activeLoans()` (guard) → Member | LoanService | yes | yes | no | Add `LoanService ..> Member` to CD |
| 10 | t2 | `findActiveByCopy(copy)` → ReservationRepository | LoanService | no | – | no | Add class `ReservationRepository` + op + association to CD |
| 11 | t2 | `notifyReservationCancelled(r)` → NotificationService | LoanService | no | n/a | yes | Add op to CD |
| 12 | t2 | `throw LoanLimitExceededException` → BorrowController | LoanService | yes | yes | yes | Add `«exception»` class to CD |
| 13 | t2 | `throw CopyNotAvailableException` → BorrowController | LoanService | yes | yes | yes | Add `«exception»` class to CD |
| 14 | t3 | `POST /api/returns` → ReturnController | Member | no | – | no | Add class `ReturnController` → LoanService to CD |
| 15 | t3 | `returnCopy(barcode)` → LoanService | ReturnController | yes | yes | yes | – |
| 16 | t3 | `findOpenByCopy(copy)` → LoanRepository | LoanService | no | – | yes | Add `findOpenByCopy(Copy): Optional<Loan>` to CD |
| 17 | t3 | `loan.close(today)` → Loan | LoanService | yes | yes | no | Add `LoanService ..> Loan` to CD |
| 18 | t3 | `loan.daysLate()` (guard) → Loan | LoanService | yes | yes | no | (fixed by #17) |
| 19 | t3 | `new Fine(loan, amount)` → Fine | LoanService | yes | yes | no | Add `LoanService ..> Fine` «create» to CD |
| 20 | t3 | `save(fine)` → FineRepository | LoanService | yes | yes | yes | – |
| 21 | t3 | `sendFineNotice(fine)` → NotificationService | LoanService | no | n/a | yes | CD had `notify()`, renamed to `sendFineNotice(Fine)` in CD |
| 22 | t3 | `copy.markAvailable()` → Copy | LoanService | yes | yes | yes | (fixed by #5) |
| 23 | t3 | `payFine(id, card)` → LoanService | ReturnController | no | – | yes | Add `payFine(Long, Card): PaymentDto` to CD |
| 24 | t3 | `charge(card, amount)` → PaymentGateway | LoanService | no | – | yes | Add `charge(Card, Money): PaymentResult` to CD |
| 25 | t3 | `POST /webhooks/payments` → PaymentWebhookController | Payment provider | no | – | no | Add class `PaymentWebhookController` to CD |
| 26 | t3 | `onFinePaid(ref)` → LoanService | PaymentWebhookController | no | – | no | Add op + association to CD |
| 27 | t3 | `markPaid(ref)` → Fine | LoanService | yes | yes | yes | (fixed by #19) |
| 28 | t4 | all t4 messages | – | yes | yes | yes | Same as t2 after fixes; stereotypes added to CD |
| 29 | t5 | `handle(MemberNotFoundException)` → ApiExceptionHandler | BorrowController | no | – | no | Rename SD message to the real handler `memberNotFound(ex)`, kept `handle(..)` as the label with a Note; add `ApiExceptionHandler` to CD |
| 30 | t5 | `handle(CopyNotAvailableException)` → ApiExceptionHandler | BorrowController | no | – | no | (as #29) |
| 31 | t5 | `handle(LoanLimitExceededException)` → ApiExceptionHandler | BorrowController | no | – | no | (as #29) |

**Summary:** 31 messages, 7 distinct mismatch groups (missing operations, missing dependencies, wrong return types, missing classes, a wrong name). 5 groups were fixed in the class diagram (`diagrams/08-classes/`, every change marked `%% changed in Lab-10`) and 2 in the sequence diagrams (`Optional[...]` replies, handler label).

**Lab-09 guards with no matching `alt` operand:**

| Lab-09 guard | Diagram | Status |
| :--- | :--- | :--- |
| `[member suspended]` (UC-2) | – | Not modelled; add to `t5` as a 4th `break` in the next iteration |
| `[fine ≥ 10 USD]` (UC-3 block member) | – | Not modelled; belongs to a separate `sd BlockMember` |

```bash
for f in diagrams/10-sequence/*.mmd; do npx -y @mermaid-js/mermaid-cli -i "$f" -o "${f%.mmd}.png" -b white; done
git add -A && git commit -m "Lab 10 Task 5: error flows, ProblemDetail, consistency" && git tag task-5
```

---

## 🌟 Challenge: Reservations with Timed Expiry & Generated Diagrams (+20 pts)

**Scenario:** a member reserves a copy that is on loan. When the copy comes back the member is notified and has **48 hours** to collect it; otherwise the reservation expires and the next member in the queue is notified. Online fine payments are retried because the provider is unreliable. Finally, sequence diagrams are **generated from the unit tests** so they never go stale.

### Step C.1: `diagrams/10-sequence/challenge-reservation.mmd`

```mermaid
%% sd ReserveCollectOrExpire
sequenceDiagram
  actor M as Member
  participant RC as ReservationController
  participant RS as ReservationService
  participant RR as ReservationRepository
  participant NS as NotificationService
  participant EJ as ReservationExpiryJob
  participant LS as LoanService

  Note over M,RC: ref: Authenticate (Lab-05), JWT filter not redrawn
  M->>+RC: POST /api/reservations (copyId)
  RC->>+RS: reserve(memberId, copyId)
  create participant R as r : Reservation
  RS->>R: new Reservation(member, copy)
  RS->>+RR: save(r)
  RR-->>-RS: r
  RS-->>-RC: ReservationDto(WAITING, position)
  RC-->>-M: 201 Created

  Note over M,LS: later: the copy is returned (UC-3, t3-return-with-fine)
  LS->>+RS: onCopyReturned(copy)
  RS->>+RR: findNextWaiting(copy)
  RR-->>-RS: Optional[r]
  RS->>R: markNotified(expiresAt = now + 48h)
  RS-)NS: notifyAvailable(r)
  RS-->>-LS: void
  Note over M,NS: duration constraint {0..48h} from notifyAvailable to collect

  alt collected within 48h
    M->>+RC: POST /api/reservations/{id}/collect
    RC->>+RS: collect(id)
    RS->>+LS: borrow(memberId, [barcode])
    LS-->>-RS: List of LoanDto
    RS->>R: fulfil()
    RS-->>-RC: LoanDto(dueDate)
    RC-->>-M: 201 Created
  else not collected within 48h
    Note over EJ: found message: @Scheduled timer, every 60 s
    EJ->>+RR: findNotifiedBefore(now - 48h)
    RR-->>-EJ: List of Reservation
    EJ->>+RS: expire(id)
    destroy R
    RS-xR: expire()
    RS->>+RR: findNextWaiting(copy)
    RR-->>-RS: Optional[next]
    RS-)NS: notifyAvailable(next)
    RS-->>-EJ: void
  end
```

### Step C.2: `diagrams/10-sequence/challenge-payment.mmd` (retries, `critical`, `neg`)

```mermaid
%% sd PayFineWithRetries
sequenceDiagram
  participant LS as LoanService
  participant PG as PaymentGateway
  actor PP as Payment provider
  participant WH as PaymentWebhookController
  participant FR as FineRepository
  participant F as fine : Fine

  LS->>+PG: charge(card, amount)
  loop attempt 1..3 while timeout
    PG->>PG: attempt(request, n)
    PG-)PP: POST /charges (request, idempotencyKey)
  end
  PG-->>-LS: PaymentResult(PENDING, ref)

  PP-)+WH: POST /webhooks/payments (ref, status, sig)
  WH->>+LS: onFinePaid(ref)
  critical @Transactional + unique(paymentRef)
    LS->>+FR: findByIdForUpdate(fineId)
    FR-->>-LS: fine
    LS->>F: markPaid(ref)
  option fine already PAID with the same ref
    LS->>LS: ignore (idempotent no-op)
  end
  LS-->>-WH: void
  WH-->>-PP: 200 OK
  Note over PP,F: neg: a second webhook with the same ref must NOT create a second payment
```

### Step C.3: Java sketch (`@Async` + `@Scheduled`)

```java
@Service
public class NotificationService {
    // ...
    @Async
    public CompletableFuture<Void> notifyAvailable(Reservation r) {
        // e-mail: "Your copy is ready, collect before " + r.getExpiresAt()
        return CompletableFuture.completedFuture(null);
    }
}

@Component
public class ReservationExpiryJob {
    private final ReservationRepository reservations;
    private final ReservationService service;
    private final Clock clock;

    public ReservationExpiryJob(ReservationRepository r, ReservationService s, Clock c) {
        this.reservations = r; this.service = s; this.clock = c;
    }

    @Scheduled(fixedDelay = 60_000)                  // found message from a timer
    public void expireOverdue() {
        Instant cutoff = Instant.now(clock).minus(Duration.ofHours(48));
        for (Reservation r : reservations.findNotifiedBefore(cutoff)) {
            service.expire(r.getId());               // expire, then notify next in queue
        }
    }
}

@Service
public class ReservationService {
    // ... constructor with ReservationRepository reservations, NotificationService notifications, Clock clock
    @Transactional
    public void expire(Long id) {
        Reservation r = reservations.findById(id).orElseThrow();
        r.expire();                                  // status = EXPIRED (destroy in the diagram)
        reservations.findNextWaiting(r.getCopy()).ifPresent(next -> {
            next.markNotified(Instant.now(clock).plus(Duration.ofHours(48)));
            notifications.notifyAvailable(next);
        });
    }
}
```

Fixed-clock tests:

```java
@ExtendWith(MockitoExtension.class)
class ReservationExpiryJobTest {
    @Mock ReservationRepository reservations;
    @Mock NotificationService notifications;
    Clock clock = Clock.fixed(Instant.parse("2026-09-28T10:00:00Z"), ZoneOffset.UTC);

    @Test
    void expiresReservationOlderThan48hAndNotifiesNext() {
        var copy = new Copy("C-100", CopyStatus.ON_HOLD);
        var old  = Reservation.notified(1L, copy, Instant.parse("2026-09-26T09:00:00Z")); // 49 h ago
        var next = Reservation.waiting(2L, copy);
        when(reservations.findNotifiedBefore(Instant.parse("2026-09-26T10:00:00Z"))).thenReturn(List.of(old));
        when(reservations.findById(1L)).thenReturn(Optional.of(old));
        when(reservations.findNextWaiting(copy)).thenReturn(Optional.of(next));

        var service = new ReservationService(reservations, notifications, clock);
        new ReservationExpiryJob(reservations, service, clock).expireOverdue();

        assertThat(old.getStatus()).isEqualTo(ReservationStatus.EXPIRED);
        verify(notifications).notifyAvailable(next);
    }
}

@SpringBootTest
class PaymentWebhookIdempotencyTest {
    @Autowired MockMvc mvc;
    @Autowired FineRepository fines;

    @Test
    void sameWebhookTwiceCreatesOnePayment() throws Exception {
        for (int i = 0; i < 2; i++) {
            mvc.perform(post("/webhooks/payments").header("X-Signature", "test-sig")
                    .contentType(MediaType.APPLICATION_JSON)
                    .content("""
                        {"ref":"pay_123","status":"SUCCEEDED"}"""))
               .andExpect(status().isOk());
        }
        assertThat(fines.countByPaymentRef("pay_123")).isEqualTo(1);   // the neg fragment holds
    }
}
```

### Step C.4: Generating a sequence diagram from a test

`trace/MermaidTraceAspect.java` (Spring AOP, `spring-boot-starter-aop`) writes one Mermaid line on every bean-method entry and exit:

```java
package edu.itc.library.trace;

@Aspect
@Component
public class MermaidTraceAspect {
    private static final ThreadLocal<Deque<String>> STACK = ThreadLocal.withInitial(ArrayDeque::new);
    private final PrintWriter out;

    public MermaidTraceAspect(@Value("${trace.file}") Path file) throws IOException {
        Files.createDirectories(file.getParent());
        out = new PrintWriter(Files.newBufferedWriter(file));
        out.println("sequenceDiagram");
    }

    @Around("within(edu.itc.library..*) && !within(edu.itc.library.trace..*)")
    public Object trace(ProceedingJoinPoint pjp) throws Throwable {
        String callee = pjp.getTarget().getClass().getSimpleName().replaceAll("\\$\\$.*", "");
        String caller = STACK.get().isEmpty() ? "Test" : STACK.get().peek();
        out.printf("  %s->>+%s: %s(%s)%n", caller, callee, pjp.getSignature().getName(), args(pjp));
        STACK.get().push(callee);
        try {
            Object result = pjp.proceed();
            out.printf("  %s-->>-%s: %s%n", callee, caller, describe(result));
            return result;
        } catch (Throwable t) {
            out.printf("  %s-->>-%s: throw %s%n", callee, caller, t.getClass().getSimpleName());
            throw t;
        } finally {
            STACK.get().pop();
            out.flush();
        }
    }

    private static String args(ProceedingJoinPoint pjp) {
        return Arrays.stream(pjp.getArgs()).map(MermaidTraceAspect::describe).collect(Collectors.joining(", "));
    }
    private static String describe(Object o) {
        if (o == null) return "void";
        if (o instanceof Optional<?> opt) return opt.map(v -> "Optional[" + describe(v) + "]").orElse("empty");
        if (o instanceof Collection<?> c) return "List(" + c.size() + ")";
        return o.getClass().getSimpleName();
    }
}
```

Because mocks are not Spring beans, the test wraps each collaborator in a tracing proxy: `Mockito.mock(Type.class, withSettings().defaultAnswer(tracingAnswer))`. Running `LoanServiceTracingTest.borrowsInDiagramOrder` with `-Dtrace.file=target/generated-diagrams/borrow.mmd` produces:

```mermaid
sequenceDiagram
  Test->>+LoanService: borrow(Long, List(1))
  LoanService->>+MemberRepository: findById(Long)
  MemberRepository-->>-LoanService: Optional[Member]
  LoanService->>+CopyRepository: findByBarcode(String)
  CopyRepository-->>-LoanService: Optional[Copy]
  LoanService->>+LoanRepository: save(Loan)
  LoanRepository-->>-LoanService: Loan
  LoanService->>+ReservationRepository: findActiveByCopy(Copy)
  ReservationRepository-->>-LoanService: empty
  LoanService-->>-Test: List(1)
```

```text
$ ./mvnw -q test
[INFO] Tests run: 9, Failures: 0, Errors: 0, Skipped: 0
```

### Step C.5: Generated vs hand-drawn (paragraph in `docs/api-10.md`)

The **generated** diagram is always true to the code. It shows the real runtime types (`Optional[Member]`, `List(1)`), it records every call the code makes (an accidental `copies.save(copy)` would show up at once), and it can never go stale because it is rebuilt on every `mvn test`. It only shows **one path**, though: the one the test took. It has no guards, no `alt`/`loop`/`opt` frames, and no messages to entities, because Spring AOP only intercepts bean-to-bean calls, so `copy.markBorrowed()` is invisible. It shows types instead of meaningful argument names (`findById(Long)` instead of `findById(memberId)`). The **hand-drawn** `t4-borrow-ecb.mmd` shows *all* paths in one picture: guards, fragments, the actor, HTTP statuses, stereotypes and design decisions in Notes. That is what a reader needs to understand the design. The two are complementary. The hand-drawn diagram is the **specification**, and the generated one is a **regression check** that the code still follows it (the same idea as the `InOrder` test, in visual form).

```bash
git add -A && git commit -m "Lab 10 Challenge: reservation expiry, payment retries, generated diagram" && git tag challenge
```

---

## 📊 Grading Rubric & Automatic Deductions

| Component | Points | Full marks when… |
| :--- | :-: | :--- |
| Task 1 · Borrow happy path | 10 | Correct lifelines and order, balanced activations, replies to the caller with values, message names from the class diagram |
| Task 2 · Fragments | 15 | Two `alt`, one `loop`, one `opt` with boolean guards matching Lab-09; abort-or-skip decision documented |
| Task 3 · Async, creation, callbacks | 20 | Create message for `Fine`, async notice with no reply, `par`, webhook as a new message; Java compiles with `@Async` and the webhook endpoint |
| Task 4 · ECB and API design | 20 | Stereotyped diagram obeying ECB rules, API table and signatures derived from messages, `LoanService.borrow` mirrors the diagram, three Mockito tests with `InOrder` |
| Task 5 · Error flows and consistency | 25 | Three failure scenarios to `ProblemDetail`, handler and MockMvc test, complete consistency table with every mismatch fixed on the right side |
| Diagram / code quality | 10 | Source text next to every PNG, ≤ 7 lifelines per diagram where possible, Notes explain decisions, tags per task, no UI details |
| ★ Challenge | +20 | All four acceptance items ticked; generated diagram renders; comparison paragraph is insightful |
| **Total** | **100 (+20)** | |

> [!WARNING]
> **Automatic deductions:** −5 per reply arrow that returns to a lifeline other than the caller · −5 per message whose name is not an operation of the receiver's class (after Task 5) · −10 if a boundary sends a message to a repository or entity · −5 per fragment guard that is not a boolean expression · −10 for a diagram submitted as PNG only · −10 if the controller contains `try/catch` or business rules.

---

## 📂 Repository Layout & Submission

```text
lab10/
├── README.md                              # this file: how to render, decisions, tables
├── diagrams/
│   ├── 08-classes/                        # updated in Task 5, changes marked "changed in Lab-10"
│   └── 10-sequence/
│       ├── t1-borrow-happy.mmd / .png
│       ├── t2-borrow-fragments.mmd / .png
│       ├── t3-return-with-fine.mmd / .png
│       ├── t4-borrow-ecb.mmd / .png
│       ├── t5-borrow-errors.mmd / .png
│       ├── challenge-reservation.mmd / .png   (challenge)
│       └── challenge-payment.mmd / .png       (challenge)
├── docs/
│   ├── api-10.md                          # endpoints, signatures, error table, comparison paragraph
│   └── consistency-10.md                  # consistency table
└── library/                               # Spring Boot project
    ├── pom.xml · mvnw · .mvn/
    └── src/
        ├── main/java/edu/itc/library/     loan/ · fine/ · notification/ · payment/ · reservation/ · web/ · trace/ · config/
        └── test/java/edu/itc/library/     LoanServiceTest · BorrowControllerTest · ReservationExpiryJobTest · …
```

### Checking from a clean checkout

```bash
cd library && ./mvnw -q verify && cd ..
for f in diagrams/10-sequence/*.mmd; do npx -y @mermaid-js/mermaid-cli -i "$f" -o /tmp/x.png || echo "FAILED: $f"; done
```

### Submission

1. Tags `task-1` … `task-5` and `challenge` exist.
2. Push branch `lab-10` and open a merge request titled **`Lab-10 – <your name>`**.
3. Paste the PNG of `t4-borrow-ecb` and the consistency summary line (*31 messages, 7 mismatch groups, 5 fixed in the class diagram, 2 fixed in the sequence diagrams*) into the merge request description.
