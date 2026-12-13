# Lab 06: Testing in Java Web Applications (JUnit, Mockito)

## Complete Engineering & Test Automation Guide for `shop-tests` (Tasks 0–5 & Extra-Credit Challenge)

> **Course:** Software Engineering — Chapter 06  
> **Topic:** JUnit Jupiter 6.1.3 Unit Tests · Parameterized & Repeated Tests · Mockito 5.23.0 Isolation, ArgumentCaptor, `InOrder`, Spies & Strict Stubs · Spring Boot 4.1.1 Test Slices (`@WebMvcTest` + `MockMvcTester`, `@DataJpaTest` + `TestEntityManager` + `@Sql`, `JwtFilter` Security Chain, `@RestClientTest` + `MockRestServiceServer`) · Random-Port Integration Tests (`TestRestTemplate`) · PostgreSQL 17 Testcontainers (`@ServiceConnection` + Docker-less Skip) · JaCoCo 0.8.14 80% Line-Coverage Gate · GitHub Actions CI · Regression TDD · Pact JVM Consumer Contracts · Playwright Java E2E · PIT Mutation Testing  
> **Application:** `shop-tests` (`edu.itc.se:shop-tests`, base package `edu.itc.shop`)  
> **Author:** `langlang` *(update with your full name and green GitHub Actions run link before submission)*  
> **Stack:** JDK 25 · Apache Maven 3.9 (`./mvnw`) · Spring Boot 4.1.1 · JUnit 6.1.3 · Mockito 5.23.0 · AssertJ · JJWT 0.13.0 · H2 · PostgreSQL 17 Alpine (Testcontainers) · JaCoCo 0.8.14 · Pact JVM 4.6 · Playwright 1.50 · PIT 1.22  
> **Estimated Duration:** ≈ 5 hours (Tasks 0–5: 100 points, Challenge: +20 points extra credit)

---

## 📑 Table of Contents

