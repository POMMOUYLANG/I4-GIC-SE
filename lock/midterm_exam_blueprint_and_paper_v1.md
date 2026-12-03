# Software Engineering Midterm Examination
**Course:** Software Engineering (I4-SE)  
**Modules Covered:** Chapter 01 to Chapter 05 & Lab 01 to Lab 05  
**Time Allowed:** 90–120 minutes  
**Total Marks:** 100 Points  

---

## 📋 Exam Blueprint & Specification Matrix

| Part | Component | Question Count | Marks per Item | Total Marks | Target Blooms Level |
| :--- | :--- | :---: | :---: | :---: | :--- |
| **Part 1.A** | **Conceptual Multiple Choice (QCM)** | **20** | **2 pts** | **40 pts** | Recall, Understanding, Concept Analysis |
| &nbsp;&nbsp;↳ Section 1 | Lab 01 / Ch 01: Multithreading in Java | 4 | 2 pts | 8 pts | Threads, Callable, Volatile, Virtual Threads |
| &nbsp;&nbsp;↳ Section 2 | Lab 02 / Ch 02: Spring Framework & IoC | 4 | 2 pts | 8 pts | DI, Scopes, Spring Boot, JdbcTemplate |
| &nbsp;&nbsp;↳ Section 3 | Lab 03 / Ch 03: Hibernate & Spring Data JPA | 4 | 2 pts | 8 pts | ORM, Entity Lifecycle, Ownership, N+1 |
| &nbsp;&nbsp;↳ Section 4 | Lab 04 / Ch 04: RESTful Web Services (JAX-RS) | 4 | 2 pts | 8 pts | HTTP Methods, Status Codes, Exceptions |
| &nbsp;&nbsp;↳ Section 5 | Lab 05 / Ch 05: Web Security (Spring Security, JWT) | 4 | 2 pts | 8 pts | AuthN/AuthZ, Status Codes, BCrypt, JWT |
| **Part 1.B** | **Fill-in-the-Blank QCM (4-Choice A, B, C, D)** | **20** | **2 pts** | **40 pts** | Precise Terminology, Traps & Rules |
| &nbsp;&nbsp;↳ Section 1 | Lab 01 / Ch 01: Multithreading in Java | 4 | 2 pts | 8 pts | Monitors, Spurious Wakeups, Deadlocks |
| &nbsp;&nbsp;↳ Section 2 | Lab 02 / Ch 02: Spring Framework & IoC | 4 | 2 pts | 8 pts | RequestBody, Validation, Actuator, Profiles |
| &nbsp;&nbsp;↳ Section 3 | Lab 03 / Ch 03: Hibernate & Spring Data JPA | 4 | 2 pts | 8 pts | LazyInitialization, Defaults, Modifying, Detached |
| &nbsp;&nbsp;↳ Section 4 | Lab 04 / Ch 04: RESTful Web Services (JAX-RS) | 4 | 2 pts | 8 pts | Produces, PUT vs PATCH, 404, QueryParam |
| &nbsp;&nbsp;↳ Section 5 | Lab 05 / Ch 05: Web Security (Spring Security, JWT) | 4 | 2 pts | 8 pts | SecurityContext, Cookies & CSRF, Stateless, Signature |
| **Part 2** | **Code Tracing, Fill-in & Bug Fixing** | **4** | **5 pts** | **20 pts** | Bug Diagnosis (2 pts) + Fill-in Code Fix (3 pts) |
| &nbsp;&nbsp;↳ Problem 1 | Multithreading: Guarded Block & Spurious Wakeups | 1 | 5 pts | 5 pts | Concurrency / Monitor Lock Pitfalls |
| &nbsp;&nbsp;↳ Problem 2 | Spring Framework: Resource Leak & Raw JDBC Handling | 1 | 5 pts | 5 pts | Connection Pool Starvation & JdbcTemplate |
| &nbsp;&nbsp;↳ Problem 3 | Hibernate JPA: LazyInitializationException & Detached State | 1 | 5 pts | 5 pts | Transaction Boundary & Fetch Strategy |
| &nbsp;&nbsp;↳ Problem 4 | Spring Security: JWT Filter Chain Interruption | 1 | 5 pts | 5 pts | Filter Execution & doFilter Propagation |
| **Total** | | **44 Questions** | | **100 pts** | |

---

# 📝 PART 1.A — Conceptual Multiple Choice Questions (20 Questions × 2 Points = 40 Points)

*Instructions: Select the single best answer (A, B, C, or D) for each question. Each correct answer earns 2 points.*

---

### Section 1: Multithreading in Java (Chapter 01 & Lab 01)

#### Q1. Which method must be called on a newly instantiated `Thread` object to allocate OS execution context and schedule it to run concurrently?
- [A] `thread.run()`
- [B] `thread.start()`
- [C] `thread.execute()`
- [D] `thread.resume()`

#### Q2. What is the fundamental difference between `java.lang.Runnable` and `java.util.concurrent.Callable<V>`?
- [A] `Runnable` returns a value, while `Callable` returns `void`.
- [B] `Callable` runs exclusively on daemon threads, while `Runnable` runs on user threads.
- [C] `Runnable` cannot throw checked exceptions and returns `void`, whereas `Callable` can return a typed value and throw checked exceptions.
- [D] `Runnable` requires manual synchronization, while `Callable` is inherently thread-safe.

