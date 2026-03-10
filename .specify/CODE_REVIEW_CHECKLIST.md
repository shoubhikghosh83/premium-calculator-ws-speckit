# Code Review Checklist
## Premium Calculator Modernization (Spring Boot 3 / Java 17)

**Constitution Version**: 2.0.0  
**Last Updated**: March 9, 2026

---

## Instructions for Reviewers

1. **Print or open this checklist** before reviewing any PR
2. **Check all applicable boxes** below
3. **Comment with specific issues** if item fails
4. **Do NOT approve** unless all items checked (✓)
5. **Request changes** if any fail and re-review after author fixes

---

## Architecture & Layering

- [ ] **Controller is thin**: Only HTTP request/response handling, NO business logic
  - Controllers delegate to Service layer
  - No database access, no calculations in controller
  - Example pass: `return premiumService.calculatePremium(request);`
  
- [ ] **Service contains business logic**: All premium calculations, rules, validations
  - Service methods call Repository for data access
  - Service is testable with mocked Repository
  - Example pass: `Insurance type validated; base premium retrieved; rules applied`
  
- [ ] **Repository uses Spring Data JPA only**: No raw SQL, parameterized queries only
  - Uses Spring Data interface (e.g., `extends JpaRepository<Application, Long>`)
  - Custom queries use `@Query` with parameter binding (`:param` notation)
  - Example pass: `@Query("SELECT a FROM Application a WHERE a.customerName = :name")`
  
- [ ] **Entity is pure domain model**: No business logic, no service calls
  - Only JPA annotations and field definitions
  - No transient methods for calculations
  - Example pass: `@Entity public class InsuranceApplication { ... }`
  
- [ ] **DTO separates external API from internal models**
  - Request DTOs for incoming payloads (e.g., PremiumCalculationRequest)
  - Response DTOs for outgoing payloads (e.g., PremiumCalculationResponse)
  - Entities NOT exposed directly in API responses

---

## Naming Conventions

- [ ] **Class names**: PascalCase, descriptive (e.g., `PremiumCalculationService`, `InsuranceApplicationController`)
- [ ] **Method names**: camelCase, verb+noun (e.g., `calculatePremium()`, `validateInput()`)
- [ ] **Package structure**: Follows prescribed layout
  ```
  src/main/java/com/example/premiumcalculator/
    ├── controller/
    ├── service/
    ├── repository/
    ├── entity/
    ├── dto/
    ├── exception/
    └── config/
  ```
- [ ] **Constants**: UPPER_SNAKE_CASE, in config classes (e.g., `MAX_CUSTOMER_NAME_LENGTH = 100`)
- [ ] **No hardcoded values**: Magic numbers moved to application.properties
  - Example fail: `if (name.length() > 100)` — move to properties
  - Example pass: `if (name.length() > MAX_NAME_LENGTH)` where property loaded

---

## Test Coverage & TDD

- [ ] **Tests written BEFORE implementation** (TDD principle)
  - PR includes failing tests that were later fixed
  - If test added AFTER implementation, explain why (rare exception)
  
- [ ] **Test coverage ≥80% for service layer**
  - Run: `mvn clean test jacoco:report`
  - Check: `target/site/jacoco/index.html`
  - Service layer classes (all .java files in `service/`) must show ≥80%
  - Fail: Coverage <80% → PR cannot merge
  
- [ ] **Unit tests for service layer**
  - Located in: `src/test/java/com/example/premiumcalculator/service/`
  - Using: JUnit 5 + Mockito
  - Naming: `Test[ClassName]_[Method]_[Scenario]` e.g., `TestPremiumCalculationService_calculatePremium_AutoInsuranceWithValidDiscount`
  - Mocking: Repository mocked, Service tested in isolation
  
- [ ] **Integration tests for API endpoints**
  - Located in: `src/test/java/com/example/premiumcalculator/controller/`
  - Using: Spring Boot Test (`@SpringBootTest`)
  - Testing: Full HTTP request → response cycle
  - H2 database used for isolated tests
  
- [ ] **Edge cases covered**: boundary values, null inputs, invalid types
  - Example: Name length 0, 100, 101; empty address; invalid insurance type
  
