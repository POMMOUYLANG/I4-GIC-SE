# MIDTERM EXAMINATION
**Course:** Software Engineering (I4-SE)  
**Academic Year:** 2026-2027 &nbsp;|&nbsp; **Date:** 01-Dec-2026 &nbsp;|&nbsp; **Duration:** 90 min &nbsp;|&nbsp; **Total Marks:** 100  

**Student Name:** __________________________________  
**Student ID:** &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;__________________________________  
**Group:** &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;__________________________________  

### Instructions:
1. **Test Conditions:** Closed-book exam (90 mins, 100 marks, answer ALL questions). No electronic devices, notes, or outside materials permitted. Write your Name, ID, and Group before starting.
2. **Part 1 & 2 QCM Rules:** Circle clearly ONE answer ($A$, $B$, $C$, or $D$) per question. Ambiguous or multiple choices earn 0 points. No negative marking.
3. **Part 3 Task A & B Guidelines:** For Task A, state the line number(s) and concisely describe the bug. For Task B, fill in the blanks with correct Java code.
4. **Academic Integrity:** Write legibly in blue/black ink. Any cheating, copying, or communication results in immediate disqualification and a grade of zero (0).

---

## 📋 Exam Blueprint & Specification Matrix

| Part | Component | Question Count | Marks per Item | Total Marks | Target Blooms Level |
| :--- | :--- | :---: | :---: | :---: | :--- |
| **Part 1** | **Conceptual Multiple Choice (QCM)** | **15** | **2 pts** | **30 pts** | Recall, Understanding, Concept Analysis |
| &nbsp;&nbsp;↳ Section 1 | Lab 01 / Ch 01: Multithreading in Java | 3 | 2 pts | 6 pts | Threads, Volatile, Virtual Threads |
| &nbsp;&nbsp;↳ Section 2 | Lab 02 / Ch 02: Spring Framework & IoC | 3 | 2 pts | 6 pts | DI, Scopes, Spring Boot Auto-config |
| &nbsp;&nbsp;↳ Section 3 | Lab 03 / Ch 03: Hibernate & Spring Data JPA | 3 | 2 pts | 6 pts | ORM Spec, Entity Lifecycle, Ownership |
| &nbsp;&nbsp;↳ Section 4 | Lab 04 / Ch 04: RESTful Web Services (JAX-RS) | 3 | 2 pts | 6 pts | HTTP Semantics, Status Codes, ExceptionMapper |
| &nbsp;&nbsp;↳ Section 5 | Lab 05 / Ch 05: Web Security (Spring Security, JWT) | 3 | 2 pts | 6 pts | AuthN/AuthZ, BCrypt, JWT Architecture |
| **Part 2** | **Fill-in-the-Blank QCM (4-Choice A, B, C, D)** | **15** | **2 pts** | **30 pts** | Precise Terminology, Traps & Rules |
| &nbsp;&nbsp;↳ Section 1 | Lab 01 / Ch 01: Multithreading in Java | 3 | 2 pts | 6 pts | Spurious Wakeups, Monitor Locks, Deadlocks |
| &nbsp;&nbsp;↳ Section 2 | Lab 02 / Ch 02: Spring Framework & IoC | 3 | 2 pts | 6 pts | RequestBody, Validation, Actuator Health |
| &nbsp;&nbsp;↳ Section 3 | Lab 03 / Ch 03: Hibernate & Spring Data JPA | 3 | 2 pts | 6 pts | LazyInitialization, Fetch Defaults, Modifying |
| &nbsp;&nbsp;↳ Section 4 | Lab 04 / Ch 04: RESTful Web Services (JAX-RS) | 3 | 2 pts | 6 pts | Produces, PUT vs PATCH, QueryParam |
| &nbsp;&nbsp;↳ Section 5 | Lab 05 / Ch 05: Web Security (Spring Security, JWT) | 3 | 2 pts | 6 pts | SecurityContext, Cookies & CSRF, Stateless |
| **Part 3** | **Code Tracing, Fill-in & Bug Fixing** | **5** | **8 pts** | **40 pts** | Bug Diagnosis (4 pts) + Fill-in Code Fix (4 pts) |
| &nbsp;&nbsp;↳ Problem 1 | Lab 01 / Ch 01: Multithreading Guarded Blocks | 1 | 8 pts | 8 pts | Concurrency / Monitor Lock Pitfalls |
| &nbsp;&nbsp;↳ Problem 2 | Lab 02 / Ch 02: Spring JDBC Resource Management | 1 | 8 pts | 8 pts | Connection Pool Starvation & JdbcTemplate |
| &nbsp;&nbsp;↳ Problem 3 | Lab 03 / Ch 03: Hibernate JPA Lazy Loading & Detached | 1 | 8 pts | 8 pts | Transaction Boundary & Fetch Strategy |
| &nbsp;&nbsp;↳ Problem 4 | Lab 04 / Ch 04: JAX-RS Resource Creation & Status Codes | 1 | 8 pts | 8 pts | REST Semantics, Location Header, Bean Validation |
| &nbsp;&nbsp;↳ Problem 5 | Lab 05 / Ch 05: Spring Security JWT Filter Propagation | 1 | 8 pts | 8 pts | Filter Chain Execution & doFilter Propagation |
| **Total** | | **35 Questions** | | **100 pts** | |

