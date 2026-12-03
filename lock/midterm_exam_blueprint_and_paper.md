# MIDTERM EXAMINATION
**Course:** Software Engineering (I4-SE)  
**Academic Year:** 2026-2027 &nbsp;|&nbsp; **Date:** 01-Dec-2026 &nbsp;|&nbsp; **Duration:** 90 min &nbsp;|&nbsp; **Total Marks:** 100  

**Student Name:** __________________________________  
**Student ID:** &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;__________________________________  
**Group:** &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;__________________________________  

### Instructions:
1. **Test Conditions:** Closed-book exam (90 mins, 100 marks, answer ALL 50 questions). No electronic devices, notes, or outside materials permitted. Write your Name, ID, and Group before starting.
2. **QCM Rules (Part 1 & Part 2):** Circle clearly ONE answer ($A$, $B$, $C$, or $D$) per question. Each correct answer earns **2 points**. Ambiguous or multiple choices earn 0 points. No negative marking.
3. **Part 2 Guidelines:** Choose the option that correctly completes the blank `________` in each sentence.
4. **Academic Integrity:** Write legibly in blue/black ink. Any cheating, copying, or communication results in immediate disqualification and a grade of zero (0).

---

## 📋 Exam Blueprint & Specification Matrix

Each chapter/lab contributes **10 questions** (5 Conceptual QCM + 5 Fill-in-the-Blank QCM) = **20 points per chapter**.

| Part | Component | Question Count | Marks per Item | Total Marks | Target Blooms Level |
| :--- | :--- | :---: | :---: | :---: | :--- |
| **Part 1** | **Conceptual Multiple Choice (QCM)** | **25** | **2 pts** | **50 pts** | Recall, Understanding, Concept Analysis |
| &nbsp;&nbsp;↳ Section 1 (Q1–Q5) | Lab 01 / Ch 01: Multithreading in Java | 5 | 2 pts | 10 pts | Threads, Volatile, Virtual Threads, Executors, Atomics |
| &nbsp;&nbsp;↳ Section 2 (Q6–Q10) | Lab 02 / Ch 02: Spring Framework & IoC | 5 | 2 pts | 10 pts | DI, Scopes, Auto-config, IoC, Starters |
| &nbsp;&nbsp;↳ Section 3 (Q11–Q15) | Lab 03 / Ch 03: Hibernate & Spring Data JPA | 5 | 2 pts | 10 pts | ORM Spec, Entity Lifecycle, Ownership, N+1, Dirty Checking |
| &nbsp;&nbsp;↳ Section 4 (Q16–Q20) | Lab 04 / Ch 04: RESTful Web Services (JAX-RS) | 5 | 2 pts | 10 pts | HTTP Semantics, Status Codes, ExceptionMapper, Statelessness |
| &nbsp;&nbsp;↳ Section 5 (Q21–Q25) | Lab 05 / Ch 05: Web Security (Spring Security, JWT) | 5 | 2 pts | 10 pts | AuthN/AuthZ, BCrypt, JWT Structure, 401 vs 403 |
| **Part 2** | **Fill-in-the-Blank QCM (4-Choice A, B, C, D)** | **25** | **2 pts** | **50 pts** | Precise Terminology, Traps & Rules |
| &nbsp;&nbsp;↳ Section 1 (Q26–Q30) | Lab 01 / Ch 01: Multithreading in Java | 5 | 2 pts | 10 pts | Spurious Wakeups, Monitor Locks, Deadlocks, Future |
| &nbsp;&nbsp;↳ Section 2 (Q31–Q35) | Lab 02 / Ch 02: Spring Framework & IoC | 5 | 2 pts | 10 pts | RequestBody, Validation, Actuator, Qualifier, Config |
| &nbsp;&nbsp;↳ Section 3 (Q36–Q40) | Lab 03 / Ch 03: Hibernate & Spring Data JPA | 5 | 2 pts | 10 pts | LazyInitialization, Fetch Defaults, Modifying, mappedBy, IDs |
| &nbsp;&nbsp;↳ Section 4 (Q41–Q45) | Lab 04 / Ch 04: RESTful Web Services (JAX-RS) | 5 | 2 pts | 10 pts | Produces, PUT vs PATCH, QueryParam, PathParam, 204 |
| &nbsp;&nbsp;↳ Section 5 (Q46–Q50) | Lab 05 / Ch 05: Web Security (Spring Security, JWT) | 5 | 2 pts | 10 pts | SecurityContext, CSRF, Stateless, HS256, UserDetailsService |
| **Total** | | **50 Questions** | **2 pts** | **100 pts** | |