- [ ] **Error scenarios tested**: validation failures, business rule rejections
  - Example: Test that invalid Insurance Type returns HTTP 400
  - Example: Test that missing Customer Name returns HTTP 400 with error message
  
- [ ] **No flaky tests**: Tests pass consistently (not intermittent failures)
  - If test sometimes fails, ask author to investigate and fix

---

## Security & Input Validation

- [ ] **Server-side validation present**: No client-side-only validation relied upon
  - Controller/Service validates all inputs before processing
  
- [ ] **Whitelisting enforced**:
  - Customer Name: Alphanumeric + spaces only, max 100 chars
    - Check: Regex `^[a-zA-Z0-9 ]+$` applied
  - Address: Alphanumeric, space, hyphen, period, max 200 chars
    - Check: Allowed characters explicitly listed
  - Insurance Type: Exact match against {Auto, Medical, House}
    - Check: Enum or hardcoded whitelist used
  
- [ ] **Validation failures return HTTP 400 + error message**
  - Not 500 error
  - Message is specific but doesn't leak internals
  - Example good: `"Customer name contains invalid characters"`
  - Example bad: `"NullPointerException at line 45"`
  
- [ ] **SQL injection prevented via parameterized queries**
  - Spring Data JPA automatic
  - No raw SQL concatenation
  - If raw SQL used, check `@Query` with `:param` binding
  
- [ ] **No sensitive data in logs**
  - No PII logged (customer names, addresses, full calculations)
  - Audit trail OK: "Rule Applied: DISTANCE_SURCHARGE +$50"
  - Error logs don't expose system internals

---

## Code Quality

- [ ] **Method length ≤30 lines**
  - Longer methods should be broken into smaller, testable pieces
  
- [ ] **Class length ≤300 lines**
  - Single responsibility: if class does too much, split it
  
- [ ] **No dead code**: Commented-out lines removed
  - If needed for reference, add to documentation instead
  
- [ ] **No temporary hacks or "TODO"s**: Work must be complete
  - Exceptions: Leave explanatory comment why deferred, must be tracked in issue
  
- [ ] **Meaningful variable names**: No `x`, `temp`, `data`
  - Example good: `customerName`, `discountPercentage`
  - Example bad: `cn`, `disc`, `val`
  
- [ ] **Proper exception handling**: No bare `catch (Exception e) { }`
  - Specific exception types caught
  - Exceptions logged or re-thrown (not swallowed silently)
  - Custom exceptions for business failures (in `exception/` package)

---

## Performance Requirements

- [ ] **Premium calculation endpoint <100ms end-to-end**
  - Load test or benchmark provided
  - If slower, root cause documented and approved exception
  
- [ ] **All API endpoints <500ms (P95)**
  - Integration tests should NOT take >500ms per request
  - If slower, caching or optimization proposed
  
- [ ] **No N+1 query problems**
  - Service doesn't loop calling Repository (e.g., no `for (insurance : insurances) repo.findById(insurance.id)`)
  - JPA eager loading or batch queries used where needed
  
- [ ] **Database indexes on search/foreign key columns**
  - If custom @Query added, check for indexed columns
  
- [ ] **Caching of static data considered**
  - Insurance types, business rules, base premiums can be cached
  - If not cached, explain why (no performance impact if truly minimal)

---

## REST API Design

- [ ] **Correct HTTP methods**
  - GET for queries (no side effects)
  - POST for creation (resource ID returned if created)
  - PUT for updates
  - DELETE for deletion
  
- [ ] **JSON request/response format**
  - No XML, no form-encoded data in API response
  - Request body is valid JSON if method requires it
  
- [ ] **Endpoint naming is clear**
  - `/api/premium` for premium calculation
  - `/api/applications` for application queries
  - `/api/insurance-types` for master data
  - No verbs in URL (e.g., `/api/calculatePremium` is WRONG)
  
- [ ] **Response structure consistent**
  - Success responses include HTTP 200/201
  - Error responses include HTTP status (400, 404, 500) + error object
  - Error object structure: `{ "error": "field_name", "message": "human readable" }`
  
- [ ] **Status codes correct**
  - 200 OK: GET successful
  - 201 Created: POST successful, resource created
  - 400 Bad Request: Validation failure
  - 404 Not Found: Resource not found
  - 500 Internal Server Error: Unexpected backend failure (NOT for validation)
  
