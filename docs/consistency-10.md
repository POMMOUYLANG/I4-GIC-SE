# Consistency Check: Sequence Diagrams vs Lab-08 Class Diagram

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

Summary: 31 messages, 7 mismatch groups, 5 fixed in the class diagram, 2 fixed in the sequence diagrams.