### Per-Chapter Distribution

| Chapter / Lab | Conceptual QCM | Fill-in-the-Blank QCM | Questions | Marks |
| :--- | :---: | :---: | :---: | :---: |
| Ch 01 / Lab 01: Multithreading in Java | Q1–Q5 | Q26–Q30 | 10 | 20 pts |
| Ch 02 / Lab 02: Spring Framework | Q6–Q10 | Q31–Q35 | 10 | 20 pts |
| Ch 03 / Lab 03: Hibernate & Spring Data JPA | Q11–Q15 | Q36–Q40 | 10 | 20 pts |
| Ch 04 / Lab 04: RESTful Web Services (JAX-RS) | Q16–Q20 | Q41–Q45 | 10 | 20 pts |
| Ch 05 / Lab 05: Security (Spring Security, JWT) | Q21–Q25 | Q46–Q50 | 10 | 20 pts |
| **Total** | **25** | **25** | **50** | **100 pts** |

---

# 📝 PART 1 — Conceptual Multiple Choice Questions (25 Questions × 2 Points = 50 Points)

*Instructions: Select and circle the single best answer (A, B, C, or D) for each question. Each correct answer earns 2 points.*

---

### Section 1: Multithreading in Java (Chapter 01 & Lab 01)

#### Q1. Which method must be called on a newly instantiated `Thread` object to allocate OS execution context and schedule it to run concurrently?
- [A] `thread.run()`
- [B] `thread.start()`
- [C] `thread.execute()`
- [D] `thread.resume()`

#### Q2. What guarantee does the `volatile` keyword provide for a variable in Java?
- [A] It guarantees mutual exclusion and prevents race conditions on compound operations like `counter++`.
- [B] It makes the referenced object immutable.
- [C] It forces the JVM to acquire an operating system kernel mutex lock.
- [D] It ensures memory visibility via a *happens-before* relationship so reads always reflect the latest write across threads.

#### Q3. What makes Java 21+ Virtual Threads fundamentally distinct from traditional Platform Threads?
- [A] Virtual Threads are lightweight user-mode threads that automatically unmount from underlying carrier platform threads during blocking I/O operations.
- [B] Virtual Threads bypass the JVM and run directly on GPU cores.
- [C] Virtual Threads eliminate the need for synchronized blocks entirely.
- [D] Virtual Threads are restricted to single-core CPUs only.

#### Q4. Why is an `ExecutorService` thread pool generally preferred over creating a `new Thread()` for every incoming task?
- [A] Thread pools guarantee that tasks always complete in submission order.
- [B] Thread pools remove the need for any synchronization on shared data.
- [C] Thread pools reuse a bounded set of worker threads, reducing thread-creation overhead and preventing uncontrolled resource exhaustion.
- [D] Thread pools run tasks in a separate JVM process for isolation.

#### Q5. Why does `AtomicInteger.incrementAndGet()` safely replace `counter++` on a shared `int` without using `synchronized`?
- [A] It copies the value into each thread's private stack.
- [B] It performs a lock-free atomic Compare-And-Swap (CAS) operation, so the read-modify-write cannot be interleaved by other threads.
- [C] It pauses all other threads in the JVM while incrementing.
- [D] It stores the value in the database to ensure consistency.

---

### Section 2: Spring Framework & Spring Boot (Chapter 02 & Lab 02)

