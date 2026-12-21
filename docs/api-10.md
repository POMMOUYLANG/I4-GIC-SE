# REST API & Service Signatures (Lab 10)

## REST Endpoints Derived from Boundary Messages (Tasks 1–3)

| Message into boundary | Endpoint | Request body | Success | Failures |
| :--- | :--- | :--- | :--- | :--- |
| `borrow(memberId, barcodes)` | `POST /api/loans` | `memberId`, `barcodes[]` | `201` `[LoanDto]` | `400`, `404`, `409` |
| `returnCopy(barcode)` | `POST /api/returns` | `barcode` | `200` `ReturnDto` | `404`, `409` |
| `payFine(fineId, card)` | `POST /api/fines/{id}/pay` | `card` | `202` `PaymentDto` | `404`, `422`, `503` |
| `onFinePaid(ref)` | `POST /webhooks/payments` | `ref`, `status`, `sig` | `200` | `401` |
| `findById(id)` (query) | `GET /api/loans/{id}` | – | `200` `LoanDto` | `404` |

## `LoanService` Signatures

```java
List<LoanDto> borrow(Long memberId, List<String> barcodes);
ReturnDto     returnCopy(String barcode);
PaymentDto    payFine(Long fineId, Card card);
void          onFinePaid(String ref);
```

## Error Responses (`ProblemDetail`, RFC 9457)

| Scenario | Exception class | HTTP status | `title` | `detail` template | Extra properties |
| :--- | :--- | :-: | :--- | :--- | :--- |
| (a) member not found | `MemberNotFoundException` | `404` | Member not found | `Member {memberId} not found` | `memberId` |
| (b) copy not available | `CopyNotAvailableException` | `409` | Copy not available | `Copy {barcode} is not available` | `barcode` |
| (c) over the loan limit | `LoanLimitExceededException` | `409` | Loan limit reached | `Member {memberId} reached {maxLoans} loans` | `memberId`, `maxLoans` |

## Generated vs Hand-Drawn Sequence Diagram (Challenge)

The **generated** diagram (`target/generated-diagrams/borrow.mmd`) is always true to the code: it shows real runtime types (`Optional[Member]`, `List(1)`), records every collaborator call, and never goes stale because it is rebuilt on every `mvn test`. However, it only shows **one path** (the one the test took), has no guards or `alt`/`loop`/`opt` fragments, and omits entity self-calls like `copy.markBorrowed()`. The **hand-drawn** `t4-borrow-ecb.mmd` shows *all* paths, guards, fragments, the actor, HTTP statuses, stereotypes, and design decisions in Notes. Together, the hand-drawn diagram is the **specification**, and the generated one is a **visual regression check** that the code still follows it.