---

# 📝 PART 1 — Conceptual Multiple Choice Questions (15 Questions × 2 Points = 30 Points)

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

---

### Section 2: Spring Framework & Spring Boot (Chapter 02 & Lab 02)

#### Q4. Why is Constructor Injection strongly favored over Field Injection (`@Autowired` on private fields) in Spring development?
- [A] Field injection slows down HTTP throughput by over 50%.
- [B] Constructor injection bypasses Spring's ApplicationContext initialization.
- [C] Constructor injection enables immutable dependencies (`final` fields), prevents uninitialized `NullPointerException` during plain unit testing, and makes dependencies explicit.
- [D] Field injection was permanently removed in Spring Boot 3.

#### Q5. What is the default bean scope in the Spring Framework?
- [A] `prototype`
- [B] `singleton`
- [C] `request`
- [D] `session`

#### Q6. Which three annotations are composed together under the `@SpringBootApplication` meta-annotation?
- [A] `@Configuration`, `@EnableAutoConfiguration`, `@ComponentScan`
- [B] `@Service`, `@Repository`, `@Controller`
- [C] `@Entity`, `@EnableJpaRepositories`, `@Transactional`
- [D] `@EnableWebSecurity`, `@RestController`, `@Validated`

---

### Section 3: Hibernate Framework & Spring Data JPA (Chapter 03 & Lab 03)

#### Q7. What is the precise architectural relationship between JPA (Jakarta Persistence API) and Hibernate ORM?
- [A] JPA is a database server, while Hibernate is a client driver.
- [B] Hibernate is the specification, and JPA is an implementation.
- [C] JPA works only with NoSQL databases, while Hibernate works only with SQL databases.
- [D] JPA is the standardized specification (interfaces and metadata rules), while Hibernate ORM is a concrete implementation of that specification.

#### Q8. When an entity is freshly instantiated in memory using `new Product("Keyboard", 45.0)`, what JPA lifecycle state does it occupy?
- [A] Managed (Persistent)
- [B] Detached
- [C] Transient (New)
- [D] Removed

#### Q9. In a bidirectional `@OneToMany` / `@ManyToOne` association between `Order` (one) and `OrderLine` (many), which entity should own the relationship and define the `@JoinColumn`?
- [A] `Order`, because it acts as the parent entity.
- [B] `OrderLine` (the many side), because the foreign key column physically resides in the `order_lines` database table.
- [C] Both entities must specify `@JoinColumn` with the same name.
- [D] Neither; Spring Data JPA always requires a join table for bidirectional associations.

---

### Section 4: RESTful Web Services & JAX-RS (Chapter 04 & Lab 04)

#### Q10. Which HTTP method is classified as both **safe** (does not alter server state) and **idempotent** (multiple identical requests produce the same side-effects as one)?
- [A] `GET`
- [B] `POST`
- [C] `PATCH`
- [D] `DELETE`

#### Q11. According to REST architectural conventions, what HTTP status code and response header must be returned after successfully creating a resource via `POST /api/products`?
- [A] `200 OK` with header `Set-Cookie`
- [B] `204 No Content` with header `Content-Type: text/plain`
- [C] `301 Moved Permanently` with header `Retry-After`
- [D] `201 Created` with header `Location` containing the URI of the newly created resource