#### Q6. Why is Constructor Injection strongly favored over Field Injection (`@Autowired` on private fields) in Spring development?
- [A] Field injection slows down HTTP throughput by over 50%.
- [B] Constructor injection bypasses Spring's ApplicationContext initialization.
- [C] Constructor injection enables immutable dependencies (`final` fields), prevents uninitialized `NullPointerException` during plain unit testing, and makes dependencies explicit.
- [D] Field injection was permanently removed in Spring Boot 3.

#### Q7. What is the default bean scope in the Spring Framework?
- [A] `prototype`
- [B] `singleton`
- [C] `request`
- [D] `session`

#### Q8. Which three annotations are composed together under the `@SpringBootApplication` meta-annotation?
- [A] `@Configuration`, `@EnableAutoConfiguration`, `@ComponentScan`
- [B] `@Service`, `@Repository`, `@Controller`
- [C] `@Entity`, `@EnableJpaRepositories`, `@Transactional`
- [D] `@EnableWebSecurity`, `@RestController`, `@Validated`

#### Q9. What does **Inversion of Control (IoC)** mean in the context of the Spring Framework?
- [A] Controllers are executed before services in reverse order.
- [B] The database controls the lifecycle of Java objects.
- [C] Developers must manually instantiate every dependency using `new`.
- [D] The Spring container, rather than the application code, is responsible for creating objects and wiring their dependencies.

#### Q10. What is the main purpose of a Spring Boot **starter** dependency such as `spring-boot-starter-web`?
- [A] It compiles Java code into native machine code.
- [B] It replaces Maven or Gradle as the build tool.
- [C] It is a curated dependency descriptor that pulls in a compatible set of libraries (e.g., Spring MVC, Jackson, embedded Tomcat) needed for a feature.
- [D] It generates database tables from SQL scripts at startup.

---

### Section 3: Hibernate Framework & Spring Data JPA (Chapter 03 & Lab 03)

#### Q11. What is the precise architectural relationship between JPA (Jakarta Persistence API) and Hibernate ORM?
- [A] JPA is a database server, while Hibernate is a client driver.
- [B] Hibernate is the specification, and JPA is an implementation.
- [C] JPA works only with NoSQL databases, while Hibernate works only with SQL databases.
- [D] JPA is the standardized specification (interfaces and metadata rules), while Hibernate ORM is a concrete implementation of that specification.

#### Q12. When an entity is freshly instantiated in memory using `new Product("Keyboard", 45.0)`, what JPA lifecycle state does it occupy?
- [A] Managed (Persistent)
- [B] Detached
- [C] Transient (New)
- [D] Removed

#### Q13. In a bidirectional `@OneToMany` / `@ManyToOne` association between `Order` (one) and `OrderLine` (many), which entity should own the relationship and define the `@JoinColumn`?
- [A] `Order`, because it acts as the parent entity.
- [B] `OrderLine` (the many side), because the foreign key column physically resides in the `order_lines` database table.
- [C] Both entities must specify `@JoinColumn` with the same name.
- [D] Neither; Spring Data JPA always requires a join table for bidirectional associations.

#### Q14. What is the **N+1 select problem** in Hibernate / JPA?
- [A] One query loads N parent entities, then N additional queries are executed to lazily load each parent's association, causing severe performance degradation.
- [B] Hibernate inserts N+1 duplicate rows for every `save()` call.
- [C] A query returns one extra row than expected due to an off-by-one error.
- [D] N+1 database connections are opened for every transaction.

#### Q15. What does Hibernate's **dirty checking** mechanism do?
- [A] It validates that entity fields contain no SQL injection payloads.
- [B] It deletes entities that have not been accessed recently.
- [C] It checks whether the database disk is fragmented.
- [D] It automatically detects changes to managed entities and flushes the corresponding `UPDATE` statements at commit, without an explicit `save()` call.

---

### Section 4: RESTful Web Services & JAX-RS (Chapter 04 & Lab 04)

#### Q16. Which HTTP method is classified as both **safe** (does not alter server state) and **idempotent** (multiple identical requests produce the same side-effects as one)?
- [A] `GET`
- [B] `POST`
- [C] `PATCH`
- [D] `DELETE`

