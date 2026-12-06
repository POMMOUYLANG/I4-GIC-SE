# Actors and System Boundary — Campus Library System

## 1. Candidate Noun Classification (from Interviews R1–R10)

| Noun from R1–R10 | Classification (`actor` / `inside the system` / `not an actor at all`) | Reason |
| :--- | :--- | :--- |
| **Student** | `actor` *(grouped under `Member` in Tasks 1–2; specialized in Task 3)* | External university student who interacts with the system to borrow, return, reserve, and pay fines (`R1–R5`, `R9`). |
| **Staff** | `actor` *(grouped under `Member` in Tasks 1–2; specialized in Task 3)* | External university employee who interacts with the system to borrow, return, reserve, and pay fines (`R1–R5`, `R9`). |
| **Member** | `actor` | External library patron role (Student or Staff) initiating circulation, reservation, fine payment, and account lookup goals (`R1–R5`, `R9`, `R10`). |
| **Librarian** | `actor` | External library staff role maintaining the catalogue, extending loans, and waiving fines (`R6`, `R7`). |
| **Visitor (anonymous)** | `actor` | External unauthenticated person who searches the public catalogue without a university card (`R9`). |
| **University IdP** | `actor` | External OpenID Connect identity provider queried by the system to authenticate university cards (`R1`, `R10`). |
| **CampusPay** | `actor` | External university payment provider called by the system to collect online fine payments (`R5`). |
| **Mail Relay** | `actor` | External university mail server called by the system to deliver outbound notification e-mails (`R8`). |
| **Time (Daily Trigger)** | `actor` | External wall-clock trigger (`«time»`, daily at `06:00`) initiating scheduled due-date reminder runs (`R8`). |
| **Book** *(Title / Copy)* | `inside the system` *(rejected as actor)* | Passive domain entity stored and tracked in our catalogue inventory; never initiates or responds to an interaction (`R1`, `R6`). |
| **Loan** | `inside the system` *(rejected as actor)* | Domain record created, extended, and closed inside our circulation persistence layer (`R1`, `R2`, `R7`). |
| **Fine** | `inside the system` *(rejected as actor)* | Monetary domain record (`0.50/day`) computed and stored inside our ledger (`R4`, `R5`, `R7`). |
| **Reservation** | `inside the system` *(rejected as actor)* | Queue and 3-day pickup hold record managed inside our circulation logic (`R3`). |
| **Catalogue** | `inside the system` *(rejected as actor)* | Core internal module of the Campus Library System storing bibliographic titles and physical copy states (`R6`, `R9`). |
| **Database** | `inside the system` *(rejected as actor)* | Internal persistence storage owned and controlled by the Campus Library System; never an external role. |
| **Kiosk** *(Self-Service Kiosk)* | `not an actor at all` *(rejected as actor)* | UI/hardware delivery channel through which a `Member` reaches the system, not an autonomous external role (`R1`, `R2`). |
| **Desk Terminal** | `not an actor at all` *(rejected as actor)* | Workstation UI channel used by a `Member` or `Librarian` to access the system, not a role (`R1`, `R2`). |
| **University Card** | `not an actor at all` *(rejected as actor)* | Physical/RFID credential token presented by a `Member` during authentication (`R1`, `R10`). |
| **Library Director** | `not an actor at all` *(rejected as actor)* | Offstage project stakeholder who cares about policies and outcomes (listed in Task 4 specs) but never interacts at runtime. |
| **Spreadsheet / Paper Card File** | `not an actor at all` *(rejected as actor)* | Legacy manual tools being retired and replaced by the new Campus Library System. |

---

## 2. Confirmed Actors Table

| Id | Actor | Kind (`person` / `system`) | Primary / Supporting | Goals (for Primary) or Service Provided (for Supporting) | From Requirements |
| :--- | :--- | :--- | :--- | :--- | :--- |
| **A1** | **Member** *(Student, Staff)* | `person` | `primary` | Borrow books, return books, reserve loaned books, pay fines online, search catalogue, view current loans/reservations/fines | `R1`, `R2`, `R3`, `R4`, `R5`, `R9`, `R10` |
| **A2** | **Librarian** | `person` | `primary` | Manage catalogue (add titles/copies, update details, withdraw damaged copies), extend active loans, waive fines with a recorded reason | `R6`, `R7` |
| **A3** | **Visitor** *(anonymous)* | `person` | `primary` | Search the public library catalogue and inspect copy availability without authenticating | `R9` |
| **A4** | **Time** *(«time»)* | `system` | `primary` *(trigger)* | Trigger the daily (`06:00`) scheduled check for loans due in 2 days so reminder e-mails are queued | `R8` |
| **A5** | **University IdP** | `system` | `supporting` | Authenticate university cards via OpenID Connect so the library never stores passwords | `R1`, `R10` |
| **A6** | **CampusPay** | `system` | `supporting` | Process and confirm online fine payments on behalf of the university | `R5` |
| **A7** | **Mail Relay** | `system` | `supporting` | Deliver outbound e-mail notifications (2-day due-date reminders, reservation-ready alerts, fine-issued notices) | `R8` |