#### Q12. In JAX-RS / Jersey, what is the standard mechanism to globally intercept exceptions and transform them into structured HTTP JSON responses (e.g., RFC 7807 Problem Details)?
- [A] Wrapping every resource method in a `try-catch` block.
- [B] Declaring error pages inside `web.xml`.
- [C] Implementing the `ExceptionMapper<E>` interface and annotating the class with `@Provider`.
- [D] Creating a servlet filter that catches `Throwable` and returns HTML.

---

### Section 5: Web Application Security & Spring Security with JWT (Chapter 05 & Lab 05)

#### Q13. What is the fundamental difference between **Authentication** and **Authorization**?
- [A] Authentication verifies what actions a user can perform; Authorization verifies who the user is.
- [B] Authentication verifies the identity of the user ("Who are you?"); Authorization determines their permissions and access rights ("What are you allowed to do?").
- [C] Authentication is handled by the browser; Authorization is handled by the database.
- [D] Authentication uses symmetric ciphers; Authorization uses asymmetric ciphers.

#### Q14. Why is password hashing with `BCryptPasswordEncoder` superior to standard cryptographic hashes like SHA-256 or MD5?
- [A] BCrypt automatically incorporates a cryptographic salt and has an adaptive work factor (iteration cost) to resist offline brute-force and GPU dictionary attacks.
- [B] BCrypt encrypts passwords with a private key so they can be decrypted by administrators.
- [C] BCrypt compresses passwords into 16-bit strings.
- [D] BCrypt transmits passwords over HTTPS without requiring TLS certificates.

#### Q15. According to RFC 7519, what are the three distinct components of a JSON Web Token (JWT) separated by periods (`.`)?
- [A] Metadata, Body, Checksum
- [B] ClientId, Scope, SecretKey
- [C] Header, Payload, Signature
- [D] Issuer, Subject, Hash

---

# ✏️ PART 2 — Fill-in-the-Blank Multiple Choice (15 Questions × 2 Points = 30 Points)

*Instructions: Complete each sentence by selecting and circling the best answer (A, B, C, or D) for the blank `________`. Each correct answer earns 2 points.*

---

### Section 1: Multithreading in Java (Chapter 01 & Lab 01)

#### Q16. In Java intrinsic monitors, calling `wait()` inside an `if` block is dangerous because of ________; therefore, `wait()` must always be placed inside a `while` loop.
- [A] deadlocks caused by priority inversion
- [B] spurious wakeups where a thread wakes up without an explicit notification or before the condition is satisfied
- [C] StackOverflowError resulting from repeated lock acquisitions
- [D] garbage collection pauses interfering with the thread monitor

#### Q17. Invoking `wait()` or `notify()` on an object without holding that object's monitor lock causes the JVM to throw ________ at runtime.
- [A] `NullPointerException`
- [B] `ConcurrentModificationException`
- [C] `IllegalMonitorStateException`
- [D] `ThreadDeathException`

#### Q18. A condition where a thread holds at least one resource and is waiting to acquire additional resources held by other threads is defined in the Coffman deadlock conditions as ________.
- [A] Mutual Exclusion
- [B] No Preemption
- [C] Circular Wait
- [D] Hold and Wait

---

### Section 2: Spring Framework & Spring Boot (Chapter 02 & Lab 02)

#### Q19. In Spring MVC / REST controllers, the ________ annotation is placed on a method parameter to deserialize the incoming HTTP JSON request body into a Java DTO.
- [A] `@RequestBody`
- [B] `@RequestParam`
- [C] `@PathVariable`
- [D] `@RequestHeader`

#### Q20. To trigger Jakarta Bean Validation constraints (such as `@NotNull` and `@Min`) on a request payload in a Spring controller, the parameter must be annotated with ________.
- [A] `@CheckConstraints`
- [B] `@AutoVerify`
- [C] `@Valid`
- [D] `@Inspect`

#### Q21. The Spring Boot Actuator endpoint responsible for reporting whether the application and its dependencies (database, disk) are operational is ________.
- [A] `/actuator/metrics`
- [B] `/actuator/health`
- [C] `/actuator/env`
- [D] `/actuator/info`