#### Q3. What guarantee does the `volatile` keyword provide for a variable in Java?
- [A] It guarantees mutual exclusion and prevents race conditions on compound operations like `counter++`.
- [B] It makes the referenced object immutable.
- [C] It forces the JVM to acquire an operating system kernel mutex lock.
- [D] It ensures memory visibility via a *happens-before* relationship so reads always reflect the latest write across threads.

#### Q4. What makes Java 21+ Virtual Threads fundamentally distinct from traditional Platform Threads?
- [A] Virtual Threads are lightweight user-mode threads that automatically unmount from underlying carrier platform threads during blocking I/O operations.
- [B] Virtual Threads bypass the JVM and run directly on GPU cores.
- [C] Virtual Threads eliminate the need for synchronized blocks entirely.
- [D] Virtual Threads are restricted to single-core CPUs only.

---

### Section 2: Spring Framework & Spring Boot (Chapter 02 & Lab 02)

#### Q5. Why is Constructor Injection strongly favored over Field Injection (`@Autowired` on private fields) in Spring development?
- [A] Field injection slows down HTTP throughput by over 50%.
- [B] Constructor injection enables immutable dependencies (`final` fields), prevents uninitialized `NullPointerException` during plain unit testing, and makes dependencies explicit.
- [C] Constructor injection bypasses Spring's ApplicationContext initialization.
- [D] Field injection was permanently removed in Spring Boot 3.

#### Q6. What is the default bean scope in the Spring Framework?
- [A] `prototype`
- [B] `request`
- [C] `singleton`
- [D] `session`

#### Q7. Which three annotations are composed together under the `@SpringBootApplication` meta-annotation?
- [A] `@Configuration`, `@EnableAutoConfiguration`, `@ComponentScan`
- [B] `@Service`, `@Repository`, `@Controller`
- [C] `@Entity`, `@EnableJpaRepositories`, `@Transactional`
- [D] `@EnableWebSecurity`, `@RestController`, `@Validated`

#### Q8. What major operational benefit does Spring's `JdbcTemplate` provide compared to traditional raw JDBC code?
- [A] It auto-generates SQL database tables and handles flyway migrations at startup.
- [B] It converts SQL queries into NoSQL JSON documents on the fly.
- [C] It replaces database indexes with an in-memory B-Tree structure.
- [D] It manages connection acquisition, statement creation, iteration, and automatic resource closure, while translating vendor SQL exceptions into Spring's unchecked `DataAccessException` hierarchy.

---

### Section 3: Hibernate Framework & Spring Data JPA (Chapter 03 & Lab 03)

#### Q9. What is the precise architectural relationship between JPA (Jakarta Persistence API) and Hibernate ORM?
- [A] JPA is a database server, while Hibernate is a client driver.
- [B] JPA is the standardized specification (interfaces and metadata rules), while Hibernate ORM is a concrete implementation of that specification.
- [C] Hibernate is the specification, and JPA is an implementation.
- [D] JPA works only with NoSQL databases, while Hibernate works only with SQL databases.

#### Q10. When an entity is freshly instantiated in memory using `new Product("Keyboard", 45.0)`, what JPA lifecycle state does it occupy?
- [A] Managed (Persistent)
- [B] Detached
- [C] Transient (New)
- [D] Removed

#### Q11. In a bidirectional `@OneToMany` / `@ManyToOne` association between `Order` (one) and `OrderLine` (many), which entity should own the relationship and define the `@JoinColumn`?
- [A] `Order`, because it acts as the parent entity.
- [B] Both entities must specify `@JoinColumn` with the same name.
- [C] Neither; Spring Data JPA always requires a join table for bidirectional associations.
- [D] `OrderLine` (the many side), because the foreign key column physically resides in the `order_lines` database table.

#### Q12. What causes the "N+1 Query Problem" in JPA applications and how is it most effectively resolved?
- [A] Executing 1 query for N parent records, followed by N separate queries to load child collections; resolved by using `JOIN FETCH` (or `@EntityGraph`) in a single query.
- [B] Allocating N sequence IDs in batches of 1; resolved by changing allocationSize.
- [C] Using N database connections for 1 thread; resolved by HikariCP pooling.
- [D] Creating N database tables with 1 primary key; resolved by denormalization.

---

### Section 4: RESTful Web Services & JAX-RS (Chapter 04 & Lab 04)

#### Q13. Which HTTP method is classified as both **safe** (does not alter server state) and **idempotent** (multiple identical requests produce the same side-effects as one)?
- [A] `POST`
- [B] `GET`
- [C] `PATCH`
- [D] `DELETE`

#### Q14. According to REST architectural conventions, what HTTP status code and response header must be returned after successfully creating a resource via `POST /api/products`?
- [A] `201 Created` with header `Location` containing the URI of the newly created resource
- [B] `200 OK` with header `Set-Cookie`
- [C] `204 No Content` with header `Content-Type: text/plain`
- [D] `301 Moved Permanently` with header `Retry-After`

#### Q15. In Jakarta REST (JAX-RS), which annotation is used to extract the value of `{id}` from the endpoint path `@Path("/orders/{id}")`?
- [A] `@QueryParam("id")`
- [B] `@HeaderParam("id")`
- [C] `@PathParam("id")`
- [D] `@MatrixParam("id")`