#### Q17. According to REST architectural conventions, what HTTP status code and response header must be returned after successfully creating a resource via `POST /api/products`?
- [A] `200 OK` with header `Set-Cookie`
- [B] `204 No Content` with header `Content-Type: text/plain`
- [C] `301 Moved Permanently` with header `Retry-After`
- [D] `201 Created` with header `Location` containing the URI of the newly created resource

#### Q18. In JAX-RS / Jersey, what is the standard mechanism to globally intercept exceptions and transform them into structured HTTP JSON responses (e.g., RFC 7807 Problem Details)?
- [A] Wrapping every resource method in a `try-catch` block.
- [B] Declaring error pages inside `web.xml`.
- [C] Implementing the `ExceptionMapper<E>` interface and annotating the class with `@Provider`.
- [D] Creating a servlet filter that catches `Throwable` and returns HTML.

#### Q19. What does the REST **statelessness** constraint require?
- [A] The server must never store any data in a database.
- [B] Each request from the client must contain all the information needed to process it; the server does not keep client session state between requests.
- [C] Responses must never be cached by clients.
- [D] Clients must open a persistent WebSocket connection to the server.

#### Q20. A client sends `POST /api/products` with a JSON body where `price` is negative, violating a `@Min(0)` constraint. Which HTTP status code is most appropriate?
- [A] `200 OK`
- [B] `302 Found`
- [C] `400 Bad Request`
- [D] `500 Internal Server Error`

---

### Section 5: Web Application Security & Spring Security with JWT (Chapter 05 & Lab 05)

#### Q21. What is the fundamental difference between **Authentication** and **Authorization**?
- [A] Authentication verifies what actions a user can perform; Authorization verifies who the user is.
- [B] Authentication verifies the identity of the user ("Who are you?"); Authorization determines their permissions and access rights ("What are you allowed to do?").
- [C] Authentication is handled by the browser; Authorization is handled by the database.
- [D] Authentication uses symmetric ciphers; Authorization uses asymmetric ciphers.

#### Q22. Why is password hashing with `BCryptPasswordEncoder` superior to standard cryptographic hashes like SHA-256 or MD5?
- [A] BCrypt automatically incorporates a cryptographic salt and has an adaptive work factor (iteration cost) to resist offline brute-force and GPU dictionary attacks.
- [B] BCrypt encrypts passwords with a private key so they can be decrypted by administrators.
- [C] BCrypt compresses passwords into 16-bit strings.
- [D] BCrypt transmits passwords over HTTPS without requiring TLS certificates.

#### Q23. According to RFC 7519, what are the three distinct components of a JSON Web Token (JWT) separated by periods (`.`)?
- [A] Metadata, Body, Checksum
- [B] ClientId, Scope, SecretKey
- [C] Header, Payload, Signature
- [D] Issuer, Subject, Hash

#### Q24. What is the correct distinction between HTTP `401 Unauthorized` and `403 Forbidden` in a secured REST API?
- [A] `401` means the server is down; `403` means the URL does not exist.
- [B] `401` is returned for GET requests; `403` is returned for POST requests.
- [C] Both codes mean exactly the same thing and are interchangeable.
- [D] `401` means the client is not authenticated (missing/invalid credentials); `403` means the client is authenticated but lacks permission for the resource.

#### Q25. Why must sensitive data such as passwords never be placed in a JWT payload?
- [A] The payload size is limited to 8 bytes.
- [B] The payload is only Base64URL-encoded, not encrypted, so anyone holding the token can decode and read it.
- [C] The payload is deleted by the browser after each request.
- [D] The signature algorithm fails when the payload contains strings.

---

# ✏️ PART 2 — Fill-in-the-Blank Multiple Choice (25 Questions × 2 Points = 50 Points)

*Instructions: Complete each sentence by selecting and circling the best answer (A, B, C, or D) for the blank `________`. Each correct answer earns 2 points.*

---

### Section 1: Multithreading in Java (Chapter 01 & Lab 01)

