# USE CASE UC-04: Pay fine

- **Scope:** Campus Library System (system use case)
- **Level:** User goal (sea level) — also extends `UC-02 Return book` at extension point `fine outstanding`
- **Primary Actor:** Member (`Student` or `Staff`)
- **Supporting Actors:** University IdP (`«system»`, via `UC-11 Authenticate`), CampusPay (`«system»`)
- **Goal in Context:** Pay unpaid library fines online through CampusPay so the Member's fine balance is cleared and borrowing eligibility is restored.
- **Stakeholders and Interests:**
  - **Member:** Wants secure online payment without duplicate charges and immediate restoration of borrowing eligibility once unpaid fines are `<= 10.00` (`R4`).
  - **CampusPay / University Finance (offstage):** Wants every cleared library fine reconciled against a verified CampusPay transaction reference (`R5`).
  - **Library Director (offstage):** Wants self-service online fine settlement (`R5`) without librarians handling cash at circulation desks.
- **Preconditions:**
  - CampusPay integration credentials and callback endpoints are configured; if invoked as an extension of `UC-02 Return book`, an unpaid fine (`> 0.00`) exists on the Member's account.
- **Minimal Guarantee:**
  - No fine record is marked `PAID` without a confirmed transaction receipt from CampusPay, and every outbound payment request carries an idempotency key preventing duplicate charges.
- **Success Guarantee:**
  - Covered fine records are marked `PAID` with the CampusPay receipt reference and timestamp; the Member's unpaid balance is updated; if the remaining unpaid balance is `<= 10.00`, any fine-based borrowing block (`R4`) is lifted immediately.
- **Trigger:** Member initiates fine payment (either directly or when offered at extension point `fine outstanding` during `UC-02 Return book`).

## Main Success Scenario

1. Member initiates fine payment.
2. System authenticates the Member via the University IdP (`UC-11 Authenticate`, reusing the active session when invoked from `UC-02`).
3. System retrieves and presents the Member's itemized unpaid fines and total payable balance.
4. Member confirms settlement of the unpaid fine balance.
5. System sends a payment charge request with the payable amount and an idempotency key to **CampusPay** (`R5`).
6. **CampusPay** authorizes and captures the payment and returns a confirmed transaction receipt.
7. System marks the settled fines as `PAID`, stores the CampusPay receipt identifier, and updates the Member's remaining unpaid balance.
8. System confirms payment completion and provides the receipt summary and updated borrowing eligibility (`R4`) to the Member.

## Extensions (Alternate Flows)

- **2a. University IdP rejects the Member's university card:**
  - 2a1. System aborts fine payment and informs the Member that authentication failed.
  - 2a2. Use case fails *(Minimal Guarantee holds)*.
- **3a. Member has zero unpaid fines (`0.00`):**
  - 3a1. System informs the Member that no unpaid fines exist; use case ends cleanly without calling CampusPay.
- **6a. CampusPay declines the payment (insufficient funds, expired instrument, or cancelled authorization):**
  - 6a1. System keeps all fine records `UNPAID`, logs the declined attempt reference, and informs the Member of the decline.
  - 6a2. Member either retries confirmation with an alternative CampusPay instrument (`-> Step 4`) or ends the session (`use case fails`, *Minimal Guarantee holds*).
- **6b. CampusPay is unreachable or times out:**
  - 6b1. System retries the request idempotently up to 2 times; if CampusPay remains unreachable, System leaves all fines `UNPAID` and informs the Member that the payment provider is temporarily unavailable.
  - 6b2. Use case fails *(Minimal Guarantee holds)*.

## Special Requirements
- **Idempotency:** Outbound requests to CampusPay must carry a deterministic idempotency key per payment attempt so network retries never double-charge a Member.

## Business Rules Referenced
- **R4:** Reducing a Member's unpaid fine total to **10.00 or below** (`<= 10.00`) immediately restores borrowing eligibility.
- **R5:** Fines are paid online exclusively through **CampusPay**, the university's external payment provider.

## Open Issues
- **OQ-4:** Does CampusPay allow partial payments (e.g., paying `5.00` of a `12.50` fine to drop below `10.00`), or must the entire unpaid balance be paid in one transaction?