#### Q16. In JAX-RS / Jersey, what is the standard mechanism to globally intercept exceptions and transform them into structured HTTP JSON responses (e.g., RFC 7807 Problem Details)?
- [A] Wrapping every resource method in a `try-catch` block.
- [B] Declaring error pages inside `web.xml`.
- [C] Creating a servlet filter that catches `Throwable` and returns HTML.
- [D] Implementing the `ExceptionMapper<E>` interface and annotating the class with `@Provider`.

---

### Section 5: Web Application Security & Spring Security with JWT (Chapter 05 & Lab 05)

#### Q17. What is the fundamental difference between **Authentication** and **Authorization**?
- [A] Authentication verifies what actions a user can perform; Authorization verifies who the user is.
- [B] Authentication verifies the identity of the user ("Who are you?"); Authorization determines their permissions and access rights ("What are you allowed to do?").
- [C] Authentication is handled by the browser; Authorization is handled by the database.
- [D] Authentication uses symmetric ciphers; Authorization uses asymmetric ciphers.

#### Q18. What is the semantic difference between HTTP status code `401 Unauthorized` and `403 Forbidden`?
- [A] `401` indicates invalid URL routes; `403` indicates server database errors.
- [B] `401` is reserved for `GET` requests; `403` is reserved for `POST` requests.
- [C] `401` means forbidden access; `403` means unauthenticated access.
- [D] `401` means the client lacks valid authentication credentials; `403` means the client is authenticated but lacks required authorization/roles for the requested resource.

#### Q19. Why is password hashing with `BCryptPasswordEncoder` superior to standard cryptographic hashes like SHA-256 or MD5?
- [A] BCrypt automatically incorporates a cryptographic salt and has an adaptive work factor (iteration cost) to resist offline brute-force and GPU dictionary attacks.
- [B] BCrypt encrypts passwords with a private key so they can be decrypted by administrators.
- [C] BCrypt compresses passwords into 16-bit strings.
- [D] BCrypt transmits passwords over HTTPS without requiring TLS certificates.

#### Q20. According to RFC 7519, what are the three distinct components of a JSON Web Token (JWT) separated by periods (`.`)?
- [A] Metadata, Body, Checksum
- [B] ClientId, Scope, SecretKey
- [C] Header, Payload, Signature
- [D] Issuer, Subject, Hash

---

# ✏️ PART 1.B — Fill-in-the-Blank Multiple Choice (20 Questions × 2 Points = 40 Points)

*Instructions: Complete each sentence by selecting the best answer (A, B, C, or D) for the blank `________`. Each correct answer earns 2 points.*

---

### Section 1: Multithreading in Java (Chapter 01 & Lab 01)

#### Q21. In Java intrinsic monitors, calling `wait()` inside an `if` block is dangerous because of ________; therefore, `wait()` must always be placed inside a `while` loop.
- [A] deadlocks caused by priority inversion
- [B] spurious wakeups where a thread wakes up without an explicit notification or before the condition is satisfied
- [C] StackOverflowError resulting from repeated lock acquisitions
- [D] garbage collection pauses interfering with the thread monitor

#### Q22. Invoking `wait()` or `notify()` on an object without holding that object's monitor lock causes the JVM to throw ________ at runtime.
- [A] `NullPointerException`
- [B] `ConcurrentModificationException`
- [C] `IllegalMonitorStateException`
- [D] `ThreadDeathException`

#### Q23. In multi-producer/multi-consumer bounded queues, calling ________ instead of `notifyAll()` can cause a lost-signal deadlock when a producer accidentally wakes up another producer while the buffer is completely full.
- [A] `notify()`
- [B] `yield()`
- [C] `sleep()`
- [D] `interrupt()`

#### Q24. A condition where a thread holds at least one resource and is waiting to acquire additional resources held by other threads is defined in the Coffman deadlock conditions as ________.
- [A] Mutual Exclusion
- [B] No Preemption
- [C] Circular Wait
- [D] Hold and Wait

---

### Section 2: Spring Framework & Spring Boot (Chapter 02 & Lab 02)

#### Q25. In Spring MVC / REST controllers, the ________ annotation is placed on a method parameter to deserialize the incoming HTTP JSON request body into a Java DTO.
- [A] `@RequestParam`
- [B] `@RequestBody`
- [C] `@PathVariable`
- [D] `@RequestHeader`

#### Q26. To trigger Jakarta Bean Validation constraints (such as `@NotNull` and `@Min`) on a request payload in a Spring controller, the parameter must be annotated with ________.
- [A] `@Valid`
- [B] `@CheckConstraints`
- [C] `@AutoVerify`
- [D] `@Inspect`

#### Q27. The Spring Boot Actuator endpoint responsible for reporting whether the application and its dependencies (database, disk) are operational is ________.
- [A] `/actuator/metrics`
- [B] `/actuator/env`
- [C] `/actuator/health`
- [D] `/actuator/info`

#### Q28. In Spring Boot, to restrict a configuration class or bean component so that it only registers in a specific environment (such as `test` or `prod`), the class is annotated with ________.
- [A] `@Profile`
- [B] `@ConditionOnSystem`
- [C] `@EnvironmentTarget`
- [D] `@Scope("environment")`

---

### Section 3: Hibernate Framework & Spring Data JPA (Chapter 03 & Lab 03)