#### Q26. In Java intrinsic monitors, calling `wait()` inside an `if` block is dangerous because of ________; therefore, `wait()` must always be placed inside a `while` loop.
- [A] deadlocks caused by priority inversion
- [B] spurious wakeups where a thread wakes up without an explicit notification or before the condition is satisfied
- [C] StackOverflowError resulting from repeated lock acquisitions
- [D] garbage collection pauses interfering with the thread monitor

#### Q27. Invoking `wait()` or `notify()` on an object without holding that object's monitor lock causes the JVM to throw ________ at runtime.
- [A] `NullPointerException`
- [B] `ConcurrentModificationException`
- [C] `IllegalMonitorStateException`
- [D] `ThreadDeathException`

#### Q28. A condition where a thread holds at least one resource and is waiting to acquire additional resources held by other threads is defined in the Coffman deadlock conditions as ________.
- [A] Mutual Exclusion
- [B] No Preemption
- [C] Circular Wait
- [D] Hold and Wait

#### Q29. The `synchronized` keyword guarantees that only one thread at a time executes a block by requiring the thread to acquire the object's ________.
- [A] intrinsic lock (monitor)
- [B] garbage collector root
- [C] class loader
- [D] thread priority

#### Q30. The `ExecutorService` method ________ accepts a `Callable<T>` and returns a `Future<T>` that can later be used to retrieve the task's result.
- [A] `execute()`
- [B] `run()`
- [C] `submit()`
- [D] `invokeLater()`

---

### Section 2: Spring Framework & Spring Boot (Chapter 02 & Lab 02)

#### Q31. In Spring MVC / REST controllers, the ________ annotation is placed on a method parameter to deserialize the incoming HTTP JSON request body into a Java DTO.
- [A] `@RequestBody`
- [B] `@RequestParam`
- [C] `@PathVariable`
- [D] `@RequestHeader`

#### Q32. To trigger Jakarta Bean Validation constraints (such as `@NotNull` and `@Min`) on a request payload in a Spring controller, the parameter must be annotated with ________.
- [A] `@CheckConstraints`
- [B] `@AutoVerify`
- [C] `@Valid`
- [D] `@Inspect`

#### Q33. The Spring Boot Actuator endpoint responsible for reporting whether the application and its dependencies (database, disk) are operational is ________.
- [A] `/actuator/metrics`
- [B] `/actuator/health`
- [C] `/actuator/env`
- [D] `/actuator/info`

#### Q34. When several beans of the same type exist in the container, the ________ annotation is placed at the injection point to select a specific bean by its name.
- [A] `@Primary`
- [B] `@Lazy`
- [C] `@Scope`
- [D] `@Qualifier`

#### Q35. In Spring Boot, externalized configuration properties such as `server.port` and `spring.datasource.url` are typically declared in the ________ file.
- [A] `application.properties` (or `application.yml`)
- [B] `web.xml`
- [C] `pom.xml`
- [D] `MANIFEST.MF`

---

### Section 3: Hibernate Framework & Spring Data JPA (Chapter 03 & Lab 03)

#### Q36. When an application attempts to access an uninitialized lazy collection or proxy after the database transaction and Hibernate `Session` have closed, Hibernate throws ________.
- [A] `TransactionRequiredException`
- [B] `EntityNotFoundException`
- [C] `StaleObjectStateException`
- [D] `LazyInitializationException`

#### Q37. By default in Jakarta Persistence (JPA), single-valued relationships (`@ManyToOne` and `@OneToOne`) use the ________ fetch strategy, whereas collection relationships (`@OneToMany` and `@ManyToMany`) use the ________ fetch strategy.
- [A] EAGER; LAZY
- [B] LAZY; EAGER
- [C] EAGER; EAGER
- [D] LAZY; LAZY

#### Q38. In Spring Data JPA, to execute custom `UPDATE` or `DELETE` JPQL queries defined with `@Query`, the repository method must also be annotated with ________.
- [A] `@Mutating`
- [B] `@Modifying`
- [C] `@UpdateQuery`
- [D] `@Execute`

