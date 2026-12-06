# USE CASE UC-02: Return book

- **Scope:** Campus Library System (system use case)
- **Level:** User goal (sea level)
- **Primary Actor:** Member (`Student` or `Staff`)
- **Supporting Actors:** University IdP (`«system»`, via `UC-11 Authenticate`), Mail Relay (`«system»`)
- **Goal in Context:** Return a borrowed physical copy so the active loan is closed immediately and any resulting overdue fine or next reservation hold is recorded.
- **Stakeholders and Interests:**
  - **Member:** Wants immediate confirmation that the loan is closed (`R2`) so no further overdue days accrue, with the option to pay any late fine right away.
  - **Waiting Member (offstage):** Wants prompt e-mail notification (`R8`) and a guaranteed 3-day hold (`R3`) as soon as a reserved title is returned.
  - **Librarian:** Wants returned copies routed accurately between reshelving, the 3-day reservation hold shelf, and damaged-copy inspection.
  - **Library Director (offstage):** Wants immediate loan closure (`R2`), automatic `0.50/day` fine accrual (`R4`), and automated reservation-ready notifications (`R8`) to eliminate *"is my book back yet?"* phone inquiries.
- **Preconditions:**
  - An `ACTIVE` loan record exists in the Campus Library System for the physical copy being returned.
- **Minimal Guarantee:**
  - If return processing aborts before commit, the existing loan record and copy status remain intact and no duplicate fine record is created.
- **Success Guarantee:**
  - The loan is marked `CLOSED` immediately with the return timestamp (`R2`); if returned past the due date, an overdue fine of `0.50 × daysLate` is recorded and a fine-issued e-mail is queued via the Mail Relay (`R4`, `R8`); the copy status becomes `ON_HOLD` for 3 days with a reservation-ready e-mail queued if a waiting reservation exists (`R3`, `R8`), `DAMAGED` if reported damaged (`R6`), or `AVAILABLE` otherwise.
- **Trigger:** Member presents a university card and a borrowed book copy for return (at a desk terminal or a self-service kiosk).
- **Extension Points:**
  - `fine outstanding`: After Step 4, when the Member has an unpaid fine balance (`> 0.00`).

## Main Success Scenario

1. Member presents the university card to initiate a book return.
2. System authenticates the Member via the University IdP (`UC-11 Authenticate`).
3. Member surrenders the borrowed physical copy and identifies it to the System.
4. System locates the `ACTIVE` loan for the copy, closes the loan immediately with the current timestamp (`R2`), and confirms the copy was returned on or before its due date (`0` overdue days) *(Extension Point: `fine outstanding`)*.
5. System checks the reservation queue for the returned title and confirms no active reservations are waiting.
6. System updates the copy status to `AVAILABLE` for reshelving.
7. System confirms to the Member that the loan is closed with zero fine incurred.

## Extensions (Alternate Flows)

- **2a. University IdP rejects the card or Member returns a copy without presenting a valid card:**
  - 2a1. System continues check-in by physical copy identifier alone so the loan closes immediately (`R2`), attributing any overdue fine to the borrower recorded on the loan; `-> Step 3`.
- **4a. Copy is returned after its due date (`daysLate >= 1`, `R4`, `R8`):**
  - 4a1. System calculates an overdue fine equal to `0.50 × daysLate` (`R4`) and records an `UNPAID` fine on the borrower's account.
  - 4a2. System queues a **fine-issued notification e-mail** to the borrower via the **Mail Relay** (`R8`).
  - 4a3. At extension point `fine outstanding`, System informs the Member of the unpaid fine and offers immediate settlement via **`UC-04 Pay fine`** (`«extend»`); whether the Member settles the fine now or defers payment, return processing continues; `-> Step 5`.
- **5a. Another Member holds the earliest waiting reservation for this title (`R3`, `R8`):**
  - 5a1. System assigns the copy to the earliest waiting reservation, sets the pickup hold expiry to **3 days** from today (`R3`), and sets the copy status to `ON_HOLD`.
  - 5a2. System queues a **reservation-ready notification e-mail** to the waiting Member via the **Mail Relay** (`R8`) and designates the copy for the hold shelf; `-> Step 7`.
- **6a. Member or Librarian reports the returned copy as physically damaged (`R6`):**
  - 6a1. System sets the copy status to `DAMAGED` (preventing checkout or hold assignment) and flags the copy for Librarian inspection/withdrawal (`UC-07`); `-> Step 7`.

## Special Requirements
- **Transactional Atomicity:** Loan closure, overdue fine creation, and copy/reservation state updates must commit atomically inside one database transaction.

## Business Rules Referenced
- **R2:** Loans close immediately upon book return.
- **R3:** Returned copies matching a waiting reservation are held for **3 days**.
- **R4:** Late returns incur a fine of **0.50 per day** overdue.
- **R8:** Fine-issued and reservation-ready e-mail notifications are sent via the **Mail Relay**.

## Open Issues
- **OQ-3:** Should overdue day counts exclude official university closure days and public holidays?