- [ ] **No sensitive data in response**
  - No internal system details
  - No raw SQL errors
  - Error messages safe for public viewing

---

## Business Rules & Calculations

- [ ] **Premium calculation auditable**
  - Each component (base, discount, surcharge) logged with basis
  - Example: `"Base premium for Auto: $1000"`
  - Example: `"Discount applied (long name): -$50"`
  
- [ ] **Business rules traceable**
  - Each rule application recorded with inputs and delta
  - Example: `"Rule: CUSTOMER_NAME_LENGTH > 20, Surcharge: +$100"`
  
- [ ] **Calculations deterministic**
  - Same inputs always produce same output
  - No random numbers, no external API calls affecting result
  - Reproducible for audits
  
- [ ] **Insurance Type validated against whitelist**
  - Before calculation, Insurance Type is checked
  - Exactly one of {Auto, Medical, House}
  
- [ ] **Base premium from configuration**
  - Never hardcoded in code
  - Loaded from application.properties or database
  - Example: `premium.base-amount.auto=1000`
  
- [ ] **Discount/Surcharge rules clear and testable**
  - Each rule has dedicated test case
  - Happy path + edge cases covered
  - Business team can review rules easily

---

## Documentation

- [ ] **Code comments explain WHY, not WHAT**
  - Example bad: `count++; // increment count`
  - Example good: `count++; // track number of discounts applied for audit`
  
- [ ] **Method javadoc for public APIs**
  - @param, @return, @throws documented
  - Example: `/** Calculate premium based on insurance type and customer attributes */`
  
- [ ] **README updated if needed**
  - New endpoints documented
  - New configuration options explained
  
- [ ] **API documentation includes examples**
  - Request/response JSON examples
  - Validation rules listed
  - Error scenarios explained

---

## Build & CI/CD

- [ ] **Maven build passes locally**
  - `mvn clean install` completes without errors
  - No warnings (unless pre-existing)
  
- [ ] **All tests pass**
  - `mvn test` passes for unit tests
  - `mvn verify` passes for integration tests
  
- [ ] **Code coverage verified**
  - `mvn clean test jacoco:report` shows ≥80% for service layer
  - Coverage report checked visually
  
- [ ] **No console errors or warnings introduced**
  - Build log clean except known/pre-existing issues
  
- [ ] **CI/CD pipeline passes** (if configured)
  - GitHub Actions / GitLab CI runs successfully
  - All gates pass (tests, coverage, linting)

---

## Final Sign-Off

### Reviewer Approval Criteria

- [x] **I have checked ALL applicable items above**
- [x] **I understand the codebase and this PR's changes**
- [x] **All failed items have been addressed by the author**
- [x] **The code follows Constitution v2.0.0 principles**
- [x] **This code is production-ready**

### Reviewer Information

**Reviewer Name**: ________________  
**Date**: ________________  
**Approval Status**: [ ] APPROVED  [ ] REQUEST CHANGES

**Comments** (if REQUEST CHANGES):
```
[Specific feedback, failed checklist items, suggestions]
```

---

## Sign-Off Template (for PR Comments)

```markdown
## Code Review Checklist ✓

- [x] Architecture & Layering (Controller thin, Service logic, Repository JPA)
- [x] Naming Conventions (PascalCase classes, camelCase methods, no hardcoding)
- [x] Test Coverage (≥80% service layer, TDD principle, edge cases)
- [x] Security & Input Validation (whitelist, server-side, no PII logging)
- [x] Code Quality (method ≤30 lines, meaningful names, no dead code)
- [x] Performance (<100ms calc, <500ms endpoints, no N+1 queries)
- [x] REST API Design (correct HTTP methods, JSON, clear endpoints)
- [x] Business Rules (auditable, traceable, deterministic)
- [x] Documentation (why comments, javadoc, README, API examples)
- [x] Build & CI/CD (Maven passes, tests pass, coverage ≥80%)

**Approval**: ✅ APPROVED

@author Great work! Constitution compliant and production-ready.
```

---

**Document Version**: 1.0  
**Constitution Reference**: v2.0.0  
**Last Updated**: March 9, 2026