#### Q39. In a bidirectional association, the ________ attribute is declared on the inverse (non-owning) side, e.g. `@OneToMany(________ = "customer")`, to reference the field that owns the relationship.
- [A] `cascade`
- [B] `targetEntity`
- [C] `mappedBy`
- [D] `fetch`

#### Q40. To let the database generate primary keys using an auto-increment / identity column, the entity's `@Id` field is annotated with `@GeneratedValue(strategy = GenerationType.________)`.
- [A] `SEQUENCE`
- [B] `TABLE`
- [C] `UUID`
- [D] `IDENTITY`

---

### Section 4: RESTful Web Services & JAX-RS (Chapter 04 & Lab 04)

#### Q41. In JAX-RS, the ________ annotation specifies the MIME media types that an endpoint method can produce and return to the client in the HTTP response body.
- [A] `@Consumes`
- [B] `@Accepts`
- [C] `@Produces`
- [D] `@Format`

#### Q42. In HTTP REST architecture, the ________ method represents a complete replacement of a resource, whereas the ________ method represents a partial modification of specific fields.
- [A] POST; PUT
- [B] PATCH; PUT
- [C] PUT; POST
- [D] PUT; PATCH

#### Q43. In JAX-RS, to extract query parameters from a request URL like `/products?sort=price&page=2` into method arguments, you use the ________ annotation.
- [A] `@QueryParam`
- [B] `@PathParam`
- [C] `@FormParam`
- [D] `@MatrixParam`

#### Q44. In JAX-RS, to bind a URI template variable such as `{id}` in `@Path("/products/{id}")` to a method parameter, you use the ________ annotation.
- [A] `@QueryParam`
- [B] `@PathParam`
- [C] `@HeaderParam`
- [D] `@CookieParam`

#### Q45. When a `DELETE /api/products/7` request succeeds and the server returns no response body, the most appropriate HTTP status code is ________.
- [A] `201 Created`
- [B] `202 Accepted`
- [C] `204 No Content`
- [D] `404 Not Found`

---

### Section 5: Web Application Security & Spring Security with JWT (Chapter 05 & Lab 05)

#### Q46. In Spring Security, once authentication succeeds, the authenticated token is stored for the duration of the request in thread-local storage via `________.getContext().setAuthentication(authToken)`.
- [A] `HttpServletRequest`
- [B] `HttpSession`
- [C] `SecurityContextHolder`
- [D] `ApplicationContext`

#### Q47. In stateless REST APIs utilizing JWT Bearer tokens, CSRF protection is safely disabled because tokens are submitted in the `Authorization` header rather than automatically attached browser ________.
- [A] local storage
- [B] indexedDB
- [C] session cache
- [D] cookies

#### Q48. In Spring Security 6/7, to configure the application so that it never creates or stores an `HttpSession` across requests, the session creation policy must be set to `SessionCreationPolicy.________`.
- [A] STATELESS
- [B] NEVER
- [C] ALWAYS
- [D] IF_REQUIRED

#### Q49. A JWT signed with the HMAC-SHA256 (`HS256`) algorithm uses a ________ key, meaning the same secret is used both to sign and to verify the token.
- [A] public
- [B] symmetric (shared secret)
- [C] asymmetric private/public
- [D] one-time ephemeral

#### Q50. In Spring Security, the ________ interface declares the method `loadUserByUsername(String username)` used to retrieve a user's credentials and authorities from a data store.
- [A] `AuthenticationManager`
- [B] `UserDetailsService`
- [C] `PasswordEncoder`
- [D] `SecurityFilterChain`

---

# 🔑 INSTRUCTOR MARKING SCHEME & ANSWER KEY

## Part 1: Conceptual QCM Answer Key (25 × 2 pts = 50 Points)