---

### Section 3: Hibernate Framework & Spring Data JPA (Chapter 03 & Lab 03)

#### Q22. When an application attempts to access an uninitialized lazy collection or proxy after the database transaction and Hibernate `Session` have closed, Hibernate throws ________.
- [A] `TransactionRequiredException`
- [B] `EntityNotFoundException`
- [C] `StaleObjectStateException`
- [D] `LazyInitializationException`

#### Q23. By default in Jakarta Persistence (JPA), single-valued relationships (`@ManyToOne` and `@OneToOne`) use the ________ fetch strategy, whereas collection relationships (`@OneToMany` and `@ManyToMany`) use the ________ fetch strategy.
- [A] EAGER; LAZY
- [B] LAZY; EAGER
- [C] EAGER; EAGER
- [D] LAZY; LAZY

#### Q24. In Spring Data JPA, to execute custom `UPDATE` or `DELETE` JPQL queries defined with `@Query`, the repository method must also be annotated with ________.
- [A] `@Mutating`
- [B] `@Modifying`
- [C] `@UpdateQuery`
- [D] `@Execute`

---

### Section 4: RESTful Web Services & JAX-RS (Chapter 04 & Lab 04)

#### Q25. In JAX-RS, the ________ annotation specifies the MIME media types that an endpoint method can produce and return to the client in the HTTP response body.
- [A] `@Consumes`
- [B] `@Accepts`
- [C] `@Produces`
- [D] `@Format`

#### Q26. In HTTP REST architecture, the ________ method represents a complete replacement of a resource, whereas the ________ method represents a partial modification of specific fields.
- [A] POST; PUT
- [B] PATCH; PUT
- [C] PUT; POST
- [D] PUT; PATCH

#### Q27. In JAX-RS, to extract query parameters from a request URL like `/products?sort=price&page=2` into method arguments, you use the ________ annotation.
- [A] `@QueryParam`
- [B] `@PathParam`
- [C] `@FormParam`
- [D] `@MatrixParam`

---

### Section 5: Web Application Security & Spring Security with JWT (Chapter 05 & Lab 05)

#### Q28. In Spring Security, once authentication succeeds, the authenticated token is stored for the duration of the request in thread-local storage via `________.getContext().setAuthentication(authToken)`.
- [A] `HttpServletRequest`
- [B] `HttpSession`
- [C] `SecurityContextHolder`
- [D] `ApplicationContext`

#### Q29. In stateless REST APIs utilizing JWT Bearer tokens, CSRF protection is safely disabled because tokens are submitted in the `Authorization` header rather than automatically attached browser ________.
- [A] local storage
- [B] indexedDB
- [C] session cache
- [D] cookies

#### Q30. In Spring Security 6/7, to configure the application so that it never creates or stores an `HttpSession` across requests, the session creation policy must be set to `SessionCreationPolicy.________`.
- [A] STATELESS
- [B] NEVER
- [C] ALWAYS
- [D] IF_REQUIRED

---

# 💻 PART 3 — Code Tracing, Fill-in & Bug Fixing (5 Questions × 8 Points = 40 Points)

*Instructions for Part 3: Each problem presents a short code snippet from the lab assignments containing critical design, concurrency, persistence, or security defects. For each problem:*
- **Task A (Check for Bug — 4 Points):** Check the code snippet and identify the exact defect(s) and affected line number(s).
- **Task B (Correct the Bug — 4 Points):** Correct the bug(s) by completing the provided code template in the designated fill-in blanks `/* ______ [BLANK] ______ */`.

---

### Question 1: Concurrency & Producer-Consumer Buffer (8 Points)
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

#### Task A: Check for Bug (4 Points)
Check and identify the two distinct concurrency defects in `BoundedBuffer`:
1. **Bug 1 (Lines 10 & 18):** What is the exact defect in using `if` instead of a loop before calling `wait()`? *(2 pts)*
2. **Bug 2 (Lines 14 & 22):** What is the exact defect in calling `notify()` instead of `notifyAll()` when multiple threads wait? *(2 pts)*

