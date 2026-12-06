# Lab 08: Class Diagrams

## From Use Cases to a Domain Model, a Package Architecture, a SOLID Refactoring & ADRs (Tasks 0–5 & Extra-Credit Challenge)

> **Course:** Software Engineering — Chapter 08  
> **Topic:** UML 2.5.1 Class Diagrams — domain modelling from nouns, typed attributes, value objects (`«record»`) & enumerations, associations with multiplicity / role / navigability, composition vs aggregation, generalization, interfaces & realization, abstract classes & the Template Method, packages with inward dependencies, diagram → Java 25 + JPA translation, SOLID review of a god class, reverse engineering & Architecture Decision Records (ADRs)  
> **Case Study:** **ITC Campus Library System** (continued from Lab-07)  
> **Author:** `langlang` *(update with your full name before submission)*  
> **Stack:** UML 2.5.1 · Mermaid 11 (`@mermaid-js/mermaid-cli`) · JDK 25 · Maven 3.9 · Spring Boot 4.1.1 · Hibernate 7.4 · H2 · JUnit 6  
> **Estimated Duration:** ≈ 5 hours (Tasks 0–5: 100 points, Challenge: +20 points extra credit)

---

## 📑 Table of Contents

- [📌 Lab-08 Deliverable Summary (graded `README.md` artefacts)](#-lab-08-deliverable-summary-graded-readmemd-artefacts)
- [🎯 Lab Objectives & Notation Cheat-Sheet](#-lab-objectives--notation-cheat-sheet)
- [📊 Grading Rubric & Automatic Deductions](#-grading-rubric--automatic-deductions)
- [🚀 Task 0: Setup (20 min)](#-task-0-setup-20-min)
- [🧱 Task 1: Domain Model from the Use Cases (40 min · 10 pts)](#-task-1-domain-model-from-the-use-cases-40-min--10-pts)
- [🔗 Task 2: Associations, Multiplicity & Navigability (45 min · 15 pts)](#-task-2-associations-multiplicity--navigability-45-min--15-pts)
- [🧬 Task 3: Generalization, Interfaces & Abstract Classes (50 min · 20 pts)](#-task-3-generalization-interfaces--abstract-classes-50-min--20-pts)
- [📦 Task 4: Packages & Implementation Mapping (75 min · 20 pts)](#-task-4-packages--implementation-mapping-75-min--20-pts)
- [🧹 Task 5: SOLID Review of `LibraryManager` (60 min · 25 pts)](#-task-5-solid-review-of-librarymanager-60-min--25-pts)
- [🌟 Challenge: Reverse-Engineer, Reconcile, Decide (+20 pts)](#-challenge-reverse-engineer-reconcile-decide-20-pts)
- [📂 Repository Layout & Artefact Manifest](#-repository-layout--artefact-manifest)
- [⚙️ Clean-Checkout Verification & Submission](#️-clean-checkout-verification--submission)

---

## 📌 Lab-08 Deliverable Summary (graded `README.md` artefacts)

> [!IMPORTANT]
> The lab specification requires `README.md` to contain: **(1)** the noun table + discard sentences (Task 1), **(2)** the composition/aggregation justification table (Task 2), **(3)** the abstract-class-vs-interface paragraph (Task 3), **(4)** the diagram → Java → JPA translation table + JPA-forced deviations (Task 4), **(5)** the smell list and refactoring table (Task 5), and **(6)** the discrepancy table + ADR-0001 / ADR-0002 (Challenge). Each one lives in its task section below; this index links them.

| # | Artefact | Task | Section |
| :-: | :--- | :-: | :--- |
| 1 | Noun table (27 rows) + what was discarded and why | 1 | [Step 1.1](#step-11-noun-table) · [Step 1.3](#step-13-what-was-discarded-and-why) |
| 2 | Whole/part justification table (Book/Copy, Member/Loan) | 2 | [Step 2.2](#step-22-justification-table-composition-aggregation-or-association) |
| 3 | Abstract class vs interface paragraph | 3 | [Step 3.4](#step-34-why-member-is-an-abstract-class-and-notificationchannel-an-interface) |
| 4 | Translation table (12 rows) + JPA-forced deviations | 4 | [Step 4.5](#step-45-translation-table-diagram--java--jpa) |
| 5 | Smell list (8 smells) + refactoring table (8 rows) | 5 | [Step 5.2](#step-52-smells-and-the-solid-principle-each-violates) · [Step 5.4](#step-54-refactoring-table) |
| 6 | Discrepancy table (11 rows) + ADR-0001 + ADR-0002 | ★ | [Step C.2](#step-c2-discrepancy-table-as-is-vs-forward-design) · [Step C.4](#step-c4-architecture-decision-records) |

**Modelling tool:** Mermaid 11 (text-as-code `.mmd` files rendered with `@mermaid-js/mermaid-cli` to PNG). Every Mermaid block in this README is the exact content of the corresponding file in `diagrams/`, so GitHub renders the diagrams inline as well.

---

## 🎯 Lab Objectives & Notation Cheat-Sheet

Lab-07 answered *what* the library must do (use cases). Lab-08 answers *which objects* do it and *how the code is structured*:

```
 Lab-07 use cases ──► Task 1 nouns ──► Task 2 associations ──► Task 3 hierarchy ──► Task 4 packages + JPA code
   (UC-01..UC-08)      (domain model)    (multiplicity,           (abstract, interface,   (diagram == code,
                                          navigability, ◆/◇)       template method)         line for line)
                                                                                                  │
 Challenge: as-is prototype ──► discrepancy table ──► reconciled design + 2 ADRs ◄── Task 5 SOLID refactoring
```

| UML element | Mermaid syntax | Meaning | Java / JPA counterpart |
| :--- | :--- | :--- | :--- |
| Class + attribute | `class Copy { -barcode: String }` | Concept with state | `class Copy { private String barcode; }` |
| Abstract class / operation | `<<abstract>>`, `+maxLoans()* int` | Cannot be instantiated / no body | `abstract class`, `abstract int maxLoans()` |
| Interface | `<<interface>>` | Contract without state | `interface NotificationChannel` |
| Value object | `<<record>>` | Immutable, equality by value | `record Money(...)` + `@Embeddable` |
| Enumeration | `<<enumeration>>` | Fixed set of literals | `enum CopyStatus` + `@Enumerated(STRING)` |
| Navigable association | `A "1" --> "0..*" B : role` | A holds a reference to B | field `List<B> role` in A |
| Two-way association | `A "1" <--> "0..*" B : role` | Both ends navigable | `@OneToMany(mappedBy)` + `@ManyToOne` |
| Composition ◆ | `Whole "1" *-- "1..*" Part` | Part lives and dies with the whole | `@OneToMany(cascade = ALL, orphanRemoval = true)` |
| Aggregation ◇ | `Whole "0..1" o-- "n" Part` | Shared/loose whole–part | plain `@OneToMany` / `@ManyToMany` |
| Generalization | `Parent <\|-- Child` | Child **is a** parent | `extends` + `@Inheritance(JOINED)` |
| Realization | `Interface <\|.. Impl` | Impl fulfils the contract | `implements` |
| Dependency | `A ..> B : «create»` | A uses B transiently | parameter / local variable / `new` |
| Package | `namespace domain { ... }` | Grouping, dependency rule | Java package |

---

## 📊 Grading Rubric & Automatic Deductions

| Component | Points | Full marks when… |
| :--- | :-: | :--- |
| **Task 1 · Domain model** | 10 | 8–12 classes traceable to the noun table; typed attributes; value objects and enumerations annotated; no accessors. |
| **Task 2 · Associations** | 15 | Every line has both multiplicities and a role; navigability follows the use cases; the justification table supports the diamonds chosen. |
| **Task 3 · Generalization & interfaces** | 20 | Abstract `Member` with polymorphic limits, interfaces with realizations, `FeePolicy` template method; Java matches the diagram; `FeePolicyTest` green. |
| **Task 4 · Packages & implementation** | 20 | Five namespaces with inward dependencies; JPA mapping translates composition, inheritance and value objects exactly; sealed `BorrowResult`; `MemberLoanLimitTest` green without Spring. |
| **Task 5 · SOLID review** | 25 | Faithful before-diagram, 6+ smells with principles, after-diagram with all service arrows into domain, complete refactoring table, `FineService` + test implemented. |
| **Code / diagram quality** | 10 | Diagram sources render without warnings; consistent naming between diagrams and code; README readable; commits per task. |
| **★ Challenge** | +20 | As-is diagram with stereotypes, 6+ reconciled discrepancies, two real ADRs, code matches the design and `mvn verify` passes. |
| **Total** | **100 (+20)** | |

> [!CAUTION]
> **Automatic deductions:** −3 per association end without multiplicity (max −15) · −5 per generalization/realization triangle at the wrong end · −5 if any class lists getters/setters · −10 if Java contradicts the diagram (composition drawn but list exposed mutable or not cascaded; `«interface»` drawn but the JPA class injected) · −10 if a diagram is PNG-only without `.mmd` · −10 for committed `target/` or IDE folders · −5 if `service` imports `repository` or `infrastructure`.

---

## 🚀 Task 0: Setup (20 min)

### Step 0.1: Verify the tooling

```bash
java -version                        # openjdk 25
mvn -v                               # Apache Maven 3.9.x
node -v                              # v20 or newer (Mermaid CLI)
npx -y @mermaid-js/mermaid-cli -V    # 11.x, downloaded on first run
```

### Step 0.2: Folder layout

```
lab08/
├── README.md                     noun table · justification table · Task 3 paragraph ·
│                                 translation table · smells · refactoring table · ADRs
├── diagrams/
│   ├── task1-domain.mmd          + .png
│   ├── task2-associations.mmd    + .png
│   ├── task3-hierarchy.mmd       + .png
│   ├── task4-packages.mmd        + .png
│   ├── task5-before.mmd          + .png
│   ├── task5-after.mmd           + .png
│   ├── challenge-asis.mmd        + .png   (challenge)
│   └── challenge-design.mmd      + .png   (challenge)
└── library/                      Spring Boot 4.1.1 project (Tasks 3–5, challenge)
```

### Step 0.3: Generate `library/`

At [start.spring.io](https://start.spring.io): **Maven**, **Java 25**, **Spring Boot 4.1.1**, group `edu.itc`, artifact `library`, dependencies **Spring Data JPA**, **Spring Web MVC**, **Validation**, **H2 Database**. Relevant `pom.xml` part:

```xml
<parent>
  <groupId>org.springframework.boot</groupId>
  <artifactId>spring-boot-starter-parent</artifactId>
  <version>4.1.1</version>
</parent>
<properties><java.version>25</java.version></properties>
<dependencies>
  <dependency><groupId>org.springframework.boot</groupId><artifactId>spring-boot-starter-data-jpa</artifactId></dependency>
  <dependency><groupId>org.springframework.boot</groupId><artifactId>spring-boot-starter-webmvc</artifactId></dependency>
  <dependency><groupId>org.springframework.boot</groupId><artifactId>spring-boot-starter-validation</artifactId></dependency>
  <!-- added in Task 5 / Challenge: JavaMailSender for EmailChannel and the legacy class -->
  <dependency><groupId>org.springframework.boot</groupId><artifactId>spring-boot-starter-mail</artifactId></dependency>
  <dependency><groupId>com.h2database</groupId><artifactId>h2</artifactId><scope>runtime</scope></dependency>
  <dependency><groupId>org.springframework.boot</groupId><artifactId>spring-boot-starter-test</artifactId><scope>test</scope></dependency>
</dependencies>
```

`src/main/resources/application.properties`:

```properties
spring.jpa.show-sql=true
spring.jpa.hibernate.ddl-auto=create-drop
spring.datasource.url=jdbc:h2:mem:library
# EmailChannel needs a JavaMailSender bean; no connection is opened at startup
spring.mail.host=localhost
```

### Step 0.4: Package layout

```bash
cd lab08/library/src/main/java/edu/itc/library
mkdir -p web service domain repository infrastructure config legacy
```

Add `target/`, `.idea/`, `.vscode/`, `node_modules/` to `.gitignore` (−10 deduction otherwise).

### Step 0.5: Render command (repeat for every `.mmd`)

```bash
cd lab08
npx -y @mermaid-js/mermaid-cli -i diagrams/task1-domain.mmd -o diagrams/task1-domain.png -b transparent -s 2
```

### Step 0.6: Lab-07 use cases modelled in this lab

Every class drawn below is traceable to at least one row:

| Use case | Primary actor | Main success scenario (short) |
| :--- | :--- | :--- |
| **UC-01 Register member** | Librarian | Creates a member record as student (student number, programme) or staff (department); the system e-mails a welcome message. |
| **UC-02 Search catalogue** | Member | Searches books by title, author or ISBN; sees how many copies are available and on which shelf. |
| **UC-03 Borrow copy** | Member, Librarian | Librarian scans the copy barcode and member card; the system checks the loan limit (students 5, staff 10) and unpaid fines, creates a loan with a due date (students 14 days, staff 30 days) and marks the copy on loan. |
| **UC-04 Return copy** | Librarian | Closes the loan; if overdue, a fine is issued according to the fee policy; if the book is reserved, the first reservation is notified. |
| **UC-05 Reserve book** | Member | Places a reservation on a book with no available copy; reservations are queued in order. |
| **UC-06 Pay fine** | Member | Pays an open fine by card through the payment gateway; the fine is marked paid. |
| **UC-07 Send overdue notice** | System (scheduled) | Every night, members with overdue loans receive a notice by e-mail or SMS according to their preference. |
| **UC-08 Manage catalogue** | Librarian | Adds books and copies, changes shelf locations, marks copies lost or withdrawn. |

```bash
git checkout -b lab-08
git add lab08/ && git commit -m "chore(lab08): scaffold folders and Spring Boot project"
```

---

## 🧱 Task 1: Domain Model from the Use Cases (40 min · 10 pts)

**Goal:** turn the nouns of the eight use cases into an analysis-level class diagram — 8 to 12 classes, typed attributes, value objects and enumerations marked, **no associations yet**, **no getters/setters**.

> [!NOTE]
> **Class or attribute?** If a noun has attributes of its own or a lifecycle (created → changed → closed), it is a class. *Due date* has neither, so it is `Loan.dueOn`. *Copy* has a barcode, a shelf and a status, so it is a class. *Book* is the bibliographic record (one per ISBN); *Copy* is the physical item (one per barcode) — UC-02 "how many copies are available" only works if both exist.

### Step 1.1: Noun table

| # | Noun (source) | Decision | Reason |
| :-: | :--- | :--- | :--- |
| 1 | book (UC-02, UC-05, UC-08) | **class `Book`** | Bibliographic record with its own attributes (ISBN, title, authors, year); reserved and searched as a unit. |
| 2 | copy (UC-02, UC-03, UC-04, UC-08) | **class `Copy`** | Physical item with barcode, shelf and a status lifecycle (available → on loan → lost/withdrawn). |
| 3 | barcode (UC-03) | attribute of `Copy` | Identifies one copy; plain `String`, no behaviour of its own. |
| 4 | shelf / shelf location (UC-02, UC-08) | attribute of `Copy` | Changed by UC-08 but has no attributes of its own → `Copy.shelf: String`. |
| 5 | ISBN (UC-02) | **value object `Isbn` «record»** | Has a validation rule (format, check digit) and equality by value; typed instead of a bare `String`. |
| 6 | title, author (UC-02) | attributes of `Book` | `title: String`, `authors: List<String>`; no lifecycle (Author would be a class only if we stored biographies). |
| 7 | member (all UCs) | **class `Member`** | Holds name, e-mail, loans, fines; becomes abstract in Task 3. |
| 8 | student (UC-01, UC-03) | subclass of `Member` (Task 3) | Different loan limit/period and own attributes; deferred to the hierarchy task. |
| 9 | staff (UC-01, UC-03) | subclass of `Member` (Task 3) | As above: 10 loans, 30 days, `department`. |
| 10 | student number, programme (UC-01) | attributes of `Student` (Task 3) | Only students have them. |
| 11 | department (UC-01) | attribute of `Staff` (Task 3) | Only staff have it. |
| 12 | member card (UC-03) | discard | Physical token that carries the member id; the system stores the member, not the plastic. |
| 13 | e-mail address (UC-01, UC-07) | **value object `Email` «record»** | Validated format, compared by value, needed by notifications. |
| 14 | loan (UC-03, UC-04, UC-07) | **class `Loan`** | Lifecycle (open → returned), dates, overdue rule. |
| 15 | due date (UC-03) | attribute of `Loan` | `Loan.dueOn: LocalDate`; no own attributes. |
| 16 | loan limit, loan period (UC-03) | operation of `Member` (Task 3) | Varies by member type → polymorphic `maxLoans()`, `loanPeriodDays()`, not stored data. |
| 17 | reservation (UC-04, UC-05) | **class `Reservation`** | Placed, queued, notified, fulfilled/cancelled → lifecycle + `placedAt` timestamp. |
| 18 | queue / order (UC-05) | constraint `{ordered}` (Task 2) | Ordering of reservations per book, not a class. |
| 19 | fine (UC-04, UC-06) | **class `Fine`** | Amount, issue date, paid flag; changes state when paid. |
| 20 | amount / money (UC-04, UC-06) | **value object `Money` «record»** | Amount + currency, arithmetic, never a bare `double`. |
| 21 | fee policy (UC-04) | abstract class `FeePolicy` (Task 3) | Pure behaviour (calculation strategy), no persistent state → design-level, added in Task 3. |
| 22 | librarian (UC-01, UC-03, UC-04, UC-08) | **class `Librarian`** | Actor in Lab-07 but also *data* here: UC-03 records who issued the loan (`badgeNo`). |
| 23 | catalogue (UC-02, UC-08) | discard | The set of all books — that is a query/repository, not an object with state. |
| 24 | payment gateway (UC-06) | interface `PaymentGateway` (Task 3) | External system → port interface at design level, not a domain entity. |
| 25 | card / card payment (UC-06) | discard (token parameter) | Card data is never stored (PCI); it is a `token: String` parameter of `charge()`. |
| 26 | notice / welcome message (UC-01, UC-07) | discard (transient `Notification` in Task 3) | A message that is sent, not stored; at most a parameter object. |
| 27 | preference (e-mail or SMS) (UC-07) | attribute of `Member` (Task 3: enum `ContactPreference`) | Single choice per member; typed when the notification channels arrive. |
| 28 | copy status (UC-03, UC-08) | **enumeration `CopyStatus`** | Fixed literals AVAILABLE, ON_LOAN, RESERVED, LOST, WITHDRAWN. |
| 29 | reservation status (UC-04, UC-05) | **enumeration `ReservationStatus`** | Fixed literals WAITING, NOTIFIED, FULFILLED, CANCELLED. |

**Optional attributes `[0..1]`:** `Loan.returnedOn` (null while the copy is out), `Member.phone` (only needed for SMS notices), `Book.publishedYear` is mandatory.

### Step 1.2: Domain diagram — `diagrams/task1-domain.mmd`

12 classifiers (7 classes, 3 records, 2 enumerations), **no lines**:

```mermaid
classDiagram
direction LR
class Book {
  -isbn: Isbn
  -title: String
  -authors: List~String~
  -publishedYear: int
}
class Copy {
  -barcode: String
  -shelf: String
  -status: CopyStatus
  +markLost() void
}
class Member {
  -name: String
  -email: Email
  -phone: String
}
class Loan {
  -borrowedOn: LocalDate
  -dueOn: LocalDate
  -returnedOn: LocalDate
  +isOverdue(today: LocalDate) boolean
}
class Reservation {
  -placedAt: Instant
  -status: ReservationStatus
}
class Fine {
  -amount: Money
  -issuedOn: LocalDate
  -paid: boolean
  +markPaid() void
}
class Librarian {
  -badgeNo: String
  -name: String
}
class Money {
  <<record>>
  -amount: BigDecimal
  -currency: String
}
class Isbn {
  <<record>>
  -value: String
}
class Email {
  <<record>>
  -address: String
}
class CopyStatus {
  <<enumeration>>
  AVAILABLE
  ON_LOAN
  RESERVED
  LOST
  WITHDRAWN
}
class ReservationStatus {
  <<enumeration>>
  WAITING
  NOTIFIED
  FULFILLED
  CANCELLED
}
note for Loan "returnedOn is optional [0..1]: null while the copy is out"
note for Member "phone is optional [0..1]: only needed for SMS notices"
```

Every operation is demanded by a use case: `Loan.isOverdue()` (UC-04, UC-07), `Copy.markLost()` (UC-08), `Fine.markPaid()` (UC-06). Dates use `LocalDate` (calendar days); `Reservation.placedAt` uses `Instant` (point in time that decides the queue order).

```bash
npx -y @mermaid-js/mermaid-cli -i diagrams/task1-domain.mmd -o diagrams/task1-domain.png -b transparent -s 2
```

### Step 1.3: What was discarded and why

**Catalogue** was discarded because it is just the set of all `Book` records — searching it (UC-02) is a repository query, not an object with its own state. **Notice / welcome message** was discarded because a notification is a message that is *sent* and forgotten, not stored; it reappears only as a transient parameter object in Task 3. **Member card** and **card payment** were discarded because the system stores the member and a payment *token*, never the physical card or the card number (PCI rules), while **due date**, **barcode** and **shelf** became attributes because they have no attributes or lifecycle of their own.

### Task 1 acceptance checklist

- [x] 12 classifiers (8–12), every attribute typed with `-` visibility; `Book` and `Copy` are separate classes.
- [x] Value objects carry `<<record>>`; enumerations carry `<<enumeration>>` with their literals.
- [x] No getter or setter; every operation is demanded by a use case.
- [x] `task1-domain.mmd`, `task1-domain.png` and the noun table (29 rows ≥ 15) are committed.

```bash
git add diagrams/task1-domain.* README.md
git commit -m "feat(lab08): task 1 domain model and noun table" && git tag task-1
```

---

## 🔗 Task 2: Associations, Multiplicity & Navigability (45 min · 15 pts)

**Goal:** connect the classes — every association gets a role label, a multiplicity at both ends and a navigability decision; justify the diamonds for Book/Copy and Member/Loan.

### Step 2.1: Navigability decisions (from the use cases)

An arrow from A to B means **class A gets a field of type B** in Task 4.

| Association | Multiplicity | Navigable | Driven by | Why this direction |
| :--- | :--- | :--- | :--- | :--- |
| `Book *-- Copy : copies` | 1 ↔ 1..* | Book → Copy | UC-02, UC-08 | Count available copies per book; Book creates its copies. A copy never needs its book in the use cases (ADR-0001). |
| `Member <--> Loan : activeLoans / member` | 1 ↔ 0..* | both | UC-03, UC-04 | UC-03 counts the member's active loans; UC-04 needs the loan's member to issue a fine. |
| `Loan --> Copy : copy` | 0..* ↔ 1 | Loan → Copy | UC-04 | Returning closes the loan and frees *its* copy; a copy keeps no loan history. |
| `Loan --> Librarian : issuedBy` | 0..* ↔ 0..1 | Loan → Librarian | UC-03 | Records who issued the loan. **0..1** because UC-03 also lists *Member* as primary actor (self-service kiosk: nobody issues it). |
| `Reservation --> Book : book` | 0..* ↔ 1 | Reservation → Book | UC-05 | Reservations are on a *title*, not a copy; `{ordered}` by `placedAt`. |
| `Reservation --> Member : holder` | 0..3 ↔ 1 | Reservation → Member | UC-04, UC-05 | Notify the holder; a member holds **at most three** reservations. |
| `Fine --> Loan : loan` | 0..1 ↔ 1 | Fine → Loan | UC-04 | A fine belongs to exactly one loan; a loan has at most one fine. |
| `Member --> Fine : openFines` | 1 ↔ 0..* | Member → Fine | UC-03, UC-06 | UC-03 refuses borrowing with unpaid fines; UC-06 lists the member's fines. |

**"Same field twice" check:** `Loan` has no `-copy: Copy` / `-member: Member` attribute and `Fine` has no `-loan: Loan` attribute — those relationships are shown **only** as lines. Value-object attributes (`Money`, `Isbn`, `Email`) stay in the compartments.

### Step 2.2: Justification table (composition, aggregation or association)

| Pair | Part exists alone? | Shared? | Who creates? | Delete cascades? | Decision |
| :--- | :--- | :--- | :--- | :--- | :--- |
| **Book / Copy** | **No** — a copy is a physical instance of exactly one book record and can never be moved to another ISBN. | **No** — one copy belongs to one book only. | **The whole:** `Book.addCopy(barcode, shelf)` (UC-08). | **Yes** — withdrawing/deleting the book removes all of its copies. | **Composition ◆** `Book "1" *-- "1..*" Copy` → `cascade = ALL, orphanRemoval = true` |
| **Member / Loan** | **Yes, in practice** — a loan is meaningless without a member *at creation*, but the library must keep loan history (statistics, audit) after a member leaves; privacy rules demand anonymising, not deleting. | **No**, but a loan is equally "owned" by its `Copy` and `Librarian` — no single whole. | `Member.borrow()` creates it (UC-03), but its lifecycle continues independently (returned, fined, archived). | **No** — deleting a member must not delete the loan history. | **Plain two-way association** `Member "1" <--> "0..*" Loan` (no diamond, no cascade) |

### Step 2.3: Association diagram — `diagrams/task2-associations.mmd`

```mermaid
classDiagram
direction LR
class Book {
  -isbn: Isbn
  -title: String
  -authors: List~String~
  -publishedYear: int
}
class Copy {
  -barcode: String
  -shelf: String
  -status: CopyStatus
  +markLost() void
}
class Member {
  -name: String
  -email: Email
  -phone: String
}
class Loan {
  -borrowedOn: LocalDate
  -dueOn: LocalDate
  -returnedOn: LocalDate
  +isOverdue(today: LocalDate) boolean
}
class Reservation {
  -placedAt: Instant
  -status: ReservationStatus
}
class Fine {
  -amount: Money
  -issuedOn: LocalDate
  -paid: boolean
  +markPaid() void
}
class Librarian {
  -badgeNo: String
  -name: String
}
class Money {
  <<record>>
  -amount: BigDecimal
  -currency: String
}
class Isbn {
  <<record>>
  -value: String
}
class Email {
  <<record>>
  -address: String
}
class CopyStatus {
  <<enumeration>>
  AVAILABLE
  ON_LOAN
  RESERVED
  LOST
  WITHDRAWN
}
class ReservationStatus {
  <<enumeration>>
  WAITING
  NOTIFIED
  FULFILLED
  CANCELLED
}

Book "1" *-- "1..*" Copy : copies
Member "1" <--> "0..*" Loan : activeLoans
Loan "0..*" --> "1" Copy : copy
Loan "0..*" --> "0..1" Librarian : issuedBy
Reservation "0..*" --> "1" Book : book
Reservation "0..3" --> "1" Member : holder
Fine "0..1" --> "1" Loan : loan
Member "1" --> "0..*" Fine : openFines

note for Reservation "{ordered} per Book by placedAt: first come, first served"
note for Loan "returnedOn is optional [0..1]: null while the copy is out"
```

**Line count:** 8 associations × 2 ends = 16 multiplicities, 0 bare ends; 8 role labels. Value-object and enum types remain attribute types (no lines), which keeps the picture readable.

### Task 2 acceptance checklist

- [x] Every association has a multiplicity at both ends and a role label; no bare lines.
- [x] Navigability follows the use cases (Member reaches its active loans; Loan reaches Copy and Member); no field shown twice.
- [x] The justification table answers all four questions for Book/Copy and Member/Loan, and the diamonds match the table.
- [x] `task2-associations.mmd` and `.png` are committed and render without errors.

```bash
git add diagrams/task2-associations.* README.md
git commit -m "feat(lab08): task 2 associations, multiplicities and justification table" && git tag task-2
```

---

## 🧬 Task 3: Generalization, Interfaces & Abstract Classes (50 min · 20 pts)

**Goal:** model the variation — abstract `Member` with `Student`/`Staff` answering the loan limit polymorphically, `NotificationChannel` interface with two realizations, abstract `FeePolicy` with a template method, `PaymentGateway` interface — and write matching plain Java.

### Step 3.1: Hierarchy diagram — `diagrams/task3-hierarchy.mmd`

```mermaid
classDiagram
direction TB
class Member {
  <<abstract>>
  -name: String
  -email: Email
  -phone: String
  -preference: ContactPreference
  +maxLoans()* int
  +loanPeriodDays()* int
  +canBorrow() boolean
}
class Student {
  -studentNo: String
  -programme: String
  +maxLoans() int
  +loanPeriodDays() int
}
class Staff {
  -department: String
  +maxLoans() int
  +loanPeriodDays() int
}
class Book {
  -isbn: Isbn
  -title: String
  -authors: List~String~
  -publishedYear: int
}
class Copy {
  -barcode: String
  -shelf: String
  -status: CopyStatus
  +markLost() void
}
class Loan {
  -borrowedOn: LocalDate
  -dueOn: LocalDate
  -returnedOn: LocalDate
  +isOverdue(today: LocalDate) boolean
  +daysLate(today: LocalDate) long
}
class Fine {
  -amount: Money
  -issuedOn: LocalDate
  -paid: boolean
  +markPaid() void
}
class Reservation {
  -placedAt: Instant
  -status: ReservationStatus
}
class Librarian {
  -badgeNo: String
  -name: String
}
class ContactPreference {
  <<enumeration>>
  EMAIL
  SMS
}
class Notification {
  <<record>>
  -subject: String
  -body: String
}
class Receipt {
  <<record>>
  -reference: String
  -amount: Money
}
class NotificationChannel {
  <<interface>>
  +send(to: Member, n: Notification) void
  +supports(pref: ContactPreference) boolean
}
class EmailChannel {
  +send(to: Member, n: Notification) void
  +supports(pref: ContactPreference) boolean
}
class SmsChannel {
  +send(to: Member, n: Notification) void
  +supports(pref: ContactPreference) boolean
}
class NotificationService {
  +notify(to: Member, n: Notification) void
}
class FeePolicy {
  <<abstract>>
  +compute(loan: Loan, today: LocalDate) Money
  #fee(daysLate: long)* Money
  #cap()* Money
}
class DailyFeePolicy {
  #fee(daysLate: long) Money
  #cap() Money
}
class FlatFeePolicy {
  #fee(daysLate: long) Money
  #cap() Money
}
class PaymentGateway {
  <<interface>>
  +charge(amount: Money, token: String) Receipt
}
class StripePaymentGateway {
  +charge(amount: Money, token: String) Receipt
}
class FineService {
  +assess(loan: Loan, today: LocalDate) Optional~Fine~
  +pay(fine: Fine, token: String) Receipt
}

Member <|-- Student
Member <|-- Staff
NotificationChannel <|.. EmailChannel
NotificationChannel <|.. SmsChannel
FeePolicy <|-- DailyFeePolicy
FeePolicy <|-- FlatFeePolicy
PaymentGateway <|.. StripePaymentGateway

Book "1" *-- "1..*" Copy : copies
Member "1" <--> "0..*" Loan : activeLoans
Loan "0..*" --> "1" Copy : copy
Loan "0..*" --> "0..1" Librarian : issuedBy
Reservation "0..*" --> "1" Book : book
Reservation "0..3" --> "1" Member : holder
Fine "0..1" --> "1" Loan : loan
Member "1" --> "0..*" Fine : openFines
NotificationService "1" --> "1..*" NotificationChannel : channels
FineService "1" --> "1" FeePolicy : policy
FineService "1" --> "1" PaymentGateway : gateway

note for FeePolicy "compute() is final (template method):\nfixed steps, variable amounts"
note for Student "5 loans, 14 days"
note for Staff "10 loans, 30 days"
```

**Triangle check:** all four generalization triangles (`<|--`) sit at `Member` and `FeePolicy`; all three realization triangles (`<|..`, dashed) sit at the interfaces `NotificationChannel` and `PaymentGateway`. Abstract operations carry `*`; the concrete overrides in `Student`, `Staff`, `DailyFeePolicy`, `FlatFeePolicy` do not.

### Step 3.2: Plain Java (no annotations yet) — `library/src/main/java/edu/itc/library/domain/`

`Member`, `Student`, `Staff` are shown in their final JPA form in [Task 4](#step-42-domain-implementation-with-jpa); in Task 3 they are the same code **without** the annotations and without `borrow()`. The fee-policy family, `Money` and the two ports:

```java
// Money.java — value object («record»)
package edu.itc.library.domain;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Objects;

public record Money(BigDecimal amount, String currency) {
    public static final Money ZERO = Money.of("0.00");

    public Money {
        Objects.requireNonNull(amount, "amount");
        Objects.requireNonNull(currency, "currency");
        amount = amount.setScale(2, RoundingMode.HALF_UP);   // 1.5 and 1.50 are the same money
    }
    public static Money of(String amount) { return new Money(new BigDecimal(amount), "EUR"); }
    public Money times(long factor) {
        return new Money(amount.multiply(BigDecimal.valueOf(factor)), currency);
    }
    public Money add(Money other) {
        if (!currency.equals(other.currency)) throw new IllegalArgumentException("currency mismatch");
        return new Money(amount.add(other.amount), currency);
    }
    public boolean isPositive() { return amount.signum() > 0; }
    public static Money min(Money a, Money b) { return a.amount.compareTo(b.amount) <= 0 ? a : b; }
}
```

```java
// FeePolicy.java — abstract class with a final template method
package edu.itc.library.domain;

import java.time.LocalDate;

public abstract class FeePolicy {
    /** Template method: fixed steps, variable amounts. Subclasses cannot change the algorithm. */
    public final Money compute(Loan loan, LocalDate today) {
        long daysLate = loan.daysLate(today);
        if (daysLate <= 0) return Money.ZERO;
        return Money.min(fee(daysLate), cap());
    }
    protected abstract Money fee(long daysLate);
    protected abstract Money cap();
}
```

```java
// DailyFeePolicy.java — 0.50 per day, capped at 20.00
public class DailyFeePolicy extends FeePolicy {
    private static final Money PER_DAY = Money.of("0.50");
    private static final Money CAP = Money.of("20.00");
    @Override protected Money fee(long daysLate) { return PER_DAY.times(daysLate); }
    @Override protected Money cap() { return CAP; }
}

// FlatFeePolicy.java — 5.00 once, no cap
public class FlatFeePolicy extends FeePolicy {
    private static final Money FLAT = Money.of("5.00");
    @Override protected Money fee(long daysLate) { return FLAT; }
    /** "No cap": the cap equals the flat fee, so min(fee, cap) is always the fee. Never null. */
    @Override protected Money cap() { return FLAT; }
}
```

```java
// NotificationChannel.java, PaymentGateway.java — ports («interface»)
public interface NotificationChannel {
    boolean supports(ContactPreference preference);
    void send(Member to, Notification notification);
}

public interface PaymentGateway {
    Receipt charge(Money amount, String token);
}

// ContactPreference.java, Notification.java, Receipt.java, Email.java, Isbn.java
public enum ContactPreference { EMAIL, SMS }
public record Notification(String subject, String body) {}
public record Receipt(String reference, Money amount) {}
public record Email(String address) {
    public Email {
        if (address == null || !address.matches("^[^@\\s]+@[^@\\s]+$"))
            throw new IllegalArgumentException("invalid e-mail: " + address);
    }
}
public record Isbn(String value) {
    public Isbn {
        if (value == null || !value.replace("-", "").matches("\\d{9}[\\dX]|\\d{13}"))
            throw new IllegalArgumentException("invalid ISBN: " + value);
    }
}
```

`Loan.daysLate(today)` lives in `Loan` (the loan knows its own dates — responsibility first):

```java
public long daysLate(LocalDate today) { return ChronoUnit.DAYS.between(dueOn, today); }  // <= 0 when on time
```

`mvn -q compile` passes.

### Step 3.3: `FeePolicyTest` (JUnit 6) — `src/test/java/edu/itc/library/domain/FeePolicyTest.java`

```java
package edu.itc.library.domain;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;
import java.util.UUID;
import org.junit.jupiter.api.Test;

class FeePolicyTest {
    static final LocalDate BORROWED = LocalDate.of(2026, 9, 1);
    static final LocalDate DUE = BORROWED.plusDays(14);          // student loan period

    final FeePolicy daily = new DailyFeePolicy();
    final FeePolicy flat = new FlatFeePolicy();
    final Loan loan = studentLoan();

    private static Loan studentLoan() {
        Member ann = new Student(UUID.randomUUID(), "Ann", new Email("ann@itc.edu"), "S-1001");
        Copy copy = new Book("978-0134685991", "Effective Java").addCopy("BC-1", "A1");
        return switch (ann.borrow(copy, BORROWED)) {
            case Borrowed b -> b.loan();
            case Rejected r -> fail(r.reason());
        };
    }

    @Test void threeDaysLateCostsOneFiftyWithDailyPolicy() {
        assertEquals(Money.of("1.50"), daily.compute(loan, DUE.plusDays(3)));
    }
    @Test void threeDaysLateCostsFiveWithFlatPolicy() {
        assertEquals(Money.of("5.00"), flat.compute(loan, DUE.plusDays(3)));
    }
    @Test void hundredDaysLateIsCappedAtTwenty() {
        assertEquals(Money.of("20.00"), daily.compute(loan, DUE.plusDays(100)));
    }
    @Test void onTimeReturnCostsNothingWithBothPolicies() {
        assertEquals(Money.ZERO, daily.compute(loan, DUE));
        assertEquals(Money.ZERO, flat.compute(loan, DUE));
    }
}
```

```text
$ mvn -q test -Dtest=FeePolicyTest
[INFO] Tests run: 4, Failures: 0, Errors: 0, Skipped: 0
```

### Step 3.4: Why `Member` is an abstract class and `NotificationChannel` an interface

`Member` is an **abstract class** because its subclasses share **state** (`name`, `email`, the list of loans and fines) and a **shared algorithm** (`canBorrow()` / `borrow()` compare the active loans with `maxLoans()`), and only two numbers vary per subtype; an interface cannot hold that state or the common borrowing rule without duplicating it in `Student` and `Staff`, and a student is never "also something else" in the same way — it *is a* member. `NotificationChannel` is an **interface** because a channel has **no state and no shared algorithm** to inherit: `EmailChannel` and `SmsChannel` have nothing in common except the contract `supports()` / `send()`, their implementations wrap completely different technologies, and an adapter class may need to implement several contracts at once (or extend a framework base class), which single inheritance from an abstract class would forbid — so the interface is the cheapest, most flexible contract and the natural *port* for Task 4's dependency inversion.

### Task 3 acceptance checklist

- [x] `Member` is abstract with two abstract operations; `Student`/`Staff` override them with 5/14 and 10/30; triangles point at `Member`.
- [x] `NotificationChannel` and `PaymentGateway` are `«interface»` with dashed realizations from their implementations.
- [x] `FeePolicy.compute()` is a `final` template method; `FeePolicyTest` passes with 4 tests.
- [x] Java classes match the diagram name for name and signature for signature; the README paragraph is written.

```bash
git add diagrams/task3-hierarchy.* library/src README.md
git commit -m "feat(lab08): task 3 hierarchy, interfaces, FeePolicy template method" && git tag task-3
```

---

## 📦 Task 4: Packages & Implementation Mapping (75 min · 20 pts)

**Goal:** organise the design into five packages with inward-pointing dependencies, implement `domain` in Java 25 with records, a sealed result type and JPA annotations that translate the diagram exactly, and prove the loan-limit rule with a plain unit test.

```
            web  (controllers, DTOs)
             │ «import»
             ▼
          service  (use cases)
             │ «import»
             ▼
          domain  (entities, records, ports) ── imports nothing
             ▲                    ▲
  realizes   │                    │  realizes
   ports     │                    │   ports
        repository           infrastructure
   (Spring Data adapters)   (mail, SMS, Stripe)
```

### Step 4.1: Package diagram — `diagrams/task4-packages.mmd`

```mermaid
classDiagram
direction LR
namespace web {
  class LoanController {
    +borrow(req: BorrowRequest) LoanDto
    +giveBack(loanId: UUID) LoanDto
  }
  class MemberController {
    +register(req: RegisterMemberRequest) MemberDto
  }
  class BorrowRequest {
    <<record>>
    -memberId: UUID
    -barcode: String
  }
  class LoanDto {
    <<record>>
    -id: UUID
    -barcode: String
    -dueOn: LocalDate
  }
}
namespace service {
  class LoanService {
    +borrow(memberId: UUID, barcode: String) BorrowResult
    +giveBack(loanId: UUID) Loan
  }
  class FineService {
    +assess(loan: Loan, today: LocalDate) Optional~Fine~
    +pay(fineId: UUID, token: String) Fine
  }
  class NotificationService {
    +notify(to: Member, n: Notification) void
  }
}
namespace domain {
  class Member {
    <<abstract>>
    +borrow(copy: Copy, today: LocalDate) BorrowResult
  }
  class Student
  class Staff
  class Book
  class Copy
  class Loan
  class Fine
  class Reservation
  class BorrowResult {
    <<sealed interface>>
  }
  class LoanRepository {
    <<interface>>
    +save(l: Loan) Loan
    +findOverdue(today: LocalDate) List~Loan~
  }
  class MemberRepository {
    <<interface>>
  }
  class CopyRepository {
    <<interface>>
  }
  class FineRepository {
    <<interface>>
  }
  class NotificationChannel {
    <<interface>>
  }
  class PaymentGateway {
    <<interface>>
  }
  class FeePolicy {
    <<abstract>>
  }
}
namespace repository {
  class JpaLoanRepository {
    <<interface>>
  }
  class JpaMemberRepository {
    <<interface>>
  }
  class JpaCopyRepository {
    <<interface>>
  }
  class JpaFineRepository {
    <<interface>>
  }
}
namespace infrastructure {
  class EmailChannel
  class SmsChannel
  class StripePaymentGateway
}

LoanController --> LoanService : loanService
MemberController ..> MemberRepository
LoanController ..> BorrowRequest
LoanController ..> LoanDto

LoanService --> LoanRepository : loans
LoanService --> MemberRepository : members
LoanService --> CopyRepository : copies
LoanService --> FineService : fines
FineService --> FeePolicy : policy
FineService --> PaymentGateway : gateway
FineService --> FineRepository : repo
NotificationService "1" --> "1..*" NotificationChannel : channels

Member <|-- Student
Member <|-- Staff
Book "1" *-- "1..*" Copy : copies
Member "1" <--> "0..*" Loan : activeLoans
Loan "0..*" --> "1" Copy : copy
Fine "0..1" --> "1" Loan : loan
Reservation "0..*" --> "1" Book : book

LoanRepository <|-- JpaLoanRepository
MemberRepository <|-- JpaMemberRepository
CopyRepository <|-- JpaCopyRepository
FineRepository <|-- JpaFineRepository
NotificationChannel <|.. EmailChannel
NotificationChannel <|.. SmsChannel
PaymentGateway <|.. StripePaymentGateway
```

**Dependency rule check:** no arrow starts in `domain` and ends outside it; every arrow from `repository` and `infrastructure` ends in a `domain` interface (adapters realize ports); `service` points only at `domain` (and at another service of its own package); `web` points only at `service`/`domain`.

### Step 4.2: Domain implementation with JPA

Each public type lives in its own file under `edu/itc/library/domain/`.

```java
// BorrowResult.java, Borrowed.java, Rejected.java
public sealed interface BorrowResult permits Borrowed, Rejected {}
public record Borrowed(Loan loan) implements BorrowResult {}
public record Rejected(String reason) implements BorrowResult {}
```

```java
// Member.java — «abstract», generalization → JOINED inheritance
package edu.itc.library.domain;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.*;

@Entity
@Inheritance(strategy = InheritanceType.JOINED)
public abstract class Member {
    @Id private UUID id;
    private String name;

    @Embedded
    @AttributeOverride(name = "address", column = @Column(name = "email"))
    private Email email;

    private String phone;                                       // [0..1]

    @Enumerated(EnumType.STRING)
    private ContactPreference preference = ContactPreference.EMAIL;

    // Member "1" <--> "0..*" Loan : activeLoans   (two-way, no cascade: loans outlive members)
    @OneToMany(mappedBy = "member")
    private List<Loan> loans = new ArrayList<>();

    // Member "1" --> "0..*" Fine : openFines      (one-way)
    @OneToMany
    @JoinColumn(name = "member_id")
    private List<Fine> fines = new ArrayList<>();

    protected Member() {}                                       // JPA only

    protected Member(UUID id, String name, Email email) {
        this.id = id; this.name = name; this.email = email;
    }

    public abstract int maxLoans();                             // Student 5, Staff 10
    public abstract int loanPeriodDays();                       // Student 14, Staff 30

    public List<Loan> activeLoans() {
        return loans.stream().filter(l -> l.returnedOn() == null).toList();
    }
    public List<Fine> openFines() {
        return fines.stream().filter(f -> !f.paid()).toList();
    }
    public boolean canBorrow() {
        return activeLoans().size() < maxLoans() && openFines().isEmpty();
    }

    public BorrowResult borrow(Copy copy, LocalDate today) {
        if (activeLoans().size() >= maxLoans())
            return new Rejected("loan limit " + maxLoans() + " reached");
        if (copy.status() != CopyStatus.AVAILABLE)
            return new Rejected("copy not available");
        if (!openFines().isEmpty())
            return new Rejected("unpaid fines");
        Loan loan = new Loan(UUID.randomUUID(), this, copy, today, today.plusDays(loanPeriodDays()));
        copy.markOnLoan();
        loans.add(loan);
        return new Borrowed(loan);
    }

    public void addFine(Fine fine) { fines.add(fine); }
    public UUID id() { return id; }
    public Email email() { return email; }
    public String phone() { return phone; }
    public ContactPreference preference() { return preference; }
}
```

```java
// Student.java / Staff.java — subclasses answer the limits polymorphically
@Entity
public class Student extends Member {
    private String studentNo;
    private String programme;
    protected Student() {}
    public Student(UUID id, String name, Email email, String studentNo) {
        super(id, name, email); this.studentNo = studentNo;
    }
    @Override public int maxLoans() { return 5; }
    @Override public int loanPeriodDays() { return 14; }
}

@Entity
public class Staff extends Member {
    private String department;
    protected Staff() {}
    public Staff(UUID id, String name, Email email, String department) {
        super(id, name, email); this.department = department;
    }
    @Override public int maxLoans() { return 10; }
    @Override public int loanPeriodDays() { return 30; }
}
```

```java
// Book.java — composition Book "1" *-- "1..*" Copy
@Entity
public class Book {
    @Id private String isbn;                                    // Isbn record, validated, stored as id
    private String title;
    @ElementCollection private List<String> authors = new ArrayList<>();
    private int publishedYear;

    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "book_isbn", nullable = false)
    private List<Copy> copies = new ArrayList<>();

    protected Book() {}
    public Book(String isbn, String title) {
        this.isbn = new Isbn(isbn).value();
        this.title = title;
    }

    public Copy addCopy(String barcode, String shelf) {         // the whole creates the part
        Copy c = new Copy(barcode, shelf);
        copies.add(c);
        return c;
    }
    public List<Copy> copies() { return List.copyOf(copies); }  // never expose the mutable list
    public long availableCopies() {
        return copies.stream().filter(c -> c.status() == CopyStatus.AVAILABLE).count();
    }
}
```

```java
// Copy.java — part of the composition; no back-reference to Book (ADR-0001)
@Entity
public class Copy {
    @Id private String barcode;
    private String shelf;
    @Enumerated(EnumType.STRING) private CopyStatus status = CopyStatus.AVAILABLE;

    protected Copy() {}
    Copy(String barcode, String shelf) { this.barcode = barcode; this.shelf = shelf; }  // only Book creates

    public void markOnLoan() {
        if (status != CopyStatus.AVAILABLE && status != CopyStatus.RESERVED)
            throw new IllegalStateException("copy " + barcode + " is " + status);
        status = CopyStatus.ON_LOAN;
    }
    public void markAvailable() { status = CopyStatus.AVAILABLE; }
    public void markLost() { status = CopyStatus.LOST; }
    public CopyStatus status() { return status; }
    public String barcode() { return barcode; }
}
```

```java
// Loan.java — multiplicity "1" → @ManyToOne(optional = false); "0..1" → optional
@Entity
public class Loan {
    @Id private UUID id;
    @ManyToOne(optional = false) private Member member;
    @ManyToOne(optional = false) private Copy copy;
    @ManyToOne private Librarian issuedBy;                      // 0..1 (self-service kiosk)
    private LocalDate borrowedOn;
    private LocalDate dueOn;
    private LocalDate returnedOn;                               // [0..1]

    protected Loan() {}
    Loan(UUID id, Member member, Copy copy, LocalDate borrowedOn, LocalDate dueOn) {
        this.id = id; this.member = member; this.copy = copy;
        this.borrowedOn = borrowedOn; this.dueOn = dueOn;
    }

    public boolean isOverdue(LocalDate today) { return returnedOn == null && today.isAfter(dueOn); }
    public long daysLate(LocalDate today) { return ChronoUnit.DAYS.between(dueOn, today); }
    public void close(LocalDate today) { returnedOn = today; copy.markAvailable(); }

    public UUID id() { return id; }
    public Member member() { return member; }
    public Copy copy() { return copy; }
    public LocalDate dueOn() { return dueOn; }
    public LocalDate returnedOn() { return returnedOn; }
}
```

```java
// Fine.java, Reservation.java, Librarian.java
@Entity
public class Fine {
    @Id private UUID id;
    @OneToOne(optional = false) @JoinColumn(unique = true) private Loan loan;   // Fine "0..1" --> "1" Loan
    @Embedded private Money amount;
    private LocalDate issuedOn;
    private boolean paid;
    protected Fine() {}
    public Fine(UUID id, Loan loan, Money amount, LocalDate issuedOn) {
        this.id = id; this.loan = loan; this.amount = amount; this.issuedOn = issuedOn;
    }
    public void markPaid() { paid = true; }
    public Money amount() { return amount; }
    public boolean paid() { return paid; }
}

@Entity
public class Reservation {
    @Id private UUID id;
    @ManyToOne(optional = false) private Book book;
    @ManyToOne(optional = false) private Member holder;
    private Instant placedAt;                                   // {ordered} key
    @Enumerated(EnumType.STRING) private ReservationStatus status = ReservationStatus.WAITING;
    protected Reservation() {}
    public Reservation(UUID id, Book book, Member holder, Instant placedAt) {
        this.id = id; this.book = book; this.holder = holder; this.placedAt = placedAt;
    }
}

@Entity
public class Librarian {
    @Id private String badgeNo;
    private String name;
    protected Librarian() {}
    public Librarian(String badgeNo, String name) { this.badgeNo = badgeNo; this.name = name; }
}
```

`Money` and `Email` get `@Embeddable` on the record declaration (supported by Hibernate 7 / Jakarta Persistence 3.2):

```java
@Embeddable public record Money(BigDecimal amount, String currency) { /* as in Task 3 */ }
@Embeddable public record Email(String address) { /* as in Task 3 */ }
```

### Step 4.3: Repositories — ports in `domain`, adapters in `repository`

```java
// domain/LoanRepository.java
public interface LoanRepository {
    Loan save(Loan loan);
    Optional<Loan> findById(UUID id);
    List<Loan> findOverdue(LocalDate today);
}
// domain/MemberRepository.java, CopyRepository.java, FineRepository.java follow the same pattern
public interface MemberRepository { Optional<Member> findById(UUID id); Member save(Member m); }
public interface CopyRepository   { Optional<Copy> findById(String barcode); }
public interface FineRepository   { Optional<Fine> findById(UUID id); Fine save(Fine f); }
```

```java
// repository/JpaLoanRepository.java — Spring Data derives the implementation
package edu.itc.library.repository;

public interface JpaLoanRepository extends JpaRepository<Loan, UUID>, LoanRepository {
    @Override
    @Query("select l from Loan l where l.returnedOn is null and l.dueOn < :today")
    List<Loan> findOverdue(@Param("today") LocalDate today);
}
```

`LoanService` injects **`LoanRepository`** (domain), never `JpaLoanRepository` — an `import edu.itc.library.repository.*` in `service` would be a DIP violation (−5).

### Step 4.4: `MemberLoanLimitTest` — plain JUnit 6, no Spring context

```java
package edu.itc.library.domain;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;
import java.util.UUID;
import org.junit.jupiter.api.Test;

class MemberLoanLimitTest {
    final LocalDate today = LocalDate.of(2026, 9, 25);
    final Book book = new Book("978-0134685991", "Effective Java");

    @Test void studentCannotExceedFiveLoans() {
        Member ann = new Student(UUID.randomUUID(), "Ann", new Email("ann@itc.edu"), "S-1001");
        for (int i = 0; i < 5; i++) {
            assertInstanceOf(Borrowed.class, ann.borrow(book.addCopy("BC-" + i, "A1"), today));
        }
        BorrowResult sixth = ann.borrow(book.addCopy("BC-6", "A1"), today);
        switch (sixth) {
            case Rejected r -> assertEquals("loan limit 5 reached", r.reason());
            case Borrowed b -> fail("sixth loan must be rejected");
        }
    }

    @Test void staffMayHoldMoreThanFiveLoans() {
        Member bob = new Staff(UUID.randomUUID(), "Bob", new Email("bob@itc.edu"), "Computer Science");
        for (int i = 0; i < 5; i++) bob.borrow(book.addCopy("ST-" + i, "B2"), today);
        switch (bob.borrow(book.addCopy("ST-5", "B2"), today)) {
            case Borrowed b -> assertEquals(6, bob.activeLoans().size());
            case Rejected r -> fail("staff limit is 10, got: " + r.reason());
        }
    }

    @Test void studentDueDateIsFourteenDays() {
        Member ann = new Student(UUID.randomUUID(), "Ann", new Email("ann@itc.edu"), "S-1001");
        switch (ann.borrow(book.addCopy("BC-14", "A1"), today)) {
            case Borrowed b -> assertEquals(today.plusDays(14), b.loan().dueOn());
            case Rejected r -> fail(r.reason());
        }
    }

    @Test void copyOnLoanIsRejectedForAnyone() {
        Copy copy = book.addCopy("BC-X", "A1");
        Member ann = new Student(UUID.randomUUID(), "Ann", new Email("ann@itc.edu"), "S-1001");
        Member bob = new Staff(UUID.randomUUID(), "Bob", new Email("bob@itc.edu"), "CS");
        assertInstanceOf(Borrowed.class, ann.borrow(copy, today));
        switch (bob.borrow(copy, today)) {
            case Rejected r -> assertEquals("copy not available", r.reason());
            case Borrowed b -> fail("a copy on loan must be rejected");
        }
    }
}
```

The `switch` has **no default branch**: `BorrowResult` is sealed, so adding a third result type makes the test stop compiling — exactly what we want.

```text
$ mvn -q test
[INFO] Running edu.itc.library.domain.MemberLoanLimitTest
[INFO] Tests run: 4, Failures: 0, Errors: 0, Skipped: 0
[INFO] Running edu.itc.library.domain.FeePolicyTest
[INFO] Tests run: 4, Failures: 0, Errors: 0, Skipped: 0

$ mvn -q spring-boot:run          # excerpt, spring.jpa.show-sql=true
Hibernate: create table member (id uuid not null, name varchar(255), email varchar(255), ... primary key (id))
Hibernate: create table student (student_no varchar(255), programme varchar(255), id uuid not null, primary key (id))
Hibernate: create table staff (department varchar(255), id uuid not null, primary key (id))
Hibernate: create table copy (barcode varchar(255) not null, shelf varchar(255),
           status varchar(255) check (status in ('AVAILABLE','ON_LOAN','RESERVED','LOST','WITHDRAWN')),
           book_isbn varchar(255) not null, primary key (barcode))
Hibernate: alter table if exists copy add constraint FK... foreign key (book_isbn) references book
Hibernate: alter table if exists student add constraint FK... foreign key (id) references member
```

### Step 4.5: Translation table (diagram → Java → JPA)

| # | Diagram element | Java construct | JPA annotation / mapping |
| :-: | :--- | :--- | :--- |
| 1 | Class `Book` with `-isbn` identifying attribute | `public class Book` with `private String isbn` | `@Entity`, `@Id` on `isbn` |
| 2 | `«abstract» Member` | `public abstract class Member` | `@Entity @Inheritance(strategy = InheritanceType.JOINED)` → table `member` |
| 3 | `Member <\|-- Student`, `Member <\|-- Staff` | `class Student extends Member` | `@Entity` on each subclass → tables `student`, `staff` with FK `id → member` |
| 4 | Abstract op `+maxLoans()* int` | `public abstract int maxLoans()` + `@Override` in subclasses | none (behaviour is not persisted) |
| 5 | `«record» Money`, `«record» Email` as attribute types | `public record Money(...)` | `@Embeddable` on the record, `@Embedded` on the field; `@AttributeOverride` → column `email` |
| 6 | `«enumeration» CopyStatus` | `public enum CopyStatus` | `@Enumerated(EnumType.STRING)` → `check (status in (...))` |
| 7 | Composition `Book "1" *-- "1..*" Copy : copies` | `private List<Copy> copies` created only in `Book.addCopy()`, exposed via `List.copyOf` | `@OneToMany(cascade = CascadeType.ALL, orphanRemoval = true) @JoinColumn(name = "book_isbn", nullable = false)` |
| 8 | `Member "1" <--> "0..*" Loan` (two-way, no diamond) | `List<Loan> loans` in `Member`, `Member member` in `Loan` | `@OneToMany(mappedBy = "member")` + `@ManyToOne(optional = false)` (no cascade) |
| 9 | `Loan "0..*" --> "1" Copy : copy` | `private Copy copy` | `@ManyToOne(optional = false)` (multiplicity 1 → NOT NULL) |
| 10 | `Loan "0..*" --> "0..1" Librarian : issuedBy` | `private Librarian issuedBy` (nullable) | `@ManyToOne` (optional = true by default) |
| 11 | `Fine "0..1" --> "1" Loan : loan` | `private Loan loan` | `@OneToOne(optional = false) @JoinColumn(unique = true)` |
| 12 | `Member "1" --> "0..*" Fine : openFines` (one-way) | `private List<Fine> fines` | `@OneToMany @JoinColumn(name = "member_id")` |
| 13 | `[0..1]` attribute (`returnedOn`, `phone`) | nullable reference type | plain column, nullable |
| 14 | `List~String~ authors` | `List<String>` | `@ElementCollection` |
| 15 | `«interface» LoanRepository` (port) | `public interface LoanRepository` in `domain` | adapter `JpaLoanRepository extends JpaRepository<Loan, UUID>, LoanRepository` with `@Query` |
| 16 | `«sealed interface» BorrowResult` | `sealed interface ... permits Borrowed, Rejected` + 2 records | none (not persisted) |

**Deviations JPA forced (not shown in the diagram):**

1. **Protected no-arg constructors** (`protected Member() {}` etc.) — JPA instantiates entities reflectively; the diagram does not show constructors.
2. **Non-final classes and non-final fields** — Hibernate creates proxy subclasses for lazy loading and sets fields reflectively, so entities cannot be `final` and fields such as `name` cannot be `final` although they never change after construction.
3. **Surrogate `@Id UUID id`** on `Member`, `Loan`, `Fine`, `Reservation` — technical identity, deliberately hidden from the analysis diagram.
4. **`Isbn` stored as `String` `@Id`** — the `Isbn` record validates in the constructor, but an `@EmbeddedId` record for a single column is clumsy; the entity keeps the validated `String`.
5. **`Member.loans` holds all loans** (history), while the diagram role is `activeLoans`; `activeLoans()` is a derived filter (`returnedOn == null`).
6. **Collections are mutable `ArrayList` internally** (JPA needs to replace/track them) but only exposed as `List.copyOf(...)` copies, so the composition cannot be bypassed.
7. **`@AttributeOverride` on `Email`** — the record component is `address`; the column is renamed to `email` to match the schema.

### Task 4 acceptance checklist

- [x] `task4-packages.mmd` uses five namespaces; no relation leaves `domain`; `service` depends only on `domain`.
- [x] JPA mapping translates the diagram: JOINED inheritance, composition with `cascade = ALL, orphanRemoval = true`, `@Embeddable` records, `@ManyToOne(optional = false)` for multiplicity 1.
- [x] `MemberLoanLimitTest` (4 tests, no Spring) and `FeePolicyTest` pass with `mvn -q test`; `BorrowResult` is sealed.
- [x] The application starts on H2; the translation table has 16 rows (≥ 8) plus the list of JPA-forced deviations.

```bash
git add diagrams/task4-packages.* library/ README.md
git commit -m "feat(lab08): task 4 packages, JPA domain mapping, sealed BorrowResult" && git tag task-4
```

---

## 🧹 Task 5: SOLID Review of `LibraryManager` (60 min · 25 pts)

**Goal:** a previous team shipped the library as one class. Draw it as it is, name every SOLID violation, design the replacement as a class diagram, and map each change to the principle that motivated it.

### The god class (given) — committed unchanged as `legacy/LibraryManager.java`

```java
package edu.itc.library.legacy;

@Deprecated(forRemoval = true)   // kept only so reviewers can compare with task5-after.mmd
@Service
public class LibraryManager {
    private final JdbcTemplate jdbc;          // SQL for every table
    private final JavaMailSender mail;        // e-mails
    private final TwilioClient sms;           // SMS
    private final StripeClient stripe;        // card payments
    private final PdfWriter pdf;              // monthly report

    public void borrow(String memberId, String barcode) {
        Map<String, Object> m = jdbc.queryForMap("select * from member where id = ?", memberId);
        int limit = "STUDENT".equals(m.get("type")) ? 5 : "STAFF".equals(m.get("type")) ? 10 : 0;
        int active = jdbc.queryForObject(
            "select count(*) from loan where member_id = ? and returned_on is null", Integer.class, memberId);
        if (active >= limit) throw new IllegalStateException("limit");
        int days = "STUDENT".equals(m.get("type")) ? 14 : 30;
        jdbc.update("insert into loan(...) values (...)", /* ... */ days);
        jdbc.update("update copy set status = 'ON_LOAN' where barcode = ?", barcode);
        mail.send(/* "You borrowed ..." */ null);
    }
    public void returnCopy(String loanId) { /* SQL + computeFine + mail */ }
    public BigDecimal computeFine(String loanId, LocalDate today) {
        Map<String, Object> loan = jdbc.queryForMap("select * from loan where id = ?", loanId);
        long late = ChronoUnit.DAYS.between((LocalDate) loan.get("due_on"), today);
        if ("STAFF".equals(loan.get("member_type"))) return BigDecimal.ZERO;
        BigDecimal fee = BigDecimal.valueOf(0.5).multiply(BigDecimal.valueOf(late));
        return fee.min(BigDecimal.valueOf(20));
    }
    public void chargeFine(String fineId, String cardToken) { /* Stripe call, then "update fine set paid = true" */ }
    public void sendOverdueNotices() { /* for each overdue loan: if pref == 'SMS' sms.send(...) else mail.send(...) */ }
    public void exportCatalogueCsv(Path target) { /* SQL + file I/O */ }
    public void printMonthlyReport(YearMonth m) { /* SQL + pdf */ }
    public void registerMember(MemberForm form) { /* SQL + welcome mail */ }
}
```

> [!NOTE]
> To keep the build green, `TwilioClient`, `StripeClient`, `PdfWriter` and `MemberForm` are minimal stub types inside `legacy/`, and the `legacy` package is **excluded from component scanning** so Spring never tries to create the deprecated bean:
>
> ```java
> @SpringBootApplication
> @ComponentScan(basePackages = "edu.itc.library",
>     excludeFilters = @ComponentScan.Filter(type = FilterType.REGEX, pattern = "edu\\.itc\\.library\\.legacy\\..*"))
> public class LibraryApplication { public static void main(String[] a) { SpringApplication.run(LibraryApplication.class, a); } }
> ```

### Step 5.1: Before-diagram — `diagrams/task5-before.mmd`

Faithful to the code: five fields drawn as associations to **concrete technology classes**, the constructor plus the eight public operations (nine operations in total), and the parameter types as dependencies.

```mermaid
classDiagram
direction LR
class LibraryManager {
  <<service>>
  +LibraryManager(jdbc: JdbcTemplate, mail: JavaMailSender, sms: TwilioClient, stripe: StripeClient, pdf: PdfWriter)
  +borrow(memberId: String, barcode: String) void
  +returnCopy(loanId: String) void
  +computeFine(loanId: String, today: LocalDate) BigDecimal
  +chargeFine(fineId: String, cardToken: String) void
  +sendOverdueNotices() void
  +exportCatalogueCsv(target: Path) void
  +printMonthlyReport(m: YearMonth) void
  +registerMember(form: MemberForm) void
}
class JdbcTemplate
class JavaMailSender
class TwilioClient
class StripeClient
class PdfWriter
class MemberForm

LibraryManager "1" --> "1" JdbcTemplate : jdbc
LibraryManager "1" --> "1" JavaMailSender : mail
LibraryManager "1" --> "1" TwilioClient : sms
LibraryManager "1" --> "1" StripeClient : stripe
LibraryManager "1" --> "1" PdfWriter : pdf
LibraryManager ..> MemberForm

note for LibraryManager "9 operations, 5 technologies, 0 domain types:\nevery arrow lands on a technology class"
```

### Step 5.2: Smells and the SOLID principle each violates

| # | Smell (where) | Principle | One-line explanation |
| :-: | :--- | :-: | :--- |
| 1 | One class does SQL, e-mail, SMS, card payments, CSV export and PDF reports | **S** | "LibraryManager lends copies *and* computes fines *and* sends mail *and* charges cards *and* prints reports" — five reasons to change in one class. |
| 2 | `"STUDENT".equals(type) ? 5 : "STAFF".equals(type) ? 10 : 0` and the same switch for `days` in `borrow()` | **O** | Adding an *Alumni* member type (2 loans, 7 days) means editing `borrow()`; the class is not closed for modification. |
| 3 | `if ("STAFF".equals(member_type)) return BigDecimal.ZERO;` inside `computeFine()` | **L** | A hidden special case: callers cannot treat all members uniformly; the "fine contract" silently behaves differently for one subtype. |
| 4 | The fine rule lives in three places: `computeFine()`, `returnCopy()` (calls + mails it) and `chargeFine()` (updates `paid`), with `0.5` / `20` hard-coded | **S / O** | A change of tariff touches several methods; the rule cannot be swapped (e.g. flat fee) without editing code. |
| 5 | `private final StripeClient stripe;` (also `TwilioClient`, `JavaMailSender`, `PdfWriter`) | **D** | High-level policy depends on low-level vendor details; changing payment provider or testing without Stripe is impossible. |
| 6 | `if pref == 'SMS' sms.send(...) else mail.send(...)` in `sendOverdueNotices()` | **O / D** | A third channel (push, Telegram) requires editing the branch; the policy knows every concrete channel. |
| 7 | `JdbcTemplate` + `Map<String, Object>` everywhere; no `Member`, `Loan` objects | **D / S** | Business rules are buried in SQL strings and untyped maps; persistence detail and domain logic are inseparable. |
| 8 | A report job or a CSV exporter must depend on the whole `LibraryManager` (with `borrow`, `chargeFine`, …) | **I** | Clients are forced to depend on operations they never call; a read-only report should see a read-only interface. |

### Step 5.3: After-diagram — `diagrams/task5-after.mmd`

Services on the left point only at `domain` interfaces/entities; adapters on the right realize them. Applying the slide-24 rule ("no service class has more than four associations; if it does, split it"), the Task 4 `LoanService` (5 needs once notifications are added) is split into **`LoanService`** (UC-03 borrow) and **`ReturnService`** (UC-04 return).

```mermaid
classDiagram
direction LR
namespace service {
  class LoanService {
    +borrow(memberId: UUID, barcode: String) BorrowResult
  }
  class ReturnService {
    +giveBack(loanId: UUID) Loan
  }
  class FineService {
    +assess(loan: Loan, today: LocalDate) Optional~Fine~
    +issue(loan: Loan, today: LocalDate) Optional~Fine~
    +pay(fineId: UUID, token: String) Fine
  }
  class NotificationService {
    +notify(to: Member, n: Notification) void
    +notifyNextReservation(returned: Copy) void
    +sendOverdueNotices(today: LocalDate) void
  }
  class MemberService {
    +register(member: Member) Member
  }
  class CatalogueService {
    +exportCatalogue(target: Path) void
  }
  class ReportService {
    +monthlyReport(m: YearMonth) void
  }
}
namespace domain {
  class Member {
    <<abstract>>
    +maxLoans()* int
    +loanPeriodDays()* int
    +borrow(copy: Copy, today: LocalDate) BorrowResult
  }
  class Student {
    +maxLoans() int
    +loanPeriodDays() int
  }
  class Staff {
    +maxLoans() int
    +loanPeriodDays() int
  }
  class LoanRepository {
    <<interface>>
  }
  class LoanQueries {
    <<interface>>
    +loansIn(m: YearMonth) List~Loan~
  }
  class MemberRepository {
    <<interface>>
  }
  class CopyRepository {
    <<interface>>
  }
  class BookRepository {
    <<interface>>
  }
  class FineRepository {
    <<interface>>
  }
  class ReservationRepository {
    <<interface>>
  }
  class FeePolicy {
    <<abstract>>
    +compute(loan: Loan, today: LocalDate) Money
  }
  class NotificationChannel {
    <<interface>>
  }
  class PaymentGateway {
    <<interface>>
  }
  class ReportWriter {
    <<interface>>
  }
  class CatalogueExporter {
    <<interface>>
  }
}
namespace repository {
  class JpaLoanRepository {
    <<interface>>
  }
}
namespace infrastructure {
  class DailyFeePolicy
  class EmailChannel
  class SmsChannel
  class StripePaymentGateway
  class PdfReportWriter
  class CsvCatalogueExporter
}

LoanService --> MemberRepository : members
LoanService --> CopyRepository : copies
LoanService --> LoanRepository : loans
ReturnService --> LoanRepository : loans
ReturnService --> FineService : fines
ReturnService --> NotificationService : notifications
FineService --> FeePolicy : policy
FineService --> PaymentGateway : gateway
FineService --> FineRepository : fines
NotificationService "1" --> "1..*" NotificationChannel : channels
NotificationService --> ReservationRepository : reservations
NotificationService --> LoanQueries : overdue
MemberService --> MemberRepository : members
MemberService --> NotificationService : welcome
CatalogueService --> BookRepository : books
CatalogueService --> CatalogueExporter : exporter
ReportService --> LoanQueries : loans
ReportService --> ReportWriter : writer

Member <|-- Student
Member <|-- Staff
LoanRepository <|-- JpaLoanRepository
LoanQueries <|-- JpaLoanRepository
FeePolicy <|-- DailyFeePolicy
NotificationChannel <|.. EmailChannel
NotificationChannel <|.. SmsChannel
PaymentGateway <|.. StripePaymentGateway
ReportWriter <|.. PdfReportWriter
CatalogueExporter <|.. CsvCatalogueExporter
```

> [!NOTE]
> `DailyFeePolicy` is a pure domain rule and stays in `edu.itc.library.domain` in the code (as in Task 3); it is drawn next to the adapters only to show that it is the *configured realization* chosen by `@Bean` in `config/LibraryConfig`. JDK value types (`LocalDate`, `Clock`, `UUID`) are not drawn as associations, exactly like `String`.

**Slide-24 check:** every arrow that *leaves* the `service` package ends in a `domain` interface, abstract class or entity (arrows between two services stay inside the package). Associations per service: `LoanService` 3, `ReturnService` 3, `FineService` 3, `NotificationService` 3, `MemberService` 2, `CatalogueService` 2, `ReportService` 2 — all ≤ 4. The member-type switch is gone, replaced by `Member.maxLoans()` / `loanPeriodDays()` polymorphism.

### Step 5.4: Refactoring table

| # | Change | Principle | Before | After |
| :-: | :--- | :-: | :--- | :--- |
| 1 | Split `LibraryManager` into seven services | **SRP** | 1 class, 9 operations, 5 technologies | `LoanService`, `ReturnService`, `FineService`, `NotificationService`, `MemberService`, `CatalogueService`, `ReportService` — one reason to change each |
| 2 | Member-type string switch → polymorphic limits | **OCP, LSP** | `"STUDENT".equals(type) ? 5 : ...` in `borrow()` | `Member.maxLoans()` / `loanPeriodDays()` overridden in `Student`, `Staff` (an `Alumni` subclass needs no service change) |
| 3 | Fine rule extracted into a template-method hierarchy | **SRP, OCP** | `0.5 × late, min 20` hard-coded in `computeFine()`, repeated in `returnCopy()` / `chargeFine()` | `FeePolicy.compute()` (final) + `DailyFeePolicy` / `FlatFeePolicy`; `FineService.assess()` only delegates |
| 4 | Staff exemption made an honest subtype | **LSP** | `if ("STAFF".equals(member_type)) return BigDecimal.ZERO;` | If the exemption is kept: `StaffFeePolicy extends FeePolicy` with `fee()` = `Money.ZERO` — same contract, no hidden `if` |
| 5 | Payment provider behind a port | **DIP** | `private final StripeClient stripe;` | `FineService --> «interface» PaymentGateway` ◁·· `StripePaymentGateway` (infrastructure) |
| 6 | Channel branch replaced by a list of channels | **OCP, DIP** | `if pref == 'SMS' sms.send(...) else mail.send(...)` | `NotificationService "1" --> "1..*" NotificationChannel`; picks `channel.supports(member.preference())` |
| 7 | Raw SQL replaced by repository ports | **DIP, SRP** | `jdbc.queryForMap("select * from member ...")` → `Map<String,Object>` | `MemberRepository`, `LoanRepository`, `CopyRepository` in `domain`; Spring Data adapters in `repository` |
| 8 | Read-only interface for reporting | **ISP** | Report code reaches loans through the whole `LibraryManager` (and would get `save()`) | `ReportService --> «interface» LoanQueries` (read-only), realized by the same `JpaLoanRepository` |
| 9 | PDF / CSV technology behind ports | **DIP** | `private final PdfWriter pdf;` + file I/O in the manager | `«interface» ReportWriter` ◁·· `PdfReportWriter`, `«interface» CatalogueExporter` ◁·· `CsvCatalogueExporter` |

### Step 5.5: Implement row 3 for real — `FineService` + `LibraryConfig` + `FineServiceTest`

```java
// service/FineService.java — adds no rule of its own; the policy decides
package edu.itc.library.service;

import edu.itc.library.domain.*;
import java.time.LocalDate;
import java.util.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class FineService {
    private final FeePolicy policy;
    private final PaymentGateway gateway;
    private final FineRepository fines;

    public FineService(FeePolicy policy, PaymentGateway gateway, FineRepository fines) {
        this.policy = policy; this.gateway = gateway; this.fines = fines;
    }

    /** Pure delegation: the amount comes from the injected FeePolicy. */
    public Optional<Fine> assess(Loan loan, LocalDate today) {
        Money amount = policy.compute(loan, today);
        return amount.isPositive()
                ? Optional.of(new Fine(UUID.randomUUID(), loan, amount, today))
                : Optional.empty();
    }

    @Transactional
    public Optional<Fine> issue(Loan loan, LocalDate today) {
        return assess(loan, today).map(fine -> {
            loan.member().addFine(fine);
            return fines.save(fine);
        });
    }

    @Transactional
    public Fine pay(UUID fineId, String cardToken) {
        Fine fine = fines.findById(fineId).orElseThrow(() -> new NoSuchElementException("fine " + fineId));
        gateway.charge(fine.amount(), cardToken);
        fine.markPaid();
        return fines.save(fine);
    }
}
```

```java
// config/LibraryConfig.java — DailyFeePolicy is the default FeePolicy bean
package edu.itc.library.config;

import edu.itc.library.domain.DailyFeePolicy;
import edu.itc.library.domain.FeePolicy;
import java.time.Clock;
import org.springframework.context.annotation.*;

@Configuration
public class LibraryConfig {
    @Bean FeePolicy feePolicy() { return new DailyFeePolicy(); }
    @Bean Clock clock() { return Clock.systemDefaultZone(); }
}
```

```java
// src/test/java/edu/itc/library/service/FineServiceTest.java — no Spring context
package edu.itc.library.service;

import static org.junit.jupiter.api.Assertions.*;

import edu.itc.library.domain.*;
import java.time.LocalDate;
import java.util.*;
import org.junit.jupiter.api.Test;

class FineServiceTest {
    static final LocalDate BORROWED = LocalDate.of(2026, 9, 1);
    static final LocalDate DUE = BORROWED.plusDays(14);

    /** Fake policy: always 7.00 when late, whatever the number of days. */
    final FeePolicy fake = new FeePolicy() {
        @Override protected Money fee(long daysLate) { return Money.of("7.00"); }
        @Override protected Money cap() { return Money.of("7.00"); }
    };
    final PaymentGateway unusedGateway = (amount, token) -> { throw new AssertionError("not used"); };
    final FineService service = new FineService(fake, unusedGateway, null);

    private static Loan studentLoan() {
        Member ann = new Student(UUID.randomUUID(), "Ann", new Email("ann@itc.edu"), "S-1001");
        Copy copy = new Book("978-0134685991", "Effective Java").addCopy("BC-1", "A1");
        return switch (ann.borrow(copy, BORROWED)) {
            case Borrowed b -> b.loan();
            case Rejected r -> fail(r.reason());
        };
    }

    @Test void assessDelegatesToPolicy() {
        Optional<Fine> fine = service.assess(studentLoan(), DUE.plusDays(3));
        assertEquals(Money.of("7.00"), fine.orElseThrow().amount());   // not 1.50: the service adds no rule
    }

    @Test void onTimeLoanProducesNoFine() {
        assertEquals(Optional.empty(), service.assess(studentLoan(), DUE));
    }
}
```

```text
$ mvn -q test -Dtest=FineServiceTest
[INFO] Tests run: 2, Failures: 0, Errors: 0, Skipped: 0
  assessDelegatesToPolicy     fake policy returned 7.00, service returned 7.00
  onTimeLoanProducesNoFine    Optional.empty()
```

### Task 5 acceptance checklist

- [x] The before-diagram is faithful to the code (five technology associations, nine operations); the README names 8 smells (≥ 6) with their SOLID letter.
- [x] In the after-diagram every arrow leaving `service` ends in `domain`; the member-type switch is replaced by polymorphism.
- [x] The refactoring table has 9 rows (≥ 6), each mapping a concrete change to a principle with before and after elements.
- [x] `FineService` delegates to an injected `FeePolicy`; `FineServiceTest` passes with a fake policy and no Spring context.

```bash
git add diagrams/task5-* library/ README.md
git commit -m "refactor(lab08): task 5 SOLID review of LibraryManager, FineService with injected FeePolicy" && git tag task-5
```

---

## 🌟 Challenge: Reverse-Engineer, Reconcile, Decide (+20 pts)

**Scenario:** the faculty already runs a Spring Boot prototype written before any diagram existed. Reverse-engineer a class diagram from its 15-class inventory, compare it with the forward design (Tasks 3–5), produce a reconciled diagram with stereotypes, and record two decisions as ADRs.

### The existing codebase (inventory)

| # | Package | Class | Content |
| :-: | :--- | :--- | :--- |
| 1 | `web` | `MemberController` | fields: `MemberService memberService`; methods: `register(RegisterMemberRequest) ResponseEntity<MemberDto>`, `get(UUID id) MemberDto` |
| 2 | `web` | `LoanController` | fields: `LoanService loanService`; methods: `borrow(BorrowRequest) LoanDto`, `giveBack(UUID loanId) LoanDto` |
| 3 | `web` | `RegisterMemberRequest` | record: `String name, String email, String kind, String studentNo, String department` |
| 4 | `web` | `MemberDto` | record: `UUID id, String name, String kind, int activeLoans` |
| 5 | `service` | `MemberService` | fields: `MemberRepository members; JavaMailSender mail`; methods: `register(RegisterMemberRequest) Member`, `find(UUID) Member` |
| 6 | `service` | `LoanService` | fields: `LoanRepository loans; CopyRepository copies; MemberRepository members; Clock clock; FeePolicy feePolicy; JavaMailSender mail`; methods: `borrow(UUID memberId, String barcode) Loan`, `giveBack(UUID loanId) Loan` |
| 7 | `service` | `FineService` | fields: `FineRepository fines; StripeClient stripe`; methods: `pay(UUID fineId, String cardToken) Fine` |
| 8 | `domain` | `Member` (abstract) | `@Entity @Inheritance(JOINED)`; fields: `UUID id; String name; String email; @OneToMany(mappedBy="member") List<Loan> loans`; methods: `maxLoans()* int; loanPeriodDays()* int; borrow(Copy, LocalDate) BorrowResult` |
| 9 | `domain` | `Student extends Member` | fields: `String studentNo`; `maxLoans()=5, loanPeriodDays()=14` |
| 10 | `domain` | `Staff extends Member` | fields: `String department`; `maxLoans()=10, loanPeriodDays()=30` |
| 11 | `domain` | `Loan` | `@Entity`; fields: `UUID id; @ManyToOne Member member; @ManyToOne Copy copy; LocalDate borrowedOn, dueOn, returnedOn` |
| 12 | `domain` | `Copy` | `@Entity`; fields: `String barcode; CopyStatus status; @ManyToOne Book book` |
| 13 | `domain` | `Book` | `@Entity`; fields: `String isbn; String title; @OneToMany(mappedBy="book", cascade=ALL, orphanRemoval=true) List<Copy> copies` |
| 14 | `repository` | `JpaLoanRepository` | `interface extends JpaRepository<Loan, UUID>, LoanRepository` (`LoanRepository`, `MemberRepository`, `CopyRepository`, `FineRepository` are interfaces in `domain`) |
| 15 | `infrastructure` | `EmailChannel` | `implements NotificationChannel`; fields: `JavaMailSender sender` (nothing injects `NotificationChannel` yet) |

### Step C.1: As-is diagram — `diagrams/challenge-asis.mmd`

**19 classifiers** (15 inventory classes + the 4 domain repository interfaces) in 5 namespaces, each with a stereotype. Class-typed fields are associations (multiplicity from the JPA annotation: `@ManyToOne` without `optional = false` is `0..1`); parameter/return types are dependencies. Framework types (`JavaMailSender`, `StripeClient`, `Clock`) and types referenced but missing from the inventory are drawn outside the namespaces as `«external»` / `«missing»` — kept ugly on purpose, because a faithful picture of the problem is what convinces reviewers.

```mermaid
classDiagram
direction LR
namespace web {
  class MemberController {
    <<controller>>
    +register(req: RegisterMemberRequest) ResponseEntity~MemberDto~
    +get(id: UUID) MemberDto
  }
  class LoanController {
    <<controller>>
    +borrow(req: BorrowRequest) LoanDto
    +giveBack(loanId: UUID) LoanDto
  }
  class RegisterMemberRequest {
    <<dto>>
    +name: String
    +email: String
    +kind: String
    +studentNo: String
    +department: String
  }
  class MemberDto {
    <<dto>>
    +id: UUID
    +name: String
    +kind: String
    +activeLoans: int
  }
}
namespace service {
  class MemberService {
    <<service>>
    +register(req: RegisterMemberRequest) Member
    +find(id: UUID) Member
  }
  class LoanService {
    <<service>>
    +borrow(memberId: UUID, barcode: String) Loan
    +giveBack(loanId: UUID) Loan
  }
  class FineService {
    <<service>>
    +pay(fineId: UUID, cardToken: String) Fine
  }
}
namespace domain {
  class Member {
    <<entity>>
    -id: UUID
    -name: String
    -email: String
    +maxLoans()* int
    +loanPeriodDays()* int
    +borrow(copy: Copy, today: LocalDate) BorrowResult
  }
  class Student {
    <<entity>>
    -studentNo: String
    +maxLoans() int
    +loanPeriodDays() int
  }
  class Staff {
    <<entity>>
    -department: String
    +maxLoans() int
    +loanPeriodDays() int
  }
  class Loan {
    <<entity>>
    -id: UUID
    -borrowedOn: LocalDate
    -dueOn: LocalDate
    -returnedOn: LocalDate
  }
  class Copy {
    <<entity>>
    -barcode: String
    -status: CopyStatus
  }
  class Book {
    <<entity>>
    -isbn: String
    -title: String
  }
  class LoanRepository {
    <<repository>>
  }
  class MemberRepository {
    <<repository>>
  }
  class CopyRepository {
    <<repository>>
  }
  class FineRepository {
    <<repository>>
  }
}
namespace repository {
  class JpaLoanRepository {
    <<repository>>
  }
}
namespace infrastructure {
  class EmailChannel {
    <<component>>
    +send(to: Member, n: Notification) void
  }
}
class JavaMailSender {
  <<external>>
}
class StripeClient {
  <<external>>
}
class Clock {
  <<external>>
}
class FeePolicy {
  <<missing>>
}
class NotificationChannel {
  <<missing>>
}
class Fine {
  <<missing>>
}
class BorrowRequest {
  <<missing>>
}
class LoanDto {
  <<missing>>
}
class BorrowResult {
  <<missing>>
}

MemberController "1" --> "1" MemberService : memberService
LoanController "1" --> "1" LoanService : loanService
MemberController ..> RegisterMemberRequest
MemberController ..> MemberDto
LoanController ..> BorrowRequest
LoanController ..> LoanDto

MemberService "1" --> "1" MemberRepository : members
MemberService "1" --> "1" JavaMailSender : mail
MemberService ..> RegisterMemberRequest
LoanService "1" --> "1" LoanRepository : loans
LoanService "1" --> "1" CopyRepository : copies
LoanService "1" --> "1" MemberRepository : members
LoanService "1" --> "1" Clock : clock
LoanService "1" --> "1" FeePolicy : feePolicy
LoanService "1" --> "1" JavaMailSender : mail
LoanService ..> Loan
FineService "1" --> "1" FineRepository : fines
FineService "1" --> "1" StripeClient : stripe
FineService ..> Fine

Member <|-- Student
Member <|-- Staff
Member "0..1" <--> "0..*" Loan : loans
Loan "0..*" --> "0..1" Copy : copy
Book "0..1" *-- "0..*" Copy : copies
Copy "0..*" --> "0..1" Book : book
Member ..> Copy
Member ..> BorrowResult

LoanRepository <|-- JpaLoanRepository
NotificationChannel <|.. EmailChannel
EmailChannel "1" --> "1" JavaMailSender : sender

note for LoanService "6 associations, 2 of them to framework types"
note for EmailChannel "exists, but nothing injects NotificationChannel"
note for Copy "Book/Copy navigable both ways (mappedBy + @ManyToOne)"
```

### Step C.2: Discrepancy table (as-is vs forward design)

| ID | As-is (prototype) | Forward design (Tasks 4/5) | Impact | Decision |
| :-: | :--- | :--- | :--- | :--- |
| **D1** | `Member.email` is a `String` | `Email` `«record»` `@Embeddable` with validation | Invalid addresses reach the database; no type safety | **Fix** — embed `Email` with `@AttributeOverride(column = "email")` |
| **D2** | `Book`/`Copy` bidirectional (`mappedBy` + `Copy.book`) | One-way `Book "1" *-- "1..*" Copy` with `@JoinColumn(book_isbn)` | Two fields to keep in sync; copies could be re-parented | **Fix** — ADR-0001 |
| **D3** | `LoanService` has 6 dependencies incl. `JavaMailSender` and `FeePolicy` | ≤ 4 associations, all into `domain`; borrow and return split | Violates SRP and the slide-24 rule; hard to test | **Fix** — split `LoanService` (borrow) / `ReturnService` (return) |
| **D4** | `FineService` depends on `StripeClient` | `FineService --> «interface» PaymentGateway` | DIP violation; provider lock-in; tests need Stripe | **Fix** — `PaymentGateway` port + `StripePaymentGateway` adapter |
| **D5** | `RegisterMemberRequest.kind` is a free `String` discriminator (`"STUDENT"`/`"STAFF"`) | Subtype chosen by the type system | Typos create invalid members; the string switch reappears | **Fix** — `@NotNull MemberKind kind` enum; one exhaustive `switch` in the web mapper creates `Student`/`Staff` |
| **D6** | `Fine` and `Reservation` entities are missing | Both entities with associations (Task 2) | UC-04 (fine issued), UC-05, UC-06 cannot be implemented | **Fix** — add `Fine`, `Reservation`, `FineRepository`, `ReservationRepository` |
| **D7** | `EmailChannel` exists, but nothing injects `NotificationChannel` | `NotificationService "1" --> "1..*" NotificationChannel` | Dead code; e-mail sent directly from services | **Fix** — ADR-0002 |
| **D8** | `MemberService` holds a `JavaMailSender` | Welcome mail through `NotificationService` | Same as D7: technology in a service | **Fix** — ADR-0002 |
| **D9** | `MemberService.register(RegisterMemberRequest)` takes a `web` DTO | `service` must not depend on `web` | Dependency points outward (service → web) | **Fix** — controller maps the DTO to a `Member`; `register(Member)` |
| **D10** | `Loan.member` / `Loan.copy` are `@ManyToOne` without `optional = false` → multiplicity `0..1` | Multiplicity `1` | A loan without copy/member can be persisted | **Fix** — `@ManyToOne(optional = false)` |
| **D11** | `Clock` injected in `LoanService`; `Member` hierarchy + `BorrowResult` | Same ideas in the design | Good: testable time, polymorphic limits, sealed result | **Keep** — not a defect |

### Step C.3: Reconciled design — `diagrams/challenge-design.mmd`

Keeps what is good in the prototype (the `Member` hierarchy, `BorrowResult`, `Clock`) and applies every **Fix** row; each fix is labelled with its discrepancy ID.

```mermaid
classDiagram
direction LR
namespace web {
  class MemberController {
    <<controller>>
    +register(req: RegisterMemberRequest) MemberDto
    +get(id: UUID) MemberDto
  }
  class LoanController {
    <<controller>>
    +borrow(req: BorrowRequest) LoanDto
    +giveBack(loanId: UUID) LoanDto
  }
  class RegisterMemberRequest {
    <<dto>>
    +name: String
    +email: String
    +kind: MemberKind
    +studentNo: String
    +department: String
  }
  class MemberDto {
    <<dto>>
  }
  class BorrowRequest {
    <<dto>>
  }
  class LoanDto {
    <<dto>>
  }
}
namespace service {
  class MemberService {
    <<service>>
    +register(member: Member) Member
    +find(id: UUID) Member
  }
  class LoanService {
    <<service>>
    +borrow(memberId: UUID, barcode: String) BorrowResult
  }
  class ReturnService {
    <<service>>
    +giveBack(loanId: UUID) Loan
  }
  class FineService {
    <<service>>
    +issue(loan: Loan, today: LocalDate) Optional~Fine~
    +pay(fineId: UUID, cardToken: String) Fine
  }
  class NotificationService {
    <<service>>
    +notify(to: Member, n: Notification) void
    +notifyNextReservation(returned: Copy) void
  }
}
namespace domain {
  class Member {
    <<entity>>
    -name: String
    -email: Email
    +maxLoans()* int
    +loanPeriodDays()* int
    +borrow(copy: Copy, today: LocalDate) BorrowResult
  }
  class Student {
    <<entity>>
  }
  class Staff {
    <<entity>>
  }
  class Loan {
    <<entity>>
  }
  class Copy {
    <<entity>>
  }
  class Book {
    <<entity>>
  }
  class Fine {
    <<entity>>
  }
  class Reservation {
    <<entity>>
  }
  class BorrowResult {
    <<sealed>>
  }
  class LoanRepository {
    <<repository>>
  }
  class MemberRepository {
    <<repository>>
  }
  class CopyRepository {
    <<repository>>
  }
  class FineRepository {
    <<repository>>
  }
  class ReservationRepository {
    <<repository>>
  }
  class FeePolicy {
    <<abstract>>
  }
  class NotificationChannel {
    <<interface>>
  }
  class PaymentGateway {
    <<interface>>
  }
}
namespace repository {
  class JpaLoanRepository {
    <<repository>>
  }
  class JpaReservationRepository {
    <<repository>>
  }
}
namespace infrastructure {
  class EmailChannel {
    <<component>>
  }
  class SmsChannel {
    <<component>>
  }
  class StripePaymentGateway {
    <<component>>
  }
}

MemberController --> MemberService : memberService
LoanController --> LoanService : loanService
LoanController --> ReturnService : returnService
MemberController ..> RegisterMemberRequest
MemberController ..> MemberDto
LoanController ..> BorrowRequest
LoanController ..> LoanDto

MemberService --> MemberRepository : members
MemberService --> NotificationService : welcome
LoanService --> MemberRepository : members
LoanService --> CopyRepository : copies
LoanService --> LoanRepository : loans
LoanService ..> Loan : «create»
ReturnService --> LoanRepository : loans
ReturnService --> FineService : fines
ReturnService --> NotificationService : notifications
FineService --> FeePolicy : policy
FineService --> PaymentGateway : gateway
FineService --> FineRepository : fines
NotificationService "1" --> "1..*" NotificationChannel : channels
NotificationService --> ReservationRepository : reservations

Member <|-- Student
Member <|-- Staff
Member "1" <--> "0..*" Loan : activeLoans
Loan "0..*" --> "1" Copy : copy
Book "1" *-- "1..*" Copy : copies
Fine "0..1" --> "1" Loan : loan
Member "1" --> "0..*" Fine : openFines
Reservation "0..*" --> "1" Book : book
Reservation "0..3" --> "1" Member : holder
Member ..> BorrowResult

LoanRepository <|-- JpaLoanRepository
ReservationRepository <|-- JpaReservationRepository
NotificationChannel <|.. EmailChannel
NotificationChannel <|.. SmsChannel
PaymentGateway <|.. StripePaymentGateway

note for Member "D1: email is the Email record"
note for Book "D2 / ADR-0001: one-way, Copy has no book field"
note for LoanService "D3: split from ReturnService, 3 associations, all into domain"
note for FineService "D4: PaymentGateway port instead of StripeClient"
note for RegisterMemberRequest "D5: kind is the MemberKind enum"
note for Reservation "D6: Fine and Reservation added"
note for NotificationService "D7, D8 / ADR-0002: the only path to mail and SMS"
note for MemberService "D9: takes a domain Member, not a web DTO"
note for Loan "D10: member and copy are optional = false"
```

### Step C.4: Architecture Decision Records

> Stored as `docs/adr/0001-book-copy-unidirectional.md` and `docs/adr/0002-notifications-through-channel.md`; reproduced here.

---

#### ADR-0001: Book–Copy association is unidirectional (Book → Copy)

**Status:** accepted | **Date:** 2026-09-25

##### Context

The prototype maps `Book`/`Copy` both ways: `Book.copies` (`mappedBy = "book"`) and `Copy.book` (`@ManyToOne`). Our domain model (Task 2) treats Book/Copy as a **composition**: a copy is created by its book (`Book.addCopy()`), never moves to another ISBN and is deleted with it. The use cases navigate only one way: UC-02 counts available copies *per book*, UC-08 adds copies to a book, and UC-03/UC-04 work with a copy identified by its barcode and never need its book — except UC-04's "is this book reserved?", which is a query, not a navigation. A bidirectional JPA association costs a second field that must be kept in sync by hand (helper methods on both sides) and lets code re-parent a copy via `copy.setBook(other)`, which breaks the composition.

##### Decision

We map Book–Copy one-way: `Book` owns `@OneToMany(cascade = ALL, orphanRemoval = true) @JoinColumn(name = "book_isbn", nullable = false) List<Copy> copies`, and `Copy` has **no** `book` field.

##### Alternatives

- **Keep the prototype's bidirectional mapping** (`mappedBy` + `@ManyToOne Copy.book`): convenient `copy.book()` navigation, but two fields to synchronise, re-parenting becomes possible and the class diagram would show navigability no use case needs. *Rejected.*
- **One-way Copy → Book** (`@ManyToOne` only, no collection): simple schema, but the whole could no longer create, cascade and orphan-remove its parts — the composition would be invisible in code. *Rejected.*

##### Consequences

- ✅ The code matches the diagram (`Book "1" *-- "1..*" Copy`); the composition is enforced: copies are created only through `Book.addCopy()`, exposed as `List.copyOf()`, and deleted with the book.
- ✅ No synchronisation bugs; `Copy` stays a small entity.
- ⚠️ Finding the book of a copy needs a query. UC-04 uses `ReservationRepository.findFirstWaitingFor(barcode)` with a JPQL join `Reservation r join r.book b join b.copies c where c.barcode = :barcode`.
- ⚠️ Hibernate issues an extra `update copy set book_isbn = ?` for a unidirectional `@OneToMany @JoinColumn` insert; acceptable at library scale (we watch it in the SQL log).

---

#### ADR-0002: Notifications go through `NotificationChannel`; services never see `JavaMailSender`

**Status:** accepted | **Date:** 2026-09-25

##### Context

In the prototype `LoanService` and `MemberService` both hold a `JavaMailSender` and send e-mail themselves, while an `EmailChannel implements NotificationChannel` exists that nothing injects. UC-07 requires notices by **e-mail or SMS according to the member's preference**, UC-01 a welcome message and UC-04 a "reservation ready" message. Sending mail from services couples use-case logic to Spring Mail (DIP), duplicates message plumbing (SRP), forces an `if (pref == SMS)` branch into every service (OCP) and makes unit tests need a mail server.

##### Decision

We route every notification through `NotificationService`, which holds `"1..*"` `NotificationChannel` ports (`EmailChannel`, `SmsChannel` in `infrastructure`) and picks the first channel whose `supports(member.preference())` is true; no class in `service` has a field of a `org.springframework.mail` type.

##### Alternatives

- **Keep `JavaMailSender` in the services** (prototype): least code today, but no SMS without editing every service and no test without a mail server. *Rejected.*
- **Spring application events** (`ApplicationEventPublisher` + `@EventListener` in infrastructure): very loose coupling, but the flow becomes implicit, ordering/transaction semantics (`@TransactionalEventListener`) must be learned, and the class diagram no longer shows who notifies whom. *Rejected for now; revisit if notifications become asynchronous.*

##### Consequences

- ✅ A new channel (push, Telegram) is one new class implementing `NotificationChannel` — no service changes (OCP).
- ✅ `NotificationService` is unit-testable with two fake channels; `LoanService`/`MemberService` lose a dependency each.
- ⚠️ Spring must find at least one `NotificationChannel` bean; the constructor fails fast on an empty list (multiplicity `1..*`).
- ⚠️ Mail is still sent synchronously inside the transaction; a failing SMTP server makes the return/registration fail. We accept this for the prototype and watch it (candidate for an outbox later).

---

### Step C.5: Implement both ADRs in `library/`

**ADR-0001** is already implemented by the Task 4 `Book`/`Copy` code (no `Copy.book` field). Querying "first waiting reservation for a returned copy":

```java
// domain/ReservationRepository.java
public interface ReservationRepository {
    Reservation save(Reservation reservation);
    Optional<Reservation> findFirstWaitingFor(String barcode);
}

// repository/JpaReservationRepository.java
public interface JpaReservationRepository extends JpaRepository<Reservation, UUID>, ReservationRepository {
    @Query("""
           select r from Reservation r join r.book b join b.copies c
           where c.barcode = :barcode
             and r.status = edu.itc.library.domain.ReservationStatus.WAITING
           order by r.placedAt""")
    List<Reservation> waitingFor(@Param("barcode") String barcode, Pageable page);

    @Override
    default Optional<Reservation> findFirstWaitingFor(String barcode) {
        return waitingFor(barcode, PageRequest.of(0, 1)).stream().findFirst();
    }
}
```

**ADR-0002** — `NotificationService` and the channels:

```java
// service/NotificationService.java
@Service
public class NotificationService {
    private final List<NotificationChannel> channels;          // "1..*"
    private final ReservationRepository reservations;

    public NotificationService(List<NotificationChannel> channels, ReservationRepository reservations) {
        if (channels.isEmpty()) throw new IllegalStateException("at least one NotificationChannel required");
        this.channels = List.copyOf(channels);
        this.reservations = reservations;
    }

    public void notify(Member to, Notification notification) {
        channels.stream()
                .filter(c -> c.supports(to.preference()))
                .findFirst()
                .orElseThrow(() -> new IllegalStateException("no channel for " + to.preference()))
                .send(to, notification);
    }

    public void notifyNextReservation(Copy returned) {
        reservations.findFirstWaitingFor(returned.barcode()).ifPresent(r -> {
            r.markNotified();
            notify(r.holder(), new Notification("Your reservation is ready",
                    "Copy " + returned.barcode() + " is waiting for you at the desk."));
        });
    }
}
```

```java
// infrastructure/EmailChannel.java
@Component
public class EmailChannel implements NotificationChannel {
    private final JavaMailSender sender;
    public EmailChannel(JavaMailSender sender) { this.sender = sender; }
    @Override public boolean supports(ContactPreference p) { return p == ContactPreference.EMAIL; }
    @Override public void send(Member to, Notification n) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(to.email().address());
        message.setSubject(n.subject());
        message.setText(n.body());
        sender.send(message);
    }
}

// infrastructure/SmsChannel.java — adapter stub until an SMS provider contract exists
@Component
public class SmsChannel implements NotificationChannel {
    private static final Logger log = LoggerFactory.getLogger(SmsChannel.class);
    @Override public boolean supports(ContactPreference p) { return p == ContactPreference.SMS; }
    @Override public void send(Member to, Notification n) { log.info("SMS to {}: {}", to.phone(), n.subject()); }
}
```

The services after the fixes (D3, D8, D9) — no technology types left:

```java
@Service @Transactional
public class LoanService {
    private final MemberRepository members;
    private final CopyRepository copies;
    private final LoanRepository loans;
    private final Clock clock;
    // constructor omitted
    public BorrowResult borrow(UUID memberId, String barcode) {
        Member member = members.findById(memberId).orElseThrow();
        Copy copy = copies.findById(barcode).orElseThrow();
        BorrowResult result = member.borrow(copy, LocalDate.now(clock));
        if (result instanceof Borrowed(Loan loan)) loans.save(loan);
        return result;
    }
}

@Service @Transactional
public class ReturnService {
    private final LoanRepository loans;
    private final FineService fines;
    private final NotificationService notifications;
    private final Clock clock;
    // constructor omitted
    public Loan giveBack(UUID loanId) {
        LocalDate today = LocalDate.now(clock);
        Loan loan = loans.findById(loanId).orElseThrow();
        loan.close(today);
        fines.issue(loan, today);
        notifications.notifyNextReservation(loan.copy());
        return loans.save(loan);
    }
}

@Service @Transactional
public class MemberService {
    private final MemberRepository members;
    private final NotificationService notifications;
    // constructor omitted
    public Member register(Member member) {                      // D9: domain type, not the web DTO
        Member saved = members.save(member);
        notifications.notify(saved, new Notification("Welcome to the ITC library", "Your card is active."));
        return saved;
    }
}
```

The web mapper is the single place where the `MemberKind` enum (D5) chooses the subtype — an exhaustive `switch` without `default`:

```java
Member member = switch (req.kind()) {
    case STUDENT -> new Student(UUID.randomUUID(), req.name(), new Email(req.email()), req.studentNo());
    case STAFF   -> new Staff(UUID.randomUUID(), req.name(), new Email(req.email()), req.department());
};
```

**Additional tests** (bringing the total to 12):

```java
// src/test/java/edu/itc/library/service/NotificationServiceTest.java
class NotificationServiceTest {
    @Test void smsPreferenceIsRoutedToTheSmsChannel() {
        List<String> sent = new ArrayList<>();
        NotificationChannel email = fake(ContactPreference.EMAIL, "email", sent);
        NotificationChannel sms   = fake(ContactPreference.SMS,   "sms",   sent);
        Member bob = new Staff(UUID.randomUUID(), "Bob", new Email("bob@itc.edu"), "CS");
        bob.preferContact(ContactPreference.SMS);

        new NotificationService(List.of(email, sms), null).notify(bob, new Notification("Overdue", "..."));

        assertEquals(List.of("sms"), sent);
    }
    private static NotificationChannel fake(ContactPreference p, String name, List<String> sent) {
        return new NotificationChannel() {
            public boolean supports(ContactPreference pref) { return pref == p; }
            public void send(Member to, Notification n) { sent.add(name); }
        };
    }
}

// src/test/java/edu/itc/library/AdrComplianceTest.java — guards both ADRs
class AdrComplianceTest {
    @Test void adr0001AndAdr0002AreHonoured() {
        assertTrue(Arrays.stream(Copy.class.getDeclaredFields()).noneMatch(f -> f.getType() == Book.class),
                "ADR-0001: Copy must not reference Book");
        for (Class<?> s : List.of(LoanService.class, ReturnService.class, MemberService.class,
                                  FineService.class, NotificationService.class)) {
            assertTrue(Arrays.stream(s.getDeclaredFields())
                            .noneMatch(f -> f.getType().getName().startsWith("org.springframework.mail")),
                    "ADR-0002: " + s.getSimpleName() + " must not see JavaMailSender");
        }
    }
}
```

```text
$ mvn -q verify
[INFO] Tests run: 12, Failures: 0, Errors: 0, Skipped: 0
[INFO] BUILD SUCCESS
```

(4 `MemberLoanLimitTest` + 4 `FeePolicyTest` + 2 `FineServiceTest` + 1 `NotificationServiceTest` + 1 `AdrComplianceTest` = 12.)

### Challenge acceptance checklist

- [x] The as-is diagram contains all 19 classifiers with stereotypes, every class-typed field as an association and every parameter type as a dependency.
- [x] The discrepancy table has 11 rows (≥ 6) and every fix in the design diagram traces to one of them (notes `D1`–`D10`).
- [x] Two ADRs with Context, Decision, Alternatives and Consequences; the code implements both decisions (guarded by `AdrComplianceTest`).
- [x] `mvn -q verify` passes and the design diagram obeys "every arrow leaving `service` ends in `domain`" (`LoanService` has 3 associations).

```bash
git add diagrams/challenge-* docs/adr library/ README.md
git commit -m "feat(lab08): challenge as-is/design diagrams, discrepancy table, ADR-0001/0002 implemented" && git tag challenge
```

---

## 📂 Repository Layout & Artefact Manifest

```
lab08/
├── README.md                                   # all graded tables, paragraph and ADRs (this file)
├── diagrams/
│   ├── task1-domain.mmd         + .png         # Task 1: 12 classifiers, no lines
│   ├── task2-associations.mmd   + .png         # Task 2: 8 associations, both multiplicities, roles, ◆
│   ├── task3-hierarchy.mmd      + .png         # Task 3: abstract Member, interfaces, FeePolicy template
│   ├── task4-packages.mmd       + .png         # Task 4: 5 namespaces, inward dependencies
│   ├── task5-before.mmd         + .png         # Task 5: LibraryManager god class as it is
│   ├── task5-after.mmd          + .png         # Task 5: SOLID design, every service arrow into domain
│   ├── challenge-asis.mmd       + .png         # Challenge: reverse-engineered prototype (19 classifiers)
│   └── challenge-design.mmd     + .png         # Challenge: reconciled design (D1–D10)
├── docs/adr/
│   ├── 0001-book-copy-unidirectional.md
│   └── 0002-notifications-through-channel.md
└── library/
    ├── pom.xml
    └── src/
        ├── main/java/edu/itc/library/
        │   ├── LibraryApplication.java          # excludes legacy/ from component scan
        │   ├── web/                             # LoanController, MemberController, DTO records
        │   ├── service/                         # LoanService, ReturnService, FineService, NotificationService, MemberService, ...
        │   ├── domain/                          # entities, records, enums, BorrowResult, FeePolicy family, ports
        │   ├── repository/                      # JpaLoanRepository, JpaMemberRepository, JpaCopyRepository, ...
        │   ├── infrastructure/                  # EmailChannel, SmsChannel, StripePaymentGateway, PdfReportWriter, ...
        │   ├── config/LibraryConfig.java        # @Bean FeePolicy (DailyFeePolicy), @Bean Clock
        │   └── legacy/LibraryManager.java       # @Deprecated god class + stubs, unchanged for comparison
        ├── main/resources/application.properties
        └── test/java/edu/itc/library/
            ├── domain/MemberLoanLimitTest.java  # 4 tests, no Spring
            ├── domain/FeePolicyTest.java        # 4 tests
            ├── service/FineServiceTest.java     # 2 tests, fake FeePolicy
            ├── service/NotificationServiceTest.java   # challenge
            └── AdrComplianceTest.java                 # challenge
```

---

## ⚙️ Clean-Checkout Verification & Submission

```bash
cd lab08

# 1. Render every diagram (fails loudly on a syntax error)
for f in diagrams/*.mmd; do
  npx -y @mermaid-js/mermaid-cli -i "$f" -o "${f%.mmd}.png" -b transparent -s 2
done

# 2. Build and run all tests
cd library && mvn -q verify
# [INFO] Tests run: 12, Failures: 0, Errors: 0, Skipped: 0
# [INFO] BUILD SUCCESS

# 3. Check the dependency rule: service must not import repository or infrastructure (−5 otherwise)
grep -rnE "import edu\.itc\.library\.(repository|infrastructure)" src/main/java/edu/itc/library/service && echo "VIOLATION" || echo "OK"

# 4. Make sure no build output or IDE folders are tracked (−10 otherwise)
git ls-files | grep -E "(^|/)(target|\.idea|\.vscode|node_modules)/" && echo "REMOVE THESE" || echo "OK"

# 5. Milestone tags
git tag -l   # task-1 task-2 task-3 task-4 task-5 challenge
```

**Merge request:** branch `lab-08`, title `Lab-08 – <your name>`. In the MR description paste the [Task 5 refactoring table](#step-54-refactoring-table) and link [ADR-0001](#adr-0001-bookcopy-association-is-unidirectional-book--copy) and [ADR-0002](#adr-0002-notifications-go-through-notificationchannel-services-never-see-javamailsender).