| No. | Key | Topic | Rationale & Concept Tested |
|:---:|:---:|:---|:---|
| **Q1** | **B** | Lab 1: Threads | `start()` spawns an OS thread; `run()` only executes code synchronously on the caller thread. |
| **Q2** | **D** | Lab 1: Volatile | `volatile` provides memory visibility and *happens-before*; it does not ensure mutual exclusion for compound actions (`counter++`). |
| **Q3** | **A** | Lab 1: Virtual Threads | Virtual Threads unmount from carrier threads during blocking I/O, achieving massive concurrency with a lightweight footprint. |
| **Q4** | **C** | Lab 1: Executors | Thread pools reuse a bounded number of worker threads, avoiding per-task creation cost and unbounded thread growth. |
| **Q5** | **B** | Lab 1: Atomics | `AtomicInteger` uses hardware CAS for a lock-free atomic read-modify-write; `counter++` is three non-atomic steps. |
| **Q6** | **C** | Lab 2: DI Best Practice | Constructor injection allows `final` immutable fields and pure POJO unit testing without a Spring context. |
| **Q7** | **B** | Lab 2: Bean Scopes | The default Spring bean scope is `singleton` (one shared instance per ApplicationContext). |
| **Q8** | **A** | Lab 2: Spring Boot | `@SpringBootApplication` bundles `@Configuration`, `@EnableAutoConfiguration`, and `@ComponentScan`. |
| **Q9** | **D** | Lab 2: IoC | Control over object creation and wiring is inverted from application code to the Spring IoC container. |
| **Q10** | **C** | Lab 2: Starters | Starters are curated dependency sets with compatible versions, e.g. `spring-boot-starter-web` brings MVC, Jackson, Tomcat. |
| **Q11** | **D** | Lab 3: JPA vs Hibernate | JPA is the standardized specification; Hibernate ORM is the concrete implementation provider. |
| **Q12** | **C** | Lab 3: Entity Lifecycle | Newly instantiated entities via `new` are in the **Transient (New)** state until persisted. |
| **Q13** | **B** | Lab 3: Relationships | The entity containing the foreign key column (`@ManyToOne` child) is the owner and defines `@JoinColumn`. |
| **Q14** | **A** | Lab 3: N+1 Problem | 1 query for parents + N lazy queries for children; fixed with `JOIN FETCH` or `@EntityGraph`. |
| **Q15** | **D** | Lab 3: Dirty Checking | Managed entities are snapshotted; changes are detected and flushed as `UPDATE` statements automatically at commit. |
| **Q16** | **A** | Lab 4: HTTP Semantics | `GET` is safe (read-only) and idempotent (repeated identical calls leave system state unchanged). |
| **Q17** | **D** | Lab 4: REST Status Codes | Creating a resource returns `201 Created` with a `Location: /api/products/{id}` header. |
| **Q18** | **C** | Lab 4: JAX-RS Errors | `ExceptionMapper<E>` annotated with `@Provider` maps thrown exceptions to HTTP `Response` objects. |
| **Q19** | **B** | Lab 4: REST Constraints | Statelessness: every request is self-contained; no server-side client session state. |
| **Q20** | **C** | Lab 4: Validation Errors | Invalid client input is a client error → `400 Bad Request` (not `500`). |
| **Q21** | **B** | Lab 5: Security Concepts | Authentication verifies identity ("Who are you?"); Authorization checks permissions ("What can you do?"). |
| **Q22** | **A** | Lab 5: Password Hashing | BCrypt employs automatic random salting and a configurable work factor to defeat dictionary and brute-force attacks. |
| **Q23** | **C** | Lab 5: JWT RFC 7519 | A JWT consists of three Base64URL-encoded components: `Header.Payload.Signature`. |
| **Q24** | **D** | Lab 5: 401 vs 403 | `401` = unauthenticated (no/invalid credentials); `403` = authenticated but not authorized. |
| **Q25** | **B** | Lab 5: JWT Payload | The signature guarantees integrity, not confidentiality; the payload is readable by anyone via Base64URL decoding. |

---

## Part 2: Fill-in-the-Blank QCM Answer Key (25 × 2 pts = 50 Points)

