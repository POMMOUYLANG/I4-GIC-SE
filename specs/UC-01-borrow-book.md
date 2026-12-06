# USE CASE UC-01: Borrow book

- **Scope:** Campus Library System (system use case)
- **Level:** User goal (sea level)
- **Primary Actor:** Member (`Student` or `Staff`)
- **Supporting Actors:** University IdP (`«system»`, via `UC-11 Authenticate`)
- **Goal in Context:** Borrow an available physical copy from the library and leave with an active loan recorded until the calculated due date.
- **Stakeholders and Interests:**
  - **Member:** Wants fast, self-service borrowing with a clear due date and an accurate loan record.
  - **Librarian:** Wants circulation policies (fine limits, active reservation holds, loan quotas) enforced automatically without manual intervention.
  - **Library Director (offstage):** Wants accurate inventory tracking, strict enforcement of the `10.00` fine threshold (`R4`), and zero unrecorded loans.
- **Preconditions:**
  - The physical copy presented is registered in the Campus Library System catalogue with a readable copy identifier.
- **Minimal Guarantee:**
  - No loan record is created, the copy's circulation status and any existing reservation queue remain unchanged, and any authentication rejection is logged.
- **Success Guarantee:**
  - A new `ACTIVE` loan record links the Member and the copy with a due date set according to member role (`Student`: 28 days; `Staff`: 56 days); the copy status is `ON_LOAN`; if the copy was held for this Member under `R3`, that reservation is marked `FULFILLED`.
- **Trigger:** Member presents a university card and a physical book copy to borrow (at a desk terminal or a self-service kiosk).

## Main Success Scenario

1. Member presents the university card to initiate borrowing.
2. System authenticates the Member via the University IdP (`UC-11 Authenticate`).
3. System verifies that the Member's unpaid fine balance does not exceed `10.00` (`R4`) and that the Member is below the maximum concurrent loan limit.
4. Member identifies the physical copy to borrow.
5. System verifies that the copy is `AVAILABLE` (or `ON_HOLD` specifically for this Member within its 3-day hold window under `R3`).
6. System computes the loan due date from the Member's role (`Student`: 28 days from today; `Staff`: 56 days from today).
7. System records the `ACTIVE` loan, updates the copy status to `ON_LOAN`, and marks any matching pickup hold for this Member as `FULFILLED`.
8. System confirms the completed loan and provides the loan details and due date to the Member.

## Extensions (Alternate Flows)

- **2a. University IdP rejects the university card (expired, revoked, or unknown credential) or is unreachable:**
  - 2a1. System informs the Member that identity verification failed and logs the failed attempt.
  - 2a2. Use case fails *(Minimal Guarantee holds)*.
- **3a. Member owes an outstanding unpaid fine strictly above `10.00` (`R4`):**
  - 3a1. System refuses borrowing, states the unpaid fine total, and informs the Member that unpaid fines must be reduced to `10.00` or below (`UC-04 Pay fine`).
  - 3a2. Use case fails *(Minimal Guarantee holds)*.
- **3b. Member has reached the maximum allowed active loans:**
  - 3b1. System refuses borrowing and lists the Member's active loans and earliest due dates.
  - 3b2. Use case fails *(Minimal Guarantee holds)*.
- **5a. The copy is currently `ON_HOLD` (reserved) for another Member within its 3-day hold window (`R3`):**
  - 5a1. System refuses borrowing of this copy, informs the Member that the copy is held for another patron, and offers to place a reservation (`UC-03 Reserve book`).
  - 5a2. Use case fails *(Minimal Guarantee holds)*.
- **5b. The copy is marked `DAMAGED` or `WITHDRAWN` (`R6`):**
  - 5b1. System refuses borrowing and instructs the Member to hand the copy to a Librarian.
  - 5b2. Use case fails *(Minimal Guarantee holds)*.

## Special Requirements
- **Performance:** Loan eligibility verification and loan recording (excluding external University IdP network round-trip) shall complete within 2 seconds at the 95th percentile.
- **Security & Privacy (`R10`):** The Campus Library System never stores or logs member passwords or raw OIDC credentials.

## Business Rules Referenced
- **R3:** A reserved copy is held exclusively for the next queued Member for **3 days** after availability notification.
- **R4:** Late returns accrue **0.50 per day**; a Member with total unpaid fines **above 10.00** (`> 10.00`) cannot borrow.

## Open Issues
- **OQ-2:** Confirm maximum concurrent active loans for `Student` (e.g., 5 copies) versus `Staff` (e.g., 15 copies) with the Library Director.