#### Task B: Correct the Bug (4 Points)
Complete the template below to correct the bugs and make the buffer thread-safe:

```java
// === STUDENT FILL-IN-THE-BLANK SOLUTION ===
public synchronized void put(T item) throws InterruptedException {
    // [Blank 1.1] Guard condition to prevent buffer overflow (1 pt):
    __________________________________________________ {
        wait();
    }
    queue.add(item);
    
    // [Blank 1.2] Notification mechanism to prevent lost signals (1 pt):
    __________________________________________________;
}

public synchronized T take() throws InterruptedException {
    // [Blank 1.3] Guard condition to prevent NoSuchElementException (1 pt):
    __________________________________________________ {
        wait();
    }
    T item = queue.remove();
    
    // [Blank 1.4] Notification mechanism to prevent lost signals (1 pt):
    __________________________________________________;
    return item;
}
```

---

### Question 2: Spring Framework & JDBC Resource Management (8 Points)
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

#### Task A: Check for Bug (4 Points)
Check and identify the two critical defects in the `findById` implementation:
1. **Bug 1 (Lines 10–13 & 18):** What resource management defect occurs with `Connection`, `PreparedStatement`, and `ResultSet`? *(2 pts)*
2. **Bug 2 (Lines 10–19):** What production failure and connection pool exception occurs under concurrent user requests? *(2 pts)*

#### Task B: Correct the Bug (4 Points)
Refactor the class using Spring's production-standard `JdbcTemplate` to correct the resource leak:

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
        
        // [Blank 2.3] Query execution and RowMapper mapping using jdbcTemplate (3 pts):
        return jdbcTemplate.query(
            sql,
            (rs, rowNum) -> new Product(
                __________________________________________________, // 1 pt
                __________________________________________________, // 1 pt
                __________________________________________________  // 1 pt
            ),
            id
        ).stream().findFirst();
    }
}
```

---

### Question 3: JPA / Hibernate Relationships & Lazy Loading (8 Points)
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

#### Task A: Check for Bug (4 Points)
Check and identify the persistence bug causing failure at Line 24:
1. **Bug 1 (Line 24):** What exact Java runtime exception is thrown when `customer.getOrders().size()` executes? *(2 pts)*
2. **Bug 2 (Line 23):** What entity lifecycle state (`Transient`, `Managed`, or `Detached`) does `customer` occupy at Line 24, and why? *(2 pts)*

#### Task B: Correct the Bug (4 Points)
Provide **two** production-standard solutions to correct this bug:

```java
// === STUDENT FILL-IN-THE-BLANK SOLUTION ===

// --- FIX OPTION 1: Service Layer Transactional Boundary (2 pts) ---
@Service
public class CustomerReportService {
    private final CustomerRepository customerRepository;
    public CustomerReportService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    // [Blank 3.1] Annotation to keep the Persistence Context / Session open (2 pts):
    __________________________________________________
    public int getCustomerTotalOrders(Long customerId) {
        Customer customer = customerRepository.findById(customerId).orElseThrow();
        return customer.getOrders().size();
    }
}

// --- FIX OPTION 2: Repository Layer JOIN FETCH Query (2 pts) ---
public interface CustomerRepository extends JpaRepository<Customer, Long> {

    // [Blank 3.2] JPQL query string with eager fetch join to eliminate lazy initialization (2 pts):
    @Query("______________________________________________________________________")
    Optional<Customer> findByIdWithOrders(@Param("id") Long id);
}
```

---

### Question 4: JAX-RS RESTful Resource Creation & HTTP Semantics (8 Points)
*(Derived from Lab 04: RESTful Web Services — Task 2 & 3)*

A student implemented a JAX-RS endpoint to handle product creation:

```java
// === BUGGY CODE ===
@Path("/products")
@Produces(MediaType.APPLICATION_JSON)
public class ProductResource {
    private final ProductRepository productRepository;
    @Context private UriInfo uriInfo;

