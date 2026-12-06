# Requirements Traceability Matrix — Campus Library System

## 1. Two-Way Traceability Matrix (`R1`–`R10` × `UC-01`–`UC-12`)

| Req | UC01 | UC02 | UC03 | UC04 | UC05 | UC06 | UC07 | UC08 | UC09 | UC10 | UC11 | UC12 | Test class (JUnit 6) |
| :--- | :---: | :---: | :---: | :---: | :---: | :---: | :---: | :---: | :---: | :---: | :---: | :---: | :--- |
| **R1** *(Borrow at desk/kiosk w/ card)* | `x` | | | | | | | | | | `x` | | `BorrowBookTest`, `AuthenticateTest` |
| **R2** *(Return closes loan immediately)* | | `x` | | | | | | | | | `x` | | `ReturnBookTest` |
| **R3** *(Reserve loaned book; 3-day hold)* | `x (5a)` | `x (5a)` | `x` | | | | | | | | `x` | | `ReserveBookTest`, `BorrowBookTest`, `ReturnBookTest` |
| **R4** *(0.50/day fine; > 10.00 block)* | `x (3a)` | `x (4a)` | | `x` | | | | | `x` | | | | `BorrowBookTest`, `ReturnBookTest`, `PayFineTest`, `WaiveFineTest` |
| **R5** *(Pay fines online via CampusPay)* | | | | `x` | | | | | | | `x` | | `PayFineTest` |
| **R6** *(Librarian manages catalogue)* | `x (5b)` | `x (6a)` | | | | | `x` | | | | | | `ManageCatalogueTest` |
| **R7** *(Extend loan or waive fine w/ reason)* | | | | | | | | `x` | `x` | | | | `ExtendLoanTest`, `WaiveFineTest` |
| **R8** *(3 e-mail notifications via Mail Relay)* | | `x (4a,5a)` | `x` | | | | | | | `x` | | | `SendDueDateRemindersTest` (`Clock.fixed(...)`), `ReturnBookTest`, `ReserveBookTest` |
| **R9** *(Search & account; anonymous search)* | | | | | `x` | `x` | | | | | `x` | | `SearchCatalogueTest`, `ViewMyAccountTest` |
| **R10** *(University IdP card auth; no pwd)* | `x` | `x` | `x` | `x` | | `x` | | | | | `x` | `x` | `AuthenticateTest` |
| **OQ-1** *(Director interview: Staff purchase)* | | | | | | | | | | | `x` | `x` | `RequestPurchaseTest` *(tracked under `OQ-1`)* |

---

## 2. Planned JUnit 6 Test Classes & Scenario Methods

### Test Class Mapping (One JUnit 6 Class per Use Case)

| Use Case ID | Use Case Name | Planned JUnit 6 Test Class | Testing Strategy (Ch. 06 Alignment) |
| :--- | :--- | :--- | :--- |
| **UC-01** | Borrow book | `BorrowBookTest` | Service unit test (`@ExtendWith(MockitoExtension.class)`) + `@WebMvcTest` |
| **UC-02** | Return book | `ReturnBookTest` | Service unit test + `@DataJpaTest` atomic transaction check |
| **UC-03** | Reserve book | `ReserveBookTest` | Service unit test + FIFO queue expiry test with `Clock.fixed(...)` |
| **UC-04** | Pay fine | `PayFineTest` | Service unit test + `@RestClientTest` (`MockRestServiceServer` for CampusPay) |
| **UC-05** | Search catalogue | `SearchCatalogueTest` | `@DataJpaTest` derived query test + `@WebMvcTest` anonymous `Visitor` access test |
| **UC-06** | View my account | `ViewMyAccountTest` | `@WebMvcTest` authenticated `Member` slice test |
| **UC-07** | Manage catalogue | `ManageCatalogueTest` | Service & `@PreAuthorize("hasRole('LIBRARIAN')")` security test |
| **UC-08** | Extend loan | `ExtendLoanTest` | Service unit test verifying due-date update & mandatory reason |
| **UC-09** | Waive fine | `WaiveFineTest` | Service unit test verifying unpaid balance reduction & audit reason |
| **UC-10** | Send due-date reminders | `SendDueDateRemindersTest` | Deterministic batch test injecting `java.time.Clock.fixed(...)` + `@Mock MailRelayPort` |
| **UC-11** | Authenticate | `AuthenticateTest` | Security filter / OIDC adapter test mocking `IdentityProviderPort` |
| **UC-12** | Request purchase | `RequestPurchaseTest` | Role hierarchy test (`ROLE_STAFF` allowed, `ROLE_STUDENT` `403 Forbidden`) |