#### Q29. When an application attempts to access an uninitialized lazy collection or proxy after the database transaction and Hibernate `Session` have closed, Hibernate throws ________.
- [A] `TransactionRequiredException`
- [B] `EntityNotFoundException`
- [C] `StaleObjectStateException`
- [D] `LazyInitializationException`

#### Q30. By default in Jakarta Persistence (JPA), single-valued relationships (`@ManyToOne` and `@OneToOne`) use the ________ fetch strategy, whereas collection relationships (`@OneToMany` and `@ManyToMany`) use the ________ fetch strategy.
- [A] EAGER; LAZY
- [B] LAZY; EAGER
- [C] EAGER; EAGER
- [D] LAZY; LAZY

#### Q31. In Spring Data JPA, to execute custom `UPDATE` or `DELETE` JPQL queries defined with `@Query`, the repository method must also be annotated with ________.
- [A] `@Mutating`
- [B] `@Modifying`
- [C] `@UpdateQuery`
- [D] `@Execute`

#### Q32. An entity object that was previously managed by an active persistence context but is no longer associated with a session after the transaction commits enters the ________ state.
- [A] Transient
- [B] Removed
- [C] Detached
- [D] Persistent

---

### Section 4: RESTful Web Services & JAX-RS (Chapter 04 & Lab 04)

#### Q33. In JAX-RS, the ________ annotation specifies the MIME media types that an endpoint method can produce and return to the client in the HTTP response body.
- [A] `@Consumes`
- [B] `@Produces`
- [C] `@Accepts`
- [D] `@Format`

#### Q34. In HTTP REST architecture, the ________ method represents a complete replacement of a resource, whereas the ________ method represents a partial modification of specific fields.
- [A] POST; PUT
- [B] PATCH; PUT
- [C] PUT; POST
- [D] PUT; PATCH

#### Q35. When a client attempts to retrieve a resource by ID (e.g., `GET /api/products/999`) and no matching record exists in the system, the server should return HTTP status code ________.
- [A] 400 Bad Request
- [B] 401 Unauthorized
- [C] 404 Not Found
- [D] 500 Internal Server Error

#### Q36. In JAX-RS, to extract query parameters from a request URL like `/products?sort=price&page=2` into method arguments, you use the ________ annotation.
- [A] `@PathParam`
- [B] `@QueryParam`
- [C] `@FormParam`
- [D] `@MatrixParam`

---

### Section 5: Web Application Security & Spring Security with JWT (Chapter 05 & Lab 05)

#### Q37. In Spring Security, once authentication succeeds, the authenticated token is stored for the duration of the request in thread-local storage via `________.getContext().setAuthentication(authToken)`.
- [A] `HttpServletRequest`
- [B] `HttpSession`
- [C] `SecurityContextHolder`
- [D] `ApplicationContext`

#### Q38. In stateless REST APIs utilizing JWT Bearer tokens, CSRF protection is safely disabled because tokens are submitted in the `Authorization` header rather than automatically attached browser ________.
- [A] local storage
- [B] indexedDB
- [C] session cache
- [D] cookies

#### Q39. In Spring Security 6/7, to configure the application so that it never creates or stores an `HttpSession` across requests, the session creation policy must be set to `SessionCreationPolicy.________`.
- [A] STATELESS
- [B] NEVER
- [C] ALWAYS
- [D] IF_REQUIRED

#### Q40. The signature of an HMAC-SHA256 (`HS256`) JSON Web Token is generated by hashing the Base64URL-encoded ________ and Base64URL-encoded ________ with a secret key.
- [A] Algorithm; Claims
- [B] Username; Password
- [C] TokenId; Expiration
- [D] Header; Payload

---

# 💻 PART 2 — Code Tracing & "Find the Bug" (4 Questions × 5 Points = 20 Points)

*Instructions for Part 2: Each problem presents a short code snippet from the lab assignments containing critical design, concurrency, persistence, or security defects. For each problem:*
- **Task A (Analysis & Impact — 2 Points):** Identify the bug(s) and explain the runtime consequence / exception thrown.
- **Task B (Code Fill & Fix — 3 Points):** Complete the provided code template by writing the exact corrected code in the designated fill-in blanks `/* ______ [BLANK] ______ */`.

---

### Question 1: Concurrency & Producer-Consumer Buffer (5 Points)
*(Derived from Lab 01: Multithreading in Java — Task 3)*

A student implemented a bounded buffer for a multi-threaded producer-consumer pipeline:

```java
// === BUGGY CODE ===
public class BoundedBuffer<T> {
    private final Queue<T> queue = new LinkedList<>();
    private final int capacity;

    public BoundedBuffer(int capacity) {
        this.capacity = capacity;
    }

    public synchronized void put(T item) throws InterruptedException {
        /* Line 10 */ if (queue.size() == capacity) {
        /* Line 11 */     wait();
        /* Line 12 */ }
        /* Line 13 */ queue.add(item);
        /* Line 14 */ notify();
    }

    public synchronized T take() throws InterruptedException {
        /* Line 18 */ if (queue.isEmpty()) {
        /* Line 19 */     wait();
        /* Line 20 */ }
        /* Line 21 */ T item = queue.remove();
        /* Line 22 */ notify();
        /* Line 23 */ return item;
    }
}
```