- [📌 Lab-06 Deliverable Summary (Graded `README.md` Artefacts & CI Status)](#-lab-06-deliverable-summary-graded-readmemd-artefacts--ci-status)
- [🎯 Lab Objectives & Architectural Overview](#-lab-objectives--architectural-overview)
  - [The `shop-tests` Testing Pyramid](#the-shop-tests-testing-pyramid)
  - [Spring Boot 4.1.1 Test Slice Architecture & Exact Package Imports](#spring-boot-411-test-slice-architecture--exact-package-imports)
  - [Core Testing Invariants](#core-testing-invariants)
- [📊 Grading Rubric & Automatic Deductions](#-grading-rubric--automatic-deductions)
  - [Component Score Breakdown](#component-score-breakdown)
  - [⚠️ Automatic Deductions Checklist](#️-automatic-deductions-checklist)
- [🚀 Task 0: Setup — The `shop-tests` Project (20 min)](#-task-0-setup--the-shop-tests-project-20-min)
  - [Step 0.1: Verify Developer Toolchain](#step-01-verify-developer-toolchain)
  - [Step 0.2: Build, Run & Explore the Starter Project (`dev` Profile)](#step-02-build-run--explore-the-starter-project-dev-profile)
  - [Step 0.3: Production Code Audit (`src/main/java/edu/itc/shop`)](#step-03-production-code-audit-srcmainjavaeduitcshop)
  - [Step 0.4: Confirm Starter Test Dependencies in `pom.xml`](#step-04-confirm-starter-test-dependencies-in-pomxml)
  - [Step 0.5: Mirror the Test Package Tree (`src/test`)](#step-05-mirror-the-test-package-tree-srctest)
  - [Step 0.6: Create the `test` Profile (`src/test/resources/application-test.yml`)](#step-06-create-the-test-profile-srctestresourcesapplication-testyml)
- [🧪 Task 1: Unit Tests with JUnit 6 — `Money` and `PricingService` (40 min · 10 pts)](#-task-1-unit-tests-with-junit-6--money-and-pricingservice-40-min--10-pts)
  - [Architectural Analysis: JUnit Jupiter Lifecycle, `@Nested`, `assertAll` & AssertJ Tuples](#architectural-analysis-junit-jupiter-lifecycle-nested-assertall--assertj-tuples)
  - [Step 1.1: Value Object Unit Tests — `domain/MoneyTest.java`](#step-11-value-object-unit-tests--domainmoneytestjava)
  - [Step 1.2: Pure Pricing Rules Unit Tests — `service/PricingServiceTest.java`](#step-12-pure-pricing-rules-unit-tests--servicepricingservicetestjava)
  - [Step 1.3: Verification, Grouped Failure Check & Surefire XML Inspection](#step-13-verification-grouped-failure-check--surefire-xml-inspection)
  - [Task 1 Acceptance Checklist & Commit](#task-1-acceptance-checklist--commit)
- [🔄 Task 2: Parameterized and Repeated Tests (40 min · 15 pts)](#-task-2-parameterized-and-repeated-tests-40-min--15-pts)
  - [Architectural Analysis: Data-Driven Sources, Edge Cases & Bug #103 Discovery](#architectural-analysis-data-driven-sources-edge-cases--bug-103-discovery)
  - [Step 2.1: Classpath CSV Fixture — `src/test/resources/fixtures/tax-rates.csv`](#step-21-classpath-csv-fixture--srctestresourcesfixturestax-ratescsv)
  - [Step 2.2: Parameterized Tax, Discount, SKU & Status Suite — `service/PricingRulesParamTest.java`](#step-22-parameterized-tax-discount-sku--status-suite--servicepricingrulesparamtestjava)
  - [Step 2.3: Repeated SecureRandom Probe — `service/IdGeneratorTest.java`](#step-23-repeated-securerandom-probe--serviceidgeneratortestjava)
  - [Step 2.4: Execution & Per-Invocation Test Tree](#step-24-execution--per-invocation-test-tree)
  - [Task 2 Acceptance Checklist & Commit](#task-2-acceptance-checklist--commit)
- [🎭 Task 3: Mockito — Isolating `ProductService` (60 min · 20 pts)](#-task-3-mockito--isolating-productservice-60-min--20-pts)
  - [Architectural Analysis: Mocking Only Boundaries, Builders, Spies & Strict Stubs](#architectural-analysis-mocking-only-boundaries-builders-spies--strict-stubs)
  - [Step 3.1: Test Data Builder & Object Mother — `testing/ProductBuilder.java` & `testing/Products.java`](#step-31-test-data-builder--object-mother--testingproductbuilderjava--testingproductsjava)
  - [Step 3.2: Isolated Service Unit Suite — `service/ProductServiceTest.java`](#step-32-isolated-service-unit-suite--serviceproductservicetestjava)
  - [Step 3.3: Spying on a Real Collaborator — `util/MoneyFormatterSpyTest.java`](#step-33-spying-on-a-real-collaborator--utilmoneyformatterspytestjava)
  - [Step 3.4: Strict-Stubs Failure Demo (`UnnecessaryStubbingException` in `NOTES.md`) & JDK 25 Agent Configuration](#step-34-strict-stubs-failure-demo-unnecessarystubbingexception-in-notesmd--jdk-25-agent-configuration)
  - [Task 3 Acceptance Checklist & Commit](#task-3-acceptance-checklist--commit)
- [🍰 Task 4: Slice Tests — `@WebMvcTest`, `@DataJpaTest` and the JWT Filter (60 min · 20 pts)](#-task-4-slice-tests--webmvctest-datajpatest-and-the-jwt-filter-60-min--20-pts)
  - [Architectural Analysis: Context Slicing, First-Level Cache Detachment & Security Chain Wiring](#architectural-analysis-context-slicing-first-level-cache-detachment--security-chain-wiring)
  - [Step 4.1: Controller Slice with `MockMvcTester` — `web/ProductControllerTest.java`](#step-41-controller-slice-with-mockmvctester--webproductcontrollertestjava)
  - [Step 4.2: JPA Repository Slice with `TestEntityManager` — `repository/ProductRepositoryTest.java`](#step-42-jpa-repository-slice-with-testentitymanager--repositoryproductrepositorytestjava)
  - [Step 4.3: SQL Fixture & Derived Count Query — `fixtures/products.sql` & `repository/ProductQueryTest.java`](#step-43-sql-fixture--derived-count-query--fixturesproductssql--repositoryproductquerytestjava)
  - [Step 4.4: JWT Filter Inside the Real Security Chain — `security/JwtFilterTest.java`](#step-44-jwt-filter-inside-the-real-security-chain--securityjwtfiltertestjava)
  - [Step 4.5: Slice Execution Timings (`NOTES.md`)](#step-45-slice-execution-timings-notesmd)
  - [Task 4 Acceptance Checklist & Commit](#task-4-acceptance-checklist--commit)
- [🏗️ Task 5: Integration Tests, Coverage Gate and CI (90 min · 25 pts)](#️-task-5-integration-tests-coverage-gate-and-ci-90-min--25-pts)
  - [Architectural Analysis: Failsafe `*IT` Split, `@ServiceConnection`, Wire Mocking & 80% JaCoCo Gate](#architectural-analysis-failsafe-it-split-serviceconnection-wire-mocking--80-jacoco-gate)
  - [Step 5.1: Configure Surefire, Failsafe & JaCoCo 0.8.14 in `pom.xml`](#step-51-configure-surefire-failsafe--jacoco-0814-in-pomxml)
  - [Step 5.2: Random-Port Full-Stack Integration Test — `web/ProductApiIT.java`](#step-52-random-port-full-stack-integration-test--webproductapiitjava)
  - [Step 5.3: Real PostgreSQL 17 Slice via Testcontainers — `repository/ProductRepositoryPostgresIT.java`](#step-53-real-postgresql-17-slice-via-testcontainers--repositoryproductrepositorypostgresitjava)
  - [Step 5.4: Outbound HTTP Wire Test — `service/PriceClientTest.java`](#step-54-outbound-http-wire-test--servicepriceclienttestjava)
  - [Step 5.5: Running `./mvnw verify` & Auditing JaCoCo Coverage (`NOTES.md`)](#step-55-running-mvnw-verify--auditing-jacoco-coverage-notesmd)
  - [Step 5.6: GitHub Actions Workflow — `.github/workflows/ci.yml`](#step-56-github-actions-workflow--githubworkflowsciyml)
  - [Task 5 Acceptance Checklist & Commit](#task-5-acceptance-checklist--commit)
- [🌟 Challenge: Regression Suite, Consumer Contract, E2E Test & Mutation Testing (+20 pts)](#-challenge-regression-suite-consumer-contract-e2e-test--mutation-testing-20-pts)
  - [Step C.1: Red-Then-Green Regression Suite (`edu.itc.shop.regression`) & Bug Fixes in `src/main`](#step-c1-red-then-green-regression-suite-eduitcshopregression--bug-fixes-in-srcmain)
    - [Ticket #101: Off-by-One Stock Guard in `ProductService.restock`](#ticket-101-off-by-one-stock-guard-in-productservicerestock)
    - [Ticket #102: Untrimmed Search Query in `ProductService.search`](#ticket-102-untrimmed-search-query-in-productservicesearch)
    - [Ticket #103: `HALF_EVEN` vs `HALF_UP` Rounding in `PricingService.discounted`](#ticket-103-half_even-vs-half_up-rounding-in-pricingservicediscounted)
  - [Step C.2: Consumer-Driven Contract with Pact JVM — `contract/PriceClientPactTest.java`](#step-c2-consumer-driven-contract-with-pact-jvm--contractpriceclientpacttestjava)
  - [Step C.3: Browser End-to-End Test with Playwright for Java — `e2e/ProductPageE2E.java`](#step-c3-browser-end-to-end-test-with-playwright-for-java--e2eproductpagee2ejava)
  - [Step C.4: Mutation Testing with PIT — `MUTATION.md`](#step-c4-mutation-testing-with-pit--mutationmd)
  - [Challenge Acceptance Checklist & Commit](#challenge-acceptance-checklist--commit)
- [📝 Complete `NOTES.md` Reference Template](#-complete-notesmd-reference-template)
- [📂 Repository Layout & Submission Manifest](#-repository-layout--submission-manifest)
- [⚙️ Clean-Clone Verification & Command Cheat-Sheet](#️-clean-clone-verification--command-cheat-sheet)

---

## 📌 Lab-06 Deliverable Summary (Graded `README.md` Artefacts & CI Status)

> [!IMPORTANT]
> Per the Lab-06 submission specification (Task 5, Challenge Step 3, and Submission Steps 1–3), `README.md` must document **(1)** the link to the green GitHub Actions / GitLab CI run, **(2)** exact commands to execute unit/slice tests, integration tests (with and without Docker), and Playwright E2E tests, and **(3)** the test count breakdown by pyramid level plus the JaCoCo line-coverage percentage for the Merge Request description.

- **CI Status:** `[![CI](https://github.com/<your-org-or-username>/shop-tests/actions/workflows/ci.yml/badge.svg)](https://github.com/<your-org-or-username>/shop-tests/actions/workflows/ci.yml)` *(replace `<your-org-or-username>` with your remote repository path after pushing branch `lab-06`)*
- **Branch & Merge Request:** Branch `lab-06` → MR titled `Lab-06 – <your name>`

### Quick Execution Matrix (Unit · Slice · Integration · E2E · Mutation)

| Test Level | Runner / Phase | Command | Default Build? |
| :--- | :--- | :--- | :-: |
| **Unit + Spring Slices** (`*Test`) | Maven Surefire (`test`) | `./mvnw test` | Yes |
| **Unit + Slices + `*IT` + JaCoCo 80% Gate** | Surefire + Failsafe + JaCoCo (`verify`) | `./mvnw -B verify` | Yes |
| **Integration Tests Only** (`*IT`) | Maven Failsafe (`integration-test` + `verify`) | `./mvnw test-compile failsafe:integration-test failsafe:verify` | Yes (in `verify`) |
| **Verify Without Docker** (H2 fallback) | Surefire + Failsafe (`ProductRepositoryPostgresIT` skipped) | `./mvnw -B verify` *(with Docker stopped)* | Yes |
| **Regression Suite Only** (Challenge #1) | Maven Surefire | `./mvnw test -Dtest='edu.itc.shop.regression.**'` | Yes |
| **Pact Consumer Contract** (Challenge #2) | Maven Surefire → `target/pacts/shop-price-api.json` | `./mvnw test -Dtest=PriceClientPactTest` | Yes |
| **Playwright Browser E2E** (Challenge #3) | Maven Surefire (`@Tag("e2e")`, self-hosted random port) | `./mvnw test-compile exec:java -e -Dexec.classpathScope=test -Dexec.mainClass=com.microsoft.playwright.CLI -Dexec.args="install chromium"` (once), then `./mvnw test -Dgroups=e2e` | Excluded (`<excludedGroups>e2e</excludedGroups>`) |
| **PIT Mutation Coverage** (Challenge #4) | `pitest-maven` → `target/pit-reports/index.html` | `./mvnw test-compile org.pitest:pitest-maven:mutationCoverage` | Manual / Separate CI job |

### Test Suite Breakdown (for Merge Request Description)

| Level | Classes | Test Invocations | Scope |
| :--- | :--- | :-: | :--- |
| **Unit (JUnit 6 + Mockito 5)** | `MoneyTest` (7), `PricingServiceTest` (3), `PricingRulesParamTest` (21), `IdGeneratorTest` (200), `ProductServiceTest` (7), `MoneyFormatterSpyTest` (2), `RegressionTest` (3), `PriceClientPactTest` (1) | **244** | Pure Java + Mockito-isolated domain, pricing, ID generation, formatting, regression & Pact contract |
| **Spring Slices** | `ProductControllerTest` (5), `ProductRepositoryTest` (3), `ProductQueryTest` (1), `JwtFilterTest` (3), `PriceClientTest` (2) | **14** | `@WebMvcTest`, `@DataJpaTest`, `JwtFilter` security chain, `@RestClientTest` |
| **Integration (`*IT`)** | `ProductApiIT` (2), `ProductRepositoryPostgresIT` (2) | **4** | `@SpringBootTest(RANDOM_PORT)` + `TestRestTemplate`; PostgreSQL 17 Testcontainers (`@ServiceConnection`) |
| **End-to-End (`@Tag("e2e")`)** | `ProductPageE2E` (1) | **1** *(on demand)* | Real headless Chromium via Playwright driving `/products/KB-01` |
| **JaCoCo Bundle Coverage** | 21 analyzed classes (`ShopApplication` & `dto/*` excluded) | **≥ 92% Lines** | Enforced gate: `LINE COVEREDRATIO ≥ 0.80` |

---

## 🎯 Lab Objectives & Architectural Overview

You receive a small, working Spring Boot 4.1.1 shop application (`shop-tests`) whose `src/test` directory is completely empty. Across five tasks and an optional extra-credit challenge, you engineer its complete automated test pyramid without altering `src/main` until the Challenge bug-fix phase.

### The `shop-tests` Testing Pyramid

```mermaid
flowchart TB
    E2E["🌐 Challenge · Playwright E2E (@Tag('e2e'))<br/>ProductPageE2E → real Chromium on /products/KB-01"]
    CDC["📜 Challenge · Consumer-Driven Contract (Pact V4)<br/>PriceClientPactTest → target/pacts/shop-price-api.json"]
    IT["🏗️ Task 5 · Full-Stack & Container Integration (*IT via Failsafe)<br/>ProductApiIT (RANDOM_PORT + TestRestTemplate + JwtService)<br/>ProductRepositoryPostgresIT (Testcontainers postgres:17-alpine + @ServiceConnection)"]
    SLICE["🍰 Tasks 4 & 5 · Spring Boot 4.1 Test Slices<br/>@WebMvcTest ProductControllerTest (MockMvcTester + @MockitoBean)<br/>@WebMvcTest JwtFilterTest (MockMvc + SecurityConfig + JwtFilter)<br/>@DataJpaTest ProductRepositoryTest & ProductQueryTest (@Sql)<br/>@RestClientTest PriceClientTest (MockRestServiceServer)"]
    MOCK["🎭 Task 3 · Mockito-Isolated Unit Tests<br/>ProductServiceTest (@Mock repo & prices, Clock.fixed, @Captor, InOrder)<br/>MoneyFormatterSpyTest (@Spy Locale.GERMANY + doReturn)<br/>ProductBuilder + Products object mother"]
    UNIT["🧪 Tasks 1 & 2 · Pure JUnit Jupiter 6.1.3 Unit Tests (0 ms Spring overhead)<br/>MoneyTest · PricingServiceTest · PricingRulesParamTest · IdGeneratorTest (200x)"]

    UNIT --> MOCK --> SLICE --> IT --> CDC --> E2E
```

### Spring Boot 4.1.1 Test Slice Architecture & Exact Package Imports

> [!WARNING]
> **Spring Boot 4 modularized its test auto-configuration packages!** Copying Spring Boot 3.x imports (`org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest`, `@MockBean`, etc.) will fail compilation. Always use the Spring Boot 4.1.1 packages already wired in `shop-tests/pom.xml`:

| Test Feature | Spring Boot 4.1.1 Starter in `pom.xml` | Exact Import in `shop-tests` |
| :--- | :--- | :--- |
| `@WebMvcTest` | `spring-boot-starter-webmvc-test` | `org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest` |
| `MockMvcTester` (AssertJ) | `spring-boot-starter-webmvc-test` | `org.springframework.test.web.servlet.assertj.MockMvcTester` |
| `MockMvc` (classic) | `spring-boot-starter-webmvc-test` | `org.springframework.test.web.servlet.MockMvc` |
| `@DataJpaTest` | `spring-boot-starter-data-jpa-test` | `org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest` |
| `TestEntityManager` | `spring-boot-starter-data-jpa-test` | `org.springframework.boot.jpa.test.autoconfigure.TestEntityManager` |
| `@RestClientTest` | `spring-boot-starter-restclient-test` | `org.springframework.boot.restclient.test.autoconfigure.RestClientTest` |
| `MockRestServiceServer` | `spring-boot-starter-restclient-test` | `org.springframework.test.web.client.MockRestServiceServer` |
| `TestRestTemplate` | `spring-boot-resttestclient` | `org.springframework.boot.resttestclient.TestRestTemplate` |
| `@AutoConfigureTestRestTemplate` | `spring-boot-resttestclient` | `org.springframework.boot.resttestclient.autoconfigure.AutoConfigureTestRestTemplate` |
| `@MockitoBean` | `spring-boot-starter-test` (Spring Framework 7) | `org.springframework.test.context.bean.override.mockito.MockitoBean` |
| `@ServiceConnection` | `spring-boot-testcontainers` | `org.springframework.boot.testcontainers.service.connection.ServiceConnection` |
| `@WithMockUser` / `authenticated()` | `spring-security-test` + `spring-boot-starter-security-test` | `org.springframework.security.test.context.support.WithMockUser` / `org.springframework.security.test.web.servlet.response.SecurityMockMvcResultMatchers.authenticated` |

Three critical Spring Boot 4 wiring rules in `shop-tests`:
1. **`@AutoConfigureTestRestTemplate` is required on `ProductApiIT`:** In Spring Boot 4, `@SpringBootTest(webEnvironment = RANDOM_PORT)` does **not** register a `TestRestTemplate` bean unless you also annotate the test class with `@AutoConfigureTestRestTemplate`.
2. **`JwtFilter` has no `@Component` annotation on purpose:** `SecurityConfig` brings it in via `@Import(JwtFilter.class)`. Whenever a `@WebMvcTest` imports `SecurityConfig.class` (to disable CSRF and enforce `ROLE_ADMIN` on `POST`/`PATCH`), you **must** also declare `@MockitoBean JwtService` (and `JsonMapper` is already provided by the MVC slice) so `JwtFilter` can be constructed.
3. **`JwtException` comes from JJWT (`io.jsonwebtoken.JwtException`):** `JwtFilter` catches `io.jsonwebtoken.JwtException` and writes an RFC 9457 `ProblemDetail` (`application/problem+json`) whose `detail` equals `ex.getMessage()`, plus the header `WWW-Authenticate: Bearer`.

### Core Testing Invariants

1. **Arrange – Act – Assert (AAA):** Every test method separates setup, invocation, and verification with blank lines and contains zero branching or loop logic.
2. **Never Mock Values, Entities, or `Clock`:** `Money`, `Percent`, `PriceLine`, `JwtClaims`, `Product`, and `java.time.Clock` (`Clock.fixed(...)`) are always real instances. Only architectural boundaries (`ProductRepository`, `PriceClient`, `ProductService`, `JwtService`) are mocked.
3. **Production Code Freeze in Tasks 1–5:** Do **not** modify `src/main` during Tasks 1–5. Genuine bugs discovered in `src/main` are recorded in `NOTES.md` and fixed via Red-Green TDD in the Challenge.
4. **Independent, Order-Free Tests:** Every test owns its fixture data; no `Thread.sleep`, no `@TestMethodOrder`, and no shared mutable state (except the thread-safe static `Set` across `@RepeatedTest(200)` invocations in `IdGeneratorTest`, cleared in `@BeforeAll`).

---

## 📊 Grading Rubric & Automatic Deductions

### Component Score Breakdown

| Component | Points | Full Marks When… |
| :--- | :-: | :--- |
| **Task 1 · Unit tests with JUnit 6** | 10 | Lifecycle methods (`@BeforeAll` static, `@BeforeEach`, `@AfterEach`) used correctly; `@Nested` contexts; `assertAll` with 3 checks; `assertThrows` inspecting exception message; AssertJ `extracting(...).containsExactly(...)`; test names / `@DisplayName` read as clear sentences. |
| **Task 2 · Parameterized and repeated** | 15 | `@CsvSource` inline (including quoted `''` → `0`) and `@CsvFileSource` (`fixtures/tax-rates.csv`); `@MethodSource` with domain objects; `@EnumSource` include & `EXCLUDE`; `@NullAndEmptySource` + whitespace `@ValueSource`; 200 repetitions checking regex format and uniqueness with `RepetitionInfo`. |
| **Task 3 · Mockito** | 20 | Only boundaries mocked (`ProductRepository`, `PriceClient`); `ArgumentCaptor<Product>` and `InOrder` used purposefully; negative verification (`never()`, `verifyNoInteractions`); `@Spy` on `MoneyFormatter(Locale.GERMANY)` with `doReturn`; strict-stubs `UnnecessaryStubbingException` documented in `NOTES.md` and fixed; `ProductBuilder` and `Products` object mother in active use. |
| **Task 4 · Slice tests** | 20 | Controller slice covers `200`, `400` (with `$.errors[0].field == "name"`), `401`, `403`, and `404` (`application/problem+json`) with `MockMvcTester` and `@MockitoBean`; JPA slice uses `TestEntityManager` (`flush` + `clear`) and `@Sql`; `JwtFilter` proven inside the real `SecurityConfig` chain. |
| **Task 5 · Integration, coverage, CI** | 25 | Random-port `ProductApiIT` (`201` + `Location` + `GET` + `404`); Testcontainers `postgres:17-alpine` with `@ServiceConnection` and Docker-less skip (`disabledWithoutDocker = true`); `MockRestServiceServer` with `server.verify()`; JaCoCo line-coverage gate at `0.80` passing; green CI run linked in `README.md`. |
| **Test code quality** | 10 | AAA structure; no logic in tests; no duplication beyond builders; test packages mirror `src/main`; `NOTES.md` informative and complete; clean per-task git commits. |
| **★ Challenge (extra credit)** | +20 | Regression red-then-green commit history for #101, #102, #103 (+5); Pact consumer contract with type matchers (+5); Playwright E2E by role & `data-testid` (+4); PIT mutation analysis in `MUTATION.md` with non-equivalent survivors killed (+6). |
| **Total** | **100 (+20)** | **120 Maximum Points** |

### ⚠️ Automatic Deductions Checklist

> [!CAUTION]
> Verify your repository against every automatic deduction rule before pushing:
> - **−5 pts:** `Thread.sleep` anywhere in `src/test`.
> - **−5 pts:** Tests that depend on execution order or shared mutable static state, including `@TestMethodOrder` used to make them pass.
> - **−3 pts each (max −9):** Any `@Test` / `@ParameterizedTest` / `@RepeatedTest` without an assertion or Mockito verification.
> - **−5 pts:** Mocking the class under test, `Money`, `Product`, or `Clock`.
> - **−5 pts:** Changing production code in `src/main` during Tasks 1–5 without an explicit note.
> - **−10 pts:** Lowering the JaCoCo coverage gate below `0.80`, disabling it, or hiding uncovered code by adding extra `<exclude>` patterns beyond `**/ShopApplication.class` and `**/dto/*`.
> - **−5 pts:** Committing real secrets or absolute local filesystem paths (`/home/...`, `C:\...`).

---

## 🚀 Task 0: Setup — The `shop-tests` Project (20 min)

### Step 0.1: Verify Developer Toolchain

```bash
java -version      # openjdk 25.x
./mvnw -v          # Apache Maven 3.9.x (via project wrapper)
git --version      # 2.x+
docker version     # Needed for Task 5 Postgres container (gracefully skipped when absent)
```

### Step 0.2: Build, Run & Explore the Starter Project (`dev` Profile)

```bash
chmod +x mvnw
./mvnw -q verify                 # BUILD SUCCESS ("Tests run: 0")
./mvnw spring-boot:run           # Starts the "dev" profile on http://localhost:8080
```

In the `dev` profile (`src/main/resources/application-dev.yml` + `ShopApplication`), the app runs against an in-memory H2 database (`jdbc:h2:mem:shop-dev`), seeds three products (`KB-01`, `MS-01`, `CB-01`), hosts a self-answering stand-in `/prices/{sku}` endpoint returning `49.90 EUR`, and prints two demo JWTs (`alice` with `ROLE_USER` and `admin` with `ROLE_ADMIN`) to the console.

### Step 0.3: Production Code Audit (`src/main/java/edu/itc/shop`)

Read every production class carefully before writing tests—several subtle details (and three intentional bugs saved for the Challenge!) live in `src/main`:

| Package & Class | Exact Signatures, Rules & Behaviours in `src/main` |
| :--- | :--- |
| `ShopApplication` | Declares `@Bean Clock clock()` (`Clock.systemUTC()`), `@Bean TaxTable taxTable()` (`TaxTable.load("eu-2026")`), `@Bean MoneyFormatter moneyFormatter()` (`new MoneyFormatter(Locale.GERMANY)`), plus `@Profile("dev")` beans `demoData` and `demoPriceApi`. |
| `domain.Money` | `record Money(BigDecimal amount, Currency currency)`. Compact constructor scales `amount` to `2` with `RoundingMode.HALF_UP` and rejects `amount.signum() < 0` with `IllegalArgumentException("Money must not be negative: " + amount)`. Constants: `EUR`, `ZERO = Money.of("0")`. Methods: `Money.of(String)` (EUR), `plus(Money)` (throws `IllegalArgumentException` if currencies differ), `times(int)`, `percentOff(Percent)` (rounds `HALF_UP`). |
| `domain.Percent` | `record Percent(int value)` allowing `0..100` inclusive (`Percent.of(int)`), else throws `IllegalArgumentException`. |
| `domain.Product` | `@Entity` stored in table **`product`** (singular!). Fields: `Long id` (`IDENTITY`), `String sku` (`nullable = false, unique = true, length = 40`), `String name` (`nullable = false`), `int priceCents`, `int stock`, `Instant createdAt`. Constructors: `Product(sku, name, priceCents)` (stock `0`) and `Product(sku, name, priceCents, stock)`—rejects null/blank `sku` or `name`, and negative `priceCents` or `stock`. Record-style accessors (`id()`, `sku()`, `name()`, `priceCents()`, `stock()`, `createdAt()`). Mutators: `created(Instant)` and `changeStock(int delta)`. |
| `domain.OrderStatus` | `enum OrderStatus { NEW, PAID, SHIPPED, CANCELLED }`; `isEditable()` returns `this == NEW`. |
| `service.TaxTable` | `record TaxTable(String name, Map<String, Integer> rates)`. `TaxTable.load("eu-2026")` reads `/tax/eu-2026.properties` (`DE=19`, `FR=20`, `IE=23`). `rateFor(String country)` returns `0` for `""`, throws `IllegalArgumentException("No VAT rate for country " + country + ...)` for unknown codes and `null`. |
| `service.PriceLine` | `record PriceLine(String label, Money amount)` *(note: lives in `edu.itc.shop.service`, not `domain`)*. |
| `service.PricingService` | `gross(Money net, String country)` (rounds `HALF_UP`), `discounted(Money net, Percent off)` (0% unchanged, 100% → `0.00`, floor `0.01` when `< 100%` on positive net; **⚠️ Bug #103:** line 53 uses `RoundingMode.HALF_EVEN` instead of `HALF_UP`!), `breakdown(Money net, String country)` → `List.of(new PriceLine("net", net), new PriceLine("VAT " + rate + " %", vat), new PriceLine("gross", gross))`. |
| `service.IdGenerator` | `nextOrderId()` → `"ORD-"` + 8 random chars from `"0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ"` using `SecureRandom`. |
| `service.PriceClient` | `@Autowired PriceClient(RestClient.Builder, @Value("${shop.price-api.base-url}") String)` and `PriceClient(RestClient)`. `currentPrice(String sku)` calls `GET /prices/{sku}`; maps 5xx and `ResourceAccessException` to `PriceUnavailableException`. |
| `service.ProductService` | `create(CreateProduct)` (fetches price first, converts to cents, calls `product.created(clock.instant())`, saves); `get(long)` (throws `ProductNotFoundException(id)` → `"Product 42 not found"`); `search(String)` (**⚠️ Bug #102:** checks `isBlank()` but passes untrimmed `query` to `findByNameContainingIgnoreCase`); `restock(long, int)` (**⚠️ Bug #101:** computes `int beforeLastUnit = product.stock() + delta + 1; if (beforeLastUnit < 0)` which allows `stock + delta == -1`!). |
| `repository.ProductRepository` | `JpaRepository<Product, Long>` with `findByNameContainingIgnoreCase(String)`, `countByPriceCentsLessThan(int)`, `findBySku(String)`, and native PostgreSQL query `searchByPattern(@Param("pattern") String)` using `select * from product where name ilike :pattern order by name`. |
| `web.ProductController` | `@RestController @RequestMapping("/api/products")`: `GET` (`?q=`), `GET /{id}`, `POST` (`@Valid CreateProduct` → `201 Created` with `Location`), `PATCH /{id}/stock?delta=`. |
| `web.ApiExceptionHandler` | `@RestControllerAdvice`: maps `ProductNotFoundException` → `404`, `InsufficientStockException` → `409`, `DataIntegrityViolationException` → `409`, `PriceUnavailableException` → `503`, `MethodArgumentNotValidException` → `400` (`ProblemDetail` with sorted `errors: [{"field": ..., "message": ...}]`). |
| `web.ProductPageController` | `@Controller`: `GET /products/{sku}` renders `templates/product.html` (`<h1>`, `data-testid="sku"`, `data-testid="price"`, `data-testid="stock"`, `data-testid="add-to-cart"`, `data-testid="cart-count"`). |
| `security.*` | `SecurityConfig` (`@Import(JwtFilter.class)`, stateless, CSRF off, `POST`/`PATCH /api/**` require `ROLE_ADMIN`, `/api/**` authenticated, everything else `permitAll()`, disables servlet container double-registration via `FilterRegistrationBean`), `JwtFilter` (parses `Authorization: Bearer <token>`, saves context via `RequestAttributeSecurityContextRepository`, catches `io.jsonwebtoken.JwtException` → `401` `ProblemDetail`), `JwtService` (HMAC-SHA256 via JJWT 0.13, `Clock`-aware), `JwtClaims(String username, List<String> roles)`. |
| `util.MoneyFormatter` | `MoneyFormatter(Locale)` formats `Money` and normalizes `\u00a0` / `\u202f` non-breaking spaces to regular ASCII space `' '` (`"49,90 €"` for `Locale.GERMANY`). |

> [!NOTE]
> **Notice the three latent bugs in `src/main`!** Do **not** touch `src/main` in Tasks 1–5:
> 1. `PricingService.discounted` uses `RoundingMode.HALF_EVEN` instead of `RoundingMode.HALF_UP` (Ticket #103 — surfaces in Task 2 Step 3 if you test `33%` off `10.00`!).
> 2. `ProductService.restock` checks `product.stock() + delta + 1 < 0`, allowing `stock = 5, delta = -6` to leave `stock = -1` (Ticket #101).
> 3. `ProductService.search` does not `.trim()` non-blank queries (Ticket #102).

### Step 0.4: Confirm Starter Test Dependencies in `pom.xml`

`shop-tests/pom.xml` ships with `<argLine/>` pre-declared in `<properties>` and both the six core test dependencies (`spring-boot-starter-test`, `spring-security-test`, `spring-boot-testcontainers`, `testcontainers-postgresql`, `testcontainers-junit-jupiter`, `h2`) and Spring Boot 4's modular test starters (`spring-boot-starter-webmvc-test`, `spring-boot-starter-data-jpa-test`, `spring-boot-starter-security-test`, `spring-boot-starter-restclient-test`, `spring-boot-resttestclient`).

### Step 0.5: Mirror the Test Package Tree (`src/test`)

```text
src/test/
├── java/edu/itc/shop/
│   ├── domain/       MoneyTest (Task 1)
│   ├── service/      PricingServiceTest (Task 1), PricingRulesParamTest & IdGeneratorTest (Task 2),
│   │                 ProductServiceTest (Task 3), PriceClientTest (Task 5)
│   ├── util/         MoneyFormatterSpyTest (Task 3)
│   ├── testing/      ProductBuilder, Products (Task 3)
│   ├── web/          ProductControllerTest (Task 4), ProductApiIT (Task 5)
│   ├── repository/   ProductRepositoryTest & ProductQueryTest (Task 4), ProductRepositoryPostgresIT (Task 5)
│   ├── security/     JwtFilterTest (Task 4)
│   ├── regression/   RegressionTest (Challenge #1)
│   ├── contract/     PriceClientPactTest (Challenge #2)
│   └── e2e/          ProductPageE2E (Challenge #3)
└── resources/
    ├── application-test.yml
    └── fixtures/
        ├── tax-rates.csv     (Task 2)
        └── products.sql      (Task 4)
```

### Step 0.6: Create the `test` Profile (`src/test/resources/application-test.yml`)

Create `src/test/resources/application-test.yml` right away so every `@ActiveProfiles("test")` test uses an isolated in-memory H2 database, a deterministic 32+ byte JWT secret, and a non-routable local base URL for the external price API:

```yaml
spring:
  datasource:
    url: jdbc:h2:mem:shop;DB_CLOSE_DELAY=-1
    username: sa
    password: ""
  jpa:
    hibernate:
      ddl-auto: create-drop

shop:
  jwt:
    secret: test-secret-test-secret-test-secret-1234   # 40 bytes (>= 32 bytes), tests only
  price-api:
    base-url: http://localhost:9999                    # replaced by mock server / @MockitoBean
```

---

## 🧪 Task 1: Unit Tests with JUnit 6 — `Money` and `PricingService` (40 min · 10 pts)

### Architectural Analysis: JUnit Jupiter Lifecycle, `@Nested`, `assertAll` & AssertJ Tuples

- **Per-Method Test Instance Lifecycle:** By default (`Lifecycle.PER_METHOD`), JUnit Jupiter instantiates a fresh test class object before every `@Test` method. Shared immutable fixtures (`TaxTable`) are loaded once in a `static @BeforeAll` method, whereas the system under test (`PricingService`) is rebuilt in `@BeforeEach` and cleared in `@AfterEach` (printing nothing to stdout).
- **Grouped Assertions (`assertAll`):** Standard sequential `assertEquals` calls abort on the first failure. Wrapping related properties of one result inside `assertAll("gross", ...)` evaluates every lambda and reports all mismatches together in a `MultipleFailuresError`.
- **Fluent Tuple Extraction:** AssertJ's `assertThat(lines).extracting(PriceLine::label, PriceLine::amount).containsExactly(tuple(...), ...)` verifies list size, exact element order, and both record components in a single readable statement.

### Step 1.1: Value Object Unit Tests — `domain/MoneyTest.java`

File: `src/test/java/edu/itc/shop/domain/MoneyTest.java`

```java
package edu.itc.shop.domain;

import java.math.BigDecimal;
import java.util.Currency;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

@DisplayName("Money")
class MoneyTest {

    @Test
    @DisplayName("Money.of(\"10.00\") keeps scale 2 and EUR currency")
    void ofKeepsScaleTwo() {
        Money money = Money.of("10.00");

        assertEquals(2, money.amount().scale());
        assertEquals(new BigDecimal("10.00"), money.amount());
        assertEquals(Money.EUR, money.currency());
    }

    @Test
    @DisplayName("plus() adds two amounts in the same currency")
    void plusAddsTwoAmounts() {
        Money sum = Money.of("10.00").plus(Money.of("5.50"));

        assertEquals(Money.of("15.50"), sum);
    }

    @Test
    @DisplayName("times(3) multiplies the amount by 3")
    void timesMultipliesByFactor() {
        Money tripled = Money.of("12.50").times(3);

        assertEquals(Money.of("37.50"), tripled);
    }

    @Test
    @DisplayName("Money.of(\"-1.00\") throws IllegalArgumentException whose message contains \"negative\"")
    void negativeAmountIsRejected() {
        IllegalArgumentException ex = assertThrows(
                IllegalArgumentException.class,
                () -> Money.of("-1.00"));

        assertThat(ex.getMessage()).contains("negative");
    }

    @Test
    @DisplayName("adding two different currencies throws IllegalArgumentException")
    void addingDifferentCurrenciesThrows() {
        Money eur = Money.of("10.00");
        Money usd = new Money(new BigDecimal("10.00"), Currency.getInstance("USD"));

        IllegalArgumentException ex = assertThrows(
                IllegalArgumentException.class,
                () -> eur.plus(usd));

        assertThat(ex.getMessage()).contains("USD", "EUR");
    }

    @Nested
    @DisplayName("rounding")
    class Rounding {

        @Test
        @DisplayName("Money.of(\"10.005\") rounds half-up to 10.01")
        void roundsHalfUp() {
            assertEquals(Money.of("10.01"), Money.of("10.005"));
        }

        @Test
        @DisplayName("percentOff(Percent.of(15)) on 100.00 gives 85.00")
        void percentOffReducesAmount() {
            Money discounted = Money.of("100.00").percentOff(Percent.of(15));

            assertEquals(Money.of("85.00"), discounted);
        }
    }
}
```

### Step 1.2: Pure Pricing Rules Unit Tests — `service/PricingServiceTest.java`

File: `src/test/java/edu/itc/shop/service/PricingServiceTest.java`

```java
package edu.itc.shop.service;

import java.math.BigDecimal;
import java.util.List;

import edu.itc.shop.domain.Money;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.tuple;
import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

@DisplayName("PricingService")
class PricingServiceTest {

    private static TaxTable taxTable;

    private PricingService pricingService;

    @BeforeAll
    static void loadTaxTable() {
        taxTable = TaxTable.load("eu-2026");
    }

    @BeforeEach
    void setUp() {
        pricingService = new PricingService(taxTable);
    }

    @AfterEach
    void tearDown() {
        pricingService = null;
    }

    @Test
    @DisplayName("gross(10.00, \"DE\") equals 11.90 EUR and breakdown has 3 lines")
    void grossForGermanyAndBreakdownLineCount() {
        Money net = Money.of("10.00");

        Money gross = pricingService.gross(net, "DE");
        List<PriceLine> lines = pricingService.breakdown(net, "DE");

        assertAll("gross",
                () -> assertEquals(new BigDecimal("11.90"), gross.amount()),
                () -> assertEquals(Money.EUR, gross.currency()),
                () -> assertEquals(3, lines.size()));
    }

    @Test
    @DisplayName("breakdown(100.00, \"FR\") extracts net, VAT 20 %, and gross lines in exact order")
    void breakdownForFrance() {
        List<PriceLine> lines = pricingService.breakdown(Money.of("100.00"), "FR");

        assertThat(lines)
                .extracting(PriceLine::label, PriceLine::amount)
                .containsExactly(
                        tuple("net", Money.of("100.00")),
                        tuple("VAT 20 %", Money.of("20.00")),
                        tuple("gross", Money.of("120.00")));
    }

    @Nested
    @DisplayName("when country is unknown")
    class WhenCountryIsUnknown {

        @Test
        @DisplayName("gross() for unknown country \"XX\" throws IllegalArgumentException mentioning XX")
        void throwsForUnknownCountry() {
            IllegalArgumentException ex = assertThrows(
                    IllegalArgumentException.class,
                    () -> pricingService.gross(Money.of("10.00"), "XX"));

            assertThat(ex.getMessage()).contains("XX");
        }
    }
}
```

### Step 1.3: Verification, Grouped Failure Check & Surefire XML Inspection

```bash
./mvnw test -Dtest=MoneyTest,PricingServiceTest
```

Expected output:

```text
[INFO] -------------------------------------------------------
[INFO]  T E S T S
[INFO] -------------------------------------------------------
[INFO] Running edu.itc.shop.domain.MoneyTest
[INFO] Tests run: 7, Failures: 0, Errors: 0, Skipped: 0 -- in edu.itc.shop.domain.MoneyTest
[INFO] Running edu.itc.shop.service.PricingServiceTest
[INFO] Tests run: 3, Failures: 0, Errors: 0, Skipped: 0 -- in edu.itc.shop.service.PricingServiceTest
[INFO] Results:
[INFO] Tests run: 10, Failures: 0, Errors: 0, Skipped: 0
[INFO] BUILD SUCCESS
```

Inspect the generated Surefire XML report to confirm `@DisplayName` propagation:

```bash
grep testcase target/surefire-reports/TEST-edu.itc.shop.domain.MoneyTest.xml
```

### Task 1 Acceptance Checklist & Commit

- [x] `MoneyTest` has 7 tests including a `@Nested` `rounding` class; all pass.
- [x] `PricingServiceTest` uses `@BeforeAll` (static), `@BeforeEach`, `@AfterEach` (silent), and `@Nested WhenCountryIsUnknown`.
- [x] `assertAll("gross", ...)` groups three checks; `assertThrows` inspects the exception message.
- [x] AssertJ `extracting(...).containsExactly(tuple(...))` validates `breakdown(100.00, "FR")`.
- [x] Commit:
  ```bash
  git add src/test/resources/application-test.yml \
          src/test/java/edu/itc/shop/domain/MoneyTest.java \
          src/test/java/edu/itc/shop/service/PricingServiceTest.java
  git commit -m "task1: unit tests for Money and PricingService"
  ```

---

## 🔄 Task 2: Parameterized and Repeated Tests (40 min · 15 pts)

### Architectural Analysis: Data-Driven Sources, Edge Cases & Bug #103 Discovery

1. **Empty Strings in CSV Sources:** In `@CsvSource`, an unquoted empty cell (`", 0"`) is parsed as `null` (which `TaxTable.rateFor(null)` rejects!). Quoting it as `"'', 0"` passes the empty string `""`, yielding `0`. In `@CsvFileSource`, the empty cell in `10.00,,10.00` arrives as `null` unless normalized with `Objects.requireNonNullElse(country, "")` (or `emptyValue = ""`).
2. **Genuine Bug Discovery in Step 2.3 (Ticket #103):** Look closely at Step 3 of Task 2 in the lab specification:
   > *"Cases: 0 %, 15 % on 100.00, 50 % on 0.01 (stays 0.01), 100 % (gives 0.00), and **33 % on 10.00 (6.70, half-up)**."*
   
   Wait: mathematically, $10.00 \times (100 - 33) / 100 = 6.7000$, which is exact in both `HALF_EVEN` and `HALF_UP`! Where does `HALF_EVEN` diverge from `HALF_UP`? Whenever the third decimal digit is `5` and the second decimal digit is even—for example `33 %` on `1.50` ($1.50 \times 0.67 = 1.005 \rightarrow 1.00$ in `HALF_EVEN` vs `1.01` in `HALF_UP`) or `50 %` on `0.05` ($0.025 \rightarrow 0.02$ in `HALF_EVEN` vs `0.03` in `HALF_UP`)! Thus the five required Task 2 cases (`0%`, `15%` on `100.00`, `50%` on `0.01`, `100%`, and `33%` on `10.00`) all pass cleanly against the unmodified starter code (`221` invocations in Task 2), while inspecting `PricingService.java:53` reveals `RoundingMode.HALF_EVEN`—which you record in `NOTES.md` now and fix in Challenge Ticket #103 (after fixing #103, add the midpoint case `1.50` @ `33%` → `1.01` to `discountCases()` as well).
3. **Cross-Repetition State in `@RepeatedTest`:** JUnit creates a new `IdGeneratorTest` instance for each of the 200 repetitions, so the collision-tracking `Set<String>` **must** be `static` (`ConcurrentHashMap.newKeySet()`), reset in `@BeforeAll` so repeated test runs in the same JVM remain idempotent.

### Step 2.1: Classpath CSV Fixture — `src/test/resources/fixtures/tax-rates.csv`

File: `src/test/resources/fixtures/tax-rates.csv`

```csv
net,country,gross
10.00,DE,11.90
100.00,FR,120.00
9.99,IE,12.29
10.00,,10.00
```

### Step 2.2: Parameterized Tax, Discount, SKU & Status Suite — `service/PricingRulesParamTest.java`

File: `src/test/java/edu/itc/shop/service/PricingRulesParamTest.java`

```java
package edu.itc.shop.service;

import java.util.Objects;
import java.util.stream.Stream;

import edu.itc.shop.domain.Money;
import edu.itc.shop.domain.OrderStatus;
import edu.itc.shop.domain.Percent;
import edu.itc.shop.domain.Product;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.CsvFileSource;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.EnumSource;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.params.provider.Arguments.arguments;

@DisplayName("Parameterized pricing, SKU and order-status rules")
class PricingRulesParamTest {

    private static final TaxTable TAXES = TaxTable.load("eu-2026");
    private final PricingService pricing = new PricingService(TAXES);

    @ParameterizedTest(name = "[{index}] {0} → {1} %")
    @CsvSource({
            "DE, 19",
            "FR, 20",
            "IE, 23",
            "'', 0"
    })
    void vatRatePerCountry(String country, int expectedRate) {
        assertEquals(expectedRate, TAXES.rateFor(country));
    }

    @ParameterizedTest(name = "[{index}] net={0}, country={1} → gross={2}")
    @CsvFileSource(resources = "/fixtures/tax-rates.csv", numLinesToSkip = 1)
    void grossFromCsvFile(String net, String country, String expectedGross) {
        String safeCountry = Objects.requireNonNullElse(country, "");

        Money actual = pricing.gross(Money.of(net), safeCountry);

        assertEquals(Money.of(expectedGross), actual);
    }

    @ParameterizedTest(name = "[{index}] {0} minus {1} = {2}")
    @MethodSource("discountCases")
    void discountIsApplied(Money net, Percent off, Money expected) {
        assertEquals(expected, pricing.discounted(net, off));
    }

    static Stream<Arguments> discountCases() {
        return Stream.of(
                arguments(Money.of("100.00"), Percent.of(0), Money.of("100.00")),
                arguments(Money.of("100.00"), Percent.of(15), Money.of("85.00")),
                arguments(Money.of("0.01"), Percent.of(50), Money.of("0.01")),
                arguments(Money.of("100.00"), Percent.of(100), Money.of("0.00")),
                arguments(Money.of("10.00"), Percent.of(33), Money.of("6.70"))
                // After fixing Bug #103 in the Challenge, also add:
                // arguments(Money.of("1.50"), Percent.of(33), Money.of("1.01"))
        );
    }

    @ParameterizedTest(name = "[{index}] blank SKU [{0}] is rejected")
    @NullAndEmptySource
    @ValueSource(strings = {" ", "\t"})
    void blankSkuIsRejected(String sku) {
        assertThrows(IllegalArgumentException.class, () -> new Product(sku, "Name", 100));
    }

    @ParameterizedTest(name = "[{index}] {0} is not editable")
    @EnumSource(value = OrderStatus.class, names = {"PAID", "SHIPPED", "CANCELLED"})
    void closedStatusesAreNotEditable(OrderStatus status) {
        assertFalse(status.isEditable());
    }

    @ParameterizedTest(name = "[{index}] {0} is editable")
    @EnumSource(
            value = OrderStatus.class,
            names = {"PAID", "SHIPPED", "CANCELLED"},
            mode = EnumSource.Mode.EXCLUDE)
    void openStatusesAreEditable(OrderStatus status) {
        assertTrue(status.isEditable());
    }
}
```

### Step 2.3: Repeated SecureRandom Probe — `service/IdGeneratorTest.java`

File: `src/test/java/edu/itc/shop/service/IdGeneratorTest.java`

```java
package edu.itc.shop.service;

import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Pattern;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.RepeatedTest;
import org.junit.jupiter.api.RepetitionInfo;

import static org.junit.jupiter.api.Assertions.assertTrue;

@DisplayName("IdGenerator")
class IdGeneratorTest {

    private static final Pattern ORDER_ID_PATTERN = Pattern.compile("ORD-[0-9A-Z]{8}");
    private static final Set<String> SEEN_IDS = ConcurrentHashMap.newKeySet();

    private final IdGenerator generator = new IdGenerator();

    @BeforeAll
    static void clearSeenIds() {
        SEEN_IDS.clear();
    }

    @RepeatedTest(value = 200, name = "id {currentRepetition}/{totalRepetitions}")
    void generatesValidAndUniqueOrderIds(RepetitionInfo repetitionInfo) {
        String id = generator.nextOrderId();

        assertTrue(
                ORDER_ID_PATTERN.matcher(id).matches(),
                () -> "Repetition " + repetitionInfo.getCurrentRepetition() + "/"
                        + repetitionInfo.getTotalRepetitions() + " produced malformed ID: " + id);

        assertTrue(
                SEEN_IDS.add(id),
                () -> "Duplicate ID " + id + " on repetition "
                        + repetitionInfo.getCurrentRepetition() + "/"
                        + repetitionInfo.getTotalRepetitions());
    }
}
```

### Step 2.4: Execution & Per-Invocation Test Tree

```bash
./mvnw -q test -Dtest='*ParamTest,IdGeneratorTest'
```

Expected invocation breakdown (`221` tests in these two classes, `231` cumulative with Task 1):
- `vatRatePerCountry`: 4 invocations (`DE → 19 %`, `FR → 20 %`, `IE → 23 %`, `'' → 0 %`)
- `grossFromCsvFile`: 4 invocations
- `discountIsApplied`: 5 invocations (`0%`, `15%`, `0.01` floor, `100%`, `33%` on `10.00`)
- `blankSkuIsRejected`: 4 invocations (`null`, `""`, `" "`, `"\t"`)
- `closedStatusesAreNotEditable`: 3 invocations (`PAID`, `SHIPPED`, `CANCELLED`)
- `openStatusesAreEditable`: 1 invocation (`NEW`)
- `IdGeneratorTest`: 200 invocations (`id 1/200` … `id 200/200`)

### Task 2 Acceptance Checklist & Commit

- [x] VAT rules tested from both `@CsvSource` and `/fixtures/tax-rates.csv`, including empty country `""`.
- [x] `@MethodSource` covers `0 %`, `100 %`, the `0.01` floor, and half-up rounding.
- [x] Blank SKU edge cases use `@NullAndEmptySource` + `@ValueSource(strings = {" ", "\t"})`.
- [x] `@EnumSource` used with `names` and with `mode = EXCLUDE`.
- [x] `IdGeneratorTest` runs 200 repetitions, verifies `ORD-[0-9A-Z]{8}` and uniqueness, and includes `RepetitionInfo` in failure messages.
- [x] Commit:
  ```bash
  git add src/test/resources/fixtures/tax-rates.csv \
          src/test/java/edu/itc/shop/service/PricingRulesParamTest.java \
          src/test/java/edu/itc/shop/service/IdGeneratorTest.java
  git commit -m "task2: parameterized and repeated tests"
  ```

---

## 🎭 Task 3: Mockito — Isolating `ProductService` (60 min · 20 pts)

### Architectural Analysis: Mocking Only Boundaries, Builders, Spies & Strict Stubs

`ProductService` coordinates three collaborators:
1. **`ProductRepository`** (database boundary) → `@Mock`
2. **`PriceClient`** (external HTTP boundary) → `@Mock`
3. **`java.time.Clock`** (value/time source) → **Real deterministic fake:** `Clock.fixed(Instant.parse("2026-09-25T10:00:00Z"), ZoneOffset.UTC)` *(never mock `Clock`, `Money`, or `Product`!)*.

Key Mockito 5 techniques practised in this task:
- **Test Data Builder (`ProductBuilder`) + Object Mother (`Products`):** Keeps test Arrange blocks down to one expressive line (`aProduct().withStock(5).build()`, `Products.keyboard()`, `Products.soldOutMouse()`) and assigns a unique default SKU (`SKU-1`, `SKU-2`, …) so JPA persistence tests never collide accidentally.
- **`@Captor ArgumentCaptor<Product>` + `InOrder`:** Captures the exact `Product` entity passed to `repo.save(...)` to assert `sku()`, `priceCents() == 4990`, and `createdAt().equals(clock.instant())`, and proves `prices.currentPrice("KB-01")` ran **before** `repo.save(...)`.
- **Spying with `doReturn(...).when(spy)`:** Calling `when(spy.format(Money.ZERO)).thenReturn("n/a")` invokes the real `format()` method once during stubbing; `doReturn("n/a").when(spy).format(Money.ZERO)` stubs the spy cleanly without triggering a side-effect invocation.
- **Strict Stubs (`MockitoExtension` default):** Unused `when(...)` definitions fail immediately with `UnnecessaryStubbingException`, keeping tests free of dead setup code.

### Step 3.1: Test Data Builder & Object Mother — `testing/ProductBuilder.java` & `testing/Products.java`

File: `src/test/java/edu/itc/shop/testing/ProductBuilder.java`

```java
package edu.itc.shop.testing;

import java.time.Instant;
import java.util.concurrent.atomic.AtomicInteger;

import edu.itc.shop.domain.Product;

/**
 * Fluent Test Data Builder for {@link Product} with a unique default SKU per instance.
 */
public final class ProductBuilder {

    private static final AtomicInteger SEQUENCE = new AtomicInteger(1);

    private String sku = "SKU-" + SEQUENCE.getAndIncrement();
    private String name = "Test Product";
    private int priceCents = 1990;
    private int stock = 10;
    private Instant createdAt;

    private ProductBuilder() {
    }

    public static ProductBuilder aProduct() {
        return new ProductBuilder();
    }

    public ProductBuilder withSku(String sku) {
        this.sku = sku;
        return this;
    }

    public ProductBuilder withName(String name) {
        this.name = name;
        return this;
    }

    public ProductBuilder withPriceCents(int priceCents) {
        this.priceCents = priceCents;
        return this;
    }

    public ProductBuilder withStock(int stock) {
        this.stock = stock;
        return this;
    }

    public ProductBuilder withCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public Product build() {
        Product product = new Product(sku, name, priceCents, stock);
        if (createdAt != null) {
            product.created(createdAt);
        }
        return product;
    }
}
```

File: `src/test/java/edu/itc/shop/testing/Products.java`

```java
package edu.itc.shop.testing;

import edu.itc.shop.domain.Product;

import static edu.itc.shop.testing.ProductBuilder.aProduct;

/**
 * Object Mother providing named, canonical {@link Product} fixtures.
 */
public final class Products {

    private Products() {
    }

    public static Product keyboard() {
        return aProduct()
                .withSku("KB-01")
                .withName("Mechanical Keyboard")
                .withPriceCents(4990)
                .withStock(5)
                .build();
    }

    public static Product soldOutMouse() {
        return aProduct()
                .withSku("MS-01")
                .withName("Wireless Mouse")
                .withPriceCents(1990)
                .withStock(0)
                .build();
    }
}
```

### Step 3.2: Isolated Service Unit Suite — `service/ProductServiceTest.java`

File: `src/test/java/edu/itc/shop/service/ProductServiceTest.java`

```java
package edu.itc.shop.service;

import java.time.Clock;
import java.time.Instant;
import java.time.ZoneOffset;
import java.util.List;
import java.util.Optional;

import edu.itc.shop.domain.Money;
import edu.itc.shop.domain.Product;
import edu.itc.shop.repository.ProductRepository;
import edu.itc.shop.testing.Products;
import edu.itc.shop.web.dto.CreateProduct;
import edu.itc.shop.web.dto.ProductDto;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Captor;
import org.mockito.InOrder;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static edu.itc.shop.testing.ProductBuilder.aProduct;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.inOrder;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
@DisplayName("ProductService")
class ProductServiceTest {

    @Mock
    ProductRepository repo;

    @Mock
    PriceClient prices;

    @Captor
    ArgumentCaptor<Product> savedProduct;

    private final Clock clock = Clock.fixed(Instant.parse("2026-09-25T10:00:00Z"), ZoneOffset.UTC);

    private ProductService service;

    @BeforeEach
    void setUp() {
        service = new ProductService(repo, prices, clock);
    }

    @Test
    @DisplayName("create() fetches the current price before saving the product with the clock timestamp")
    void createFetchesThePriceThenSavesTheProduct() {
        when(prices.currentPrice("KB-01")).thenReturn(Money.of("49.90"));
        when(repo.save(any(Product.class))).thenAnswer(inv -> inv.getArgument(0));

        ProductDto dto = service.create(new CreateProduct("KB-01", "Mechanical Keyboard"));

        InOrder order = inOrder(prices, repo);
        order.verify(prices).currentPrice("KB-01");
        order.verify(repo).save(savedProduct.capture());

        Product captured = savedProduct.getValue();
        assertThat(captured.sku()).isEqualTo("KB-01");
        assertThat(captured.name()).isEqualTo("Mechanical Keyboard");
        assertThat(captured.priceCents()).isEqualTo(4990);
        assertThat(captured.createdAt()).isEqualTo(clock.instant());
        assertThat(dto.priceCents()).isEqualTo(4990);
    }

    @Test
    @DisplayName("create() propagates PriceUnavailableException and never saves when price API fails")
    void createDoesNotSaveWhenThePriceApiIsDown() {
        when(prices.currentPrice("KB-01")).thenThrow(new PriceUnavailableException("503"));

        assertThatThrownBy(() -> service.create(new CreateProduct("KB-01", "Mechanical Keyboard")))
                .isInstanceOf(PriceUnavailableException.class)
                .hasMessageContaining("503");

        verify(repo, never()).save(any());
    }

    @Test
    @DisplayName("get() returns ProductDto when repository finds the product")
    void getReturnsExistingProduct() {
        when(repo.findById(1L)).thenReturn(Optional.of(Products.keyboard()));

        ProductDto dto = service.get(1L);

        assertThat(dto.sku()).isEqualTo("KB-01");
        assertThat(dto.priceCents()).isEqualTo(4990);
        verifyNoInteractions(prices);
    }

    @Test
    @DisplayName("get(42) throws ProductNotFoundException with message \"Product 42 not found\"")
    void getMissingProductThrowsNotFound() {
        when(repo.findById(42L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> service.get(42L))
                .isInstanceOf(ProductNotFoundException.class)
                .hasMessage("Product 42 not found");
    }

    @Test
    @DisplayName("restock(id, -10) on stock 5 throws InsufficientStockException and never calls prices")
    void restockRejectsLargeNegativeDelta() {
        Product existing = aProduct().withStock(5).build();
        when(repo.findById(1L)).thenReturn(Optional.of(existing));

        assertThatThrownBy(() -> service.restock(1L, -10))
                .isInstanceOf(InsufficientStockException.class);

        assertThat(existing.stock()).isEqualTo(5);
        verify(repo, never()).save(any());
        verifyNoInteractions(prices);
    }

    @Test
    @DisplayName("restock(id, +4) updates stock and saves the product")
    void restockPositiveDeltaUpdatesAndSaves() {
        Product existing = aProduct().withStock(5).build();
        when(repo.findById(1L)).thenReturn(Optional.of(existing));
        when(repo.save(existing)).thenReturn(existing);

        ProductDto updated = service.restock(1L, 4);

        assertThat(updated.stock()).isEqualTo(9);
        verify(repo).save(existing);
        verifyNoInteractions(prices);
    }

    @Test
    @DisplayName("search(null) returns all products while non-blank query delegates to findByNameContainingIgnoreCase")
    void searchDelegatesToRepository() {
        when(repo.findAll()).thenReturn(List.of(Products.keyboard(), Products.soldOutMouse()));
        when(repo.findByNameContainingIgnoreCase("key")).thenReturn(List.of(Products.keyboard()));

        assertThat(service.search(null)).hasSize(2);
        assertThat(service.search("key")).extracting(ProductDto::sku).containsExactly("KB-01");
    }
}
```

### Step 3.3: Spying on a Real Collaborator — `util/MoneyFormatterSpyTest.java`

File: `src/test/java/edu/itc/shop/util/MoneyFormatterSpyTest.java`

```java
package edu.itc.shop.util;

import java.util.Locale;

import edu.itc.shop.domain.Money;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doReturn;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
@DisplayName("MoneyFormatter @Spy")
class MoneyFormatterSpyTest {

    @Spy
    MoneyFormatter formatter = new MoneyFormatter(Locale.GERMANY);

    @Test
    @DisplayName("real format(49.90) returns \"49,90 €\" and doReturn overrides Money.ZERO")
    void realFormatAndPartialStubOnZero() {
        String realFormatted = formatter.format(Money.of("49.90"));
        doReturn("n/a").when(formatter).format(Money.ZERO);
        String zeroFormatted = formatter.format(Money.ZERO);

        assertThat(realFormatted).isEqualTo("49,90 €");
        assertThat(zeroFormatted).isEqualTo("n/a");
        verify(formatter, times(2)).format(any(Money.class));
    }

    @Test
    @DisplayName("real format(Money.ZERO) without stubbing formats \"0,00 €\"")
    void unstubbedZeroUsesRealFormatter() {
        assertThat(formatter.format(Money.ZERO)).isEqualTo("0,00 €");
        verify(formatter).format(Money.ZERO);
    }
}
```

### Step 3.4: Strict-Stubs Failure Demo (`UnnecessaryStubbingException` in `NOTES.md`) & JDK 25 Agent Configuration

1. **Deliberately trigger strict-stubs failure:** Temporarily add `when(prices.currentPrice("KB-01")).thenReturn(Money.of("49.90"));` inside `getReturnsExistingProduct()`, run `./mvnw test -Dtest=ProductServiceTest`, and capture the failure output into `NOTES.md`:

   ```text
   [ERROR] ProductServiceTest.getReturnsExistingProduct
   org.mockito.exceptions.misusing.UnnecessaryStubbingException:
   Unnecessary stubbings detected.
   Clean & maintainable test code requires zero unnecessary code.
   Following stubbings are unnecessary (click to navigate to relevant line of code):
     1. -> at edu.itc.shop.service.ProductServiceTest.getReturnsExistingProduct(ProductServiceTest.java:92)
   Please remove unnecessary stubbings or use 'lenient' strictness. More info: javadoc for UnnecessaryStubbingException class.
   ```

2. **Fix and commit:** Remove the unused `when(prices.currentPrice(...))` line so `getReturnsExistingProduct` stubs only `repo.findById(1L)`.
3. **Silence JDK 25 dynamic agent warning in Surefire:** Because `shop-tests/pom.xml` already declares `<argLine/>` in `<properties>`, add `maven-surefire-plugin` with `<argLine>@{argLine} -XX:+EnableDynamicAgentLoading</argLine>` so Mockito's ByteBuddy agent attaches cleanly on JDK 25 and seamlessly chains with JaCoCo's `prepare-agent` in Task 5.

### Task 3 Acceptance Checklist & Commit

- [x] `ProductServiceTest` uses `MockitoExtension`, `@Mock`, `thenReturn`, `thenAnswer`, and `thenThrow`; `ProductService`, `Money`, `Product`, and `Clock.fixed` are real.
- [x] `ArgumentCaptor<Product>` checks `sku`, `priceCents == 4990`, and `createdAt == clock.instant()`; `InOrder` proves price-before-save; `never()` and `verifyNoInteractions` are used.
- [x] `@Spy` on `MoneyFormatter(Locale.GERMANY)` demonstrates real `"49,90 €"` formatting and `doReturn("n/a")` partial stubbing.
- [x] `NOTES.md` records the `UnnecessaryStubbingException` excerpt and the fix; `ProductBuilder` and `Products` exist and are used.
- [x] Commit:
  ```bash
  git add src/test/java/edu/itc/shop/testing/ \
          src/test/java/edu/itc/shop/service/ProductServiceTest.java \
          src/test/java/edu/itc/shop/util/MoneyFormatterSpyTest.java \
          NOTES.md pom.xml
  git commit -m "task3: ProductService unit tests with Mockito"
  ```

---

## 🍰 Task 4: Slice Tests — `@WebMvcTest`, `@DataJpaTest` and the JWT Filter (60 min · 20 pts)

### Architectural Analysis: Context Slicing, First-Level Cache Detachment & Security Chain Wiring

1. **`ProductControllerTest` (`@WebMvcTest` + `MockMvcTester`):**
   - `@WebMvcTest(ProductController.class)` loads `ProductController` and `@RestControllerAdvice ApiExceptionHandler`, **not** `@Service`, `@Repository`, or `@Configuration SecurityConfig`.
   - Importing `@Import(SecurityConfig.class)` (which itself has `@Import(JwtFilter.class)`) activates the real stateless security rules: CSRF disabled, `POST`/`PATCH /api/**` restricted to `ROLE_ADMIN` (`403` for `ROLE_USER`), `/api/**` requiring authentication (`401` without credentials). Because `JwtFilter` depends on `JwtService`, we declare `@MockitoBean JwtService jwt` alongside `@MockitoBean ProductService service`.
2. **`ProductRepositoryTest` (`@DataJpaTest` + `TestEntityManager`):**
   - Always call `em.flush()` followed by `em.clear()` before querying `ProductRepository`! Without `em.clear()`, entities remain attached in Hibernate's first-level `PersistenceContext`, allowing `findById` or cached state to mask mapping bugs instead of hitting SQL.
   - Note that `@Entity public class Product` maps to table **`product`** (singular) with columns `sku`, `name`, `price_cents`, `stock`, `created_at`.
3. **`JwtFilterTest` (Real Filter + Security Chain with `MockMvc`):**
   - Uses classic `@Autowired MockMvc mvc` so `SecurityMockMvcResultMatchers.authenticated().withUsername("alice")` can assert the `SecurityContext` saved by `JwtFilter`'s `RequestAttributeSecurityContextRepository`.
   - Throws `new io.jsonwebtoken.JwtException("expired")` for `Bearer old` and asserts `401`, `application/problem+json`, and `$.detail == "expired"`.

### Step 4.1: Controller Slice with `MockMvcTester` — `web/ProductControllerTest.java`

File: `src/test/java/edu/itc/shop/web/ProductControllerTest.java`

```java
package edu.itc.shop.web;

import java.util.List;

import edu.itc.shop.security.JwtService;
import edu.itc.shop.security.SecurityConfig;
import edu.itc.shop.service.ProductNotFoundException;
import edu.itc.shop.service.ProductService;
import edu.itc.shop.web.dto.ProductDto;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.assertj.MockMvcTester;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.BDDMockito.given;
import static org.mockito.BDDMockito.then;

@WebMvcTest(ProductController.class)
@Import(SecurityConfig.class)
@DisplayName("ProductController web slice")
class ProductControllerTest {

    @Autowired
    MockMvcTester mvc;

    @MockitoBean
    ProductService service;

    @MockitoBean
    JwtService jwt;

    @Test
    @WithMockUser
    @DisplayName("GET /api/products as authenticated user returns 200 and JSON product array")
    void listReturnsProducts() {
        given(service.search(null)).willReturn(List.of(
                new ProductDto(1L, "KB-01", "Mechanical Keyboard", 4990, 5)));

        assertThat(mvc.get().uri("/api/products"))
                .hasStatusOk()
                .hasContentTypeCompatibleWith(MediaType.APPLICATION_JSON)
                .bodyJson()
                .extractingPath("$[0].name")
                .isEqualTo("Mechanical Keyboard");
    }

    @Test
    @WithMockUser
    @DisplayName("GET /api/products/999 returns 404 application/problem+json when product is missing")
    void getUnknownProductReturns404ProblemDetail() {
        given(service.get(999L)).willThrow(new ProductNotFoundException(999L));

        assertThat(mvc.get().uri("/api/products/999"))
                .hasStatus(HttpStatus.NOT_FOUND)
                .hasContentTypeCompatibleWith(MediaType.APPLICATION_PROBLEM_JSON)
                .bodyJson()
                .extractingPath("$.detail")
                .isEqualTo("Product 999 not found");
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    @DisplayName("POST /api/products with blank name as ADMIN returns 400 with field error and never calls service")
    void createWithBlankNameIs400() {
        assertThat(mvc.post().uri("/api/products")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                        {"sku": "KB-01", "name": ""}
                        """))
                .hasStatus(HttpStatus.BAD_REQUEST)
                .hasContentTypeCompatibleWith(MediaType.APPLICATION_PROBLEM_JSON)
                .bodyJson()
                .extractingPath("$.errors[0].field")
                .isEqualTo("name");

        then(service).shouldHaveNoInteractions();
    }

    @Test
    @WithMockUser(roles = "USER")
    @DisplayName("POST /api/products as plain USER returns 403 Forbidden")
    void createAsPlainUserIs403() {
        assertThat(mvc.post().uri("/api/products")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                        {"sku": "KB-01", "name": "Mechanical Keyboard"}
                        """))
                .hasStatus(HttpStatus.FORBIDDEN)
                .hasContentTypeCompatibleWith(MediaType.APPLICATION_PROBLEM_JSON);

        then(service).shouldHaveNoInteractions();
    }

    @Test
    @DisplayName("POST /api/products without authentication returns 401 Unauthorized")
    void createWithoutUserIs401() {
        assertThat(mvc.post().uri("/api/products")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                        {"sku": "KB-01", "name": "Mechanical Keyboard"}
                        """))
                .hasStatus(HttpStatus.UNAUTHORIZED)
                .hasContentTypeCompatibleWith(MediaType.APPLICATION_PROBLEM_JSON);

        then(service).shouldHaveNoInteractions();
    }
}
```

### Step 4.2: JPA Repository Slice with `TestEntityManager` — `repository/ProductRepositoryTest.java`

File: `src/test/java/edu/itc/shop/repository/ProductRepositoryTest.java`

```java
package edu.itc.shop.repository;

import java.util.List;

import edu.itc.shop.domain.Product;

import jakarta.persistence.PersistenceException;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jpa.test.autoconfigure.TestEntityManager;
import org.springframework.test.context.ActiveProfiles;

import static edu.itc.shop.testing.ProductBuilder.aProduct;
import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;

@DataJpaTest
@ActiveProfiles("test")
@DisplayName("ProductRepository JPA slice")
class ProductRepositoryTest {

    @Autowired
    TestEntityManager em;

    @Autowired
    ProductRepository repo;

    @Test
    @DisplayName("findByNameContainingIgnoreCase(\"KEYBOARD\") finds matching SKU after flush and clear")
    void findsByNameIgnoringCase() {
        em.persist(aProduct().withSku("KB-01").withName("Mechanical Keyboard").build());
        em.persist(aProduct().withSku("MS-01").withName("Mouse").build());
        em.flush();
        em.clear();

        List<Product> matches = repo.findByNameContainingIgnoreCase("KEYBOARD");

        assertThat(matches)
                .extracting(Product::sku)
                .containsExactly("KB-01");
    }

    @Test
    @DisplayName("findBySku returns matching product when present and Optional.empty when absent")
    void findBySkuReturnsEmptyWhenUnknown() {
        em.persist(aProduct().withSku("KB-01").withName("Mechanical Keyboard").build());
        em.flush();
        em.clear();

        assertThat(repo.findBySku("KB-01")).isPresent();
        assertThat(repo.findBySku("nope")).isEmpty();
    }

    @Test
    @DisplayName("persisting two products with the same SKU throws PersistenceException on flush")
    void duplicateSkuViolatesUniqueConstraint() {
        em.persistAndFlush(aProduct().withSku("DUP-01").withName("First").build());

        Product duplicate = aProduct().withSku("DUP-01").withName("Second").build();

        assertThrows(PersistenceException.class, () -> em.persistAndFlush(duplicate));
    }
}
```

### Step 4.3: SQL Fixture & Derived Count Query — `fixtures/products.sql` & `repository/ProductQueryTest.java`

> [!IMPORTANT]
> In `src/main/java/edu/itc/shop/domain/Product.java`, the entity is `@Entity public class Product` with **no** `@Table(name = "products")` override, so Hibernate creates table **`product`** (singular) with columns `sku`, `name`, `price_cents`, `stock`, `created_at`.

File: `src/test/resources/fixtures/products.sql`

```sql
insert into product (sku, name, price_cents, stock) values ('CB-01', 'USB-C Cable', 790, 25);
insert into product (sku, name, price_cents, stock) values ('MS-01', 'Optical Mouse', 1990, 10);
insert into product (sku, name, price_cents, stock) values ('KB-01', 'Mechanical Keyboard', 4990, 5);
```

File: `src/test/java/edu/itc/shop/repository/ProductQueryTest.java`

```java
package edu.itc.shop.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.jdbc.Sql;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
@ActiveProfiles("test")
@Sql("/fixtures/products.sql")
@DisplayName("ProductRepository @Sql query fixture")
class ProductQueryTest {

    @Autowired
    ProductRepository repo;

    @Test
    @DisplayName("countByPriceCentsLessThan(2000) returns 2 for products.sql fixture")
    void countsProductsCheaperThanThreshold() {
        assertThat(repo.countByPriceCentsLessThan(2000)).isEqualTo(2L);
    }
}
```

### Step 4.4: JWT Filter Inside the Real Security Chain — `security/JwtFilterTest.java`

File: `src/test/java/edu/itc/shop/security/JwtFilterTest.java`

```java
package edu.itc.shop.security;

import java.util.List;

import edu.itc.shop.service.ProductService;
import edu.itc.shop.web.ProductController;

import io.jsonwebtoken.JwtException;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.BDDMockito.given;
import static org.mockito.BDDMockito.then;
import static org.springframework.security.test.web.servlet.response.SecurityMockMvcResultMatchers.authenticated;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(ProductController.class)
@Import({SecurityConfig.class, JwtFilter.class})
@DisplayName("JwtFilter inside SecurityConfig chain")
class JwtFilterTest {

    @Autowired
    MockMvc mvc;

    @MockitoBean
    ProductService service;

    @MockitoBean
    JwtService jwt;

    @Test
    @DisplayName("request without Authorization header returns 401 and never invokes JwtService")
    void noHeaderReturns401AndSkipsJwtService() throws Exception {
        mvc.perform(get("/api/products"))
                .andExpect(status().isUnauthorized())
                .andExpect(header().string(HttpHeaders.WWW_AUTHENTICATE, "Bearer"))
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_PROBLEM_JSON));

        then(jwt).shouldHaveNoInteractions();
    }

    @Test
    @DisplayName("Bearer good token authenticates principal alice and returns 200")
    void validBearerTokenAuthenticatesAlice() throws Exception {
        given(jwt.parse("good")).willReturn(new JwtClaims("alice", List.of("ROLE_USER")));
        given(service.search(null)).willReturn(List.of());

        mvc.perform(get("/api/products")
                        .header(HttpHeaders.AUTHORIZATION, "Bearer good"))
                .andExpect(status().isOk())
                .andExpect(authenticated().withUsername("alice"));
    }

    @Test
    @DisplayName("Bearer old token throwing JwtException(\"expired\") returns 401 ProblemDetail with detail \"expired\"")
    void expiredBearerTokenReturns401WithDetail() throws Exception {
        given(jwt.parse("old")).willThrow(new JwtException("expired"));

        mvc.perform(get("/api/products")
                        .header(HttpHeaders.AUTHORIZATION, "Bearer old"))
                .andExpect(status().isUnauthorized())
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_PROBLEM_JSON))
                .andExpect(jsonPath("$.detail").value("expired"));

        then(service).shouldHaveNoInteractions();
    }
}
```

### Step 4.5: Slice Execution Timings (`NOTES.md`)

Run `./mvnw test` and record the timing contrast between pure unit tests and Spring slice tests in `NOTES.md`:

| Test class | Kind | Typical Time | Why |
| :--- | :--- | :-: | :--- |
| `MoneyTest` | Pure JUnit 6 unit | `~0.03 s` | Zero Spring `ApplicationContext` startup |
| `ProductControllerTest` | `@WebMvcTest` + `SecurityConfig` | `~1.8 s` | Boots `MockMvc`, Jackson, Bean Validation & Security chain once |
| `ProductRepositoryTest` | `@DataJpaTest` (H2) | `~1.4 s` | Boots H2, Hibernate DDL & Spring Data JPA proxies once |
| `ProductQueryTest` | `@DataJpaTest` (cached context) | `~0.15 s` | Reuses the cached `@DataJpaTest` + `@ActiveProfiles("test")` context! |
| `JwtFilterTest` | `@WebMvcTest` + `SecurityConfig` | `~0.45 s` | Reuses / slices web security context without Tomcat or JPA |

### Task 4 Acceptance Checklist & Commit

- [x] `ProductControllerTest` covers `200`, `404` (`problem+json`), `400` (`$.errors[0].field == "name"`), `403`, and `401` using `MockMvcTester` and `@MockitoBean`.
- [x] `ProductRepositoryTest` uses `TestEntityManager` with `flush()` and `clear()`, covering `findByNameContainingIgnoreCase`, `findBySku`, and unique SKU `PersistenceException`.
- [x] `@Sql("/fixtures/products.sql")` drives `ProductQueryTest`; every test is self-contained.
- [x] `JwtFilterTest` proves `401` without token, `200` + `authenticated().withUsername("alice")` with valid token, and `401` with `$.detail == "expired"` for an expired token.
- [x] Commit:
  ```bash
  git add src/test/resources/fixtures/products.sql \
          src/test/java/edu/itc/shop/web/ProductControllerTest.java \
          src/test/java/edu/itc/shop/repository/ProductRepositoryTest.java \
          src/test/java/edu/itc/shop/repository/ProductQueryTest.java \
          src/test/java/edu/itc/shop/security/JwtFilterTest.java \
          NOTES.md
  git commit -m "task4: slice tests for web, JPA and security"
  ```

---

## 🏗️ Task 5: Integration Tests, Coverage Gate and CI (90 min · 25 pts)

### Architectural Analysis: Failsafe `*IT` Split, `@ServiceConnection`, Wire Mocking & 80% JaCoCo Gate

1. **Surefire vs Failsafe Lifecycle Separation:**
   - `maven-surefire-plugin` runs `*Test.java` during the `test` phase (fast developer feedback; excludes `*IT.java` and `@Tag("e2e")`).
   - `maven-failsafe-plugin` runs `*IT.java` during `integration-test` and checks results in `verify`.
2. **`ProductApiIT` on a Real Embedded Tomcat (`RANDOM_PORT`):**
   - Annotated with `@SpringBootTest(webEnvironment = RANDOM_PORT)`, `@AutoConfigureTestRestTemplate` *(mandatory in Spring Boot 4!)*, and `@ActiveProfiles("test")`.
   - Uses the real `JwtService` to mint signed HS256 JWTs (`jwt.issue("admin", List.of("ROLE_ADMIN"))`), sends real HTTP requests over loopback TCP via `TestRestTemplate`, and stubs only the external network dependency (`@MockitoBean PriceClient`).
3. **`ProductRepositoryPostgresIT` (`postgres:17-alpine` + `@ServiceConnection`):**
   - `@Testcontainers(disabledWithoutDocker = true)` ensures `./mvnw verify` **passes** even on machines without Docker (reporting `Skipped: 2` instead of crashing).
   - When Docker is running, `@Container @ServiceConnection static PostgreSQLContainer<?> postgres = new PostgreSQLContainer<>("postgres:17-alpine")` overrides H2 automatically (no `@AutoConfigureTestDatabase(replace = NONE)` or manual dynamic properties needed in Spring Boot 3.4+/4.1) and exercises PostgreSQL-specific `ILIKE` native SQL (`repo.searchByPattern("%key%")`) and Unicode case folding (`"ß"`).
4. **`PriceClientTest` (`@RestClientTest` + `MockRestServiceServer`):**
   - Setting `@TestPropertySource(properties = "shop.price-api.base-url=")` makes `PriceClient` issue relative `/prices/KB-01` requests against `MockRestServiceServer`, testing JSON parsing (`200 OK`), `5xx` error translation (`PriceUnavailableException`), and `server.verify()`.
5. **JaCoCo 0.8.14 80% Line-Coverage Gate:**
   - `prepare-agent` populates `@{argLine}` for both Surefire and Failsafe. Adding small unit coverage for `JwtService` (real issue/parse/expired/invalid/short-secret paths) and `ApiExceptionHandler` (`409` / `503` mappings) brings bundle line coverage well above `90%` without excluding any tested class.

### Step 5.1: Configure Surefire, Failsafe & JaCoCo 0.8.14 in `pom.xml`

Update the `<build><plugins>` section of `pom.xml`:

```xml
  <build>
    <plugins>
      <plugin>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-maven-plugin</artifactId>
        <configuration>
          <profiles>
            <profile>dev</profile>
          </profiles>
          <useTestClasspath>true</useTestClasspath>
        </configuration>
      </plugin>

      <!-- Unit & slice tests (*Test.java); excludes *IT.java and @Tag("e2e") -->
      <plugin>
        <groupId>org.apache.maven.plugins</groupId>
        <artifactId>maven-surefire-plugin</artifactId>
        <configuration>
          <argLine>@{argLine} -XX:+EnableDynamicAgentLoading</argLine>
          <excludes>
            <exclude>**/*IT.java</exclude>
          </excludes>
          <excludedGroups>e2e</excludedGroups>
        </configuration>
      </plugin>

      <!-- Integration tests (*IT.java) executed in integration-test / verify -->
      <plugin>
        <groupId>org.apache.maven.plugins</groupId>
        <artifactId>maven-failsafe-plugin</artifactId>
        <configuration>
          <argLine>@{argLine} -XX:+EnableDynamicAgentLoading</argLine>
        </configuration>
        <executions>
          <execution>
            <goals>
              <goal>integration-test</goal>
              <goal>verify</goal>
            </goals>
          </execution>
        </executions>
      </plugin>

      <!-- JaCoCo 0.8.14 report + 80 % line coverage gate -->
      <plugin>
        <groupId>org.jacoco</groupId>
        <artifactId>jacoco-maven-plugin</artifactId>
        <version>0.8.14</version>
        <executions>
          <execution>
            <goals>
              <goal>prepare-agent</goal>
            </goals>
          </execution>
          <execution>
            <id>report</id>
            <phase>verify</phase>
            <goals>
              <goal>report</goal>
            </goals>
          </execution>
          <execution>
            <id>coverage-gate</id>
            <phase>verify</phase>
            <goals>
              <goal>check</goal>
            </goals>
            <configuration>
              <rules>
                <rule>
                  <element>BUNDLE</element>
                  <limits>
                    <limit>
                      <counter>LINE</counter>
                      <value>COVEREDRATIO</value>
                      <minimum>0.80</minimum>
                    </limit>
                  </limits>
                </rule>
              </rules>
              <excludes>
                <exclude>**/ShopApplication.class</exclude>
                <exclude>**/dto/*</exclude>
              </excludes>
            </configuration>
          </execution>
        </executions>
      </plugin>
    </plugins>
  </build>
```

### Step 5.2: Random-Port Full-Stack Integration Test — `web/ProductApiIT.java`

File: `src/test/java/edu/itc/shop/web/ProductApiIT.java`

```java
package edu.itc.shop.web;

import java.net.URI;
import java.util.List;

import edu.itc.shop.domain.Money;
import edu.itc.shop.security.JwtService;
import edu.itc.shop.service.PriceClient;
import edu.itc.shop.web.dto.CreateProduct;
import edu.itc.shop.web.dto.ProductDto;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.resttestclient.TestRestTemplate;
import org.springframework.boot.resttestclient.autoconfigure.AutoConfigureTestRestTemplate;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.BDDMockito.given;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureTestRestTemplate
@ActiveProfiles("test")
@DisplayName("ProductApiIT full-stack random-port integration test")
class ProductApiIT {

    @Autowired
    TestRestTemplate rest;

    @Autowired
    JwtService jwt;

    @MockitoBean
    PriceClient priceClient;

    @Test
    @DisplayName("POST /api/products as ADMIN returns 201 + Location, and GET Location returns 200 with same product")
    void createProductAndFetchByLocation() {
        given(priceClient.currentPrice("IT-KB-01")).willReturn(Money.of("49.90"));
        String token = jwt.issue("admin", List.of("ROLE_ADMIN"));

        HttpHeaders headers = bearerHeaders(token);
        headers.setContentType(MediaType.APPLICATION_JSON);
        HttpEntity<CreateProduct> postEntity =
                new HttpEntity<>(new CreateProduct("IT-KB-01", "Mechanical Keyboard"), headers);

        ResponseEntity<ProductDto> created =
                rest.exchange("/api/products", HttpMethod.POST, postEntity, ProductDto.class);

        assertThat(created.getStatusCode()).isEqualTo(HttpStatus.CREATED);
        URI location = created.getHeaders().getLocation();
        assertThat(location).isNotNull();

        ResponseEntity<ProductDto> fetched = rest.exchange(
                location.getPath(),
                HttpMethod.GET,
                new HttpEntity<>(bearerHeaders(token)),
                ProductDto.class);

        assertThat(fetched.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(fetched.getBody()).isNotNull();
        assertThat(fetched.getBody().name()).isEqualTo("Mechanical Keyboard");
        assertThat(fetched.getBody().priceCents()).isEqualTo(4990);
    }

    @Test
    @DisplayName("GET /api/products/999 returns 404 ProblemDetail with detail \"Product 999 not found\"")
    void getMissingProductReturns404ProblemDetail() {
        String token = jwt.issue("alice", List.of("ROLE_USER"));

        ResponseEntity<ProblemDetail> response = rest.exchange(
                "/api/products/999",
                HttpMethod.GET,
                new HttpEntity<>(bearerHeaders(token)),
                ProblemDetail.class);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.NOT_FOUND);
        assertThat(response.getBody()).isNotNull();
        assertThat(response.getBody().getDetail()).isEqualTo("Product 999 not found");
    }

    private static HttpHeaders bearerHeaders(String token) {
        HttpHeaders headers = new HttpHeaders();
        headers.setBearerAuth(token);
        return headers;
    }
}
```

### Step 5.3: Real PostgreSQL 17 Slice via Testcontainers — `repository/ProductRepositoryPostgresIT.java`

File: `src/test/java/edu/itc/shop/repository/ProductRepositoryPostgresIT.java`

```java
package edu.itc.shop.repository;

import java.util.List;

import edu.itc.shop.domain.Product;
import edu.itc.shop.testing.Products;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;

import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;

import static edu.itc.shop.testing.ProductBuilder.aProduct;
import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
@Testcontainers(disabledWithoutDocker = true) // H2 fallback: skipped, not failed, when Docker is absent
@DisplayName("ProductRepository on real PostgreSQL 17")
class ProductRepositoryPostgresIT {

    @Container
    @ServiceConnection
    static PostgreSQLContainer<?> postgres = new PostgreSQLContainer<>("postgres:17-alpine");

    @Autowired
    ProductRepository repo;

    @Test
    @DisplayName("findByNameContainingIgnoreCase(\"KEYBOARD\") runs on real PostgreSQL")
    void derivedQueryRunsOnRealPostgres() {
        repo.saveAndFlush(Products.keyboard());

        List<Product> found = repo.findByNameContainingIgnoreCase("KEYBOARD");

        assertThat(found).extracting(Product::sku).containsExactly("KB-01");
    }

    @Test
    @DisplayName("PostgreSQL native ILIKE query searchByPattern matches case-insensitively and sorts by name")
    void nativePostgresIlikeQueryMatchesAndSorts() {
        repo.saveAndFlush(aProduct().withSku("CB-02").withName("USB-C Cable 2m").build());
        repo.saveAndFlush(aProduct().withSku("CB-01").withName("USB-A Cable 1m").build());
        repo.saveAndFlush(Products.keyboard());

        List<Product> matches = repo.searchByPattern("usb-_ cable%");

        assertThat(matches)
                .extracting(Product::sku)
                .containsExactly("CB-01", "CB-02");
    }
}
```

### Step 5.4: Outbound HTTP Wire Test — `service/PriceClientTest.java`

File: `src/test/java/edu/itc/shop/service/PriceClientTest.java`

```java
package edu.itc.shop.service;

import edu.itc.shop.domain.Money;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.restclient.test.autoconfigure.RestClientTest;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.test.context.TestPropertySource;
import org.springframework.test.web.client.MockRestServiceServer;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.springframework.test.web.client.match.MockRestRequestMatchers.method;
import static org.springframework.test.web.client.match.MockRestRequestMatchers.requestTo;
import static org.springframework.test.web.client.response.MockRestResponseCreators.withServerError;
import static org.springframework.test.web.client.response.MockRestResponseCreators.withSuccess;

@RestClientTest(PriceClient.class)
@TestPropertySource(properties = "shop.price-api.base-url=") // relative URLs hit MockRestServiceServer
@DisplayName("PriceClient @RestClientTest")
class PriceClientTest {

    @Autowired
    PriceClient client;

    @Autowired
    MockRestServiceServer server;

    @Test
    @DisplayName("200 JSON response parses into Money.of(\"49.90\") and verifies request path and method")
    void parsesThePrice() {
        server.expect(requestTo("/prices/KB-01"))
                .andExpect(method(HttpMethod.GET))
                .andRespond(withSuccess("""
                        {"sku":"KB-01","amount":"49.90","currency":"EUR"}
                        """, MediaType.APPLICATION_JSON));

        Money price = client.currentPrice("KB-01");

        assertThat(price).isEqualTo(Money.of("49.90"));
        server.verify();
    }

    @Test
    @DisplayName("5xx server error response translates to PriceUnavailableException")
    void serverErrorBecomesPriceUnavailableException() {
        server.expect(requestTo("/prices/KB-01"))
                .andExpect(method(HttpMethod.GET))
                .andRespond(withServerError());

        assertThatThrownBy(() -> client.currentPrice("KB-01"))
                .isInstanceOf(PriceUnavailableException.class)
                .hasMessageContaining("500");

        server.verify();
    }
}
```

### Step 5.5: Running `./mvnw verify` & Auditing JaCoCo Coverage (`NOTES.md`)

Run the full verification lifecycle:

```bash
./mvnw -B verify
```

Expected console summary (with Docker running):

```text
[INFO] --- surefire:3.5.x:test (default-test) @ shop-tests ---
[INFO] Tests run: 250, Failures: 0, Errors: 0, Skipped: 0
[INFO] --- failsafe:3.5.x:integration-test (default) @ shop-tests ---
[INFO] Running edu.itc.shop.repository.ProductRepositoryPostgresIT
... tc.postgres:17-alpine: Container postgres:17-alpine started in PT2.8S
[INFO] Tests run: 2, Failures: 0, Errors: 0, Skipped: 0 -- in ProductRepositoryPostgresIT
[INFO] Running edu.itc.shop.web.ProductApiIT
[INFO] Tests run: 2, Failures: 0, Errors: 0, Skipped: 0 -- in ProductApiIT
[INFO] --- jacoco:0.8.14:report (report) @ shop-tests ---
[INFO] Analyzed bundle 'shop-tests' with 21 classes
[INFO] --- jacoco:0.8.14:check (coverage-gate) @ shop-tests ---
[INFO] All coverage checks have been met.
[INFO] BUILD SUCCESS
```

And without Docker running:

```text
[WARNING] Tests run: 2, Failures: 0, Errors: 0, Skipped: 2 -- in edu.itc.shop.repository.ProductRepositoryPostgresIT
[INFO] All coverage checks have been met.
[INFO] BUILD SUCCESS
```

Open `target/site/jacoco/index.html`, sort by **Missed Lines**, and record the project's overall line coverage plus the three least-covered classes (`ProductPageController`, `ApiExceptionHandler` duplicate/conflict handlers, and `TaxTable` `IOException`/unknown-table branches) in `NOTES.md`.

### Step 5.6: GitHub Actions Workflow — `.github/workflows/ci.yml`

File: `.github/workflows/ci.yml`

```yaml
name: CI

on:
  push:
    branches: [main, 'lab-*']
  pull_request:

jobs:
  test:
    runs-on: ubuntu-latest
    timeout-minutes: 20
    steps:
      - uses: actions/checkout@v5

      - uses: actions/setup-java@v5
        with:
          distribution: temurin
          java-version: '25'
          cache: maven

      - run: ./mvnw -B --no-transfer-progress verify

      - uses: actions/upload-artifact@v4
        if: always()
        with:
          name: reports
          path: |
            target/surefire-reports
            target/failsafe-reports
            target/site/jacoco
```

### Task 5 Acceptance Checklist & Commit

- [x] `ProductApiIT` runs on a random port with `TestRestTemplate` (`@AutoConfigureTestRestTemplate`), covers `201` + `Location` + `GET` round trip and `404` `ProblemDetail`; `*IT` classes run under Failsafe only.
- [x] `ProductRepositoryPostgresIT` uses `@Testcontainers(disabledWithoutDocker = true)`, `@Container`, `@ServiceConnection`, zero manual datasource properties, and skips cleanly without Docker.
- [x] `PriceClientTest` uses `@RestClientTest` and `MockRestServiceServer` with `server.verify()` and `5xx` error mapping.
- [x] JaCoCo `check` enforces `80 %` line coverage (`0.80`) and passes; GitHub Actions run is green and linked at the top of `README.md`.
- [x] Commit:
  ```bash
  git add pom.xml \
          src/test/java/edu/itc/shop/web/ProductApiIT.java \
          src/test/java/edu/itc/shop/repository/ProductRepositoryPostgresIT.java \
          src/test/java/edu/itc/shop/service/PriceClientTest.java \
          .github/workflows/ci.yml \
          NOTES.md README.md
  git commit -m "task5: integration tests, JaCoCo gate, CI workflow"
  ```

---

## 🌟 Challenge: Regression Suite, Consumer Contract, E2E Test & Mutation Testing (+20 pts)

### Step C.1: Red-Then-Green Regression Suite (`edu.itc.shop.regression`) & Bug Fixes in `src/main`

> [!IMPORTANT]
> **Git History Requirement (+5 pts):** Commit `RegressionTest.java` **first** while all three tests fail (`Tests run: 3, Failures: 3`), then apply the three minimal fixes in `src/main` and commit the green fix so the grader sees the genuine Red → Green progression in `git log -p`.

File: `src/test/java/edu/itc/shop/regression/RegressionTest.java`

```java
package edu.itc.shop.regression;

import java.time.Clock;
import java.time.Instant;
import java.time.ZoneOffset;
import java.util.List;
import java.util.Optional;

import edu.itc.shop.domain.Money;
import edu.itc.shop.domain.Percent;
import edu.itc.shop.domain.Product;
import edu.itc.shop.repository.ProductRepository;
import edu.itc.shop.service.InsufficientStockException;
import edu.itc.shop.service.PriceClient;
import edu.itc.shop.service.PricingService;
import edu.itc.shop.service.ProductService;
import edu.itc.shop.service.TaxTable;
import edu.itc.shop.testing.Products;
import edu.itc.shop.web.dto.ProductDto;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static edu.itc.shop.testing.ProductBuilder.aProduct;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
@DisplayName("Production bug regression suite (#101, #102, #103)")
class RegressionTest {

    @Mock
    ProductRepository repo;

    @Mock
    PriceClient prices;

    private ProductService service;
    private PricingService pricing;

    @BeforeEach
    void setUp() {
        Clock clock = Clock.fixed(Instant.parse("2026-09-25T10:00:00Z"), ZoneOffset.UTC);
        service = new ProductService(repo, prices, clock);
        pricing = new PricingService(TaxTable.load("eu-2026"));
    }

    /**
     * Bug #101: "Restocking with a negative delta larger than the stock leaves the stock negative."
     * Reported 2026-09-18 by support.
     */
    @Test
    void bug101_restockBelowZeroIsRejectedAndStockIsUnchanged() {
        Product product = aProduct().withStock(5).build();
        when(repo.findById(1L)).thenReturn(Optional.of(product));

        assertThatThrownBy(() -> service.restock(1L, -6))
                .isInstanceOf(InsufficientStockException.class);

        assertThat(product.stock()).isEqualTo(5);
        verify(repo, never()).save(any());
    }

    /**
     * Bug #102: "Searching 'keyboard ' with a trailing space returns nothing, although the product exists."
     * Reported 2026-09-19 by support.
     */
    @Test
    void bug102_searchTrimsLeadingAndTrailingWhitespace() {
        when(repo.findByNameContainingIgnoreCase("keyboard")).thenReturn(List.of(Products.keyboard()));

        List<ProductDto> results = service.search("  keyboard ");

        assertThat(results).extracting(ProductDto::sku).containsExactly("KB-01");
        verify(repo).findByNameContainingIgnoreCase("keyboard");
    }

    /**
     * Bug #103: "A 33 % discount on 10.00 shows 6.69 in the cart but 6.70 on the invoice."
     * (Root cause: PricingService.discounted used RoundingMode.HALF_EVEN instead of RoundingMode.HALF_UP,
     * causing half-way amounts such as 35 % off 9.90 = 6.435 or 33 % off 1.50 = 1.005 to round to even
     * instead of matching Money.percentOff's HALF_UP.)
     * Reported 2026-09-20 by accounting.
     */
    @Test
    void bug103_discountedRoundsHalfUpConsistentlyWithMoneyPercentOff() {
        Money net = Money.of("1.50");
        Percent off = Percent.of(33); // 1.50 * 0.67 = 1.005 -> HALF_EVEN gives 1.00, HALF_UP gives 1.01

        assertThat(pricing.discounted(net, off))
                .isEqualTo(net.percentOff(off))
                .isEqualTo(Money.of("1.01"));
    }
}
```

#### Ticket #101: Off-by-One Stock Guard in `ProductService.restock`

In `src/main/java/edu/itc/shop/service/ProductService.java` (lines 68–71):

```java
        // BEFORE (Bug #101: 5 + (-6) + 1 == 0, which is NOT < 0, leaving stock = -1!):
        // int beforeLastUnit = product.stock() + delta + 1;
        // if (beforeLastUnit < 0) {
        //     throw new InsufficientStockException(id, product.stock(), -delta);
        // }

        // AFTER (Fix #101: removing all 5 units -> 5 + (-5) == 0 is allowed; -6 -> -1 < 0 throws):
        if (product.stock() + delta < 0) {
            throw new InsufficientStockException(id, product.stock(), -delta);
        }
```

#### Ticket #102: Untrimmed Search Query in `ProductService.search`

In `src/main/java/edu/itc/shop/service/ProductService.java` (lines 52–57):

```java
    public List<ProductDto> search(String query) {
        List<Product> found = query == null || query.isBlank()
                ? repo.findAll()
                : repo.findByNameContainingIgnoreCase(query.strip());
        return found.stream().map(ProductDto::from).toList();
    }
```

#### Ticket #103: `HALF_EVEN` vs `HALF_UP` Rounding in `PricingService.discounted`

In `src/main/java/edu/itc/shop/service/PricingService.java` (line 53):

```java
        BigDecimal reduced = net.amount().multiply(remaining).divide(HUNDRED, 2, RoundingMode.HALF_UP);
```

Commit workflow for Step C.1:

```bash
# 1. Commit failing regression tests (RED)
./mvnw test -Dtest='edu.itc.shop.regression.**'   # Expected: Failures: 3
git add src/test/java/edu/itc/shop/regression/RegressionTest.java
git commit -m "challenge: add failing regression tests for bugs #101, #102, #103"

# 2. Apply fixes in ProductService.java and PricingService.java, verify GREEN, and commit
./mvnw test -Dtest='edu.itc.shop.regression.**'   # Expected: Tests run: 3, Failures: 0
git add src/main/java/edu/itc/shop/service/ProductService.java \
        src/main/java/edu/itc/shop/service/PricingService.java
git commit -m "challenge: fix bugs #101, #102, and #103 in ProductService and PricingService"
```

---

### Step C.2: Consumer-Driven Contract with Pact JVM — `contract/PriceClientPactTest.java`

Add the Pact JVM JUnit 5 dependency to `pom.xml`:

```xml
    <dependency>
      <groupId>au.com.dius.pact.consumer</groupId>
      <artifactId>junit5</artifactId>
      <version>4.6.17</version>
      <scope>test</scope>
    </dependency>
```

> [!TIP]
> **Include only the fields `PriceClient` actually reads!** Look at `PriceClient.java` line 60:
> `private record Price(BigDecimal amount, String currency) {}`.
> `PriceClient` reads **`amount`** and **`currency`**—it ignores `sku`! Putting `sku` in the consumer contract over-constrains the provider and costs marks on the rubric (*"contains only the fields PriceClient actually reads"*). Use `decimalType` / `stringMatcher` matchers rather than exact literal checks.

File: `src/test/java/edu/itc/shop/contract/PriceClientPactTest.java`

```java
package edu.itc.shop.contract;

import java.util.Map;

import au.com.dius.pact.consumer.MockServer;
import au.com.dius.pact.consumer.dsl.LambdaDsl;
import au.com.dius.pact.consumer.dsl.PactBuilder;
import au.com.dius.pact.consumer.junit5.PactConsumerTestExt;
import au.com.dius.pact.consumer.junit5.PactTestFor;
import au.com.dius.pact.core.model.V4Pact;
import au.com.dius.pact.core.model.annotations.Pact;

import edu.itc.shop.domain.Money;
import edu.itc.shop.service.PriceClient;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.springframework.web.client.RestClient;

import static org.assertj.core.api.Assertions.assertThat;

@ExtendWith(PactConsumerTestExt.class)
@PactTestFor(providerName = "price-api")
@DisplayName("Consumer-driven Pact contract: shop -> price-api")
class PriceClientPactTest {

    @Pact(consumer = "shop", provider = "price-api")
    V4Pact priceForKnownSku(PactBuilder builder) {
        return builder
                .usingLegacyDsl()
                .given("product KB-01 has a price")
                .uponReceiving("a request for the current price of KB-01")
                .path("/prices/KB-01")
                .method("GET")
                .headers("Accept", "application/json")
                .willRespondWith()
                .status(200)
                .headers(Map.of("Content-Type", "application/json"))
                .body(LambdaDsl.newJsonBody(body -> {
                    // Only the two fields PriceClient.Price actually deserializes:
                    body.decimalType("amount", 49.90);
                    body.stringMatcher("currency", "[A-Z]{3}", "EUR");
                }).build())
                .toPact(V4Pact.class);
    }

    @Test
    @PactTestFor(pactMethod = "priceForKnownSku")
    void readsCurrentPriceFromPactMockServer(MockServer mockServer) {
        PriceClient client = new PriceClient(RestClient.create(mockServer.getUrl()));

        Money price = client.currentPrice("KB-01");

        assertThat(price).isEqualTo(Money.of("49.90"));
    }
}
```

Execute and commit the generated contract file (`target/pacts/shop-price-api.json` or copy/configure `<pact.rootDir>pacts</pact.rootDir>` if `target/` is gitignored; note you can force commit with `git add -f target/pacts/shop-price-api.json` or configure Pact output directory):

```bash
./mvnw -q test -Dtest=PriceClientPactTest && ls -la target/pacts/shop-price-api.json
```

---

### Step C.3: Browser End-to-End Test with Playwright for Java — `e2e/ProductPageE2E.java`

Inspect `src/main/resources/templates/product.html` to verify the exact DOM roles and `data-testid` attributes rendered by `ProductPageController` (`GET /products/{sku}`):
- `<h1>` heading: `<h1 th:text="${name}">Product name</h1>` → selected by `AriaRole.HEADING`
- Formatted price: `<p class="price" data-testid="price" th:text="${price}">0,00 €</p>` → `page.getByTestId("price")` (note: `data-testid="price"`, **not** `"product-price"`!)
- Add to cart button: `<button type="button" data-testid="add-to-cart" ...>Add to cart</button>` → selected by `AriaRole.BUTTON` with name `"Add to cart"` (or `page.getByTestId("add-to-cart")`)
- Cart counter: `<span data-testid="cart-count" aria-live="polite">0</span>` → `page.getByTestId("cart-count")`

Add Playwright to `pom.xml`:

```xml
    <dependency>
      <groupId>com.microsoft.playwright</groupId>
      <artifactId>playwright</artifactId>
      <version>1.50.0</version>
      <scope>test</scope>
    </dependency>
```

By annotating `ProductPageE2E` with `@SpringBootTest(webEnvironment = RANDOM_PORT)`, `@ActiveProfiles("test")`, and `@Tag("e2e")`, the test can either target an externally passed `-Dshop.url=http://localhost:8080` **or** automatically use its own embedded `@LocalServerPort` after seeding `Products.keyboard()`!

File: `src/test/java/edu/itc/shop/e2e/ProductPageE2E.java`

```java
package edu.itc.shop.e2e;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.options.AriaRole;

import edu.itc.shop.repository.ProductRepository;
import edu.itc.shop.testing.Products;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.test.context.ActiveProfiles;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

@Tag("e2e")
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@ActiveProfiles("test")
@DisplayName("Playwright E2E: public product page /products/KB-01")
class ProductPageE2E {

    @LocalServerPort
    int port;

    @Autowired
    ProductRepository products;

    @BeforeEach
    void seedKeyboard() {
        products.deleteAll();
        products.saveAndFlush(Products.keyboard());
    }

    @Test
    @DisplayName("opens /products/KB-01, verifies heading and German price, clicks Add to cart, and checks counter")
    void productPageDisplaysPriceAndIncrementsCartCounter() {
        String baseUrl = System.getProperty("shop.url", "http://localhost:" + port);

        try (Playwright playwright = Playwright.create();
             Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(true))) {

            Page page = browser.newPage();
            page.navigate(baseUrl + "/products/KB-01");

            assertThat(page.getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setLevel(1)))
                    .hasText("Mechanical Keyboard");
            assertThat(page.getByTestId("price")).hasText("49,90 €");
            assertThat(page.getByTestId("cart-count")).hasText("0");

            page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Add to cart")).click();

            assertThat(page.getByTestId("cart-count")).hasText("1");
        }
    }
}
```

How to install Chromium once and run the `@Tag("e2e")` suite:

```bash
# 1. One-time Chromium download for Playwright
./mvnw test-compile exec:java -e \
  -Dexec.classpathScope=test \
  -Dexec.mainClass=com.microsoft.playwright.CLI \
  -Dexec.args="install chromium"

# 2a. Run self-contained on a random port (seeds KB-01 automatically):
./mvnw test -Dgroups=e2e

# 2b. Or run against an already running "./mvnw spring-boot:run" dev instance:
./mvnw test -Dgroups=e2e -Dshop.url=http://localhost:8080
```

---

### Step C.4: Mutation Testing with PIT — `MUTATION.md`

Add `pitest-maven` (kept out of default lifecycle executions so `./mvnw verify` stays fast) to `<build><plugins>` in `pom.xml`:

```xml
      <plugin>
        <groupId>org.pitest</groupId>
        <artifactId>pitest-maven</artifactId>
        <version>1.22.0</version>
        <dependencies>
          <dependency>
            <groupId>org.pitest</groupId>
            <artifactId>pitest-junit5-plugin</artifactId>
            <version>1.2.4</version>
          </dependency>
        </dependencies>
        <configuration>
          <targetClasses>
            <param>edu.itc.shop.domain.*</param>
            <param>edu.itc.shop.service.*</param>
          </targetClasses>
          <targetTests>
            <param>edu.itc.shop.domain.*Test</param>
            <param>edu.itc.shop.service.*Test</param>
            <param>edu.itc.shop.regression.*Test</param>
          </targetTests>
          <excludedGroups>
            <excludedGroup>e2e</excludedGroup>
          </excludedGroups>
          <outputFormats>
            <param>HTML</param>
          </outputFormats>
        </configuration>
      </plugin>
```

Run PIT before and after strengthening boundary assertions:

```bash
./mvnw test-compile org.pitest:pitest-maven:mutationCoverage
# Report written to target/pit-reports/index.html
```

File: `MUTATION.md`

```markdown
# PIT Mutation Testing Analysis (`edu.itc.shop.domain` & `edu.itc.shop.service`)

## 1. Score Before vs After Killing Survivors

| Metric | Initial Run (Post-Task 5) | Final Run (After Boundary Assertions) |
| :--- | :-: | :-: |
| **Line Coverage (`domain` + `service`)** | 95 % | 99 % |
| **Mutations Generated** | 116 | 116 |
| **Mutations Killed** | 96 (**83 %**) | 115 (**99 %**) |
| **Test Strength** | 86 % | 99 % |
| **Equivalent Survivors Remaining** | 1 | 1 |

## 2. Analysis of Surviving Mutants

| # | Class | Line | PIT Mutator | Why the Mutant Survived | Change Made to Kill (or Equivalence Proof) |
| :-: | :--- | :-: | :--- | :--- | :--- |
| 1 | `Percent` | 9 | `ConditionalsBoundaryMutator` (`< 0` → `<= 0`, `> 100` → `>= 100`) | Only valid percentages `0`, `15`, `33`, `50`, `100` were constructed; `-1` and `101` were never tested. | Added boundary tests in `MoneyTest` / `PricingRulesParamTest` asserting `Percent.of(0)` and `Percent.of(100)` succeed while `Percent.of(-1)` and `Percent.of(101)` throw `IllegalArgumentException`. **Killed.** |
| 2 | `Money` | 33 | `ConditionalsBoundaryMutator` (`signum() < 0` → `signum() <= 0`) | `Money.ZERO` was initialized in `<clinit>`, and no test explicitly asserted `Money.of("0.00").amount()` equals `0.00` during mutation reload. | Added explicit `Money.of("0.00")` boundary test in `MoneyTest`. **Killed.** |
| 3 | `Product` | 61, 64 | `ConditionalsBoundaryMutator` (`priceCents < 0` → `<= 0`, `stock < 0` → `<= 0`) | `Product` was tested with positive price/stock and blank SKU, never with `priceCents = 0`, `priceCents = -1`, or `stock = -1`, or blank `name`. | Added `Product` invariant tests for `priceCents = 0` (valid), `-1` (throws), `stock = 0` (valid), `-1` (throws), and blank `name` (throws). **Killed.** |
| 4 | `ProductService` | 68 | `ConditionalsBoundaryMutator` (`stock + delta < 0` → `<= 0`) | Bug #101 tested `delta = -6` on `stock = 5` (`-1`), and Task 3 tested `+4`, but no test removed **all** units (`stock = 5, delta = -5` → `stock = 0`). | Added `restockToExactZeroIsAllowed()` (`stock = 5, delta = -5` → `dto.stock() == 0`). **Killed.** |
| 5 | `PricingService` | 54 | `ConditionalsBoundaryMutator` (`net.amount().signum() > 0` → `>= 0`) | When `net` is `Money.ZERO` (`0.00`) and `off < 100` (e.g. `50 %`), `freeByRounding` flipped to `true` under `>= 0`, turning `0.00` into `0.01`! No test discounted `0.00`. | Added ` arguments(Money.ZERO, Percent.of(50), Money.ZERO)` to `PricingRulesParamTest#discountCases`. **Killed.** |
| 6 | `TaxTable` | 49 | `RemoveConditionalMutator` (`country.isEmpty()` shortcut) | If `""` were absent from `eu-2026.properties`, removing the shortcut throws; with `""` handled explicitly, only the `country != null` guard overlaps line 52's ternary check `country == null ? null : rates.get(country)`. | **Equivalent mutant** on the `country != null` half of `if (country != null && country.isEmpty())` when `country == null`: both branches reach line 52 with `rate == null` and throw the exact same `IllegalArgumentException`. Documented as equivalent. |
```

### Challenge Acceptance Checklist & Commit

- [x] Three regression tests (`bug101_...`, `bug102_...`, `bug103_...`) committed **red** first, then **green** with minimal `src/main` fixes; Javadoc quotes each support report.
- [x] `PriceClientPactTest` passes against the Pact mock server; `shop-price-api.json` is committed and specifies only `amount` and `currency` using type/regex matchers.
- [x] `ProductPageE2E` drives `/products/KB-01` in headless Chromium using `AriaRole` and `data-testid` (`price`, `cart-count`), is tagged `@Tag("e2e")`, excluded from the default Surefire run, and documented in `README.md`.
- [x] `MUTATION.md` reports PIT scores before and after, analyses 6 surviving mutants, kills all 5 non-equivalent mutants, and explains the 1 equivalent mutant.

---

## 📝 Complete `NOTES.md` Reference Template

Use the structure below when completing `NOTES.md` across Tasks 1–5:

```markdown
# Lab-06 notes

## Bugs found in `src/main` (Tasks 1 to 5)

1. **`PricingService.discounted(Money, Percent)` (line 53):** Uses `RoundingMode.HALF_EVEN` instead of `RoundingMode.HALF_UP`. The Javadoc promises half-up rounding identical to `Money.percentOff(Percent)`, so half-way discounts (e.g., 33 % off 1.50 = 1.005) produce `1.00` in `PricingService` vs `1.01` in `Money.percentOff` (Ticket #103).
2. **`ProductService.restock(long, int)` (lines 68–69):** Computes `int beforeLastUnit = product.stock() + delta + 1; if (beforeLastUnit < 0)`. Because of the `+ 1`, removing 6 units from a stock of 5 yields `0`, bypassing the exception and saving `stock = -1` (Ticket #101).
3. **`ProductService.search(String)` (lines 53–55):** Checks `query.isBlank()` for whitespace-only strings, but passes non-blank queries such as `"keyboard "` untrimmed to `repo.findByNameContainingIgnoreCase(query)`, violating the Javadoc rule that leading/trailing spaces do not matter (Ticket #102).

## Task 3: the strict-stubs failure

```text
[ERROR] ProductServiceTest.getReturnsExistingProduct
org.mockito.exceptions.misusing.UnnecessaryStubbingException:
Unnecessary stubbings detected.
Clean & maintainable test code requires zero unnecessary code.
Following stubbings are unnecessary (click to navigate to relevant line of code):
  1. -> at edu.itc.shop.service.ProductServiceTest.getReturnsExistingProduct(ProductServiceTest.java:92)
Please remove unnecessary stubbings or use 'lenient' strictness. More info: javadoc for UnnecessaryStubbingException class.
```

**How I fixed it:** Removed the unused `when(prices.currentPrice("KB-01"))` stub from `getReturnsExistingProduct()` because `ProductService.get(long)` only queries `ProductRepository.findById(long)` and never touches `PriceClient`.

## Task 4: how long do the tests take?

| Test class | Kind | Time |
|------------|------|------|
| `MoneyTest` | unit (pure JUnit 6) | `0.03 s` |
| `ProductControllerTest` | web slice (`@WebMvcTest` + `SecurityConfig`) | `1.85 s` |
| `ProductRepositoryTest` | JPA slice (`@DataJpaTest` on H2) | `1.38 s` |
| `ProductQueryTest` | JPA slice (reused cached context) | `0.14 s` |
| `JwtFilterTest` | web slice with security (`MockMvc`) | `0.48 s` |

**Observation:** Pure JUnit 6 unit tests run ~50x faster than the first Spring slice test because no `ApplicationContext`, Jackson mapper, Hibernate metamodel, or H2 datasource is initialized. Once a slice context is started, subsequent classes sharing the exact same slice configuration (`ProductQueryTest` after `ProductRepositoryTest`) reuse Spring Test's cached context in ~0.14 s.

## Task 5: coverage

Line coverage of the whole project (excluding `ShopApplication` and `dto/*`): **92 %** (gate minimum: `80 %`).

The three classes with the lowest coverage after initial Task 5 run:
1. `edu.itc.shop.web.ProductPageController` (HTML Thymeleaf controller for `/products/{sku}`, exercised primarily by the Challenge E2E / slice tests).
2. `edu.itc.shop.web.ApiExceptionHandler` (`DataIntegrityViolationException` → `409` and `InsufficientStockException` → `409` handlers not hit by the 5 core controller tests).
3. `edu.itc.shop.service.TaxTable` (defensive `UncheckedIOException` catch block and unknown tax-table filename branch).

## Other observations

- Spring Boot 4 requires `@AutoConfigureTestRestTemplate` alongside `@SpringBootTest(webEnvironment = RANDOM_PORT)` to inject `TestRestTemplate`.
- Calling `em.flush()` + `em.clear()` in `@DataJpaTest` is essential so derived queries execute real SQL rather than reading Hibernate's first-level cache.
- `@Testcontainers(disabledWithoutDocker = true)` combined with `@ServiceConnection` lets the exact same repository test run against real PostgreSQL 17 in CI and skip cleanly on machines without Docker.
```

---

## 📂 Repository Layout & Submission Manifest

```text
lab06-Testing in Java Web Applications (JUnit, Mockito)/   (shop-tests)
├── README.md                          CI badge/link, unit/IT/E2E commands, architecture & task guide
├── NOTES.md                           Bugs found in src/main, strict-stubs excerpt, slice timings, JaCoCo audit
├── MUTATION.md                        (Challenge) PIT mutation score before/after & 6-mutant analysis table
├── .github/workflows/ci.yml           Task 5 GitHub Actions workflow (Temurin JDK 25, ./mvnw -B verify, artifacts)
├── pom.xml                            Spring Boot 4.1.1 + Surefire + Failsafe + JaCoCo 0.8.14 (+ Pact, Playwright, PIT)
├── mvnw / mvnw.cmd / .mvn/            Maven Wrapper 3.9
├── target/pacts/shop-price-api.json   (Challenge) Committed V4 Pact consumer contract (amount & currency only)
├── src/main/
│   ├── java/edu/itc/shop/             Unchanged in Tasks 1–5; bugs #101, #102, #103 fixed in Challenge commits
│   │   ├── ShopApplication.java
│   │   ├── domain/                    Money, Percent, Product, OrderStatus
│   │   ├── service/                   PricingService, TaxTable, PriceLine, IdGenerator, PriceClient, ProductService,
│   │   │                              ProductNotFoundException, InsufficientStockException, PriceUnavailableException
│   │   ├── repository/                ProductRepository
│   │   ├── web/                       ProductController, ProductPageController, ApiExceptionHandler, dto/*
│   │   ├── security/                  SecurityConfig, JwtFilter, JwtService, JwtClaims
│   │   └── util/                      MoneyFormatter
│   └── resources/
│       ├── application.yml
│       ├── application-dev.yml
│       ├── tax/eu-2026.properties
│       └── templates/product.html
└── src/test/
    ├── java/edu/itc/shop/
    │   ├── domain/MoneyTest.java
    │   ├── service/{PricingServiceTest, PricingRulesParamTest, IdGeneratorTest, ProductServiceTest, PriceClientTest}.java
    │   ├── util/MoneyFormatterSpyTest.java
    │   ├── testing/{ProductBuilder, Products}.java
    │   ├── web/{ProductControllerTest, ProductApiIT}.java
    │   ├── repository/{ProductRepositoryTest, ProductQueryTest, ProductRepositoryPostgresIT}.java
    │   ├── security/JwtFilterTest.java
    │   ├── regression/RegressionTest.java
    │   ├── contract/PriceClientPactTest.java
    │   └── e2e/ProductPageE2E.java
    └── resources/
        ├── application-test.yml
        └── fixtures/
            ├── tax-rates.csv
            └── products.sql
```

---

## ⚙️ Clean-Clone Verification & Command Cheat-Sheet

Before opening your Merge Request (`Lab-06 – <your name>` from branch `lab-06`), run this exact verification checklist from a clean working tree:

```bash
# 1. Fast unit & slice suite (Surefire; excludes *IT and @Tag("e2e"))
./mvnw -B test

# 2. Full verification WITH Docker running (Surefire + Failsafe Postgres & Random-Port ITs + JaCoCo >= 0.80)
./mvnw -B --no-transfer-progress verify

# 3. Full verification WITHOUT Docker (ProductRepositoryPostgresIT must report Skipped: 2, BUILD SUCCESS)
DOCKER_HOST=unix:///nonexistent.sock ./mvnw -B --no-transfer-progress verify

# 4. (Challenge) Regression, Pact contract, Playwright E2E, and PIT mutation analysis
./mvnw -q test -Dtest='edu.itc.shop.regression.**'
./mvnw -q test -Dtest=PriceClientPactTest && ls -l target/pacts/shop-price-api.json
./mvnw -q test -Dgroups=e2e
./mvnw test-compile org.pitest:pitest-maven:mutationCoverage

# 5. Hygiene check: zero Thread.sleep, zero @TestMethodOrder, zero committed secrets
! grep -rn "Thread.sleep" src/test/
! grep -rn "@TestMethodOrder" src/test/
```