> **Explicitly Rejected Actor Candidates Summary:**
> - **Inside the system:** `Book`, `Loan`, `Fine`, `Reservation`, `Catalogue`, `Database` — domain entities and persistence components implemented inside our own codebase.
> - **UI channels / tokens (not roles):** `Kiosk` (`self-service kiosk`), `Desk terminal`, `University card` — physical devices or credentials used by `Member`/`Librarian` to reach the system.
> - **Offstage stakeholder:** `Library director` — sponsor with business interests recorded in use case specifications, never a runtime participant.

---

## 3. Boundary: `Campus Library System`

### Inside `Campus Library System` (Our Code & Responsibility)
- **Loans & Circulation Logic:** Recording checkouts, enforcing fine-based borrowing blocks (`fine > 10.00`), calculating due dates, closing loans immediately upon return, and recording librarian loan extensions with audit reasons (`R1`, `R2`, `R4`, `R7`).
- **Reservations & 3-Day Hold Queue:** Maintaining FIFO reservation queues for loaned titles, assigning returned copies to the next queued member, and enforcing the 3-day pickup hold expiry (`R3`).
- **Fines Calculation & Ledger:** Computing overdue fines at `0.50` per day on late return, tracking unpaid balances, recording online payment confirmations from CampusPay, and recording librarian waivers with reasons (`R4`, `R5`, `R7`).
- **Catalogue & Copy Inventory:** Managing bibliographic title records and physical copy states (`AVAILABLE`, `ON_LOAN`, `ON_HOLD`, `DAMAGED`, `WITHDRAWN`), plus public/member search queries (`R6`, `R9`).
- **Notifications Logic & Scheduling:** Detecting trigger events (2 days before due date, reservation ready on return, fine issued on late return), formatting notification payloads, and handing them to the University Mail Relay (`R8`).

### Out of Scope (Explicitly Excluded, with Reasons)
1. **Managing University IdP accounts, issuing university cards, or storing/resetting passwords:** Handled entirely by the **University IdP** and campus registrar; `R10` explicitly requires that the library never stores passwords.
2. **Processing credit cards, bank transfers, PCI-DSS compliance, or handling payment refunds inside CampusPay:** Owned by **CampusPay**, the university's external certified payment gateway (`R5`); our boundary stops at initiating payment requests and recording confirmed receipts.
3. **Purchasing new book titles, vendor procurement, purchase orders, and supplier shipping:** Handled by university procurement/finance before physical copies reach the librarian to be catalogued in `R6`.
4. **Operating SMTP servers, spam/DKIM filtering, or delivering e-mails to end-user inboxes:** Owned by the external **University Mail Relay** (`R8`); our boundary ends once the relay accepts the queued message.
5. **Kiosk barcode-scanner hardware drivers and physical security gate electronics:** Embedded hardware/OS concerns outside the library application boundary.

---

## 4. Edge-Case Actor Justifications (Step 6)

1. **Is the *self-service kiosk* an actor? — No.**  
   Applying the actor replacement test (*"Can this be replaced by a different channel without changing our code's business purpose?"*): a `Member` achieves the exact same goal (*Borrow book* or *Return book*) whether standing at a self-service kiosk, at a desk terminal, or via a web client. Both the kiosk and the desk terminal are UI channels/devices, not external roles with goals.
2. **Is *Time* (the due-date reminder trigger) an actor? — Yes (`«time»` trigger actor).**  
   In `R8`, sending due-date reminders 2 days before a loan expires is initiated neither by a `Member` nor by a `Librarian`, but by the passage of wall-clock time (`06:00` daily). Following standard UML practice, we model `Time` consistently on the left as a primary `«time»` trigger actor across all diagrams (mapping directly to a scheduled job backed by an injected `java.time.Clock` in tests).
3. **Is the *anonymous visitor* an actor? — Yes (`primary` person actor).**  
   `R9` explicitly grants unauthenticated visitors a distinct interaction right (*"anonymous visitors can only search"*). Because `Visitor` sits outside the system, initiates catalogue searches directly to achieve an observable goal, and operates under a distinct security boundary (no `University IdP` card check), `Visitor` is a genuine primary actor.