#### Task A: Bug Identification & Runtime Impact (2 Points)
1. Identify the **two** distinct concurrency defects in lines 10–14 and lines 18–22. *(1 pt)*
2. Explain what happens at runtime when multiple producers and consumers run concurrently (specifically: why does `if` cause buffer overflow, and why does `notify()` cause lost signals / deadlock?). *(1 pt)*

#### Task B: Fill in the Blanks to Fix the Code (3 Points)
Complete the template below so that the bounded buffer is resilient against spurious wakeups and lost signals:

```java
// === STUDENT FILL-IN-THE-BLANK SOLUTION ===
public synchronized void put(T item) throws InterruptedException {
    // [Blank 1.1] Guard condition to prevent buffer overflow (1 pt):
    __________________________________________________ {
        wait();
    }
    queue.add(item);
    
    // [Blank 1.2] Notification mechanism to prevent lost signals (0.5 pt):
    __________________________________________________;
}

public synchronized T take() throws InterruptedException {
    // [Blank 1.3] Guard condition to prevent NoSuchElementException (1 pt):
    __________________________________________________ {
        wait();
    }
    T item = queue.remove();
    
    // [Blank 1.4] Notification mechanism to prevent lost signals (0.5 pt):
    __________________________________________________;
    return item;
}
```

---

### Question 2: Spring Framework & JDBC Resource Management (5 Points)
*(Derived from Lab 02: Spring Framework — Task 2)*

The following repository class was written to retrieve product entities from a relational database using raw JDBC:

```java
// === BUGGY CODE ===
@Repository
public class ProductRepository {
    private final DataSource dataSource;

    public ProductRepository(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    public Optional<Product> findById(Long id) throws SQLException {
        /* Line 10 */ Connection conn = dataSource.getConnection();
        /* Line 11 */ PreparedStatement ps = conn.prepareStatement("SELECT id, name, price FROM products WHERE id = ?");
        /* Line 12 */ ps.setLong(1, id);
        /* Line 13 */ ResultSet rs = ps.executeQuery();
        /* Line 14 */ 
        /* Line 15 */ if (rs.next()) {
        /* Line 16 */     Product p = new Product(rs.getLong("id"), rs.getString("name"), rs.getBigDecimal("price"));
        /* Line 17 */     return Optional.of(p);
        /* Line 18 */ }
        /* Line 19 */ return Optional.empty();
    }
}
```

#### Task A: Bug Identification & Runtime Impact (2 Points)
1. Identify the critical operational flaw in `findById` regarding JDBC resource lifecycle. *(1 pt)*
2. Explain the catastrophic failure that occurs in production under sustained user traffic (mention the connection pool behavior and the specific timeout exception thrown). *(1 pt)*

#### Task B: Fill in the Blanks to Fix the Code (3 Points)
Refactor the class to use Spring's production-standard `JdbcTemplate`, which handles connection pooling, resource closure, and exception translation automatically:

```java
// === STUDENT FILL-IN-THE-BLANK SOLUTION ===
@Repository
public class ProductRepository {
    // [Blank 2.1] Declare the Spring JDBC client dependency (0.5 pt):
    private final ______________________________ jdbcTemplate;

    // [Blank 2.2] Constructor injection parameter (0.5 pt):
    public ProductRepository(______________________________ jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public Optional<Product> findById(Long id) {
        String sql = "SELECT id, name, price FROM products WHERE id = ?";
        
        // [Blank 2.3] Query execution and RowMapper mapping using jdbcTemplate (2 pts):
        return jdbcTemplate.query(
            sql,
            (rs, rowNum) -> new Product(
                __________________________________________________,
                __________________________________________________,
                __________________________________________________
            ),
            id
        ).stream().findFirst();
    }
}
```

---

### Question 3: JPA / Hibernate Relationships & Lazy Loading (5 Points)
*(Derived from Lab 03: Hibernate Framework & Spring Data JPA — Task 1 & 4)*

Consider the following Spring Data JPA domain model and service method:

```java
// === BUGGY CODE ===
// --- Entity ---
@Entity
@Table(name = "customers")
public class Customer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @OneToMany(mappedBy = "customer", fetch = FetchType.LAZY)
    private List<Order> orders = new ArrayList<>();

    public List<Order> getOrders() { return orders; }
}

// --- Service Layer ---
@Service
public class CustomerReportService {
    @Autowired
    private CustomerRepository customerRepository;

    public int getCustomerTotalOrders(Long customerId) {
        /* Line 22 */ Customer customer = customerRepository.findById(customerId).orElseThrow();
        /* Line 23 */ // Transaction opened by findById has committed and closed here
        /* Line 24 */ return customer.getOrders().size(); // Line 24
    }
}
```

#### Task A: Exception Identification & Lifecycle Analysis (2 Points)
1. What exact Java runtime exception is thrown at Line 24 when `getCustomerTotalOrders` is called? *(1 pt)*
2. Explain why this exception is thrown in terms of JPA entity lifecycle states (specifically: Managed vs Detached) and the database `Session` boundary. *(1 pt)*

#### Task B: Fill in the Blanks to Fix the Code (3 Points)
Provide **two** production-standard solutions to resolve this issue:

```java
// === STUDENT FILL-IN-THE-BLANK SOLUTION ===

// --- FIX OPTION 1: Service Layer Transactional Boundary (1.5 pts) ---
@Service
public class CustomerReportService {
    private final CustomerRepository customerRepository;
    public CustomerReportService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    // [Blank 3.1] Annotation to keep the Persistence Context / Session open (1.5 pts):
    __________________________________________________
    public int getCustomerTotalOrders(Long customerId) {
        Customer customer = customerRepository.findById(customerId).orElseThrow();
        return customer.getOrders().size();
    }
}

// --- FIX OPTION 2: Repository Layer JOIN FETCH Query (1.5 pts) ---
public interface CustomerRepository extends JpaRepository<Customer, Long> {

    // [Blank 3.2] JPQL query string with eager fetch join to eliminate lazy initialization (1.5 pts):
    @Query("______________________________________________________________________")
    Optional<Customer> findByIdWithOrders(@Param("id") Long id);
}
```

---

### Question 4: Spring Security & JWT Authentication Filter (5 Points)
*(Derived from Lab 05: Security in Java Web Applications — Task 4)*

A student implemented a custom JWT authentication filter extending Spring Security's `OncePerRequestFilter`:

```java
// === BUGGY CODE ===
@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    private final JwtTokenService jwtTokenService;
    private final UserDetailsService userDetailsService;

    public JwtAuthenticationFilter(JwtTokenService jwtTokenService, UserDetailsService userDetailsService) {
        this.jwtTokenService = jwtTokenService;
        this.userDetailsService = userDetailsService;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {
        /* Line 14 */ String authHeader = request.getHeader("Authorization");
        /* Line 15 */ 
        /* Line 16 */ if (authHeader != null && authHeader.startsWith("Bearer ")) {
        /* Line 17 */     String token = authHeader.substring(7);
        /* Line 18 */     if (jwtTokenService.validateToken(token)) {
        /* Line 19 */         String username = jwtTokenService.extractUsername(token);
        /* Line 20 */         UserDetails userDetails = userDetailsService.loadUserByUsername(username);
        /* Line 21 */         
        /* Line 22 */         var authToken = new UsernamePasswordAuthenticationToken(
        /* Line 23 */                 userDetails, null, userDetails.getAuthorities());
        /* Line 24 */         authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
        /* Line 25 */         
        /* Line 26 */         SecurityContextHolder.getContext().setAuthentication(authToken);
        /* Line 27 */     }
        /* Line 28 */ }
        /* Line 29 */ // <-- Notice what is missing before the method concludes!
    }
}
```

#### Task A: Bug Identification & Runtime Impact (2 Points)
1. Identify the critical method invocation missing at Line 29. *(1 pt)*
2. What symptom does an HTTP client experience when sending a request with a valid Bearer token to a protected endpoint (e.g. `GET /api/products`)? *(1 pt)*

#### Task B: Fill in the Blanks to Fix the Code (3 Points)
Complete the essential security filter steps below:

```java
// === STUDENT FILL-IN-THE-BLANK SOLUTION ===
@Override
protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
        throws ServletException, IOException {
    String authHeader = request.getHeader("Authorization");

    if (authHeader != null && authHeader.startsWith("Bearer ")) {
        String token = authHeader.substring(7);
        if (jwtTokenService.validateToken(token)) {
            String username = jwtTokenService.extractUsername(token);
            UserDetails userDetails = userDetailsService.loadUserByUsername(username);
            
            // [Blank 4.1] Instantiate the authenticated token (1 pt):
            var authToken = new __________________________________________________(
                    userDetails, null, userDetails.getAuthorities());
            authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
            
            // [Blank 4.2] Store the authentication token into thread-local storage (1 pt):
            ______________________________________________________________________;
        }
    }

    // [Blank 4.3] Propagate request/response downstream along the FilterChain (1 pt):
    ______________________________________________________________________;
}
```

---

# 🔑 INSTRUCTOR MARKING SCHEME & COMPREHENSIVE ANSWER KEY

## Part 1.A: Conceptual QCM Answer Key (20 × 2 pts = 40 Points)