| No. | Key | Topic | Rationale & Completed Sentence |
|:---:|:---:|:---|:---|
| **Q26** | **B** | Lab 1: Monitors | "...calling `wait()` inside an `if` block is dangerous because of **spurious wakeups**..." |
| **Q27** | **C** | Lab 1: Monitors | "...causes the JVM to throw **`IllegalMonitorStateException`** at runtime." |
| **Q28** | **D** | Lab 1: Deadlock | "...is defined in the Coffman deadlock conditions as **Hold and Wait**." |
| **Q29** | **A** | Lab 1: Synchronization | "...by requiring the thread to acquire the object's **intrinsic lock (monitor)**." |
| **Q30** | **C** | Lab 1: Executors | "The `ExecutorService` method **`submit()`** accepts a `Callable<T>` and returns a `Future<T>`..." (`execute()` returns `void`). |
| **Q31** | **A** | Lab 2: Spring MVC | "...the **`@RequestBody`** annotation is placed on a method parameter to deserialize the incoming HTTP JSON request body..." |
| **Q32** | **C** | Lab 2: Validation | "...the parameter must be annotated with **`@Valid`**." |
| **Q33** | **B** | Lab 2: Actuator | "...reporting whether the application and its dependencies are operational is **`/actuator/health`**." |
| **Q34** | **D** | Lab 2: DI Ambiguity | "...the **`@Qualifier`** annotation is placed at the injection point to select a specific bean by its name." (`@Primary` sets a default on the bean definition, not at the injection point.) |
| **Q35** | **A** | Lab 2: Configuration | "...are typically declared in the **`application.properties` (or `application.yml`)** file." |
| **Q36** | **D** | Lab 3: JPA Pitfalls | "...after the database transaction and session have closed, Hibernate throws **`LazyInitializationException`**." |
| **Q37** | **A** | Lab 3: Fetch Defaults | "...single-valued relationships default to **EAGER**, whereas collection relationships default to **LAZY**." |
| **Q38** | **B** | Lab 3: Spring Data | "...the repository method must also be annotated with **`@Modifying`**." |
| **Q39** | **C** | Lab 3: Relationships | "...the **`mappedBy`** attribute is declared on the inverse (non-owning) side..." |
| **Q40** | **D** | Lab 3: Primary Keys | "...annotated with `@GeneratedValue(strategy = GenerationType.`**`IDENTITY`**`)`." |
| **Q41** | **C** | Lab 4: JAX-RS | "...the **`@Produces`** annotation specifies the MIME media types that an endpoint method can produce..." |
| **Q42** | **D** | Lab 4: HTTP Methods | "...the **PUT** method represents a complete replacement..., whereas the **PATCH** method represents a partial modification..." |
| **Q43** | **A** | Lab 4: JAX-RS | "...you use the **`@QueryParam`** annotation." |
| **Q44** | **B** | Lab 4: JAX-RS | "...to bind a URI template variable such as `{id}`... you use the **`@PathParam`** annotation." |
| **Q45** | **C** | Lab 4: Status Codes | "...the most appropriate HTTP status code is **`204 No Content`**." |
| **Q46** | **C** | Lab 5: Security Context | "...stored ... in thread-local storage via **`SecurityContextHolder`**`.getContext().setAuthentication(authToken)`." |
| **Q47** | **D** | Lab 5: CSRF Protection | "...rather than automatically attached browser **cookies**." |
| **Q48** | **A** | Lab 5: Stateless Security | "...must be set to `SessionCreationPolicy.`**`STATELESS`**." (`NEVER` still uses an existing session if present.) |
| **Q49** | **B** | Lab 5: JWT Signing | "...uses a **symmetric (shared secret)** key..." (`RS256`/`ES256` use asymmetric key pairs.) |
| **Q50** | **B** | Lab 5: User Loading | "...the **`UserDetailsService`** interface declares the method `loadUserByUsername(String username)`..." |

---

## Answer Distribution Check

| Key | Part 1 (Q1–Q25) | Part 2 (Q26–Q50) | Total |
| :---: | :---: | :---: | :---: |
| **A** | 5 | 6 | 11 |
| **B** | 7 | 6 | 13 |
| **C** | 7 | 7 | 14 |
| **D** | 6 | 6 | 12 |
| **Total** | **25** | **25** | **50** |