    public ProductResource(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    public Response createProduct(ProductDto dto) {
        /* Line 13 */ // Missing input validation on dto
        /* Line 14 */ Product created = productRepository.save(dto);
        /* Line 15 */ return Response.ok(created).build(); // Defective status and missing header
    }
}
```

#### Task A: Check for Bug (4 Points)
Check and identify the two REST architectural and validation defects in `createProduct`:
1. **Bug 1 (Line 13):** What validation annotation is missing on the `ProductDto dto` parameter to validate input fields? *(2 pts)*
2. **Bug 2 (Line 15):** What HTTP status code and response header are incorrectly omitted according to REST RFC standards for resource creation? *(2 pts)*

#### Task B: Correct the Bug (4 Points)
Complete the corrected method implementation below:

```java
// === STUDENT FILL-IN-THE-BLANK SOLUTION ===
@POST
@Consumes(MediaType.APPLICATION_JSON)
// [Blank 4.1] Annotation to trigger Bean Validation on incoming payload (1 pt):
public Response createProduct(____________________ ProductDto dto) {
    Product created = productRepository.save(dto);
    
    // [Blank 4.2] Build canonical URI for the new resource using uriInfo (1.5 pts):
    URI location = uriInfo.getAbsolutePathBuilder()
                          .path(________________________________________)
                          .build();
    
    // [Blank 4.3] Return HTTP 201 Created with Location header and response body (1.5 pts):
    return Response.__________________________________________________
                   .build();
}
```

---

### Question 5: Spring Security & JWT Authentication Filter (8 Points)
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

#### Task A: Check for Bug (4 Points)
Check and identify the security filter pipeline bug:
1. **Bug 1 (Line 29):** What critical method call is missing at the conclusion of `doFilterInternal`? *(2 pts)*
2. **Bug 2 (Filter Pipeline):** What happens to the HTTP request if this missing method is never called? *(2 pts)*

#### Task B: Correct the Bug (4 Points)
Complete the essential security filter steps below to correct the bug:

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
            
            // [Blank 5.1] Instantiate the authenticated token (1.5 pts):
            var authToken = new __________________________________________________(
                    userDetails, null, userDetails.getAuthorities());
            authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
            
            // [Blank 5.2] Store the authentication token into thread-local storage (1.5 pts):
            ______________________________________________________________________;
        }
    }

    // [Blank 5.3] Propagate request/response downstream along the FilterChain (1 pt):
    ______________________________________________________________________;
}
```

---

# 🔑 INSTRUCTOR MARKING SCHEME & COMPREHENSIVE ANSWER KEY

## Part 1: Conceptual QCM Answer Key (15 × 2 pts = 30 Points)

| No. | Key | Topic | Rationale & Concept Tested |
|:---:|:---:|:---|:---|
| **Q1** | **B** | Lab 1: Threads | `start()` spawns an OS thread; `run()` only executes code synchronously on the caller thread. |
| **Q2** | **D** | Lab 1: Volatile | `volatile` provides memory visibility and *happens-before*; it does not ensure mutual exclusion for compound actions (`counter++`). |
| **Q3** | **A** | Lab 1: Virtual Threads | Virtual Threads unmount from carrier threads during blocking I/O, achieving massive concurrency with lightweight footprint. |
| **Q4** | **C** | Lab 2: DI Best Practice | Constructor injection allows `final` immutable fields and pure POJO unit testing without Spring context. |
| **Q5** | **B** | Lab 2: Bean Scopes | The default Spring bean scope is `singleton` (one shared instance per ApplicationContext). |
| **Q6** | **A** | Lab 2: Spring Boot | `@SpringBootApplication` bundles `@Configuration`, `@EnableAutoConfiguration`, and `@ComponentScan`. |
| **Q7** | **D** | Lab 3: JPA vs Hibernate | JPA is the standardized specification; Hibernate ORM is the concrete implementation provider. |
| **Q8** | **C** | Lab 3: Entity Lifecycle | Newly instantiated entities via `new` are in the **Transient (New)** state until persisted. |
| **Q9** | **B** | Lab 3: Relationships | The entity containing the foreign key column (`@ManyToOne` child) is the owner and defines `@JoinColumn`. |
| **Q10** | **A** | Lab 4: HTTP Semantics | `GET` is safe (read-only) and idempotent (repeated identical calls leave system state unchanged). |
| **Q11** | **D** | Lab 4: REST Status Codes | Creating a resource returns `201 Created` with a `Location: /api/products/{id}` header. |
| **Q12** | **C** | Lab 4: JAX-RS Errors | `ExceptionMapper<E>` annotated with `@Provider` maps thrown exceptions to HTTP `Response` objects. |
| **Q13** | **B** | Lab 5: Security Concepts | Authentication verifies identity ("Who are you?"); Authorization checks permissions ("What can you do?"). |
| **Q14** | **A** | Lab 5: Password Hashing | BCrypt employs automatic random salting and a configurable work factor to defeat dictionary and brute-force attacks. |
| **Q15** | **C** | Lab 5: JWT RFC 7519 | A JWT consists of three Base64URL-encoded components: `Header.Payload.Signature`. |

---

## Part 2: Fill-in-the-Blank QCM Answer Key (15 × 2 pts = 30 Points)

| No. | Key | Topic | Rationale & Completed Sentence |
|:---:|:---:|:---|:---|
| **Q16** | **B** | Lab 1: Monitors | "In Java intrinsic monitors, calling `wait()` inside an `if` block is dangerous because of **spurious wakeups**..." |
| **Q17** | **C** | Lab 1: Monitors | "...causes the JVM to throw **`IllegalMonitorStateException`** at runtime." |
| **Q18** | **D** | Lab 1: Deadlock | "...is defined in the Coffman deadlock conditions as **Hold and Wait**." |
| **Q19** | **A** | Lab 2: Spring MVC | "...the **`@RequestBody`** annotation is placed on a method parameter to deserialize the incoming HTTP JSON payload..." |
| **Q20** | **C** | Lab 2: Validation | "...the parameter must be annotated with **`@Valid`**." |
| **Q21** | **B** | Lab 2: Actuator | "...reporting whether the application and its dependencies are operational is **`/actuator/health`**." |
| **Q22** | **D** | Lab 3: JPA Pitfalls | "...after the database transaction and session have closed, Hibernate throws **`LazyInitializationException`**." |
| **Q23** | **A** | Lab 3: Fetch Defaults | "...single-valued relationships default to **EAGER** fetch type, whereas collection relationships default to **LAZY** fetch type." |
| **Q24** | **B** | Lab 3: Spring Data | "...the repository method must also be annotated with **`@Modifying`**." |
| **Q25** | **C** | Lab 4: JAX-RS | "...the **`@Produces`** annotation specifies the MIME media types that an endpoint method can produce..." |
| **Q26** | **D** | Lab 4: HTTP Methods | "...the **PUT** method represents a complete replacement..., whereas the **PATCH** method represents a partial modification..." |
| **Q27** | **A** | Lab 4: JAX-RS | "...you use the **`@QueryParam`** annotation." |
| **Q28** | **C** | Lab 5: Security Context | "...stored for the duration of the request in thread-local storage via **`SecurityContextHolder`**`.getContext().setAuthentication(authToken)`." |
| **Q29** | **D** | Lab 5: CSRF Protection | "...rather than automatically attached browser **cookies**." |
| **Q30** | **A** | Lab 5: Stateless Security | "...must be set to `SessionCreationPolicy.<strong>STATELESS</strong>`." |

---

## Part 3: Code Tracing, Fill-in & Bug Fixing Marking Scheme (5 × 8 pts = 40 Points)

### Problem 1 Solution (Concurrency: Guarded Blocks & BoundedBuffer - 8 Points)
#### Task A: Check for Bug (4 Points)
1. **Bug 1 (Lines 10 & 18 - 2 pts):** Using `if` instead of a loop before `wait()`. Allows threads to resume execution after waking up without re-verifying the condition, leading to buffer overflow on spurious wakeups or race conditions.
2. **Bug 2 (Lines 14 & 22 - 2 pts):** Calling `notify()` instead of `notifyAll()`. Only one arbitrary thread is signaled, potentially causing lost-signal deadlocks when producers wake other producers instead of consumers.

#### Task B: Correct the Bug (4 Points)
- **[Blank 1.1] (1 pt):** `while (queue.size() == capacity)` *(Accept equivalent: `while (queue.size() >= capacity)`)*
- **[Blank 1.2] (1 pt):** `notifyAll()`
- **[Blank 1.3] (1 pt):** `while (queue.isEmpty())` *(Accept equivalent: `while (queue.size() == 0)`)*
- **[Blank 1.4] (1 pt):** `notifyAll()`

---

### Problem 2 Solution (Spring Framework: JDBC Resource Management - 8 Points)
#### Task A: Check for Bug (4 Points)
1. **Bug 1 (Lines 10–13 & 18 - 2 pts):** Unclosed JDBC resources (`Connection`, `PreparedStatement`, `ResultSet`). Leaks active physical database connections back to the `HikariCP` connection pool on every request.
2. **Bug 2 (Lines 10–19 - 2 pts):** Resource leak causes connection pool starvation under concurrent load, leading to `SQLTransientConnectionException: Connection is not available, request timed out after 30000ms`.

#### Task B: Correct the Bug (4 Points)
- **[Blank 2.1] (0.5 pt):** `JdbcTemplate`
- **[Blank 2.2] (0.5 pt):** `JdbcTemplate`
- **[Blank 2.3] (3 pts):**
  - Parameter 1: `rs.getLong("id")` *(or `rs.getLong(1)`)* *(1 pt)*
  - Parameter 2: `rs.getString("name")` *(or `rs.getString(2)`)* *(1 pt)*
  - Parameter 3: `rs.getBigDecimal("price")` *(or `rs.getBigDecimal(3)`)* *(1 pt)*

---

### Problem 3 Solution (JPA / Hibernate: Lazy Loading & Detached State - 8 Points)
#### Task A: Check for Bug (4 Points)
1. **Bug 1 (Line 24 - 2 pts):** Throws `org.hibernate.LazyInitializationException` *(or `LazyInitializationException`)* when calling `customer.getOrders().size()`.
2. **Bug 2 (Line 23 & Entity - 2 pts):** The `customer` entity is in the **Detached** lifecycle state because `findById` transactional persistence context / Hibernate Session closed prior to navigating the lazy collection outside an active transaction.

#### Task B: Correct the Bug (4 Points)
- **[Blank 3.1] Service Boundary Fix (2 pts):**
  - `@Transactional(readOnly = true)` *(or `@Transactional`)* *(2 pts)*
- **[Blank 3.2] Repository Query Fix (2 pts):**
  - `SELECT c FROM Customer c JOIN FETCH c.orders WHERE c.id = :id` *(or `SELECT c FROM Customer c LEFT JOIN FETCH c.orders WHERE c.id = :id`)* *(2 pts)*

---

### Problem 4 Solution (JAX-RS: RESTful Resource Creation & HTTP Semantics - 8 Points)
#### Task A: Check for Bug (4 Points)
1. **Bug 1 (Line 13 - 2 pts):** Missing `@Valid` annotation on `ProductDto dto`. Input payloads bypass Bean Validation, permitting invalid data (negative prices, blank names) to reach the repository.
2. **Bug 2 (Line 15 - 2 pts):** REST RFC violations: Returns `200 OK` instead of `201 Created`, and omits the mandatory `Location` URI header pointing to the newly created resource.

#### Task B: Correct the Bug (4 Points)
- **[Blank 4.1] (1 pt):** `@Valid`
- **[Blank 4.2] (1.5 pts):** `String.valueOf(created.id())` *(or `created.id().toString()`)*
- **[Blank 4.3] (1.5 pts):** `created(location).entity(created)` *(or `created(location).entity(created).status(Response.Status.CREATED)`)*

---

### Problem 5 Solution (Spring Security: JWT Authentication Filter - 8 Points)
#### Task A: Check for Bug (4 Points)
1. **Bug 1 (Line 29 - 2 pts):** Missing `filterChain.doFilter(request, response)` call at the conclusion of `doFilterInternal`.
2. **Bug 2 (Filter Pipeline - 2 pts):** Omitting `doFilter` halts the servlet filter pipeline. The request is never passed downstream to Spring's `DispatcherServlet` or the target controller, returning a blank 0-byte response to the client.

#### Task B: Correct the Bug (4 Points)
- **[Blank 5.1] (1.5 pts):** `UsernamePasswordAuthenticationToken`
- **[Blank 5.2] (1.5 pts):** `SecurityContextHolder.getContext().setAuthentication(authToken)`
- **[Blank 5.3] (1.0 pt):** `filterChain.doFilter(request, response)`