| No. | Key | Topic | Rationale & Concept Tested |
|:---:|:---:|:---|:---|
| **Q1** | **B** | Lab 1: Threads | `start()` spawns an OS thread; `run()` only executes code synchronously on the caller thread. |
| **Q2** | **C** | Lab 1: Callable | `Runnable.run()` returns `void` and cannot throw checked exceptions; `Callable.call()` returns a typed value and can throw checked exceptions. |
| **Q3** | **D** | Lab 1: Volatile | `volatile` provides memory visibility and *happens-before*; it does not ensure mutual exclusion for compound actions (`counter++`). |
| **Q4** | **A** | Lab 1: Virtual Threads | Virtual Threads unmount from carrier threads during blocking I/O, achieving massive concurrency with lightweight footprint. |
| **Q5** | **B** | Lab 2: DI Best Practice | Constructor injection allows `final` immutable fields and pure POJO unit testing without Spring context. |
| **Q6** | **C** | Lab 2: Bean Scopes | The default Spring bean scope is `singleton` (one shared instance per ApplicationContext). |
| **Q7** | **A** | Lab 2: Spring Boot | `@SpringBootApplication` bundles `@Configuration`, `@EnableAutoConfiguration`, and `@ComponentScan`. |
| **Q8** | **D** | Lab 2: Spring JDBC | `JdbcTemplate` automates resource closing (preventing connection leaks) and maps SQL exceptions to Spring's unchecked hierarchy. |
| **Q9** | **B** | Lab 3: JPA vs Hibernate | JPA is the standardized specification; Hibernate ORM is the concrete implementation provider. |
| **Q10** | **C** | Lab 3: Entity Lifecycle | Newly instantiated entities via `new` are in the **Transient (New)** state until persisted. |
| **Q11** | **D** | Lab 3: Relationships | The entity containing the foreign key column (`@ManyToOne` child) is the owner and defines `@JoinColumn`. |
| **Q12** | **A** | Lab 3: N+1 Problem | 1 query for parents + N queries for children; eliminated with `JOIN FETCH` or `@EntityGraph`. |
| **Q13** | **B** | Lab 4: HTTP Semantics | `GET` is safe (read-only) and idempotent (repeated identical calls leave system state unchanged). |
| **Q14** | **A** | Lab 4: REST Status Codes | Creating a resource returns `201 Created` with a `Location: /api/products/{id}` header. |
| **Q15** | **C** | Lab 4: JAX-RS | `@PathParam` binds URI path variables (e.g. `{id}`) to method arguments. |
| **Q16** | **D** | Lab 4: JAX-RS Errors | `ExceptionMapper<E>` annotated with `@Provider` maps thrown exceptions to HTTP `Response` objects. |
| **Q17** | **B** | Lab 5: Security Concepts | Authentication verifies identity ("Who are you?"); Authorization checks permissions ("What can you do?"). |
| **Q18** | **D** | Lab 5: HTTP Security Codes | `401 Unauthorized` = unauthenticated (missing credentials); `403 Forbidden` = authenticated but insufficient roles. |
| **Q19** | **A** | Lab 5: Password Hashing | BCrypt employs automatic random salting and a configurable work factor to defeat dictionary and brute-force attacks. |
| **Q20** | **C** | Lab 5: JWT RFC 7519 | A JWT consists of three Base64URL-encoded components: `Header.Payload.Signature`. |

---

## Part 1.B: Fill-in-the-Blank QCM Answer Key (20 × 2 pts = 40 Points)

| No. | Key | Topic | Rationale & Completed Sentence |
|:---:|:---:|:---|:---|
| **Q21** | **B** | Lab 1: Monitors | "In Java intrinsic monitors, calling `wait()` inside an `if` block is dangerous because of **spurious wakeups**..." |
| **Q22** | **C** | Lab 1: Monitors | "...causes the JVM to throw **`IllegalMonitorStateException`** at runtime." |
| **Q23** | **A** | Lab 1: Deadlock | "...calling **`notify()`** instead of `notifyAll()` can cause a lost-signal deadlock..." |
| **Q24** | **D** | Lab 1: Deadlock | "...is defined in the Coffman deadlock conditions as **Hold and Wait**." |
| **Q25** | **B** | Lab 2: Spring MVC | "...the **`@RequestBody`** annotation is placed on a method parameter to deserialize the incoming HTTP JSON payload..." |
| **Q26** | **A** | Lab 2: Validation | "...the parameter must be annotated with **`@Valid`**." |
| **Q27** | **C** | Lab 2: Actuator | "...reporting whether the application and its dependencies are operational is **`/actuator/health`**." |
| **Q28** | **A** | Lab 2: Profiles | "...so that it only registers in a specific environment..., the class is annotated with **`@Profile`**." |
| **Q29** | **D** | Lab 3: JPA Pitfalls | "...after the database transaction and session have closed, Hibernate throws **`LazyInitializationException`**." |
| **Q30** | **A** | Lab 3: Fetch Defaults | "...single-valued relationships default to **EAGER** fetch type, whereas collection relationships default to **LAZY** fetch type." |
| **Q31** | **B** | Lab 3: Spring Data | "...the repository method must also be annotated with **`@Modifying`**." |
| **Q32** | **C** | Lab 3: Entity Lifecycle | "...after the transaction commits enters the **Detached** state." |
| **Q33** | **B** | Lab 4: JAX-RS | "...the **`@Produces`** annotation specifies the MIME media types that an endpoint method can produce..." |
| **Q34** | **D** | Lab 4: HTTP Methods | "...the **PUT** method represents a complete replacement..., whereas the **PATCH** method represents a partial modification..." |
| **Q35** | **C** | Lab 4: Status Codes | "...the server should return HTTP status code **404 Not Found**." |
| **Q36** | **B** | Lab 4: JAX-RS | "...you use the **`@QueryParam`** annotation." |
| **Q37** | **C** | Lab 5: Security Context | "...stored for the duration of the request in thread-local storage via **`SecurityContextHolder`**`.getContext().setAuthentication(authToken)`." |
| **Q38** | **D** | Lab 5: CSRF Protection | "...rather than automatically attached browser **cookies**." |
| **Q39** | **A** | Lab 5: Stateless Security | "...must be set to `SessionCreationPolicy.<strong>STATELESS</strong>`." |
| **Q40** | **D** | Lab 5: JWT Architecture | "...by hashing the Base64URL-encoded **Header** and Base64URL-encoded **Payload** with a secret key." |

---

## Part 2: Code Tracing & "Find the Bug" Marking Scheme (4 × 5 pts = 20 Points)

### Problem 1 Solution (Concurrency: Guarded Blocks & BoundedBuffer)
#### Task A: Bug Identification & Runtime Impact (2 Points)
1. **Defects Identified (1 pt):**
   - Lines 10 & 18 use single `if` statements instead of loop-guarded `while` constructs. *(0.5 pt)*
   - Lines 14 & 22 use `notify()` instead of `notifyAll()`. *(0.5 pt)*
