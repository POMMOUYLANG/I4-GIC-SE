# Lab 07: Introduction to UML and Use Case Diagrams

## Complete Modelling, Specification & Traceability Guide (Tasks 0–5 & Extra-Credit Challenge)

> **Course:** Software Engineering — Chapter 07  
> **Topic:** Unified Modeling Language (UML 2.5.1), System Boundaries & Actor Classification, Goal-Level Use Case Diagrams (`«include»`, `«extend»`, Generalization), Cockburn Fully Dressed Specifications, Gherkin BDD Scenarios, Two-Way Requirements Traceability, UML Package Diagrams & JUnit 6 Test Plans  
> **Case Study:** **ITC Campus Library System** (Serving ~6,000 Students & 400 Staff across Two Campus Buildings + Regional Inter-Library Loan Consortium)  
> **Author:** `langlang` *(update with your full name before submission)*  
> **Modelling & Verification Stack:** UML 2.5.1, PlantUML (`plantuml.jar` with `-Playout=smetana`, PNG/SVG export), Gherkin (`.feature`), Java 25 (JDK 25), Spring Boot 4.1.1 Test Starter (JUnit Jupiter 6, Mockito 5, AssertJ), Apache Maven 3.9+  
> **Estimated Duration:** ≈ 5 hours (Tasks 0–5: 100 points, Challenge: +20 points extra credit)

---

## 📑 Table of Contents