### Scenario Test Methods for the Three Fully Dressed Specifications (`UC-01`, `UC-02`, `UC-04`)

- **`BorrowBookTest` (`specs/UC-01-borrow-book.md` & `.feature`):**
  - `mainSuccessScenario()`
  - `ext2aCardRejected()`
  - `ext3aFineAboveLimit()`
  - `ext3bLoanQuotaExceeded()`
  - `ext5aCopyReservedForAnotherMember()`
  - `ext5bCopyDamagedOrWithdrawn()`
- **`ReturnBookTest` (`specs/UC-02-return-book.md`):**
  - `mainSuccessScenario()`
  - `ext2aAnonymousDropOffWhenCardFails()`
  - `ext4aLateReturnCreatesFineQueuesEmailAndOffersPayFine()`
  - `ext5aReservedTitlePlacesThreeDayHoldAndQueuesEmail()`
  - `ext6aDamagedCopyFlaggedForLibrarian()`
- **`PayFineTest` (`specs/UC-04-pay-fine.md`):**
  - `mainSuccessScenario()`
  - `ext2aCardRejected()`
  - `ext3aZeroUnpaidBalance()`
  - `ext6aCampusPayDeclinesPayment()`
  - `ext6bCampusPayUnreachableRetriesThenFails()`

---

## 3. Bidirectional Traceability Findings & Concrete Resolutions

1. **Forward Direction (`Requirement -> Use Case` — Coverage Gap Check):**
   - **Finding F-1 (`R8` Fine-Issued & Reservation-Ready E-mail Coverage):** `R8` specifies three distinct notifications (*due-date reminder 2 days before*, *reservation ready*, and *fine issued*). Only the 2-day reminder is a standalone time-triggered use case (`UC-10`); without explicit scenario steps in `UC-02`, the *fine-issued* e-mail would have zero coverage!
   - **Resolution:** Added explicit step `4a2` (*"System queues a fine-issued notification e-mail to the borrower via the Mail Relay"*) and step `5a2` (*"System queues a reservation-ready notification e-mail to the waiting Member via the Mail Relay"*) in `specs/UC-02-return-book.md`, and connected `UC02 --- Mail` in `library-final.puml` (avoiding creating a false micro-step ellipse).
2. **Backward Direction (`Use Case -> Requirement` — Gold-Plating Check):**
   - **Finding B-1 (`UC-12 Request purchase` lacks a numbered `R1`–`R10` row):** Inverting the matrix revealed that column `UC12` has no `x` in `R1`–`R10`, because it originated from a follow-up remark in the director interview (*"staff may suggest titles to buy"*) used in Task 3 to differentiate `Staff` from `Student`.
   - **Resolution:** Recorded formal Open Question **`OQ-1`** for the Product Owner (Library Director): *"Confirm whether `UC-12 Request purchase` belongs in Release 1 scope (`Could-have`) or should be deferred to Release 2."* Annotated `UC-12` directly in `library-final.puml` with `Tracked as OQ-1`.
3. **Testability Direction (`Use Case -> Test` — Verification Check):**
   - **Finding T-1 (`UC-10 Send due-date reminders` & `R3` 3-day hold expiry depend on wall-clock time):** Calling `LocalDate.now()` or `Thread.sleep()` would violate Lab 06 deterministic testing rules.
   - **Resolution:** Inject `java.time.Clock` into circulation and reminder services and test `SendDueDateRemindersTest` and `ReserveBookTest` with `Clock.fixed(Instant.parse("2026-10-15T06:00:00Z"), ZoneOffset.UTC)`, verifying exact 2-day reminder selection and 3-day hold expiration in sub-millisecond unit tests.