2. **Runtime Consequences (1 pt):**
   - **Spurious Wakeup / Capacity Violation:** With `if`, when a waiting producer wakes up (or another thread claims the lock first), it does not re-evaluate the condition. It executes `queue.add(item)` blindly, violating the buffer capacity limit. Similarly, a woken consumer executes `queue.remove()` on an empty deque, throwing `NoSuchElementException`. *(0.5 pt)*
   - **Lost Signal / System Deadlock:** `notify()` wakes up only one arbitrary waiting thread without distinguishing producers from consumers. If a producer fills the buffer and accidentally wakes another waiting producer instead of a consumer, the woken thread sees the buffer full, re-enters `wait()`, and the notification signal is lost forever. All threads eventually stall in `WAITING` state. *(0.5 pt)*

#### Task B: Fill-in-the-Blank Solution (3 Points)
- **[Blank 1.1] (1 pt):** `while (queue.size() == capacity)` *(Accept equivalent: `while (queue.size() >= capacity)`)*
- **[Blank 1.2] (0.5 pt):** `notifyAll()`
- **[Blank 1.3] (1 pt):** `while (queue.isEmpty())` *(Accept equivalent: `while (queue.size() == 0)`)*
- **[Blank 1.4] (0.5 pt):** `notifyAll()`

---

### Problem 2 Solution (Spring Framework: JDBC Resource Management)
#### Task A: Bug Identification & Runtime Impact (2 Points)
1. **Defect Identified (1 pt):**
   - `Connection`, `PreparedStatement`, and `ResultSet` are allocated from `dataSource` but are never closed (missing `close()` or try-with-resources). *(1 pt)*
2. **Runtime Consequence (1 pt):**
   - **Connection Pool Exhaustion:** Every invocation of `findById` leaks a physical database connection from the `HikariCP` connection pool. After a small number of requests (default pool size = 10), all pool connections remain leaked and active. Subsequent requests hang indefinitely until timing out with `SQLTransientConnectionException: Connection is not available, request timed out after 30000ms`, crashing the service for all users. *(1 pt)*

#### Task B: Fill-in-the-Blank Solution (3 Points)
- **[Blank 2.1] (0.5 pt):** `JdbcTemplate`
- **[Blank 2.2] (0.5 pt):** `JdbcTemplate`
- **[Blank 2.3] (2 pts):**
  - Parameter 1: `rs.getLong("id")` *(or `rs.getLong(1)`)* *(0.5 pt)*
  - Parameter 2: `rs.getString("name")` *(or `rs.getString(2)`)* *(0.5 pt)*
  - Parameter 3: `rs.getBigDecimal("price")` *(or `rs.getBigDecimal(3)`)* *(1 pt)*

---

### Problem 3 Solution (JPA / Hibernate: Lazy Loading & Detached State)
#### Task A: Exception Identification & Lifecycle Analysis (2 Points)
1. **Exact Exception (1 pt):**
   - `org.hibernate.LazyInitializationException` *(Accept `LazyInitializationException`)* *(1 pt)*
2. **Lifecycle & Session Boundary Explanation (1 pt):**
   - In `findById(customerId)`, Spring Data JPA opens a transactional session, fetches the scalar fields of `Customer`, and closes the session upon method return. The `orders` collection is mapped as `FetchType.LAZY`. When Line 24 executes in `CustomerReportService`, the `customer` instance is in the **Detached** lifecycle state. When Hibernate tries to navigate `customer.getOrders()`, there is no active Hibernate `Session` / Persistence Context bound to the thread to emit the SQL query, causing the immediate exception. *(1 pt)*

#### Task B: Fill-in-the-Blank Solution (3 Points)
- **[Blank 3.1] Service Boundary Fix (1.5 pts):**
  - `@Transactional(readOnly = true)` *(or `@Transactional`)* *(1.5 pts)*
- **[Blank 3.2] Repository Query Fix (1.5 pts):**
  - `SELECT c FROM Customer c JOIN FETCH c.orders WHERE c.id = :id` *(or `SELECT c FROM Customer c LEFT JOIN FETCH c.orders WHERE c.id = :id`)* *(1.5 pts)*

---

### Problem 4 Solution (Spring Security: JWT Authentication Filter)
#### Task A: Bug Identification & Runtime Impact (2 Points)
1. **Defect Identified (1 pt):**
   - The filter completes without calling `filterChain.doFilter(request, response)` to pass the request to the subsequent filter in the chain. *(1 pt)*
2. **Runtime Consequence (1 pt):**
   - **Filter Chain Stoppage / Blank Response:** The servlet filter pipeline is abruptly severed before reaching Spring MVC's `DispatcherServlet`. The client receives an empty HTTP `200 OK` (or connection reset) with a `Content-Length: 0` body, and the controller endpoint handler is never invoked. *(1 pt)*

#### Task B: Fill-in-the-Blank Solution (3 Points)
- **[Blank 4.1] (1 pt):** `UsernamePasswordAuthenticationToken`
- **[Blank 4.2] (1 pt):** `SecurityContextHolder.getContext().setAuthentication(authToken)`
- **[Blank 4.3] (1 pt):** `filterChain.doFilter(request, response)`