- [Lab 07: Introduction to UML and Use Case Diagrams](#lab-07-introduction-to-uml-and-use-case-diagrams)
  - [Complete Modelling, Specification \& Traceability Guide (Tasks 0–5 \& Extra-Credit Challenge)](#complete-modelling-specification--traceability-guide-tasks-05--extra-credit-challenge)
  - [📑 Table of Contents](#-table-of-contents)
  - [📌 Lab-07 Deliverable Summary (Required `README.md` Artefacts)](#-lab-07-deliverable-summary-required-readmemd-artefacts)
    - [1. Student \& Tooling Metadata](#1-student--tooling-metadata)
    - [2. Master Use Case Catalogue (Task 2 — `UC-01` to `UC-10`, plus Task 3 \& Challenge Extensions)](#2-master-use-case-catalogue-task-2--uc-01-to-uc-10-plus-task-3--challenge-extensions)
    - [3. Relationship Justification Table (Task 3 — Drawn \& Rejected Relationships)](#3-relationship-justification-table-task-3--drawn--rejected-relationships)
    - [4. Six-Point Use Case Diagram Quality Checklist (Task 5 — Verified on `library-final.puml`)](#4-six-point-use-case-diagram-quality-checklist-task-5--verified-on-library-finalpuml)
  - [🎯 Lab Objectives \& Architectural Overview](#-lab-objectives--architectural-overview)
    - [From Raw Interviews to Verified Tests: The Chapter 07 Modelling Loop](#from-raw-interviews-to-verified-tests-the-chapter-07-modelling-loop)
    - [UML 2.5.1 Notation Elements \& Their Java / Spring Counterparts](#uml-251-notation-elements--their-java--spring-counterparts)
    - [Cockburn's Goal Levels: Kite, Sea Level, and Fish](#cockburns-goal-levels-kite-sea-level-and-fish)
  - [📊 Grading Rubric \& Automatic Deductions](#-grading-rubric--automatic-deductions)
    - [Component Score Breakdown](#component-score-breakdown)
    - [⚠️ Strict Automatic Deductions Matrix](#️-strict-automatic-deductions-matrix)
  - [🚀 Task 0: Setup \& Case Study — ITC Campus Library System (20 min)](#-task-0-setup--case-study--itc-campus-library-system-20-min)
    - [Step 0.1: Verify JDK 25 \& Download PlantUML](#step-01-verify-jdk-25--download-plantuml)
    - [Step 0.2: Smoke Test (`diagrams/hello.puml`)](#step-02-smoke-test-diagramshellopuml)
    - [Step 0.3: Case Study Raw Interview Requirements (`R1`–`R10`)](#step-03-case-study-raw-interview-requirements-r1r10)
    - [Step 0.4: Repository Initialization \& Target Directory Structure](#step-04-repository-initialization--target-directory-structure)
  - [🧭 Task 1: Actors and System Boundary (30 min - 10 pts)](#-task-1-actors-and-system-boundary-30-min---10-pts)
    - [Architectural Analysis: The Actor Litmus Test, Channels vs Roles \& Offstage Stakeholders](#architectural-analysis-the-actor-litmus-test-channels-vs-roles--offstage-stakeholders)
    - [Step 1.1: Complete Actor \& Boundary Specification (`actors.md`)](#step-11-complete-actor--boundary-specification-actorsmd)
    - [Step 1.2: System Context Diagram (`diagrams/context.puml`)](#step-12-system-context-diagram-diagramscontextpuml)
    - [Task 1 Acceptance Checklist \& Git Tagging](#task-1-acceptance-checklist--git-tagging)
  - [📐 Task 2: First Use Case Diagram — Associations Only (45 min - 15 pts)](#-task-2-first-use-case-diagram--associations-only-45-min---15-pts)
    - [Architectural Analysis: Sea-Level Goals vs UI Steps \& Business Rules](#architectural-analysis-sea-level-goals-vs-ui-steps--business-rules)
    - [Step 2.1: Deriving Goal-Level Use Cases (`UC-01` to `UC-10`)](#step-21-deriving-goal-level-use-cases-uc-01-to-uc-10)
    - [Step 2.2: First Use Case Diagram (`diagrams/library-v1.puml`)](#step-22-first-use-case-diagram-diagramslibrary-v1puml)
    - [Step 2.3: Read-Aloud Ritual \& Syntax Validation](#step-23-read-aloud-ritual--syntax-validation)
    - [Task 2 Acceptance Checklist \& Git Tagging](#task-2-acceptance-checklist--git-tagging)
  - [🔗 Task 3: `«include»`, `«extend»`, and Generalization (60 min - 20 pts)](#-task-3-include-extend-and-generalization-60-min---20-pts)
    - [Architectural Analysis: Arrow Directions, Subfunctions, Extension Points \& Inheritance](#architectural-analysis-arrow-directions-subfunctions-extension-points--inheritance)
    - [Step 3.1: Refactored Use Case Diagram (`diagrams/library-v2.puml`)](#step-31-refactored-use-case-diagram-diagramslibrary-v2puml)
    - [Step 3.2: Evaluating Use Case Generalization for `Pay fine` (`R5`)](#step-32-evaluating-use-case-generalization-for-pay-fine-r5)
    - [Step 3.3: Relationship Counts \& Verification](#step-33-relationship-counts--verification)
    - [Task 3 Acceptance Checklist \& Git Tagging](#task-3-acceptance-checklist--git-tagging)
  - [📝 Task 4: Use Case Specifications (Cockburn Style) and Gherkin (75 min - 20 pts)](#-task-4-use-case-specifications-cockburn-style-and-gherkin-75-min---20-pts)
    - [Architectural Analysis: Preconditions, Minimal/Success Guarantees \& UI-Free Scenarios](#architectural-analysis-preconditions-minimalsuccess-guarantees--ui-free-scenarios)
    - [Step 4.1: Specification 1 — `specs/UC-01-borrow-book.md`](#step-41-specification-1--specsuc-01-borrow-bookmd)
    - [Step 4.2: Specification 2 — `specs/UC-02-return-book.md`](#step-42-specification-2--specsuc-02-return-bookmd)
    - [Step 4.3: Specification 3 — `specs/UC-04-pay-fine.md`](#step-43-specification-3--specsuc-04-pay-finemd)
    - [Step 4.4: Executable BDD Scenarios — `specs/UC-01-borrow-book.feature`](#step-44-executable-bdd-scenarios--specsuc-01-borrow-bookfeature)
    - [Task 4 Acceptance Checklist \& Git Tagging](#task-4-acceptance-checklist--git-tagging)
  - [🔍 Task 5: Traceability Matrix, Diagram Review, and Final Diagram (60 min - 25 pts)](#-task-5-traceability-matrix-diagram-review-and-final-diagram-60-min---25-pts)
    - [Step 5.1: Two-Way Traceability Matrix \& Gap Analysis (`traceability.md`)](#step-51-two-way-traceability-matrix--gap-analysis-traceabilitymd)
    - [Step 5.2: Critical Audit of `library-draft.puml` (`review.md`)](#step-52-critical-audit-of-library-draftpuml-reviewmd)
    - [Step 5.3: Final Production Use Case Diagram (`diagrams/library-final.puml`)](#step-53-final-production-use-case-diagram-diagramslibrary-finalpuml)
    - [Task 5 Acceptance Checklist \& Git Tagging](#task-5-acceptance-checklist--git-tagging)
  - [🌟 Challenge: Inter-Library Loans, Packages, Scope Document \& Test Plan (+20 pts)](#-challenge-inter-library-loans-packages-scope-document--test-plan-20-pts)
    - [Step C.1: Consortium ILL Requirements (`R11`–`R14`) \& Subsystem Diagram (`diagrams/ill.puml`)](#step-c1-consortium-ill-requirements-r11r14--subsystem-diagram-diagramsillpuml)
    - [Step C.2: Acyclic UML Package Diagram (`diagrams/packages.puml`)](#step-c2-acyclic-uml-package-diagram-diagramspackagespuml)
    - [Step C.3: Two-Page Use-Case-Driven Scope Document (`docs/scope.md`)](#step-c3-two-page-use-case-driven-scope-document-docsscopemd)
    - [Step C.4: Tagged JUnit 6 Test Plan Skeleton (`pom.xml` \& `*Test.java`)](#step-c4-tagged-junit-6-test-plan-skeleton-pomxml--testjava)
    - [Step C.5: Full Consortium Traceability Matrix Update (`R1`–`R14` × `UC-01`–`UC-16`)](#step-c5-full-consortium-traceability-matrix-update-r1r14--uc-01uc-16)
    - [Challenge Acceptance Checklist \& Git Tagging](#challenge-acceptance-checklist--git-tagging)
  - [📂 Complete Repository Layout \& Artefact Manifest](#-complete-repository-layout--artefact-manifest)
  - [⚙️ Clean-Checkout Verification \& Git Workflow Reference](#️-clean-checkout-verification--git-workflow-reference)

---

## 📌 Lab-07 Deliverable Summary (Required `README.md` Artefacts)

> [!IMPORTANT]
> Per the Lab-07 submission specification (Task 0, Task 2, Task 3, and Task 5), `README.md` directly houses four graded artefacts: **(1) Author & Rendering Tooling**, **(2) the Use Case Catalogue Table**, **(3) the Relationship Justification Table**, and **(4) the Ticked Six-Point Quality Checklist**. All four are consolidated immediately below for rapid inspection.

### 1. Student & Tooling Metadata

- **Student Name:** `langlang` *(replace with full official name for merge request `Lab-07 – <your name>`)*
- **Modelling Tool Chosen:** **PlantUML** (`plantuml.jar`, UML 2.5.1 compliant text-as-code diagrams) running on **OpenJDK 25** with the built-in pure-Java **Smetana** layout engine (`-Playout=smetana`, requiring zero external Graphviz installation).
- **How to Validate & Render All Diagrams from a Clean Checkout:**

```bash
# 1. Syntax-check all PlantUML sources (exits 0 with empty output when valid)
java -jar tools/plantuml.jar -checkonly diagrams/*.puml

# 2. Render all diagrams to PNG using the Smetana layout engine
java -jar tools/plantuml.jar -Playout=smetana -tpng diagrams/*.puml

# 3. (Optional) Export crisp vector SVG diagrams
java -jar tools/plantuml.jar -Playout=smetana -tsvg diagrams/*.puml

# 4. (Challenge) Execute tagged JUnit 6 test plan skeleton for a single use case
./mvnw -q test -Dgroups=UC-01
```

---

### 2. Master Use Case Catalogue (Task 2 — `UC-01` to `UC-10`, plus Task 3 & Challenge Extensions)

**Core Goal-Level Use Cases (Task 2 — 10 User-Goal / Time-Triggered Use Cases covering `R1`–`R10`):**

| ID | Use Case Name (`verb + object`) | Primary Actor | Goal in One Sentence | Requirements Covered |
| :--- | :--- | :--- | :--- | :--- |
| **UC-01** | **Borrow book** | Member (`Student`, `Staff`) | Walk out of the library with a physical copy recorded on loan until an agreed due date. | `R1`, `R3` *(4a)*, `R4` *(3a)*, `R10` |
| **UC-02** | **Return book** | Member (`Student`, `Staff`) | Hand back a borrowed copy so the loan is closed immediately and any late fine or next reservation hold is processed. | `R2`, `R3`, `R4`, `R8`, `R10` |
| **UC-03** | **Reserve book** | Member (`Student`, `Staff`) | Join the waiting queue for a title currently on loan and hold the next returned copy for 3 days upon e-mail notice. | `R3`, `R8`, `R10` |
| **UC-04** | **Pay fine** | Member (`Student`, `Staff`) | Settle outstanding overdue fines online via CampusPay so borrowing privileges are restored. | `R4`, `R5`, `R10` |
| **UC-05** | **Search catalogue** | Visitor *(and Member)* | Find titles and inspect real-time copy availability in the library catalogue without needing an account. | `R9` |
| **UC-06** | **View my account** | Member (`Student`, `Staff`) | Inspect current active loans, due dates, pending book reservations, and unpaid fine balances. | `R9`, `R10` |
| **UC-07** | **Manage catalogue** | Librarian | Add new titles and physical copies, update bibliographic metadata, or withdraw damaged copies from circulation. | `R6` |
| **UC-08** | **Extend loan** | Librarian | Grant a member a later due date on an active loan while recording an auditable justification. | `R7` |
| **UC-09** | **Waive fine** | Librarian | Cancel or reduce a member's unpaid fine under exceptional circumstances while recording a mandatory reason. | `R7`, `R4` |
| **UC-10** | **Send due-date reminders** | Time (`«time»` daily trigger) | Notify members by e-mail two days before their borrowed copies fall due so they can return them on time. | `R8` |

**Refactored & Consortium Extension Use Cases (Task 3 & Extra-Credit Challenge):**

| ID | Use Case Name | Level / Kind | Primary Actor | Goal in One Sentence | Requirements Covered |
| :--- | :--- | :--- | :--- | :--- | :--- |
| **UC-11** | **Authenticate** | Subfunction (`«include»`) | *(Included by base UCs)* | Verify the member's university card via the University IdP (OpenID Connect) without storing passwords locally. | `R1`, `R10` |
| **UC-12** | **Request purchase** | User goal | Staff | Suggest a new academic title for the library acquisition budget *(raised in director interview; tracked as `OQ-1`)*. | Director interview (`OQ-1`) |
| **UC-13** | **Request inter-library loan** | User goal *(Challenge)* | Member | Order a title not owned by ITC from a consortium partner library via the ILL Hub API. | `R11`, `R10` |
| **UC-14** | **Receive partner item** | User goal *(Challenge)* | Librarian | Check in a shipped partner copy, place a pickup hold, and notify the requesting member by e-mail. | `R12`, `R8` |
| **UC-15** | **Return partner item** | User goal *(Challenge)* | Librarian | Close a member's inter-library loan and dispatch the physical copy back to the owning partner library. | `R13` |
| **UC-16** | **Lend copy to partner** | User goal *(Challenge)* | Partner Library (`ILL Hub`) | Fulfil an incoming consortium lending request by checking out an available ITC copy for shipment to a partner library. | `R14` |

---

### 3. Relationship Justification Table (Task 3 — Drawn & Rejected Relationships)

| Relationship | From → To | Reason | Alternative Considered |
| :--- | :--- | :--- | :--- |
| **`«include»`** | `UC-01`, `UC-02`, `UC-03`, `UC-04`, `UC-06` *(and `UC-12`)* `..>` `UC-11 Authenticate` | **R10:** Every member-specific action unconditionally verifies the university card via the University IdP using identical OIDC steps; centralizes the single `IdP` association onto `UC-11`. | Copying card-authentication steps into 5+ separate use case specifications and drawing 5+ crossing lines to `University IdP` (violates DRY and clutters diagram). |
| **`«extend»`** | `UC-04 Pay fine` `..>` `UC-02 Return book` `[fine outstanding]` *(at extension point `fine outstanding`)* | **R4:** Paying a fine during a book return is **optional and conditional** — most books are returned on time, and even with a fine the member may pay later online. `UC-02` completes without knowing `UC-04`'s payment flow, while `Member -- UC04` preserves standalone payment. | `UC-02 ..> UC-04 : «include»` — **wrong**, because `«include»` would assert that *every* book return executes a fine payment. |
| **Actor Generalization** | `Student --|>` `Member`, `Staff --|>` `Member` | Both roles share all six `Member` associations (`UC-01`..`UC-06`), while `Staff` adds an exclusive association to `UC-12 Request purchase` (and receives longer loan periods in domain policy), avoiding duplicate lines. | Drawing `Student` and `Staff` as two unrelated actors (would duplicate 12+ association lines across the diagram) or keeping a single flat `Member` (cannot express `Staff`-only `UC-12`). |
| **REJECTED: Use Case Generalization** | `Pay fine online` `--|>` `Pay fine`, `Pay fine in cash at desk` `--|>` `Pay fine` | **R5** specifies online payment via CampusPay; even if cash desk payment were permitted, both share the same goal and differ in only a single payment-capture step (handled cleanly as an alternate flow / extension `4b` in `UC-04` spec rather than two extra ellipses). | Drawing an abstract `Pay fine` parent with two child ellipses — **rejected** per Slide 11 ("Avoid generalization when the difference is one `if` inside a step"). |
| **REJECTED: `«include»`** | `UC-05 Search catalogue` `..>` `UC-11 Authenticate` | **R9** explicitly states that anonymous visitors can search the catalogue without logging in; adding `«include» Authenticate` would lock out unauthenticated `Visitor`s. | Requiring login before catalogue search — **rejected** because it directly violates `R9`. |
| **REJECTED: `«include»` Decomposition** | `UC-02 Return book` `..>` `Calculate fine` / `Send email` | Calculating `0.50/day` (`R4`) and queueing an e-mail (`R8`) are internal system steps/rules, not reusable user-goal subfunctions; decomposing steps into ellipses turns a use case diagram into a broken flowchart. | Functional decomposition ellipses — **rejected** per Slide 9 & Slide 22; steps belong inside `UC-02-return-book.md`. |

---

### 4. Six-Point Use Case Diagram Quality Checklist (Task 5 — Verified on `library-final.puml`)

Verified against Slide 23 (*"Checklist for a good use case diagram"*):

- [x] **1. Boundary named and drawn:** The system subject rectangle is explicitly named `Campus Library System`. Every use case ellipse sits strictly inside the boundary; every actor sits strictly outside; the explicit out-of-scope list is documented in `actors.md`.
- [x] **2. Every use case is a goal:** All user-goal ellipses (`UC-01`..`UC-10`, `UC-12`) use active `verb + object` naming at Cockburn's sea level ("go for lunch" test); zero UI steps (`Scan card`, `Click borrow`) or internal database/calculation steps appear as ellipses.
- [x] **3. Actors are external roles:** Primary human/trigger actors (`Member`, `Student`, `Staff`, `Librarian`, `Visitor`, `Time «time»`) sit on the left; supporting external systems (`University IdP`, `CampusPay`, `Mail Relay`) sit on the right marked `<<system>>`. Zero internal components (`Database`), UI channels (`Kiosk`), or personal names (`Bob`) appear.
- [x] **4. Relationships are rare and right:** Plain associations (**15**) comfortably outnumber `«include»` (**6**) and `«extend»` (**1**) arrows. Every `«include»` points `base ..> included` (`UCxx ..> UC11`), `«extend»` points `extension ..> base` (`UC04 ..> UC02`) with condition `[fine outstanding]` and named extension point, and generalization hollow triangles (`--|>`) sit at the parent `Member`.
- [x] **5. Readable in ten seconds:** Contains 12 cleanly grouped ellipses inside `Campus Library System`, `left to right direction`, hidden vertical ordering constraints preventing avoidable line crossings, and consistent naming throughout.
- [x] **6. Backed by text and ids:** Every ellipse carries a stable `UC-nn` identifier matching `README.md`, `specs/UC-*.md`, `specs/UC-01-borrow-book.feature`, and `traceability.md`; all `.puml` sources pass `plantuml.jar -checkonly` with zero warnings and have matching `.png` exports committed.

---

## 🎯 Lab Objectives & Architectural Overview

In Chapters 02–06, we built enterprise Java services from the bottom up: Spring IoC beans, Hibernate/JPA repositories, RESTful controllers, JWT security filter chains, and JUnit 6 + Mockito test suites. In **Lab 07**, we step back to answer the foundational engineering question **before** writing production code: *What should the system do, for whom, where does our responsibility stop, and how do we prove every requirement is testable?*

### From Raw Interviews to Verified Tests: The Chapter 07 Modelling Loop

```
+───────────────────────+     +───────────────────────+     +───────────────────────+     +───────────────────────+
|  1. Raw Requirements  |     |  2. Use Case Diagram  |     | 3. Fully Dressed Spec |     |  4. BDD & JUnit Tests |
|    (Interviews R1–R10)| ──► |  Actors + Boundary +  | ──► |  Cockburn Scenarios,  | ──► |  Gherkin (.feature) & |
|    actors.md & Scope  |     |   UC-01..UC-12 (.puml)|     |  Guards & Extensions  |     |  @Tag("UC-nn") Tests  |
+───────────────────────+     +───────────────────────+     +───────────────────────+     +───────────────────────+
            ▲                                                                                         │
            └─────────────────────────── 5. Two-Way Traceability Matrix ──────────────────────────────┘
                              (Forward: every R covered · Backward: zero gold-plating)
```

### UML 2.5.1 Notation Elements & Their Java / Spring Counterparts

Every symbol drawn on our PlantUML canvas maps directly to an architectural construct in the Spring Boot codebase (Chapters 02–06):

| UML Element | PlantUML Syntax | Modelling Semantics | Java / Spring Boot Counterpart |
| :--- | :--- | :--- | :--- |
| **Subject (Boundary)** | `rectangle "Campus Library System" { ... }` | What our team designs, codes, deploys, and tests | The Spring Boot application artifact (`library-service`) |
| **Primary Actor** | `actor Member` *(left side)* | External role initiating a use case to achieve a goal | `@RestController` caller / `@PreAuthorize("hasRole('MEMBER')")` |
| **Supporting Actor** | `actor "CampusPay" as Pay <<system>>` *(right side)* | External system queried during execution | Outbound port interface (`PaymentGateway`) + `@MockitoBean` in tests |
| **Use Case** | `usecase "Borrow book" as UC01` | Observable goal (`verb + object`) at sea level | Public `@Transactional` application service method (`LoanService.borrowBook`) |
| **Association** | `Member -- UC01` | Actor participates in the use case | HTTP endpoint route + security authorization rule |
| **`«include»`** | `UC01 ..> UC11 : <<include>>` | Mandatory shared subfunction executed every time | Shared collaborator method invoked unconditionally (`auth.authenticateCard()`) |
| **`«extend»`** | `UC04 ..> UC02 : <<extend>>\n[fine outstanding]` | Optional, conditional behaviour inserted at an extension point | Conditional `if (loan.isOverdue())` branch / event listener |
| **Actor Generalization** | `Student --\|> Member` | Child inherits all parent associations + adds its own | Spring Security `RoleHierarchy` (`ROLE_STAFF > ROLE_MEMBER`) |
| **Use Case Generalization** | `ChildUC --\|> ParentUC` | Child specializes parent's goal & flow | Java `sealed interface` + `switch` pattern matching |

### Cockburn's Goal Levels: Kite, Sea Level, and Fish

A clean use case diagram operates strictly at **Sea Level (User Goal)**, admitting **Fish Level (Subfunctions)** *only* when extracted via `«include»` across multiple user goals:

- **☁️ Summary Level (Kite):** Multi-week organizational objectives (*"Operate campus library"*, *"Modernize circulation"*). Useful for scope documents, too broad for a system use case diagram.
- **🌊 User Goal Level (Sea Level — Target Level):** One sitting (2–20 minutes) by one primary actor. Passes the **"Go for Lunch" test**: *After borrowing a book (`UC-01`), can the Member go for lunch happy that their goal is accomplished?* **Yes.** *After scanning their university card (`Scan card`)?* **No** — nobody walks up to a kiosk merely for the joy of scanning plastic!
- **🐟 Subfunction Level (Fish):** Low-level step inside a scenario (*"Authenticate card"*, *"Calculate overdue fine"*). Drawn as an ellipse **only** when shared across multiple base use cases (`UC-11 Authenticate`).

---

## 📊 Grading Rubric & Automatic Deductions

### Component Score Breakdown

| Component | Points | Full Marks Criteria |
| :--- | :---: | :--- |
| **Task 1 · Actors and boundary** | 10 | Complete actor table (`actors.md`) with `person`/`system` and `primary`/`supporting`; rejected candidates (`Book`, `Loan`, `Fine`, `Database`, `Kiosk`) justified; boundary named `Campus Library System`; ≥ 4 out-of-scope items with reasons; valid `context.puml` + `.png`. |
| **Task 2 · First diagram** | 15 | 8–12 goal-level use cases (`verb + object`) with stable `UC-nn` IDs covering `R1`–`R10`; associations only (no `include`, `extend`, or triangles); primary actors left, supporting right; readable PNG; passes `-checkonly`. |
| **Task 3 · Include, extend, generalization** | 20 | `UC-11 Authenticate` extracted correctly (`IdP` connected *only* to `UC-11`, excluded from `UC-05 Search catalogue`); `UC-04 Pay fine` extends `UC-02 Return book` with condition & extension point while staying directly reachable; `Student`/`Staff` specialize `Member` with hollow triangle at `Member` and child-specific association (`UC-12`); complete justification table incl. ≥ 1 rejected relationship. |
| **Task 4 · Specifications and Gherkin** | 20 | Three fully dressed Cockburn specs (`UC-01`, `UC-02`, `UC-04`) with complete headers, preconditions, minimal & success guarantees, 6–10 UI-free numbered steps, ≥ 2 numbered extensions each, business rules `R3`/`R4` cited; `UC-01-borrow-book.feature` mirrors `UC-01` scenario-for-scenario with extension IDs in titles. |
| **Task 5 · Traceability and review** | 25 | Two-way matrix (`R1`–`R10` × `UC-nn`) with JUnit 6 test classes & scenario methods and resolved forward/backward/test findings; ≥ 8 distinct review mistakes in `review.md` citing Slide 23 rules + concrete PlantUML fixes; clean `library-final.puml` + `.png` + ticked checklist in `README.md`. |
| **Diagram & document quality** | 10 | Consistent IDs and names across diagrams, specs, matrix, and `README.md`; both `.puml` sources and `.png` exports committed; atomic git tags (`task-1` … `task-5`). |
| **★ Challenge (Extra Credit)** | +20 | All four acceptance items: ILL subsystem diagram (`ill.puml`), acyclic 5-domain package diagram (`packages.puml`), 2-page use-case-driven scope document (`docs/scope.md`), runnable tagged JUnit 6 skeleton (`./mvnw test -Dgroups=UC-01`), updated `traceability.md` (`R1`–`R14`). |
| **Total** | **100 (+20)** | **120 Maximum Score** |

### ⚠️ Strict Automatic Deductions Matrix

> [!CAUTION]
> Avoid these common UML modelling anti-patterns — each carries an automatic grading penalty:

- **−5 pts each (max −15):** Drawing a UI step (`Click borrow`, `Scan card`, `Print receipt`) or an internal component (`Database`, `Kiosk`, `LoanService`) as a use case or actor.
- **−5 pts each:** Drawing an `«include»`, `«extend»`, or generalization (`--|>`) arrow pointing the wrong direction.
- **−10 pts:** Missing the `Campus Library System` boundary rectangle, or drawing an external system (`University IdP`, `CampusPay`, `Mail Relay`) *inside* the boundary.
- **−5 pts each:** Any use case ellipse lacking a stable `UC-nn` identifier or lacking an active verb.
- **−10 pts:** Submitting a `.puml` file without its rendered `.png`/`.svg` export, or submitting a `.puml` that fails `plantuml.jar -checkonly`.
- **−5 pts each:** Submitting a use case specification in Task 4 with fewer than two extensions.

---

## 🚀 Task 0: Setup & Case Study — ITC Campus Library System (20 min)

### Step 0.1: Verify JDK 25 & Download PlantUML

PlantUML is distributed as a standalone executable JAR. Using `-Playout=smetana` activates the built-in Java port of Graphviz (`Smetana`), so diagrams render deterministically on any machine without native C binaries.

```bash
# 1. Confirm Java 25 runtime
java -version

# 2. Create directory scaffolding inside lab07/
mkdir -p tools diagrams specs docs

# 3. Download the latest official PlantUML JAR
curl -L -o tools/plantuml.jar \
  https://github.com/plantuml/plantuml/releases/latest/download/plantuml.jar
```

---

### Step 0.2: Smoke Test (`diagrams/hello.puml`)

Create `diagrams/hello.puml` to verify PlantUML syntax checking and PNG rendering:

```plantuml
@startuml hello
left to right direction
actor Member
rectangle "Campus Library System" {
  usecase "Search catalogue" as UC05
}
Member -- UC05
@enduml
```

Render and verify:

```bash
java -jar tools/plantuml.jar -checkonly diagrams/hello.puml
java -jar tools/plantuml.jar -Playout=smetana -tpng diagrams/hello.puml
ls -lh diagrams/hello.png
```

*(Remove `hello.puml` / `hello.png` once Task 1 diagrams are in place, or keep it outside the graded `diagrams/*.puml` set if desired — note that `hello.puml` also passes `-checkonly` cleanly.)*

---

### Step 0.3: Case Study Raw Interview Requirements (`R1`–`R10`)

The **ITC Campus Library** serves approximately **6,000 students** and **400 staff** across two buildings and currently tracks circulation using a spreadsheet and paper card file. The university has approved building the **Campus Library System**:

| ID | Raw Interview Requirement | Key Domain Nouns & Rules |
| :--- | :--- | :--- |
| **R1** | Students and staff borrow books by presenting their university card at a desk terminal or a self-service kiosk. | Roles: `Student`, `Staff`; Channel: `desk terminal`, `kiosk`; Token: `university card` |
| **R2** | Members return books at the desk or the kiosk; the loan is closed immediately. | Role: `Member`; Inside: `Book`, `Loan` |
| **R3** | A member can reserve a book that is currently on loan and is notified when it becomes available; a reserved book is held for 3 days. | Goal: `Reserve book`; Rule: **3-day pickup hold**; Notification trigger |
| **R4** | Late returns incur a fine of `0.50` per day; a member with an outstanding fine above `10.00` cannot borrow. | Rules: **0.50/day overdue accrual**, **borrowing blocked when unpaid fines > 10.00** |
| **R5** | Fines are paid online through **CampusPay**, the university's external payment provider. | Goal: `Pay fine`; Supporting System: `CampusPay` |
| **R6** | Librarians manage the catalogue: add titles and copies, update details, withdraw damaged copies. | Role: `Librarian`; Goal: `Manage catalogue` |
| **R7** | A librarian can extend a loan or waive a fine, recording a reason. | Role: `Librarian`; Goals: `Extend loan`, `Waive fine` (audit reason required) |
| **R8** | The system sends e-mail notifications (due-date reminder 2 days before, reservation ready, fine issued) via the university mail relay. | Supporting System: `Mail Relay`; 1 scheduled goal (`Send due-date reminders`) + 2 scenario steps |
| **R9** | Members can search the catalogue and see their current loans, reservations and fines; anonymous visitors can only search. | Role: `Visitor (anonymous)`; Goals: `Search catalogue`, `View my account` |
| **R10** | Every action that needs a member identity authenticates the university card through the university identity provider; the library never stores passwords. | Supporting System: `University IdP` (OIDC); Shared subfunction: `Authenticate` |

---

### Step 0.4: Repository Initialization & Target Directory Structure

```
lab07/
├── README.md                              ← Author, tool, UC table (Task 2), Justification table (Task 3), Checklist (Task 5)
├── tools/
│   └── plantuml.jar                       ← PlantUML executable (add tools/*.jar to .gitignore if binary size restricted)
├── actors.md                              ← Task 1: Candidate noun audit, Actor table, Boundary & Out-of-scope list
├── diagrams/
│   ├── context.puml / context.png         ← Task 1: System boundary + Primary (left) & Supporting (right) actors
│   ├── library-v1.puml / library-v1.png   ← Task 2: First use case diagram (associations only, UC-01..UC-10)
│   ├── library-v2.puml / library-v2.png   ← Task 3: Refactored with «include», «extend», and Actor Generalization
│   ├── library-final.puml / .png          ← Task 5: Audited final diagram incorporating review & matrix fixes
│   ├── ill.puml / ill.png                 ← Challenge: Inter-Library Loan (ILL) consortium subsystem diagram
│   └── packages.puml / packages.png       ← Challenge: Acyclic UML package architecture diagram
├── specs/
│   ├── UC-01-borrow-book.md               ← Task 4: Cockburn fully dressed specification for UC-01
│   ├── UC-01-borrow-book.feature          ← Task 4: Gherkin BDD scenarios mirroring UC-01
│   ├── UC-02-return-book.md               ← Task 4: Cockburn fully dressed specification for UC-02
│   └── UC-04-pay-fine.md                  ← Task 4: Cockburn fully dressed specification for UC-04
├── traceability.md                        ← Task 5 & Challenge: Two-way Requirement ↔ Use Case ↔ JUnit 6 Test matrix
├── review.md                              ← Task 5: 10-point formal critique & PlantUML fixes for library-draft.puml
├── docs/
│   └── scope.md                           ← Challenge: 2-page use-case-driven consortium scope document
└── pom.xml & src/test/java/...            ← Challenge: Runnable JUnit 6 @Tag("UC-nn") test plan skeleton
```

---

## 🧭 Task 1: Actors and System Boundary (30 min - 10 pts)

### Architectural Analysis: The Actor Litmus Test, Channels vs Roles & Offstage Stakeholders

Before drawing a single ellipse, we establish **where the `Campus Library System` ends**. Every candidate noun in `R1`–`R10` must pass two tests:

1. **External Boundary Test:** *Do we write, deploy, or control its code/schema?* If **yes** (`Book`, `Loan`, `Fine`, `Reservation`, `Catalogue`, `Database`), it lives **inside** the boundary rectangle and is **never** an actor.
2. **Role vs UI Channel Test:** *Can this hardware/UI be swapped without changing our system's purpose?* A **self-service kiosk** and a **desk terminal** are merely I/O devices (HTTP/touchscreen clients) through which a `Member` or `Librarian` reaches our backend API. Modeling a kiosk as an actor confuses physical UI hardware with an external autonomous role.
3. **Active Interaction vs Offstage Stakeholder Test:** The **Library Director** sponsors the project and cares deeply about fewer phone calls and accurate fine enforcement, yet never initiates or responds to a runtime use case. The director is an **offstage stakeholder** — recorded in Task 4's specification headers, never drawn as a stick figure with no lines.

---

### Step 1.1: Complete Actor & Boundary Specification (`actors.md`)

Create `actors.md`:

```markdown
# Actors and System Boundary — Campus Library System

## 1. Candidate Noun Classification (from Interviews R1–R10)

| Noun from R1–R10 | Classification (`actor` / `inside` / `not an actor`) | One-Line Justification |
| :--- | :--- | :--- |
| **Student** | `actor` (Primary — grouped under `Member` in Tasks 1–2, specialized in Task 3) | External person who interacts with the system to borrow, return, reserve, and pay fines (`R1–R5`, `R9`). |
| **Staff** | `actor` (Primary — grouped under `Member` in Tasks 1–2, specialized in Task 3) | External university employee who borrows/reserves books and requests title purchases (`R1–R5`, `R9`). |
| **Member** | `actor` (Primary) | General external library patron role encompassing Students and Staff (`R1–R5`, `R9`, `R10`). |
| **Librarian** | `actor` (Primary) | External library staff role maintaining the catalogue, extending loans, and waiving fines (`R6`, `R7`). |
| **Anonymous Visitor** | `actor` (Primary) | External unauthenticated person who searches the public library catalogue (`R9`). |
| **University IdP** | `actor` (Supporting `«system»`) | External university OpenID Connect identity provider queried by our system to verify cards (`R1`, `R10`). |
| **CampusPay** | `actor` (Supporting `«system»`) | External university payment gateway called by our system to process online fine payments (`R5`). |
| **University Mail Relay** | `actor` (Supporting `«system»`) | External SMTP/mail relay service called by our system to deliver e-mail notifications (`R8`). |
| **Time (Daily Trigger)** | `actor` (Primary `«time»` trigger) | External wall-clock trigger (06:00 daily) initiating scheduled due-date reminder runs (`R8`). |
| **Book / Title / Copy** | `inside` (Rejected as actor) | Domain entity managed inside our catalogue database; passive data, never initiates interaction (`R1`, `R6`). |
| **Loan** | `inside` (Rejected as actor) | Domain aggregate tracking a borrowed copy and due date inside our persistence layer (`R1`, `R2`, `R7`). |
| **Fine** | `inside` (Rejected as actor) | Domain entity/value (`0.50/day`) calculated and stored inside the library system (`R4`, `R5`, `R7`). |
| **Reservation** | `inside` (Rejected as actor) | Domain record tracking queue position and 3-day pickup holds inside our system (`R3`). |
| **Catalogue** | `inside` (Rejected as actor) | Core subsystem/module of the Campus Library System that stores titles and copies (`R6`, `R9`). |
| **Database** | `inside` (Rejected as actor) | Internal persistence infrastructure owned and controlled by the Campus Library System. |
| **Self-Service Kiosk** | `not an actor` (Rejected — UI channel) | Hardware/UI delivery channel through which a `Member` reaches the system, not an autonomous role (`R1`, `R2`). |
| **Desk Terminal** | `not an actor` (Rejected — UI channel) | Workstation UI channel used by a `Member` or `Librarian`, not an external role (`R1`, `R2`). |
| **University Card** | `not an actor` (Rejected — credential token) | Physical/RFID credential artifact presented by a `Member` during authentication (`R1`, `R10`). |
| **Library Director** | `not an actor` (Rejected — offstage stakeholder) | Project sponsor with business interests (recorded in specs), but never interacts with the system at runtime. |
| **Spreadsheet / Paper Card File** | `not an actor` (Rejected — legacy artefact) | Legacy manual tools being decommissioned and replaced by the Campus Library System. |

---

## 2. Confirmed Actors Table

| ID | Actor | Kind (`person` / `system`) | Primary / Supporting | Goals (Primary) or Service Provided (Supporting) | Source Requirements |
| :--- | :--- | :--- | :--- | :--- | :--- |
| **A1** | **Member** *(Student, Staff)* | `person` | **Primary** | Borrow books, return books, reserve loaned books, pay fines, search catalogue, view own loans/reservations/fines | `R1`, `R2`, `R3`, `R4`, `R5`, `R9`, `R10` |
| **A2** | **Librarian** | `person` | **Primary** | Manage catalogue (add/update titles & copies, withdraw damaged copies), extend active loans, waive fines with reason | `R6`, `R7` |
| **A3** | **Visitor** *(anonymous)* | `person` | **Primary** | Search the public library catalogue and inspect copy availability without authenticating | `R9` |
| **A4** | **University IdP** | `system` | **Supporting** | Authenticates university cards via OpenID Connect so the library never stores passwords | `R1`, `R10` |
| **A5** | **CampusPay** | `system` | **Supporting** | Processes and confirms online fine payments on behalf of the university | `R5` |
| **A6** | **Mail Relay** | `system` | **Supporting** | Accepts and delivers outbound notification e-mails (due-date reminders, reservation holds, fine notices) | `R8` |
| **A7** | **Time** *(«time»)* | `system` *(clock)* | **Primary** *(trigger)* | Triggers the daily batch check (06:00) for loans falling due in 2 days | `R8` |

---

## 3. System Boundary: `Campus Library System`

### Inside the Boundary (What We Design, Code, and Test)
- **Circulation & Loan Management:** Recording checkouts, enforcing borrowing blocks (`fine > 10.00`), computing due dates, closing loans immediately on return, and librarian loan extensions with audit reasons.
- **Reservation Queue & Hold Engine:** Tracking FIFO reservation queues per title, assigning returned copies to the next waiting member, and enforcing the 3-day pickup hold window.
- **Fine Accrual & Ledger:** Calculating overdue fines at `0.50` per day upon late return, tracking unpaid balances, recording online payment settlements from CampusPay, and recording librarian waivers with reasons.
- **Catalogue & Copy Inventory:** Storing bibliographic metadata (ISBN, title, authors) and per-copy lifecycle states (`AVAILABLE`, `ON_LOAN`, `ON_HOLD`, `WITHDRAWN`), plus keyword search indexing.
- **Notification Formatting & Scheduling Logic:** Determining *when* and *to whom* due-date reminders, reservation-ready alerts, and fine-issued notices are queued (delegating actual SMTP delivery to the Mail Relay).

### Explicitly Out of Scope (With Justification)
1. **Issuing university cards, managing student/staff accounts, or storing/resetting passwords:** Handled exclusively by the **University IdP** and campus registrar (`R10` explicitly forbids password storage in the library).
2. **Processing credit cards, bank transfers, PCI-DSS compliance, or issuing payment refunds:** Owned entirely by **CampusPay**, the university's certified external payment gateway (`R5`).
3. **Operating SMTP servers, spam/DKIM filtering, or end-user mailbox delivery:** Owned by the **University Mail Relay**; our boundary stops once the relay accepts the queued message (`R8`).
4. **Book acquisition budgeting, vendor procurement, invoicing, and supplier shipping:** Handled by the university finance/procurement office before copies arrive at the library desk (`R6` starts when a librarian adds an acquired title/copy).
5. **Kiosk barcode-scanner firmware and physical electromagnetic security gates:** Hardware driver concerns outside the software application's domain model.

---

## 4. Architectural Decisions on Edge-Case Candidates (Step 6)

1. **Is the *Self-Service Kiosk* an actor? — No.**  
   Applying the actor replacement test: a Member achieves the exact same goal (*Borrow book*, *Return book*) whether standing at the self-service kiosk or at the desk terminal. The kiosk is a UI/hardware channel owned by the deployment environment, not an external role with goals or an external service provider.
2. **Is *Time* (the due-date reminder trigger) an actor? — Yes, modelled consistently as a `«time»` trigger actor.**  
   In `R8`, sending due-date reminders 2 days before expiry is not initiated by a Member or Librarian; it fires autonomously every morning at 06:00. UML convention allows either a `«time»` actor on the left or a trigger note; we model `Time <<time>>` consistently across `context.puml`, `library-v1.puml`, `library-v2.puml`, and `library-final.puml` (mapping directly to `@Scheduled` + injected `java.time.Clock` in Chapter 06 tests).
3. **Is the *Anonymous Visitor* an actor? — Yes (`Primary`).**  
   `R9` explicitly distinguishes unauthenticated public users (*"anonymous visitors can only search"*) from authenticated `Member`s. Because `Visitor` interacts directly with the system to achieve an observable goal (`UC-05 Search catalogue`) under distinct security rules (`permitAll()` without `UC-11 Authenticate`), `Visitor` is a genuine primary actor.
```

---

### Step 1.2: System Context Diagram (`diagrams/context.puml`)

Create `diagrams/context.puml` placing primary actors on the left, supporting `<<system>>` actors on the right, and **no use cases inside the boundary yet**:

```plantuml
@startuml context
left to right direction
skinparam packageStyle rectangle
skinparam shadowing false

' ---- Primary actors (declared first -> drawn on the left) ----
actor "Member\n(Student, Staff)" as Member
actor "Librarian" as Librarian
actor "Visitor\n(anonymous)" as Visitor
actor "Time" as Time <<time>>

Member -[hidden]down- Librarian
Librarian -[hidden]down- Visitor
Visitor -[hidden]down- Time

' ---- System boundary (no use cases yet in Task 1) ----
rectangle "Campus Library System" as CLS {
}

' ---- Supporting actors (declared after -> drawn on the right) ----
actor "University IdP" as IdP <<system>>
actor "CampusPay" as Pay <<system>>
actor "Mail Relay" as Mail <<system>>

IdP -[hidden]down- Pay
Pay -[hidden]down- Mail

' ---- Context-level interactions ----
Member -- CLS
Librarian -- CLS
Visitor -- CLS
Time -- CLS

CLS -- IdP
CLS -- Pay
CLS -- Mail
@enduml
```

Validate and export:

```bash
java -jar tools/plantuml.jar -checkonly diagrams/context.puml
java -jar tools/plantuml.jar -Playout=smetana -tpng diagrams/context.puml
```

### Task 1 Acceptance Checklist & Git Tagging

- [x] `actors.md` lists ≥ 5 actors (7 listed), each marked `person`/`system` and `primary`/`supporting`, with source requirements.
- [x] `Book`, `Loan`, `Fine`, `Database`, and `Kiosk` are explicitly rejected as actors with clear reasons.
- [x] Out-of-scope list contains ≥ 4 items with reasons, and the boundary is named `Campus Library System`.
- [x] `context.puml` renders cleanly with primary actors on the left, supporting actors on the right, and no use cases inside the rectangle yet.

```bash
git add README.md actors.md diagrams/context.puml diagrams/context.png
git commit -m "feat(lab07): complete Task 1 actors, boundary, and context diagram"
git tag task-1
```

---

## 📐 Task 2: First Use Case Diagram — Associations Only (45 min - 15 pts)

### Architectural Analysis: Sea-Level Goals vs UI Steps & Business Rules

Translating `R1`–`R10` into use cases requires filtering out three traps:

1. **Trap 1 — UI / Physical Steps (`R1`):** *"Presenting their university card"* is how a Member identifies themselves during `Borrow book`, not a standalone goal. It fails the "Go for Lunch" test.
2. **Trap 2 — Business Rules Disguised as Use Cases (`R4`):** *"Late returns incur a fine of 0.50 per day; a member with an outstanding fine above 10.00 cannot borrow."* Neither clause is an actor goal! Accruing `0.50/day` is a step/extension of `UC-02 Return book`, blocking above `10.00` is extension `3a` of `UC-01 Borrow book`, and settling the balance is the user goal `UC-04 Pay fine`.
3. **Trap 3 — Notification Proliferation (`R8`):** `R8` mentions three e-mails:
   - *Due-date reminder 2 days before:* Triggered autonomously by `Time` → modelled as `UC-10 Send due-date reminders`.
   - *Reservation ready:* Side-effect when a reserved book is returned → step inside `UC-02` / `UC-03` calling `Mail Relay`.
   - *Fine issued:* Side-effect when an overdue book is returned → step inside `UC-02` late-return extension calling `Mail Relay`.

---

### Step 2.1: Deriving Goal-Level Use Cases (`UC-01` to `UC-10`)

The complete 10-row goal table (`UC-01`..`UC-10`) is published in [Section 2 of the Deliverable Summary](#2-master-use-case-catalogue-task-2--uc-01-to-uc-10-plus-task-3--challenge-extensions) above. Notice:
- Every use case name is `verb + object` (`Borrow book`, `Return book`, `Reserve book`, `Pay fine`, `Search catalogue`, `View my account`, `Manage catalogue`, `Extend loan`, `Waive fine`, `Send due-date reminders`).
- Every requirement `R1`–`R10` is covered by at least one use case.
- `Visitor` has **one and only one** association (`UC-05 Search catalogue`).

---

### Step 2.2: First Use Case Diagram (`diagrams/library-v1.puml`)

Create `diagrams/library-v1.puml` using **plain associations only** (no `«include»`, `«extend»`, or generalization arrows yet):

```plantuml
@startuml library-v1
left to right direction
skinparam packageStyle rectangle
skinparam shadowing false

' ---- Primary actors (left column) ----
actor "Member" as Member
actor "Visitor" as Visitor
actor "Librarian" as Librarian
actor "Time" as Time <<time>>

Member -[hidden]down- Visitor
Visitor -[hidden]down- Librarian
Librarian -[hidden]down- Time

' ---- System boundary & goal-level use cases (grouped by actor to avoid crossings) ----
rectangle "Campus Library System" {
  usecase "UC-01 Borrow book" as UC01
  usecase "UC-02 Return book" as UC02
  usecase "UC-03 Reserve book" as UC03
  usecase "UC-04 Pay fine" as UC04
  usecase "UC-06 View my account" as UC06
  usecase "UC-05 Search catalogue" as UC05
  usecase "UC-07 Manage catalogue" as UC07
  usecase "UC-08 Extend loan" as UC08
  usecase "UC-09 Waive fine" as UC09
  usecase "UC-10 Send due-date reminders" as UC10
}

' ---- Supporting actors (right column) ----
actor "University IdP" as IdP <<system>>
actor "CampusPay" as Pay <<system>>
actor "Mail Relay" as Mail <<system>>

IdP -[hidden]down- Pay
Pay -[hidden]down- Mail

' ---- Primary actor associations ----
Member -- UC01
Member -- UC02
Member -- UC03
Member -- UC04
Member -- UC05
Member -- UC06

Visitor -- UC05

Librarian -- UC07
Librarian -- UC08
Librarian -- UC09

Time -- UC10

' ---- Supporting actor associations ----
UC01 -- IdP
UC02 -- IdP
UC03 -- IdP
UC04 -- IdP
UC06 -- IdP

UC04 -- Pay

UC02 -- Mail
UC03 -- Mail
UC10 -- Mail
@enduml
```

---

### Step 2.3: Read-Aloud Ritual & Syntax Validation

Read every line across the diagram aloud as an active English sentence:
- *"A Member borrows a book (`UC-01`), authenticated by the University IdP."* ✔
- *"A Member returns a book (`UC-02`), authenticated by the University IdP, with notices sent via the Mail Relay."* ✔
- *"A Member reserves a book (`UC-03`), authenticated by the University IdP, with availability alerts sent via the Mail Relay."* ✔
- *"A Member pays a fine (`UC-04`), authenticated by the University IdP and processed by CampusPay."* ✔
- *"A Member or an anonymous Visitor searches the catalogue (`UC-05`) with no authentication required."* ✔
- *"A Member views their account (`UC-06`), authenticated by the University IdP."* ✔
- *"A Librarian manages the catalogue (`UC-07`), extends a loan (`UC-08`), and waives a fine (`UC-09`)."* ✔
- *"Time triggers sending due-date reminders (`UC-10`) via the Mail Relay."* ✔

Validate and render:

```bash
java -jar tools/plantuml.jar -checkonly diagrams/library-v1.puml
java -jar tools/plantuml.jar -Playout=smetana -tpng diagrams/library-v1.puml
```

### Task 2 Acceptance Checklist & Git Tagging

- [x] 10 use cases (within 8–12 target), each named `verb + object`, each with a stable `UC-nn` ID and primary actor in `README.md`.
- [x] Every requirement `R1`–`R10` is covered by at least one use case; zero UI steps or internal computations drawn as ellipses.
- [x] Only plain solid associations (`--`) are used; supporting actors sit on the right connected to the use cases that invoke them; `Visitor` has exactly one association (`UC-05`).
- [x] `library-v1.puml` passes `-checkonly` with empty output and `library-v1.png` is generated.

```bash
git add README.md diagrams/library-v1.puml diagrams/library-v1.png
git commit -m "feat(lab07): complete Task 2 first use case diagram (associations only)"
git tag task-2
```

---

## 🔗 Task 3: `«include»`, `«extend»`, and Generalization (60 min - 20 pts)

### Architectural Analysis: Arrow Directions, Subfunctions, Extension Points & Inheritance

Looking at `library-v1.puml`, five separate lines cross the diagram to `University IdP` (`UC01`, `UC02`, `UC03`, `UC04`, `UC06`). In Task 3 we refactor `library-v1` into `library-v2` using three precision UML relationships — paying strict attention to arrow directions:

```
  1. «include» (Mandatory shared subfunction — Base knows about Included):
     ┌───────────────────┐                     ┌──────────────────────┐
     │ UC-01 Borrow book │ ─── «include» ────► │ UC-11 Authenticate   │ ──── University IdP
     └───────────────────┘   (dashed arrow)    └──────────────────────┘
     PlantUML:  UC01 ..> UC11 : <<include>>

  2. «extend» (Optional conditional behaviour — Extension knows about Base):
     ┌───────────────────┐                     ┌──────────────────────┐
     │  UC-04 Pay fine   │ ─── «extend» ─────► │  UC-02 Return book   │
     └───────────────────┘  [fine outstanding] │ ──────────────────── │
                                               │ ext. point:          │
                                               │   fine outstanding   │
                                               └──────────────────────┘
     PlantUML:  UC04 ..> UC02 : <<extend>>\n[fine outstanding]

  3. Actor Generalization (Child inherits all Parent associations + adds own):
     ┌─────────┐        ┌─────────┐
     │ Student │        │  Staff  │ ──── UC-12 Request purchase (child-only!)
     └────┬────┘        └────┬────┘
          │                  │
          └───► Member ◄─────┘   (solid line, hollow triangle AT parent Member)
     PlantUML:  Student --|> Member    and    Staff --|> Member
```

---

### Step 3.1: Refactored Use Case Diagram (`diagrams/library-v2.puml`)

Create `diagrams/library-v2.puml`:

```plantuml
@startuml library-v2
left to right direction
skinparam packageStyle rectangle
skinparam shadowing false

' ---- Primary actors & actor generalization (left column) ----
actor "Member" as Member
actor "Student" as Student
actor "Staff" as Staff
actor "Visitor" as Visitor
actor "Librarian" as Librarian
actor "Time" as Time <<time>>

Student --|> Member
Staff   --|> Member

Member -[hidden]down- Visitor
Visitor -[hidden]down- Librarian
Librarian -[hidden]down- Time

' ---- System boundary & use cases ----
rectangle "Campus Library System" {
  usecase "UC-01 Borrow book" as UC01
  usecase "UC-02 Return book" as UC02
  usecase "UC-03 Reserve book" as UC03
  usecase "UC-04 Pay fine" as UC04
  usecase "UC-06 View my account" as UC06
  usecase "UC-12 Request purchase" as UC12
  usecase "UC-11 Authenticate" as UC11
  usecase "UC-05 Search catalogue" as UC05
  usecase "UC-07 Manage catalogue" as UC07
  usecase "UC-08 Extend loan" as UC08
  usecase "UC-09 Waive fine" as UC09
  usecase "UC-10 Send due-date reminders" as UC10

  note right of UC02
    extension points
      fine outstanding
  end note
}

' ---- Supporting actors (right column) ----
actor "University IdP" as IdP <<system>>
actor "CampusPay" as Pay <<system>>
actor "Mail Relay" as Mail <<system>>

IdP -[hidden]down- Pay
Pay -[hidden]down- Mail

' ---- Primary actor associations (11) ----
Member -- UC01
Member -- UC02
Member -- UC03
Member -- UC04
Member -- UC05
Member -- UC06

Staff -- UC12

Visitor -- UC05

Librarian -- UC07
Librarian -- UC08
Librarian -- UC09

Time -- UC10

' ---- Include relationships: base ..> included (6) ----
UC01 ..> UC11 : <<include>>
UC02 ..> UC11 : <<include>>
UC03 ..> UC11 : <<include>>
UC04 ..> UC11 : <<include>>
UC06 ..> UC11 : <<include>>
UC12 ..> UC11 : <<include>>

' ---- Extend relationship: extension ..> base with condition (1) ----
UC04 ..> UC02 : <<extend>>\n[fine outstanding]

' ---- Supporting actor associations (5) ----
UC11 -- IdP
UC04 -- Pay
UC02 -- Mail
UC03 -- Mail
UC10 -- Mail
@enduml
```

*(Note: `UC05 Search catalogue` intentionally does **not** include `UC11 Authenticate` so anonymous `Visitor`s can search freely per `R9`. `University IdP` now has **one and only one** association: `UC11 -- IdP`.)*

---

### Step 3.2: Evaluating Use Case Generalization for `Pay fine` (`R5`)

In Step 4 of Task 3, we evaluate whether to split `UC-04 Pay fine` into an abstract parent with two child use cases (`Pay fine online` via CampusPay and `Pay fine in cash at desk` recorded by a Librarian):
- **Decision: Rejected on the diagram.**
- **Justification:** First, `R5` explicitly mandates that *"Fines are paid online through CampusPay"* — cash handling at the desk is not requested in `R1`–`R10` (and would create accounting/audit scope creep). Second, even if cash desk settlement were permitted as a fallback when CampusPay is unreachable, both flows share the exact same goal, trigger, fine lookup, balance clearance, and receipt notification, differing only in a single payment-capture step (`Step 4`). Per Chapter 07 Slide 11 (*"Avoid use case generalization when the difference is one `if` inside a step — use an extension or alternate flow"*), keeping a single `UC-04 Pay fine` ellipse and documenting alternate payment handling inside `UC-04-pay-fine.md` keeps the diagram crisp and avoids clutter. This rejected relationship is recorded in the [Relationship Justification Table](#3-relationship-justification-table-task-3--drawn--rejected-relationships).

---

### Step 3.3: Relationship Counts & Verification

Counting every link in `diagrams/library-v2.puml`:
- **Plain Associations (`--`):** `6 (Member)` + `1 (Staff)` + `1 (Visitor)` + `3 (Librarian)` + `1 (Time)` + `1 (IdP)` + `1 (CampusPay)` + `3 (Mail Relay)` = **17 associations**
- **`«include»` (`..>`):** **6** (`UC-01`, `UC-02`, `UC-03`, `UC-04`, `UC-06`, `UC-12` → `UC-11`)
- **`«extend»` (`..>`):** **1** (`UC-04` → `UC-02 [fine outstanding]`)
- **Actor Generalizations (`--|>`):** **2** (`Student --|> Member`, `Staff --|> Member`)
- **Ratio Check:** `17 associations > 7 (6 includes + 1 extend)` ✔ — passes the Slide 9 & Task 3 Step 6 rule!

Validate and export:

```bash
java -jar tools/plantuml.jar -checkonly diagrams/library-v2.puml
java -jar tools/plantuml.jar -Playout=smetana -tpng diagrams/library-v2.puml
```

### Task 3 Acceptance Checklist & Git Tagging

- [x] `UC-11 Authenticate` is included by every member-identity-requiring use case, is the **only** use case associated with `University IdP`, and is **not** included by `UC-05 Search catalogue`.
- [x] `UC-04 Pay fine` extends `UC-02 Return book` with condition `[fine outstanding]` and a named extension point note on `UC-02`, while remaining directly reachable by `Member`.
- [x] `Student` and `Staff` specialize `Member` with the hollow triangle pointing at `Member`, and `UC-12 Request purchase` belongs exclusively to `Staff`.
- [x] Relationship justification table in `README.md` covers every `include`, `extend`, and `generalization` plus rejected relationships; all arrows point the right way in `library-v2.png`.

```bash
git add README.md diagrams/library-v2.puml diagrams/library-v2.png
git commit -m "feat(lab07): complete Task 3 include, extend, actor generalization, and justifications"
git tag task-3
```

---

## 📝 Task 4: Use Case Specifications (Cockburn Style) and Gherkin (75 min - 20 pts)

### Architectural Analysis: Preconditions, Minimal/Success Guarantees & UI-Free Scenarios

An ellipse on a use case diagram is only a **title**. For high-risk use cases involving state transitions, domain invariants, or money (`UC-01 Borrow book`, `UC-02 Return book`, `UC-04 Pay fine`), we write **Alistair Cockburn's Fully Dressed Use Case Specifications** following strict engineering rules:

1. **Preconditions vs Scenario Checks:** A precondition is an invariant guaranteed *before* the use case begins and is **never** re-checked as an alternate flow inside the steps. Because Step 2 of `UC-01` invokes `UC-11 Authenticate`, *"Member is authenticated"* **cannot** be a precondition of `UC-01` — instead, the precondition is that the university catalogue and copy exist in the library inventory and the University IdP endpoint is configured.
2. **Dual Postconditions (Transactional Contracts):**
   - **Minimal Guarantee:** What holds true even when the use case aborts mid-flight (e.g., card rejected, fine above `10.00`, CampusPay down) — maps directly to `@Transactional` rollback and `verify(repo, never()).save(...)` in JUnit 6!
   - **Success Guarantee:** Observable domain state after Step `n` completes — maps directly to `assertThat(...)` postconditions in JUnit 6 and `Then` steps in Gherkin!
3. **UI-Free Present-Tense Dialogue:** Steps alternate between Actor and System (`"Member presents..."`, `"System verifies..."`) with **zero UI words** (*button, screen, click, dropdown, green banner*) so the exact same specification holds at both the desk terminal and the self-service kiosk.
4. **Extension Numbering:** Extensions carry the step number *where the system detects the condition* (`2a`, `3a`, `4a`) and explicitly state either `-> Step k` (rejoins) or `use case fails`.

---

### Step 4.1: Specification 1 — `specs/UC-01-borrow-book.md`

Create `specs/UC-01-borrow-book.md`:

```markdown
# USE CASE UC-01: Borrow book

- **Scope:** Campus Library System (system use case)
- **Level:** User goal (sea level)
- **Primary Actor:** Member (`Student` or `Staff`)
- **Goal in Context:** Borrow an available physical copy from the library and leave with an active loan recorded until the calculated due date.
- **Stakeholders and Interests:**
  - **Member:** Wants fast, self-service checkout with a clear due date and accurate loan record.
  - **Librarian:** Wants circulation rules (fine limits, active holds) enforced automatically without manual overrides.
  - **Library Director (offstage):** Wants accurate inventory tracking, strict enforcement of the `10.00` fine threshold (`R4`), and zero unrecorded loans.
- **Preconditions:**
  - The physical copy presented is registered in the Campus Library System catalogue with a readable copy identifier.
- **Minimal Guarantee:**
  - No loan record is created, the copy's circulation status and any existing reservation queue remain unchanged, and any authentication rejection is logged.
- **Success Guarantee:**
  - A new `ACTIVE` loan record links the Member and the copy with a due date set according to member role (28 days for `Student`, 56 days for `Staff`); the copy status is `ON_LOAN`; if the copy was held for this Member, that reservation is marked `FULFILLED`.
- **Trigger:** Member presents a university card and a physical book copy to borrow (at a desk terminal or self-service kiosk).

## Main Success Scenario

1. Member presents the university card to initiate borrowing.
2. System authenticates the Member via the University IdP (`UC-11 Authenticate`).
3. System verifies that the Member's unpaid fine balance does not exceed `10.00` (`R4`) and that the Member has not reached the maximum concurrent loan limit.
4. Member identifies the physical copy to borrow.
5. System verifies that the copy is `AVAILABLE` (or `ON_HOLD` specifically for this Member under `R3`).
6. System computes the loan due date based on the Member's role (`Student`: 28 days; `Staff`: 56 days).
7. System records the new loan, updates the copy status to `ON_LOAN`, and closes any matching pickup hold for this Member.
8. System confirms the completed loan and provides the loan summary and due date to the Member.

## Extensions (Alternate Flows)

- **2a. University IdP rejects the university card (expired, revoked, or unknown credential) or is unreachable:**
  - 2a1. System informs the Member that identity verification failed and logs the failed attempt.
  - 2a2. Use case fails *(Minimal Guarantee holds)*.
- **3a. Member has an outstanding unpaid fine strictly above `10.00` (`R4`):**
  - 3a1. System refuses borrowing, reports the unpaid fine total, and informs the Member that fines must be reduced to `10.00` or below (`UC-04 Pay fine`).
  - 3a2. Use case fails *(Minimal Guarantee holds)*.
- **3b. Member has reached the maximum allowed active loans:**
  - 3b1. System refuses borrowing and lists the Member's current active loans and earliest due dates.
  - 3b2. Use case fails *(Minimal Guarantee holds)*.
- **5a. The copy is currently `ON_HOLD` (reserved) for another Member within its 3-day hold window (`R3`):**
  - 5a1. System refuses checkout of this copy, informs the Member that the copy is reserved for another patron, and offers to place a reservation (`UC-03 Reserve book`).
  - 5a2. Use case fails *(Minimal Guarantee holds)*.
- **5b. The copy is marked `WITHDRAWN` or `DAMAGED` (`R6`):**
  - 5b1. System refuses checkout and instructs the Member to hand the copy to a Librarian.
  - 5b2. Use case fails *(Minimal Guarantee holds)*.

## Special Requirements
- **Performance:** Checkout verification and confirmation (excluding external IdP network latency) shall complete within 2 seconds at 95th percentile.
- **Security & Privacy (`R10`):** Zero passwords or raw OIDC credentials are persisted inside the Campus Library System.

## Business Rules Referenced
- **R3:** Reserved copies are held exclusively for the next queued Member for **3 days** from availability notification.
- **R4:** Overdue fines accrue at **0.50 per day**; any Member with total unpaid fines **above 10.00** (`> 10.00`) is blocked from borrowing.

## Open Issues
- **OQ-2:** Confirm maximum concurrent loan quota for `Student` (e.g., 5 copies) versus `Staff` (e.g., 15 copies) with the Library Director.
```

---

### Step 4.2: Specification 2 — `specs/UC-02-return-book.md`

Create `specs/UC-02-return-book.md` (explicitly incorporating the `R8` fine-issued e-mail and `R3`/`R8` reservation-ready e-mail via `Mail Relay`, plus the `UC-04` `«extend»` hook):

```markdown
# USE CASE UC-02: Return book

- **Scope:** Campus Library System (system use case)
- **Level:** User goal (sea level)
- **Primary Actor:** Member (`Student` or `Staff`)
- **Goal in Context:** Return a borrowed physical copy so the active loan is closed immediately and any resulting overdue fine or next patron hold is accurately recorded.
- **Stakeholders and Interests:**
  - **Member:** Wants immediate proof that the loan is closed so no further overdue days accrue, with the option to settle any late fine right away.
  - **Waiting Member (offstage):** Wants prompt notification and a guaranteed 3-day hold (`R3`) as soon as a reserved title comes back.
  - **Librarian:** Wants returned copies routed correctly between general shelving, the reservation hold shelf, and damaged-copy inspection.
  - **Library Director (offstage):** Wants immediate loan closure (`R2`), consistent `0.50/day` fine calculation (`R4`), and automated reservation notifications (`R8`) to eliminate *"is my book back yet?"* phone calls.
- **Preconditions:**
  - An `ACTIVE` loan record exists in the Campus Library System for the physical copy being returned.
- **Minimal Guarantee:**
  - If return processing fails before commit, the existing loan record and copy state remain intact and no duplicate fine is created.
- **Success Guarantee:**
  - The loan is marked `CLOSED` with the exact return timestamp (`R2`); if returned past the due date, an overdue fine of `0.50 × daysLate` is recorded and a fine-issued e-mail is queued (`R4`, `R8`); the copy status becomes `ON_HOLD` (for 3 days with a reservation-ready e-mail queued if a reservation exists, `R3`, `R8`) or `AVAILABLE` otherwise.
- **Trigger:** Member presents a university card and a borrowed book copy for return (at the desk or self-service kiosk).
- **Extension Points:**
  - `fine outstanding`: After Step 5, if the Member has an unpaid fine balance (`> 0.00`).

## Main Success Scenario

1. Member presents the university card to initiate a return.
2. System authenticates the Member via the University IdP (`UC-11 Authenticate`).
3. Member surrenders the borrowed physical copy and identifies it to the System.
4. System locates the `ACTIVE` loan for the copy, closes the loan immediately with the current timestamp (`R2`), and verifies the copy was returned on or before its due date (`0` overdue days).
5. System checks the reservation queue for the returned title and confirms no active reservations are waiting *(Extension Point: `fine outstanding`)*.
6. System updates the copy status to `AVAILABLE` for reshelving.
7. System confirms to the Member that the loan is closed with zero fine incurred.

## Extensions (Alternate Flows)

- **2a. University IdP fails to authenticate the card:**
  - 2a1. System allows an anonymous drop-off check-in by copy identifier alone (since closing a physical copy's loan protects the patron under `R2`), attributing any overdue fine to the loan's recorded borrower; `-> Step 3`.
- **4a. Copy is returned after its due date (`daysLate >= 1`, `R4`, `R8`):**
  - 4a1. System calculates an overdue fine equal to `0.50 × daysLate` (`R4`) and records an `UNPAID` fine on the borrower's account.
  - 4a2. System queues a **fine-issued notification e-mail** to the borrower via the **Mail Relay** (`R8`).
  - 4a3. At extension point `fine outstanding`, System informs the Member of the new fine and offers immediate settlement via **`UC-04 Pay fine`** (`«extend»`); whether the Member pays now or defers payment, return processing continues; `-> Step 5`.
- **5a. One or more Members hold active reservations for this title (`R3`, `R8`):**
  - 5a1. System assigns the copy to the earliest waiting reservation, sets the hold expiry to **3 days** from today (`R3`), and sets copy status to `ON_HOLD`.
  - 5a2. System queues a **reservation-ready notification e-mail** to the waiting Member via the **Mail Relay** (`R8`) and instructs routing the copy to the hold shelf; `-> Step 7`.
- **6a. Member or Librarian flags the returned copy as physically damaged (`R6`):**
  - 6a1. System marks the copy status `DAMAGED` (preventing checkout or hold assignment) and alerts the Librarian queue for inspection/withdrawal (`UC-07`); `-> Step 7`.

## Special Requirements
- **Atomicity:** Closing the loan, creating any overdue fine, and transitioning copy/hold status must execute inside a single ACID database transaction.

## Business Rules Referenced
- **R2:** Loans close immediately upon book return.
- **R3:** Next queued reservation receives a **3-day pickup hold**.
- **R4:** Overdue fine rate is strictly **0.50 per calendar day** past the due date.
- **R8:** Fine-issued and reservation-ready notifications are dispatched asynchronously through the **Mail Relay**.

## Open Issues
- **OQ-3:** Should overdue days exclude university public holidays when libraries are closed?
```

---

### Step 4.3: Specification 3 — `specs/UC-04-pay-fine.md`

Create `specs/UC-04-pay-fine.md`:

```markdown
# USE CASE UC-04: Pay fine

- **Scope:** Campus Library System (system use case)
- **Level:** User goal (sea level) — also extends `UC-02 Return book` at extension point `fine outstanding`
- **Primary Actor:** Member (`Student` or `Staff`)
- **Supporting Actors:** University IdP (`«system»`, via `UC-11`), CampusPay (`«system»`)
- **Goal in Context:** Pay unpaid library fines online through CampusPay so the Member's fine balance is cleared and borrowing eligibility is restored.
- **Stakeholders and Interests:**
  - **Member:** Wants secure online payment without double-charging and immediate restoration of borrowing privileges once balance drops to `<= 10.00` (`R4`).
  - **CampusPay / University Finance (offstage):** Wants every cleared fine backed by a verified CampusPay transaction reference.
  - **Library Director (offstage):** Wants automated fine collection (`R5`) without librarians handling cash registers.
- **Preconditions:**
  - If invoked standalone, none beyond card possession; if invoked as an extension of `UC-02 Return book`, the Member is already authenticated and has an outstanding fine (`> 0.00`).
- **Minimal Guarantee:**
  - No fine is marked `PAID` without a confirmed transaction receipt from CampusPay, and no payment is requested without an idempotency key preventing duplicate charges.
- **Success Guarantee:**
  - Selected unpaid fines are marked `PAID` with the CampusPay transaction reference and timestamp; the Member's unpaid balance is reduced accordingly; if the remaining balance is `<= 10.00`, any fine-based borrowing block (`R4`) is lifted immediately.
- **Trigger:** Member chooses to pay outstanding fines (either standalone or when prompted at extension point `fine outstanding` during `UC-02 Return book`).

## Main Success Scenario

1. Member initiates fine payment.
2. System authenticates the Member via the University IdP (`UC-11 Authenticate`, skipped if already authenticated within the active `UC-02` session).
3. System retrieves and presents the Member's itemized unpaid fines and total payable amount.
4. Member confirms the payment of the outstanding fine balance.
5. System submits a payment request with the total amount and a unique idempotency reference to **CampusPay** (`R5`).
6. **CampusPay** authorizes and captures the payment and returns a confirmed transaction receipt.
7. System marks the covered fines as `PAID`, records the CampusPay receipt identifier, and recalculates the Member's remaining unpaid balance (`0.00`).
8. System confirms payment completion and provides the receipt summary and updated borrowing eligibility (`R4`) to the Member.

## Extensions (Alternate Flows)

- **2a. University IdP rejects the Member's credential:**
  - 2a1. System aborts fine payment and displays an authentication error; use case fails *(Minimal Guarantee holds)*.
- **3a. Member has zero unpaid fines (`0.00`):**
  - 3a1. System informs the Member that no fines are owed; use case ends cleanly (no call to CampusPay).
- **6a. CampusPay declines the payment (insufficient funds, expired payment instrument, or cancelled by user):**
  - 6a1. System leaves all fine records `UNPAID`, logs the declined attempt reference, and informs the Member of the refusal.
  - 6a2. Member may retry payment (`-> Step 4`) or abandon the session (`use case fails`, *Minimal Guarantee holds*).
- **6b. CampusPay is unreachable or times out:**
  - 6b1. System retries idempotently up to 2 times; if still unreachable, System leaves the fines `UNPAID`, informs the Member that the payment provider is temporarily unavailable, and advises retrying later.
  - 6b2. Use case fails *(Minimal Guarantee holds)*.

## Special Requirements
- **Idempotency & Auditability:** Every outbound CampusPay charge request must carry a deterministic idempotency token (`fineIds + attemptWindow`) so network retries never double-charge a Member.

## Business Rules Referenced
- **R4:** Unpaid fine balance at or below **10.00** restores borrowing eligibility immediately.
- **R5:** All online fine payments are processed exclusively via **CampusPay**.

## Open Issues
- **OQ-4:** Does CampusPay allow partial payments (e.g., paying `5.00` of a `12.50` fine to drop below the `10.00` borrowing block), or must the full balance be settled in one transaction?
```

---

### Step 4.4: Executable BDD Scenarios — `specs/UC-01-borrow-book.feature`

Create `specs/UC-01-borrow-book.feature` mirroring every scenario of `UC-01-borrow-book.md` (1 `Background` + Main Success Scenario + all 5 extensions `2a`, `3a`, `3b`, `5a`, `5b`, keeping `When` to a single action and asserting every guarantee in `Then`/`And`):

```gherkin
Feature: UC-01 Borrow book
  As a library Member (Student or Staff)
  I want to borrow an available book copy using my university card
  So that I can take the book with a recorded due date while respecting library circulation rules

  Background:
    Given physical copy "C-778" of title "Clean Code" exists in the Campus Library System catalogue

  Scenario: Main success scenario - Student borrows an available copy on the shelf
    Given member "s1234" has role "STUDENT" and holds a valid university card
    And the University IdP authenticates card "s1234"
    And member "s1234" owes an unpaid fine of 0.00 and has 1 active loan
    And copy "C-778" has status "AVAILABLE"
    When member "s1234" borrows copy "C-778"
    Then an ACTIVE loan for copy "C-778" and member "s1234" exists with due date 28 days from today
    And copy "C-778" is marked "ON_LOAN"

  Scenario: 2a University IdP rejects the university card
    Given member "s9990" holds an expired university card
    And the University IdP rejects card "s9990"
    And copy "C-778" has status "AVAILABLE"
    When member "s9990" borrows copy "C-778"
    Then the loan is refused with reason "AUTH_FAILED"
    And no active loan exists for copy "C-778"
    And copy "C-778" is still "AVAILABLE"

  Scenario: 3a Outstanding fine above the 10.00 limit (R4)
    Given member "s1234" has role "STUDENT" and holds a valid university card
    And the University IdP authenticates card "s1234"
    And member "s1234" owes an unpaid fine of 12.50
    And copy "C-778" has status "AVAILABLE"
    When member "s1234" borrows copy "C-778"
    Then the loan is refused with reason "FINE_LIMIT"
    And no active loan exists for copy "C-778"
    And copy "C-778" is still "AVAILABLE"

  Scenario: 3b Member has reached maximum concurrent loans
    Given member "s1234" has role "STUDENT" and holds a valid university card
    And the University IdP authenticates card "s1234"
    And member "s1234" owes an unpaid fine of 0.00 and has reached the maximum loan quota
    And copy "C-778" has status "AVAILABLE"
    When member "s1234" borrows copy "C-778"
    Then the loan is refused with reason "LOAN_QUOTA_EXCEEDED"
    And no active loan exists for copy "C-778"
    And copy "C-778" is still "AVAILABLE"

  Scenario: 5a Copy reserved on 3-day hold for another member (R3)
    Given member "s1234" has role "STUDENT" and holds a valid university card
    And the University IdP authenticates card "s1234"
    And member "s1234" owes an unpaid fine of 0.00 and has 0 active loans
    And copy "C-778" has status "ON_HOLD" reserved for member "s8888"
    When member "s1234" borrows copy "C-778"
    Then the loan is refused with reason "RESERVED"
    And no active loan exists for copy "C-778"
    And copy "C-778" is still "ON_HOLD"

  Scenario: 5b Copy is marked damaged or withdrawn (R6)
    Given member "s1234" has role "STUDENT" and holds a valid university card
    And the University IdP authenticates card "s1234"
    And member "s1234" owes an unpaid fine of 0.00 and has 0 active loans
    And copy "C-778" has status "DAMAGED"
    When member "s1234" borrows copy "C-778"
    Then the loan is refused with reason "COPY_UNAVAILABLE"
    And no active loan exists for copy "C-778"
    And copy "C-778" is still "DAMAGED"
```

### Task 4 Acceptance Checklist & Git Tagging

- [x] Three specifications exist (`UC-01`, `UC-02`, `UC-04`) with every header field filled (`Scope`, `Level`, `Primary Actor`, `Goal`, `Stakeholders` incl. offstage Director, `Preconditions`, `Minimal Guarantee`, `Success Guarantee`, `Trigger`).
- [x] Each specification contains a 6–10 step main success scenario free of UI vocabulary and ≥ 2 numbered extensions (`UC-01` has 5, `UC-02` has 4, `UC-04` has 4) that rejoin or fail explicitly.
- [x] Business rules from `R3` and `R4` are referenced by ID, and `UC-11 Authenticate` appears as a single step rather than duplicated login prose.
- [x] `specs/UC-01-borrow-book.feature` has a `Background`, a main success scenario, and one scenario per extension with the exact extension ID (`2a`, `3a`, `3b`, `5a`, `5b`) in its title.

```bash
git add specs/UC-01-borrow-book.md specs/UC-02-return-book.md specs/UC-04-pay-fine.md specs/UC-01-borrow-book.feature
git commit -m "feat(lab07): complete Task 4 Cockburn use case specifications and Gherkin scenarios"
git tag task-4
```

---

## 🔍 Task 5: Traceability Matrix, Diagram Review, and Final Diagram (60 min - 25 pts)

### Step 5.1: Two-Way Traceability Matrix & Gap Analysis (`traceability.md`)

Create `traceability.md` mapping `R1`–`R10` against `UC-01`–`UC-12` and naming the planned JUnit 6 test class per use case plus exact scenario test methods for `UC-01`, `UC-02`, and `UC-04`:

```markdown
# Requirements Traceability Matrix — Campus Library System

## 1. Core Matrix (`R1`–`R10` × `UC-01`–`UC-12`)

| Req | UC01 | UC02 | UC03 | UC04 | UC05 | UC06 | UC07 | UC08 | UC09 | UC10 | UC11 | UC12 | Planned JUnit 6 Test Class(es) |
| :--- | :---: | :---: | :---: | :---: | :---: | :---: | :---: | :---: | :---: | :---: | :---: | :---: | :--- |
| **R1** *(Borrow w/ card)* | `x` | | | | | | | | | | `x` | | `BorrowBookTest`, `AuthenticateTest` |
| **R2** *(Return closes loan)* | | `x` | | | | | | | | | `x` | | `ReturnBookTest` |
| **R3** *(Reserve + 3-day hold)* | `x (5a)` | `x (5a)` | `x` | | | | | | | | `x` | | `ReserveBookTest`, `BorrowBookTest`, `ReturnBookTest` |
| **R4** *(0.50/day, >10 block)* | `x (3a)` | `x (4a)` | | `x` | | | | | `x` | | | | `BorrowBookTest`, `ReturnBookTest`, `PayFineTest`, `WaiveFineTest` |
| **R5** *(Pay via CampusPay)* | | | | `x` | | | | | | | `x` | | `PayFineTest` (`@RestClientTest` / Pact for CampusPay) |
| **R6** *(Manage catalogue)* | `x (5b)` | `x (6a)` | | | | | `x` | | | | | | `ManageCatalogueTest` |
| **R7** *(Extend loan / waive)* | | | | | | | | `x` | `x` | | | | `ExtendLoanTest`, `WaiveFineTest` |
| **R8** *(3 e-mail notices)* | | `x (4a,5a)` | `x` | | | | | | | `x` | | | `SendDueDateRemindersTest` (with `Clock.fixed(...)`), `ReturnBookTest` |
| **R9** *(Search & account)* | | | | | `x` | `x` | | | | | `x` | | `SearchCatalogueTest`, `ViewMyAccountTest` |
| **R10** *(OIDC IdP, no pwd)* | `x` | `x` | `x` | `x` | | `x` | | | | | `x` | `x` | `AuthenticateTest` |
| **OQ-1** *(Director interview)* | | | | | | | | | | | `x` | `x` | `RequestPurchaseTest` *(pending PO sign-off on `OQ-1`)* |

---

## 2. Planned JUnit 6 Test Classes & Scenario Methods

### Use-Case-to-Test-Class Directory (`edu.itc.library.usecases`)
- **UC-01:** `BorrowBookTest` — `mainSuccessScenario()`, `ext2aCardRejected()`, `ext3aFineAboveLimit()`, `ext3bLoanQuotaExceeded()`, `ext5aCopyReservedForAnotherMember()`, `ext5bCopyDamagedOrWithdrawn()`
- **UC-02:** `ReturnBookTest` — `mainSuccessScenario()`, `ext2aAnonymousDropOffWhenCardFails()`, `ext4aLateReturnCreatesFineQueuesEmailAndOffersPayFine()`, `ext5aReservedTitlePlacesThreeDayHoldAndQueuesEmail()`, `ext6aDamagedCopyFlaggedForLibrarian()`
- **UC-03:** `ReserveBookTest`
- **UC-04:** `PayFineTest` — `mainSuccessScenario()`, `ext2aCardRejected()`, `ext3aZeroUnpaidBalance()`, `ext6aCampusPayDeclinesPayment()`, `ext6bCampusPayUnreachableRetriesThenFails()`
- **UC-05:** `SearchCatalogueTest` *(verifies both anonymous `Visitor` access without JWT/OIDC and authenticated `Member` access)*
- **UC-06:** `ViewMyAccountTest`
- **UC-07:** `ManageCatalogueTest`
- **UC-08:** `ExtendLoanTest`
- **UC-09:** `WaiveFineTest`
- **UC-10:** `SendDueDateRemindersTest` *(injects deterministic `java.time.Clock.fixed(Instant.parse("2026-10-15T06:00:00Z"), ZoneOffset.UTC)` as taught in Lab 06 — zero `Thread.sleep()`!)*
- **UC-11:** `AuthenticateTest` *(mocks OIDC `IdentityProviderPort` boundary)*
- **UC-12:** `RequestPurchaseTest` *(verifies `@PreAuthorize("hasRole('STAFF')")`)*

---

## 3. Bidirectional Audit Findings & Resolutions

1. **Forward Audit (`Requirement -> Use Case`):**
   - **Finding F-1 (`R8` Fine-Issued & Reservation-Ready E-mails):** Initially in `library-v1` draft thinking, only `UC-03` and `UC-10` talked to `Mail Relay`, leaving the *"fine issued"* e-mail in `R8` unmapped.
   - **Resolution:** Added explicit step `4a2` (*"System queues a fine-issued notification e-mail via Mail Relay"*) and step `5a2` (*"System queues a reservation-ready notification e-mail via Mail Relay"*) to `specs/UC-02-return-book.md`, and drew the association `UC02 -- Mail` in `library-v2.puml` and `library-final.puml`. Do **not** create separate use cases for sending single notification e-mails.
2. **Backward Audit (`Use Case -> Requirement` — Gold-Plating Check):**
   - **Finding B-1 (`UC-12 Request purchase`):** Column `UC12` had zero `x` marks in `R1`–`R10` because it originated from an informal remark in the director interview (*"staff may suggest titles to buy"*) needed to justify `Student`/`Staff` generalization in Task 3.
   - **Resolution:** Logged formal Open Question **`OQ-1`** with the Library Director (Product Owner): *"Confirm whether `UC-12 Request purchase` is in Release 1 scope as requirement `R10b` (Should-have) or deferred to Release 2."* Retained in `library-final.puml` with an explicit note referencing `OQ-1`.
   - **Finding B-2 (`R6/R7` Librarian Authentication):** `R10` mentions *member* identity via university card, leaving unspecified how `Librarian`s authenticate (`UC-07`, `UC-08`, `UC-09`).
   - **Resolution:** Logged architectural assumption in `docs/scope.md` (Librarians authenticate as University Staff via the same OIDC IdP with `ROLE_LIBRARIAN` role claim; tracked under `AuthenticateTest`).
3. **Testability Audit (`Use Case -> Test`):**
   - **Finding T-1 (`UC-10 Send due-date reminders`):** Time-triggered batch jobs are notoriously flaky if coupled to `LocalDate.now()` or `Thread.sleep()`.
   - **Resolution:** Inject `java.time.Clock` into `ReminderService` and test `SendDueDateRemindersTest` using `Clock.fixed(...)` + `@Mock MailRelayPort`, asserting loans due strictly at `clock.today().plusDays(2)` trigger e-mails.
```

---

### Step 5.2: Critical Audit of `library-draft.puml` (`review.md`)

In Task 5 Step 3, a colleague submitted a flawed diagram `library-draft.puml` containing 14 ellipses, 21 arrows, internal components as actors, inverted `«include»`/`«extend»`/generalization arrows, and functional decomposition. Below is `review.md` citing the **exact numbered checklist rules from Chapter 07 Slide 23** (*1: Boundary named and drawn · 2: Every use case is a goal · 3: Actors are external roles · 4: Relationships are rare and right · 5: Readable in ten seconds · 6: Backed by text and ids*):

```markdown
# Peer Diagram Review — Audit of `library-draft.puml`

> **Reference Standard:** Chapter 07 Slide 23 — *"Checklist for a good use case diagram"*  
> `(1)` Boundary named and drawn · `(2)` Every use case is a goal · `(3)` Actors are external roles · `(4)` Relationships are rare and right · `(5)` Readable in ten seconds · `(6)` Backed by text and ids

| # | Mistake Identified in `library-draft.puml` | Slide 23 Rule Broken | Concrete PlantUML Fix |
| :---: | :--- | :--- | :--- |
| **1** | **`Database` drawn inside the box and `Kiosk` drawn as an actor** | **Rule (3) Actors are external roles** & **Rule (1) Boundary** *(internal components and UI hardware channels are never actors)* | Delete `actor Database` and `actor Kiosk`. Keep persistence inside the service code and treat kiosk/desk terminal as UI channels used by `Member`. |
| **2** | **`Bob (head librarian)` drawn as an actor alongside `Librarian`** | **Rule (3) Actors are external roles** *(model roles, never specific people's names or job titles)* | Delete `actor "Bob (head librarian)"`; keep a single `actor Librarian` role (Bob is one runtime user instance holding `ROLE_LIBRARIAN`). |
| **3** | **No system boundary rectangle; only a dashed box labelled `"Version 3"`** | **Rule (1) Boundary named and drawn** *(the rectangle must carry the exact subject system name)* | Replace the `"Version 3"` box with `rectangle "Campus Library System" { ... }` enclosing all use cases, with all actors outside. |
| **4** | **`Email Server` drawn on the left next to `Student`** | **Rule (3) Actors are external roles** *(primary actors sit on the left; supporting systems sit on the right with `«system»`)* | Declare `actor "Mail Relay" as Mail <<system>>` *after* the `rectangle` block so `left to right direction` renders it on the right, connected to `UC02`, `UC03`, and `UC10`. |
| **5** | **`Login` drawn as a goal with `«include»` arrows pointing from `Login` to every other use case** | **Rule (2) Every use case is a goal** & **Rule (4) Relationships are rare and right** *(nobody logs in as a goal; `«include»` points `base ..> included`, not inverted)* | Rename `Login` to `usecase "UC-11 Authenticate" as UC11` and reverse arrows so identity-requiring goals include it: `UC01 ..> UC11 : <<include>>` (excluding `UC05 Search catalogue`). |
| **6** | **UI & DB micro-steps drawn as ellipses (`Scan card`, `Click borrow`, `Update loan table`, `Calculate fine`, `Send email`, `Print receipt`)** | **Rule (2) Every use case is a goal** *(violates sea-level "go for lunch" test; steps belong in Cockburn scenarios, not ellipses)* | Delete all six step ellipses (`Scan card`, `Click borrow`, `Update loan table`, `Calculate fine`, `Send email`, `Print receipt`) and fold them into the numbered scenario steps of `UC-01`, `UC-02`, and `UC-04`. |
| **7** | **`Pay fine ..> Calculate fine ..> Update loan table ..> Send email` chained with `«include»` to show execution order, plus `Borrow book ..> Scan card «extend»`** | **Rule (4) Relationships are rare and right** *(no functional decomposition or step sequencing in use case diagrams; sequence belongs in Ch. 09–10)* | Delete the entire `«include»` chain and `Scan card` extension; keep single user-goal ellipses `usecase "UC-01 Borrow book" as UC01` and `usecase "UC-04 Pay fine" as UC04`. |
| **8** | **`Return book ..> Pay fine : «include»`** | **Rule (4) Relationships are rare and right** *(not every returned book is overdue; optional conditional behaviour uses `«extend»` pointing `extension ..> base`)* | Replace `Return book ..> Pay fine` with `UC04 ..> UC02 : <<extend>>\n[fine outstanding]` plus `note right of UC02 : extension points\nfine outstanding`. |
| **9** | **Generalization hollow triangle sits at `Student` on the line to `Staff` (`Staff --\|> Student`)** | **Rule (4) Relationships are rare and right** *(Staff is not a kind of Student, and the hollow triangle must sit at the shared parent role)* | Introduce `actor Member` and draw `Student --\|> Member` and `Staff --\|> Member` so the hollow triangles point to `Member`. |
| **10** | **`Backup database` and noun-only `Library` drawn as use cases** | **Rule (2) Every use case is a goal** *(infrastructure ops are out of scope; `"Library"` has no verb and duplicates the system subject)* | Delete `usecase "Backup database"` (infrastructure ops out of scope) and delete `usecase "Library"`. |
| **11** | **`Search` is unconnected to any actor, 14 ellipses / 21 arrows clutter the canvas, and zero use cases have `UC-nn` IDs** | **Rule (5) Readable in ten seconds** & **Rule (6) Backed by text and ids** *(every use case needs a `UC-nn` alias/ID and at least one actor association)* | Rename to `usecase "UC-05 Search catalogue" as UC05`, add `Visitor -- UC05` and `Member -- UC05`, assign `UC01`..`UC12` aliases to all 12 remaining ellipses, and verify associations (17) > includes/extends (7). |
```

---

### Step 5.3: Final Production Use Case Diagram (`diagrams/library-final.puml`)

Incorporating every insight from `traceability.md` and `review.md` (explicit `UC-nn` labels inside ellipses, `Visitor -- UC05`, `UC02 -- Mail` for fine-issued/hold e-mails, `Time <<time>>` with daily `06:00` schedule note, `OQ-1` note on `UC-12`, orthogonal/clean actor pinning, and verified arrow directions):

```plantuml
@startuml library-final
left to right direction
skinparam packageStyle rectangle
skinparam shadowing false

' ---- Primary actors & role hierarchy (left side) ----
actor "Member" as Member
actor "Student" as Student
actor "Staff" as Staff
actor "Visitor\n(anonymous)" as Visitor
actor "Librarian" as Librarian
actor "Time\n(06:00 daily)" as Time <<time>>

Student --|> Member
Staff   --|> Member

Member -[hidden]down- Visitor
Visitor -[hidden]down- Librarian
Librarian -[hidden]down- Time

' ---- System subject boundary ----
rectangle "Campus Library System" {
  usecase "UC-01 Borrow book" as UC01
  usecase "UC-02 Return book" as UC02
  usecase "UC-03 Reserve book" as UC03
  usecase "UC-04 Pay fine" as UC04
  usecase "UC-06 View my account" as UC06
  usecase "UC-12 Request purchase" as UC12
  usecase "UC-11 Authenticate" as UC11
  usecase "UC-05 Search catalogue" as UC05
  usecase "UC-07 Manage catalogue" as UC07
  usecase "UC-08 Extend loan" as UC08
  usecase "UC-09 Waive fine" as UC09
  usecase "UC-10 Send due-date reminders" as UC10

  note right of UC02
    extension points
      fine outstanding
  end note

  note bottom of UC12
    Tracked as OQ-1
    (Staff-only goal)
  end note
}

' ---- Supporting external systems (right side) ----
actor "University IdP" as IdP <<system>>
actor "CampusPay" as Pay <<system>>
actor "Mail Relay" as Mail <<system>>

IdP -[hidden]down- Pay
Pay -[hidden]down- Mail

' ---- Primary associations (11) ----
Member -- UC01
Member -- UC02
Member -- UC03
Member -- UC04
Member -- UC05
Member -- UC06

Staff -- UC12

Visitor -- UC05

Librarian -- UC07
Librarian -- UC08
Librarian -- UC09

Time -- UC10

' ---- Mandatory shared authentication: base ..> included (6) ----
UC01 ..> UC11 : <<include>>
UC02 ..> UC11 : <<include>>
UC03 ..> UC11 : <<include>>
UC04 ..> UC11 : <<include>>
UC06 ..> UC11 : <<include>>
UC12 ..> UC11 : <<include>>

' ---- Conditional overdue payment on return: extension ..> base (1) ----
UC04 ..> UC02 : <<extend>>\n[fine outstanding]

' ---- Supporting system associations (5) ----
UC11 -- IdP
UC04 -- Pay
UC02 -- Mail
UC03 -- Mail
UC10 -- Mail
@enduml
```

Validate and render:

```bash
java -jar tools/plantuml.jar -checkonly diagrams/library-final.puml
java -jar tools/plantuml.jar -Playout=smetana -tpng diagrams/library-final.puml
```

### Task 5 Acceptance Checklist & Git Tagging

- [x] `traceability.md` covers `R1`–`R10` against every use case ID, names one JUnit 6 test class per use case, and lists scenario test methods for `UC-01`, `UC-02`, and `UC-04`.
- [x] Forward (`R -> UC`), backward (`UC -> R`), and testability (`UC -> test`) findings are documented and resolved (`R8` step in `UC-02`, `OQ-1` for `UC-12`, `Clock.fixed` for `UC-10`).
- [x] `review.md` lists 11 distinct mistakes (≥ 8 required), each citing the Slide 23 checklist rule number and a concrete PlantUML fix.
- [x] `library-final.puml` passes `-checkonly`, has 12 goal/shared ellipses with `UC-nn` IDs, correct arrow directions, rendered `library-final.png`, and the ticked 6-point checklist in `README.md`.

```bash
git add README.md traceability.md review.md diagrams/library-final.puml diagrams/library-final.png
git commit -m "feat(lab07): complete Task 5 traceability matrix, peer diagram review, and final diagram"
git tag task-5
```

---

## 🌟 Challenge: Inter-Library Loans, Packages, Scope Document & Test Plan (+20 pts)

### Step C.1: Consortium ILL Requirements (`R11`–`R14`) & Subsystem Diagram (`diagrams/ill.puml`)

When ITC joins the regional university library consortium, partner libraries exchange lending requests via the **ILL Hub API**. Notice a classic UML architectural insight highlighted on Slide 15: **`Partner Library (via ILL Hub)` is a dual-role external actor** — it acts as a **supporting actor** when our `Member` requests an external book (`UC-13`) or our `Librarian` receives/returns it (`UC-14`, `UC-15`), and as a **primary actor** when a partner library initiates `UC-16 Lend copy to partner` via our inbound ILL Hub webhook! Per the Challenge hint, we draw `Partner Library (via ILL Hub)` **once on the right** (`<<system>>`) and record who initiates each use case in the specification trigger and scope table.

#### Formalized Consortium Requirements (`R11`–`R14`)
- **R11:** An authenticated `Member` (`Student` or `Staff`) with unpaid fines `<= 10.00` may request an inter-library loan (`UC-13`) for a title not owned by ITC; the request is forwarded to the consortium via the **ILL Hub API** (handling unavailable consortium titles and hub outages).
- **R12:** When a shipped partner copy arrives at ITC, a `Librarian` checks it in (`UC-14`), notifies the **ILL Hub**, places a 3-day pickup hold, and sends an arrival e-mail to the requesting `Member` via the **Mail Relay**.
- **R13:** When the `Member` hands back a partner item, a `Librarian` closes the ILL loan and dispatches the copy back to the owning library (`UC-15`), notifying the **ILL Hub** and flagging any overdue partner-item fee if returned late.
- **R14:** A **Partner Library** (via the **ILL Hub API**) may request to borrow an `AVAILABLE` ITC copy (`UC-16`); the system reserves the copy for consortium dispatch (or declines if all copies are on loan/reserved locally).

Create `diagrams/ill.puml`:

```plantuml
@startuml ill
left to right direction
skinparam packageStyle rectangle
skinparam shadowing false

' ---- Primary human actors (left) ----
actor "Member" as Member
actor "Librarian" as Librarian

Member -[hidden]down- Librarian

' ---- Subsystem boundary ----
rectangle "Campus Library System — Inter-Library Loan (ILL) Subsystem" {
  usecase "UC-13 Request inter-library loan" as UC13
  usecase "UC-14 Receive partner item" as UC14
  usecase "UC-15 Return partner item" as UC15
  usecase "UC-16 Lend copy to partner" as UC16
  usecase "UC-11 Authenticate" as UC11

  ' Domain extensions inside the ILL subsystem
  usecase "UC-13a Notify title unavailable\nin consortium" as UC13a
  usecase "UC-15a Record overdue\npartner-item fee" as UC15a

  note right of UC13
    extension points
      consortium availability checked
  end note

  note right of UC15
    extension points
      partner due date checked
  end note
}

' ---- External system actors (right — Partner Library is primary for UC-16, supporting for UC-13..15) ----
actor "University IdP" as IdP <<system>>
actor "Partner Library\n(via ILL Hub API)" as ILL <<system>>
actor "Mail Relay" as Mail <<system>>

IdP -[hidden]down- ILL
ILL -[hidden]down- Mail

' ---- Associations ----
Member -- UC13
Librarian -- UC14
Librarian -- UC15

' Reuse shared OIDC authentication
UC13 ..> UC11 : <<include>>
UC11 -- IdP

' Extensions (extension ..> base with guard condition)
UC13a ..> UC13 : <<extend>>\n[title unavailable in consortium]
UC15a ..> UC15 : <<extend>>\n[partner item overdue]

' External consortium & mail integrations
UC13 -- ILL
UC14 -- ILL
UC15 -- ILL
UC16 -- ILL

UC13a -- Mail
UC14 -- Mail
UC15a -- Mail
@enduml
```

---

### Step C.2: Acyclic UML Package Diagram (`diagrams/packages.puml`)

Per Challenge Requirement 2 & Acceptance Item 2, we partition all 16 use cases (`UC-01`..`UC-16`) cleanly across the **five domain packages** (`Circulation`, `Catalogue`, `Payments`, `Notifications`, and `Inter-library loans`), placing shared `UC-11 Authenticate` in `Circulation` (or a dedicated leaf `Identity` module — below we group all 16 use cases into the exact **five packages** specified in the acceptance checklist so every use case belongs to one of the five packages with **strictly acyclic `«use»` dependencies**):

**Topological Order (Proving Zero Cycles — Strict DAG):**
`Inter-library loans` → `Payments` → `Circulation` → `Catalogue` / `Notifications` (no back-edges!).

Create `diagrams/packages.puml`:

```plantuml
@startuml packages
left to right direction
skinparam packageStyle folder
skinparam shadowing false

package "Circulation" {
  usecase "UC-01 Borrow book" as UC01
  usecase "UC-02 Return book" as UC02
  usecase "UC-03 Reserve book" as UC03
  usecase "UC-06 View my account" as UC06
  usecase "UC-08 Extend loan" as UC08
  usecase "UC-11 Authenticate" as UC11
}

package "Catalogue" {
  usecase "UC-05 Search catalogue" as UC05
  usecase "UC-07 Manage catalogue" as UC07
  usecase "UC-12 Request purchase" as UC12
}

package "Payments" {
  usecase "UC-04 Pay fine" as UC04
  usecase "UC-09 Waive fine" as UC09
}

package "Notifications" {
  usecase "UC-10 Send due-date reminders" as UC10
}

package "Inter-library loans" {
  usecase "UC-13 Request inter-library loan" as UC13
  usecase "UC-14 Receive partner item" as UC14
  usecase "UC-15 Return partner item" as UC15
  usecase "UC-16 Lend copy to partner" as UC16
}

' ---- Acyclic package «use» dependencies (DAG: zero cycles) ----
' Payments extends UC-02 Return book & includes UC-11 Authenticate in Circulation
Payments ..> Circulation : <<use>>

' Catalogue UC-12 Request purchase includes UC-11 Authenticate in Circulation
Catalogue ..> Circulation : <<use>>

' Circulation queries copy availability and queues hold/fine notifications
Circulation ..> Notifications : <<use>>

' Inter-library loans reuses UC-11 Authenticate (Circulation), checks local Catalogue, and sends Notifications
"Inter-library loans" ..> Circulation : <<use>>
"Inter-library loans" ..> Catalogue : <<use>>
"Inter-library loans" ..> Notifications : <<use>>
@enduml
```

*(Dependency Cycle Verification: Topological rank `Inter-library loans (0)` → `Payments (1)` / `Catalogue (1)` → `Circulation (2)` → `Notifications (3)`. Every `«use»` arrow goes strictly from lower rank index to higher rank index — **0 cycles**.)*

---

### Step C.3: Two-Page Use-Case-Driven Scope Document (`docs/scope.md`)

Create `docs/scope.md` (~750 words + master priority table covering `UC-01`..`UC-16`, 7 actors, 7 out-of-scope items, external dependencies, and 4 owned open questions):

```markdown
# System Scope Document — ITC Campus Library System & Consortium ILL

- **Document Version:** 1.0 (Consortium Kickoff Baseline)
- **Sponsor:** ITC Library Director
- **Target Population:** ~6,000 Students, ~400 Academic/Admin Staff across two ITC buildings, Anonymous Campus Visitors, and Regional Consortium Partner Libraries

---

## 1. Purpose and Business Goals

The ITC Campus Library currently manages physical circulation across two campus buildings using manual spreadsheets and paper loan cards, resulting in desk queues, inconsistent overdue fine enforcement, and frequent telephone inquiries asking whether borrowed titles have been returned. Concurrently, ITC is joining the Regional University Library Consortium to share holdings via the **ILL Hub API**.

The **Campus Library System** replaces manual record-keeping with a self-service and librarian-assisted web application built around three measurable business outcomes:
1. **Self-Service Circulation & Zero Password Liability:** Enable students and staff to borrow (`UC-01`), return (`UC-02`), and reserve (`UC-03`) copies at desk terminals and kiosks authenticated via the University IdP (`UC-11`, `R10`).
2. **Automated Fine & Hold Governance:** Enforce the `0.50/day` late fee and `> 10.00` borrowing block (`R4`), online fine settlement via CampusPay (`UC-04`, `R5`), and 3-day reservation holds with automated e-mail alerts (`UC-10`, `R3`, `R8`).
3. **Reciprocal Inter-Library Lending:** Allow ITC patrons to borrow non-held titles from partner libraries (`UC-13`–`UC-15`) and fulfil inbound partner lending requests (`UC-16`) over the consortium's ILL Hub API (`R11`–`R14`).

---

## 2. External Actors

| Actor ID | Actor Name | Kind | Role in System |
| :--- | :--- | :--- | :--- |
| **A1** | **Member (`Student`, `Staff`)** | Person (Primary) | Borrows, returns, reserves books, pays fines, views account, requests ILL; `Staff` may also request purchases (`UC-12`). |
| **A2** | **Librarian** | Person (Primary) | Maintains catalogue (`UC-07`), extends loans (`UC-08`), waives fines (`UC-09`), and checks in/out partner ILL shipments (`UC-14`, `UC-15`). |
| **A3** | **Visitor (anonymous)** | Person (Primary) | Searches public bibliographic catalogue and shelf availability (`UC-05`) without authentication. |
| **A4** | **Time (`06:00 daily`)** | System Trigger (Primary) | Initiates daily due-date reminder batch (`UC-10`). |
| **A5** | **University IdP** | External System (Supporting) | Authenticates university cards over OpenID Connect (`UC-11`). |
| **A6** | **CampusPay** | External System (Supporting) | Authorizes and captures online fine payments (`UC-04`). |
| **A7** | **Mail Relay** | External System (Supporting) | Delivers outbound reminder, hold-ready, fine-issued, and ILL arrival e-mails (`UC-02`, `UC-03`, `UC-10`, `UC-14`). |
| **A8** | **Partner Library (via ILL Hub)** | External System (Dual: Supporting & Primary) | Receives outbound borrowing/tracking calls (`UC-13`–`UC-15`) and initiates inbound lending requests (`UC-16`). |

---

## 3. In-Scope Use Cases (`UC-01` – `UC-16`)

| ID | Use Case Name | Package | Primary Actor | One-Line Goal | Priority (MoSCoW) |
| :--- | :--- | :--- | :--- | :--- | :---: |
| **UC-01** | Borrow book | Circulation | Member | Check out an available physical copy with a role-based due date. | **Must** |
| **UC-02** | Return book | Circulation | Member | Close an active loan immediately, computing any late fine or next reservation hold. | **Must** |
| **UC-03** | Reserve book | Circulation | Member | Queue for an on-loan title and claim a 3-day hold upon return. | **Must** |
| **UC-04** | Pay fine | Payments | Member | Settle unpaid overdue fines online via CampusPay to lift borrowing blocks. | **Must** |
| **UC-05** | Search catalogue | Catalogue | Visitor / Member | Query titles, authors, and copy statuses anonymously or signed in. | **Must** |
| **UC-06** | View my account | Circulation | Member | Inspect active loans, due dates, reservation queue positions, and unpaid fines. | **Must** |
| **UC-07** | Manage catalogue | Catalogue | Librarian | Add/edit titles and copies or withdraw damaged copies from stock. | **Must** |
| **UC-08** | Extend loan | Circulation | Librarian | Prolong an active loan's due date with a recorded audit reason. | **Should** |
| **UC-09** | Waive fine | Payments | Librarian | Cancel an unpaid fine in whole or part with a mandatory justification. | **Should** |
| **UC-10** | Send due-date reminders | Notifications | Time (`06:00`) | E-mail borrowers two days before their loans fall due. | **Should** |
| **UC-11** | Authenticate | Circulation | *(Included)* | Validate university card credentials against the University IdP via OIDC. | **Must** |
| **UC-12** | Request purchase | Catalogue | Staff | Submit a new title acquisition suggestion for librarian review. | **Could** |
| **UC-13** | Request inter-library loan | Inter-library loans | Member | Request an external consortium copy via the ILL Hub API. | **Must** *(Phase 2)* |
| **UC-14** | Receive partner item | Inter-library loans | Librarian | Register an arrived consortium copy and alert the requesting Member. | **Must** *(Phase 2)* |
| **UC-15** | Return partner item | Inter-library loans | Librarian | Close an ILL loan and dispatch the physical copy back to its owning library. | **Must** *(Phase 2)* |
| **UC-16** | Lend copy to partner | Inter-library loans | Partner Library | Reserve and dispatch an available ITC copy to fulfil a partner's ILL Hub request. | **Should** *(Phase 2)* |

---

## 4. Explicitly Out of Scope (With Reasons)

1. **University card issuance, PIN/password storage, and account lifecycle (`R10`):** Owned by Campus Registrar & University IdP.
2. **Card acquiring, PCI-DSS compliance, and financial chargebacks/refunds (`R5`):** Owned by CampusPay and University Finance.
3. **SMTP relay infrastructure, bounce handling, and mailbox hosting (`R8`):** Owned by Campus IT Mail Relay.
4. **Vendor book purchasing, PO invoicing, and acquisition accounting:** Handled in the university ERP prior to `UC-07`.
5. **Physical courier logistics and inter-campus shipping insurance for ILL parcels:** Governed by the regional consortium courier contract outside software scope.
6. **Digital e-book DRM streaming and journal PDF proxy licensing:** Covered by separate publisher portals, not physical copy circulation.
7. **Automated database backup scheduling and VM provisioning:** Platform operations managed by Campus IT Infrastructure, not user-goal use cases.

---

## 5. Assumptions and External Dependencies

- **University IdP (`R10`):** Exposes a high-availability OpenID Connect endpoint (`>= 99.9%` during library hours `07:30–22:00`) returning stable `sub` IDs and role claims (`STUDENT`, `STAFF`, `LIBRARIAN`).
- **CampusPay (`R5`):** Provides a sandbox and production REST API supporting idempotency keys and synchronous payment confirmation (`UC-04`).
- **ILL Hub API (`R11`–`R14`):** Consortium provides OpenAPI 3.1 specifications, mutual-TLS credentials, and webhook callbacks before Phase 2 sprint start.
- **Physical Barcodes:** Every circulating ITC copy carries a unique barcode/RFID tag before go-live (`UC-01`, `UC-02`, `UC-07`).

---

## 6. Open Questions & Assigned Owners

| ID | Open Question | Impacted Use Cases | Assigned Owner | Target Resolution |
| :--- | :--- | :--- | :--- | :--- |
| **OQ-1** | Confirm whether `UC-12 Request purchase` (Staff acquisition suggestions) ships in Release 1 (`Could`) or moves to Release 2. | `UC-12` | **Library Director** | Before Sprint 2 |
| **OQ-2** | Confirm exact concurrent loan limits and standard loan durations for `Student` (28d / 5 items?) vs `Staff` (56d / 15 items?). | `UC-01`, `UC-08` | **Head of Circulation** | Before Sprint 1 |
| **OQ-3** | Confirm whether overdue fine calculation (`0.50/day`, `R4`) pauses on university-wide closure days and whether ILL overdue fees (`UC-15a`) follow consortium tariff rates. | `UC-02`, `UC-15` | **Library Director & Consortium Rep** | Before Sprint 2 |
| **OQ-4** | Confirm whether CampusPay permits partial fine payments (`UC-04`) to bring a balance below `10.00`, or requires full balance settlement. | `UC-04`, `UC-01` | **University Finance / CampusPay Lead** | Before Sprint 2 |
```

---

### Step C.4: Tagged JUnit 6 Test Plan Skeleton (`pom.xml` & `*Test.java`)

To close the loop directly back to **Lab 06 (JUnit 6 & Maven Surefire)**, we create a minimal Maven project in `lab07/` so every use case (`UC-01`..`UC-16`) has its own `@Tag("UC-nn")` JUnit 6 test class under `src/test/java/edu/itc/library/usecases/` with one `@Test` method per specified scenario calling `fail("not implemented")`. Running `./mvnw -q test -Dgroups=UC-01` executes **only** `BorrowBookTest` and reports the expected unimplemented scenario count!

#### Minimal `pom.xml` (Spring Boot 4.1.1 / Java 25 / JUnit Jupiter 6)

```xml
<?xml version="1.0" encoding="UTF-8"?>
<project xmlns="http://maven.apache.org/POM/4.0.0"
         xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
         xsi:schemaLocation="http://maven.apache.org/POM/4.0.0
                             https://maven.apache.org/xsd/maven-4.0.0.xsd">
    <modelVersion>4.0.0</modelVersion>
    <parent>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-parent</artifactId>
        <version>4.1.1</version>
        <relativePath/>
    </parent>

    <groupId>edu.itc</groupId>
    <artifactId>campus-library-testplan</artifactId>
    <version>0.0.1-SNAPSHOT</version>
    <name>campus-library-testplan</name>
    <description>Lab 07 Challenge: Use-Case-Driven JUnit 6 Test Plan Skeleton</description>

    <properties>
        <java.version>25</java.version>
    </properties>

    <dependencies>
        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter-test</artifactId>
            <scope>test</scope>
        </dependency>
    </dependencies>

    <build>
        <plugins>
            <plugin>
                <groupId>org.apache.maven.plugins</groupId>
                <artifactId>maven-surefire-plugin</artifactId>
            </plugin>
        </plugins>
    </build>
</project>
```

#### Representative Test Plan Classes (`src/test/java/edu/itc/library/usecases/`)

`BorrowBookTest.java` (`UC-01` — mirrors all 6 scenarios in `UC-01-borrow-book.md` and `UC-01-borrow-book.feature`):

```java
package edu.itc.library.usecases;

import static org.junit.jupiter.api.Assertions.fail;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** Test plan for UC-01; scenarios from specs/UC-01-borrow-book.md & .feature. */
@Tag("UC-01") @Tag("R1") @Tag("R3") @Tag("R4") @Tag("R10")
@DisplayName("UC-01 Borrow book")
class BorrowBookTest {

    @Test @DisplayName("main success scenario: available copy loaned with role-based due date")
    void mainSuccessScenario() { fail("not implemented"); }

    @Test @DisplayName("2a University IdP rejects card: loan refused, copy unchanged")
    void ext2aCardRejected() { fail("not implemented"); }

    @Test @DisplayName("3a unpaid fine above 10.00 (R4): loan refused with FINE_LIMIT")
    void ext3aFineAboveLimit() { fail("not implemented"); }

    @Test @DisplayName("3b maximum loan quota reached: loan refused")
    void ext3bLoanQuotaExceeded() { fail("not implemented"); }

    @Test @DisplayName("5a copy reserved on 3-day hold for another member (R3): loan refused")
    void ext5aCopyReservedForAnotherMember() { fail("not implemented"); }

    @Test @DisplayName("5b copy marked damaged or withdrawn (R6): loan refused")
    void ext5bCopyDamagedOrWithdrawn() { fail("not implemented"); }
}
```

`ReturnBookTest.java` (`UC-02` — mirrors all 5 scenarios in `UC-02-return-book.md`):

```java
package edu.itc.library.usecases;

import static org.junit.jupiter.api.Assertions.fail;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** Test plan for UC-02; scenarios from specs/UC-02-return-book.md. */
@Tag("UC-02") @Tag("R2") @Tag("R3") @Tag("R4") @Tag("R8") @Tag("R10")
@DisplayName("UC-02 Return book")
class ReturnBookTest {

    @Test @DisplayName("main success scenario: on-time return closes loan immediately and marks copy AVAILABLE")
    void mainSuccessScenario() { fail("not implemented"); }

    @Test @DisplayName("2a anonymous drop-off when IdP card check fails still closes loan")
    void ext2aAnonymousDropOffWhenCardFails() { fail("not implemented"); }

    @Test @DisplayName("4a late return creates 0.50/day fine (R4), queues fine e-mail (R8), offers UC-04")
    void ext4aLateReturnCreatesFineQueuesEmailAndOffersPayFine() { fail("not implemented"); }

    @Test @DisplayName("5a waiting reservation assigns 3-day hold (R3) and queues ready e-mail (R8)")
    void ext5aReservedTitlePlacesThreeDayHoldAndQueuesEmail() { fail("not implemented"); }

    @Test @DisplayName("6a damaged copy flagged DAMAGED and routed to Librarian (R6)")
    void ext6aDamagedCopyFlaggedForLibrarian() { fail("not implemented"); }
}
```

`PayFineTest.java` (`UC-04` — mirrors all 5 scenarios in `UC-04-pay-fine.md`):

```java
package edu.itc.library.usecases;

import static org.junit.jupiter.api.Assertions.fail;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** Test plan for UC-04; scenarios from specs/UC-04-pay-fine.md. */
@Tag("UC-04") @Tag("R4") @Tag("R5") @Tag("R10")
@DisplayName("UC-04 Pay fine")
class PayFineTest {

    @Test @DisplayName("main success scenario: CampusPay captures payment, marks fine PAID, lifts block")
    void mainSuccessScenario() { fail("not implemented"); }

    @Test @DisplayName("2a University IdP rejects credential: no payment initiated")
    void ext2aCardRejected() { fail("not implemented"); }

    @Test @DisplayName("3a zero unpaid fine balance: exits cleanly without calling CampusPay")
    void ext3aZeroUnpaidBalance() { fail("not implemented"); }

    @Test @DisplayName("6a CampusPay declines payment: fine stays UNPAID")
    void ext6aCampusPayDeclinesPayment() { fail("not implemented"); }

    @Test @DisplayName("6b CampusPay unreachable: idempotent retry then fails leaving fine UNPAID")
    void ext6bCampusPayUnreachableRetriesThenFails() { fail("not implemented"); }
}
```

`RequestInterLibraryLoanTest.java` (`UC-13` — plus matching tagged skeleton classes for `UC-03`, `UC-05`..`UC-12`, `UC-14`..`UC-16`):

```java
package edu.itc.library.usecases;

import static org.junit.jupiter.api.Assertions.fail;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** Test plan for UC-13; scenarios for Consortium Inter-Library Loan request. */
@Tag("UC-13") @Tag("R11") @Tag("R10")
@DisplayName("UC-13 Request inter-library loan")
class RequestInterLibraryLoanTest {

    @Test @DisplayName("main success scenario: request forwarded to ILL Hub")
    void mainSuccessScenario() { fail("not implemented"); }

    @Test @DisplayName("3a title not available in the consortium: member notified via Mail Relay")
    void ext3aTitleNotAvailable() { fail("not implemented"); }

    @Test @DisplayName("5a ILL Hub unreachable: request queued for retry")
    void ext5aHubUnreachable() { fail("not implemented"); }
}
```

**Complete 16-Class Test Plan Table (`src/test/java/edu/itc/library/usecases/`):**

| Tag | JUnit 6 Class | `@DisplayName` | Scenario `@Test` Methods |
| :--- | :--- | :--- | :--- |
| `@Tag("UC-01")` | `BorrowBookTest.java` | `UC-01 Borrow book` | `mainSuccessScenario`, `ext2aCardRejected`, `ext3aFineAboveLimit`, `ext3bLoanQuotaExceeded`, `ext5aCopyReservedForAnotherMember`, `ext5bCopyDamagedOrWithdrawn` |
| `@Tag("UC-02")` | `ReturnBookTest.java` | `UC-02 Return book` | `mainSuccessScenario`, `ext2aAnonymousDropOffWhenCardFails`, `ext4aLateReturnCreatesFineQueuesEmailAndOffersPayFine`, `ext5aReservedTitlePlacesThreeDayHoldAndQueuesEmail`, `ext6aDamagedCopyFlaggedForLibrarian` |
| `@Tag("UC-03")` | `ReserveBookTest.java` | `UC-03 Reserve book` | `mainSuccessScenario`, `ext3aCopyCurrentlyAvailableOnShelf`, `ext3bDuplicateReservationRefused` |
| `@Tag("UC-04")` | `PayFineTest.java` | `UC-04 Pay fine` | `mainSuccessScenario`, `ext2aCardRejected`, `ext3aZeroUnpaidBalance`, `ext6aCampusPayDeclinesPayment`, `ext6bCampusPayUnreachableRetriesThenFails` |
| `@Tag("UC-05")` | `SearchCatalogueTest.java` | `UC-05 Search catalogue` | `anonymousVisitorSearchesByKeyword`, `noMatchingTitlesReturnsEmptyList` |
| `@Tag("UC-06")` | `ViewMyAccountTest.java` | `UC-06 View my account` | `mainSuccessScenarioShowsLoansReservationsAndFines`, `ext2aUnauthenticatedRejected` |
| `@Tag("UC-07")` | `ManageCatalogueTest.java` | `UC-07 Manage catalogue` | `addTitleAndCopies`, `updateBibliographicDetails`, `withdrawDamagedCopy` |
| `@Tag("UC-08")` | `ExtendLoanTest.java` | `UC-08 Extend loan` | `mainSuccessScenarioWithReason`, `ext3aRefusedWhenCopyReservedByAnotherMember` |
| `@Tag("UC-09")` | `WaiveFineTest.java` | `UC-09 Waive fine` | `mainSuccessScenarioRecordsAuditReason`, `ext2aMissingReasonRejected` |
| `@Tag("UC-10")` | `SendDueDateRemindersTest.java` | `UC-10 Send due-date reminders` | `sendsRemindersForLoansDueInTwoDaysUsingFixedClock`, `ext2aMailRelayFailureRetriesNextRun` |
| `@Tag("UC-11")` | `AuthenticateTest.java` | `UC-11 Authenticate` | `validUniversityCardReturnsMemberPrincipal`, `expiredOrRevokedCardThrowsAuthException` |
| `@Tag("UC-12")` | `RequestPurchaseTest.java` | `UC-12 Request purchase` | `staffSubmitsPurchaseSuggestion`, `studentForbiddenFromRequestingPurchase` |
| `@Tag("UC-13")` | `RequestInterLibraryLoanTest.java` | `UC-13 Request inter-library loan` | `mainSuccessScenario`, `ext3aTitleNotAvailable`, `ext5aHubUnreachable` |
| `@Tag("UC-14")` | `ReceivePartnerItemTest.java` | `UC-14 Receive partner item` | `mainSuccessScenarioPlacesHoldAndNotifiesMember`, `ext3aDamagedInTransitReportedToHub` |
| `@Tag("UC-15")` | `ReturnPartnerItemTest.java` | `UC-15 Return partner item` | `mainSuccessScenarioDispatchesToPartner`, `ext4aPartnerItemOverdueRecordsConsortiumFee` |
| `@Tag("UC-16")` | `LendCopyToPartnerTest.java` | `UC-16 Lend copy to partner` | `mainSuccessScenarioChecksOutAvailableCopyToPartner`, `ext2aAllCopiesOnLoanOrHeldDeclinesRequest` |

---

### Step C.5: Full Consortium Traceability Matrix Update (`R1`–`R14` × `UC-01`–`UC-16`)

Append `R11`–`R14` and columns `UC13`–`UC16` to `traceability.md`:

| Req | UC11 | UC13 | UC14 | UC15 | UC16 | Planned JUnit 6 Test Class |
| :--- | :---: | :---: | :---: | :---: | :---: | :--- |
| **R11** *(Member requests ILL via Hub)* | `x` | `x` | | | | `RequestInterLibraryLoanTest` (`@Tag("UC-13") @Tag("R11")`) |
| **R12** *(Librarian receives partner item + hold e-mail)* | | | `x` | | | `ReceivePartnerItemTest` (`@Tag("UC-14") @Tag("R12")`) |
| **R13** *(Librarian returns partner item; overdue extension)* | | | | `x` | | `ReturnPartnerItemTest` (`@Tag("UC-15") @Tag("R13")`) |
| **R14** *(Partner library borrows ITC copy via Hub)* | | | | | `x` | `LendCopyToPartnerTest` (`@Tag("UC-16") @Tag("R14")`) |

### Challenge Acceptance Checklist & Git Tagging

- [x] `diagrams/ill.puml` models all 4 ILL use cases (`UC-13`..`UC-16`) with `Partner Library (via ILL Hub)` as an external actor, reuses `UC-11 Authenticate` and `Mail Relay`, and includes 2 justified extensions (`title unavailable in consortium`, `partner item overdue`).
- [x] `diagrams/packages.puml` groups every use case (`UC-01`..`UC-16`) into the 5 domain packages (`Circulation`, `Catalogue`, `Payments`, `Notifications`, `Inter-library loans`) and shows `«use»` dependencies with **zero cycles**.
- [x] `docs/scope.md` is 2 pages (~750 words + table), use-case driven (`UC-01`..`UC-16` IDs everywhere), with MoSCoW priorities, 7 out-of-scope items with reasons, external dependencies, and 4 owned open questions.
- [x] 16 tagged JUnit 6 test classes exist in `src/test/java/edu/itc/library/usecases/`; `./mvnw test -Dgroups=UC-01` selects and executes only `BorrowBookTest`; `traceability.md` is updated with `R11`–`R14` and `UC-13`–`UC-16`.

```bash
git add diagrams/ill.puml diagrams/ill.png diagrams/packages.puml diagrams/packages.png \
        docs/scope.md traceability.md pom.xml src/test/java/edu/itc/library/usecases/
git commit -m "feat(lab07): complete extra-credit challenge (ILL subsystem, package DAG, scope doc, JUnit 6 test plan)"
git tag challenge
```

---

## 📂 Complete Repository Layout & Artefact Manifest

```
lab07/
├── README.md                                       # Author, tool, UC table (Task 2), Justifications (Task 3), 6-pt Checklist (Task 5)
├── actors.md                                       # Task 1: Candidate noun audit, Actor table (A1–A7), Boundary & Out-of-Scope
├── traceability.md                                 # Task 5 + Challenge: Two-way matrix (R1–R14 × UC-01–UC-16) & resolved findings
├── review.md                                       # Task 5: 11-item critique of library-draft.puml citing Slide 23 rules + fixes
├── tools/
│   └── plantuml.jar                                # PlantUML binary (invoked with -Playout=smetana)
├── diagrams/
│   ├── context.puml          & context.png         # Task 1: Actors + Campus Library System boundary (no ellipses)
│   ├── library-v1.puml       & library-v1.png      # Task 2: 10 goal-level use cases, plain associations only
│   ├── library-v2.puml       & library-v2.png      # Task 3: «include» UC-11, «extend» UC-04->UC-02, Student/Staff --|> Member
│   ├── library-final.puml    & library-final.png   # Task 5: Audited final diagram passing all 6 Slide 23 checks
│   ├── ill.puml              & ill.png             # Challenge: Inter-Library Loan subsystem diagram (UC-13..UC-16)
│   └── packages.puml         & packages.png        # Challenge: Acyclic 5-package UML architecture diagram
├── specs/
│   ├── UC-01-borrow-book.md                        # Task 4: Cockburn fully dressed spec (8 steps, 5 extensions)
│   ├── UC-01-borrow-book.feature                   # Task 4: Gherkin BDD scenarios mirroring UC-01 (Background + 6 scenarios)
│   ├── UC-02-return-book.md                        # Task 4: Cockburn fully dressed spec (7 steps, 4 extensions, R3/R4/R8)
│   └── UC-04-pay-fine.md                           # Task 4: Cockburn fully dressed spec (8 steps, 4 extensions, R4/R5)
├── docs/
│   └── scope.md                                    # Challenge: 2-page use-case-driven consortium scope document
├── pom.xml                                         # Challenge: Minimal Spring Boot 4.1.1 / Java 25 test starter POM
└── src/test/java/edu/itc/library/usecases/         # Challenge: 16 @Tag("UC-nn") JUnit 6 test plan skeleton classes
    ├── BorrowBookTest.java
    ├── ReturnBookTest.java
    ├── ReserveBookTest.java
    ├── PayFineTest.java
    ├── SearchCatalogueTest.java
    ├── ViewMyAccountTest.java
    ├── ManageCatalogueTest.java
    ├── ExtendLoanTest.java
    ├── WaiveFineTest.java
    ├── SendDueDateRemindersTest.java
    ├── AuthenticateTest.java
    ├── RequestPurchaseTest.java
    ├── RequestInterLibraryLoanTest.java
    ├── ReceivePartnerItemTest.java
    ├── ReturnPartnerItemTest.java
    └── LendCopyToPartnerTest.java
```

---

## ⚙️ Clean-Checkout Verification & Git Workflow Reference

Run these three commands from inside `lab07/` on a clean checkout before opening your merge request (`Lab-07 – <your name>` on branch `lab-07`):

```bash
# 1. Validate every PlantUML source file (prints nothing and exits 0 when all diagrams are valid)
java -jar tools/plantuml.jar -checkonly diagrams/*.puml

# 2. Regenerate all PNG exports deterministically via Smetana (no Graphviz needed)
java -jar tools/plantuml.jar -Playout=smetana -tpng diagrams/*.puml

# 3. (Challenge) Verify JUnit 6 tag filtering runs strictly the targeted use case skeleton
./mvnw -q test -Dgroups=UC-01
# Expected output:
# [ERROR] Tests run: 6, Failures: 6, Errors: 0, Skipped: 0  <-- 6 scenarios in UC-01 test plan!

./mvnw -q test -Dgroups=UC-13
# Expected output:
# [ERROR] Tests run: 3, Failures: 3, Errors: 0, Skipped: 0  <-- 3 scenarios in UC-13 test plan!

# 4. Verify all milestone tags exist before pushing
git tag -l
# Expected:
# task-1
# task-2
# task-3
# task-4
# task-5
# challenge
```
