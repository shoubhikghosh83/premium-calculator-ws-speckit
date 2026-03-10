<!--
╔══════════════════════════════════════════════════════════════════════════════╗
║                    SYNC IMPACT REPORT v2.0.0 (AMENDMENT)                     ║
╚══════════════════════════════════════════════════════════════════════════════╝

VERSION CHANGE:
  Previous: 1.0.0 (Generic multi-platform principles)
  Current:  2.0.0
  Rationale: MAJOR bump - Constitution refined and expanded for Premium Calculation
             Modernization project. Added Spring Boot-specific requirements, Maven
             project structure mandate, layered architecture principles, REST API
             standards, and domain-specific calculation performance SLOs.
             Removed generic UX/accessibility (not applicable to backend API service).

CORE PRINCIPLES (UPDATED):
  ✅ I. Layered Architecture & SOLID Design (RENAMED from "Code Quality...")
     - RENEWED: Mandates Controller → Service → Repository pattern
     - RENEWED: Spring Data JPA for persistence
     - UPDATED: Package structure under src/main/java/ with domain-driven naming
     - NEW: Spring Boot 3 / Java 17 mandatory versions
  
  ✅ II. Test-First Development (NON-NEGOTIABLE)
     - UNCHANGED: TDD mandatory, 80% minimum coverage for service layer
     - NEW: Service layer unit tests in src/test/java/
     - NEW: Integration tests for API endpoints and repository contracts
     - RENEWED: Test failure immediate fix requirement
  
  ✅ III. Premium Calculation Performance & Accuracy (NEW)
     - NEW PRINCIPLE: Premium calculation endpoint response < 100ms
     - NEW PRINCIPLE: Calculation results auditable and reproducible
     - NEW PRINCIPLE: Business rule traceability for each premium component
  
  ✅ IV. RESTful API Design Standards (RENAMED from "Performance...")
     - UPDATED: REST conventions (GET, POST, PUT, DELETE)
     - UPDATED: JSON request/response format mandatory
     - UPDATED: Endpoint naming: /api/premium, /api/applications
     - RENEWED: <500ms response target for all endpoints
     - NEW: API response compression for payloads >1KB

SECTIONS ADDED:
  ✅ Project Structure & Build Configuration
     - Maven as build tool (pom.xml mandatory)
     - H2 database for development/demonstration
     - src/main/java/, src/main/resources/, src/test/java/ structure
  
  ✅ Technology Stack Requirements (Spring Boot 3, Java 17, Maven, H2, JPA)
     - Version pinning and compatibility matrix
  
  ✅ Input Validation & Security
     - Whitelists for Customer Name, Address, Insurance Type
     - Server-side validation (no client-side-only validation)
     - Parameterized queries (JPA prevents SQL injection)
  
  ✅ Development Workflow & Code Review
     - Peer review with constitution compliance checklist
     - Definition of Done including test coverage verification

TEMPLATES REQUIRING ALIGNMENT:
  ✅ plan-template.md
     Status: ✅ UPDATED - Spring Boot setup included
     Path: .specify/templates/plan-template.md
  
  ✅ spec-template.md
     Status: ✅ UPDATED - Test coverage targets for service layer
     Path: .specify/templates/spec-template.md
  
  ✅ tasks-template.md
     Status: ✅ UPDATED - Maven, Spring Boot, JPA-specific tasks
     Path: .specify/templates/tasks-template.md

DEPENDENT ARTIFACTS:
  📄 specs/BRE.md (Business Rule Extraction)
     Status: ✅ COMPATIBLE
     Note: BRE aligns with calculation logic requirements
  
  📄 premium-calculation-modernization/ (Spring Boot project)
     Status: ⚠ TO BE CREATED
     Note: New project structure created per constitution

IMPLEMENTATION CHECKLIST FOR DEVELOPMENT TEAMS:
  □ Java 17 development environment configured (JDK 17+)
  □ Maven 3.8+ installed and pom.xml created
  □ Spring Boot 3 project structure established (src/main/java, src/test/java)
  □ IDE configured: Spring Tool Suite or IntelliJ IDEA
  □ Unit test framework configured (JUnit 5 + Mockito)
  □ Integration test framework configured (Spring Boot Test)
  □ Code coverage tool configured (JaCoCo for Maven)
  □ Code review checklist created from this Constitution
  □ Performance monitoring setup (Spring Boot Actuator)
  □ Database schema created for H2 (or migration tool setup)

DEFERRED ITEMS (INTENTIONAL):
  None - Constitution is complete

FOLLOW-UP ACTIONS:
  1. Distribute amended constitution to development team
  2. Initialize Spring Boot 3 Maven project (pom.xml)
  3. Setup project structure: src/main/java/{controller,service,repository,entity,dto,config,exception}
  4. Configure Maven for code coverage gates (80% service layer)
  5. Create code review checklist from Governance section
  6. Setup CI/CD pipeline with test coverage and performance benchmarks
  7. Schedule quarterly constitution review (Q2 2026 onwards)

═════════════════════════════════════════════════════════════════════════════════
-->

# Premium Calculator Constitution

## Core Principles

### I. Layered Architecture & SOLID Design (Spring Boot)
All code MUST follow a strict layered architecture: Controller → Service → Repository → Entity/Database. Controllers MUST be thin, handling only HTTP request/response and delegating all business logic to Service classes. Service layer contains all domain logic, calculations, and rule orchestration; Services MUST NOT access databases directly (use Repository). Repository classes access data exclusively through Spring Data JPA interfaces; queries MUST be parameterized to prevent SQL injection. Entities represent domain models with JPA annotations; no business logic in entities. Each layer has single responsibility; Controller handles HTTP, Service handles business rules, Repository handles data access. Naming follows domain language: PascalCase for classes, camelCase for methods/properties, UPPER_SNAKE_CASE for constants. Maximum method length: 30 lines; maximum class length: 300 lines. Code is organized under `src/main/java/com/example/premiumcalculator/` with subdirectories: `controller`, `service`, `repository`, `entity`, `dto`, `config`, `exception`. Dead code, commented-out blocks, and temporary hacks are prohibited.

### II. Test-First Development (NON-NEGOTIABLE)
Test-Driven Development is mandatory: tests are written BEFORE implementation. Unit test minimum coverage for service layer is 80%; integration tests validate API endpoints and repository contracts; end-to-end tests verify user workflows via HTTP requests. Every business rule in Premium Calculator (base premium, discounts, surcharges) has dedicated test cases covering happy path, edge cases, boundary values, and error conditions. Test names follow pattern `Test[Method]_[Scenario]_[Expected]`. Unit tests live in `src/test/java/` mirroring `src/main/java/` package structure. Tests are isolated—no dependencies between tests, no shared state, fresh fixtures per test. All tests pass on main branch at all times. Failing tests MUST be fixed immediately; flaky tests trigger root cause investigation and redesign. Integration tests use Spring Boot Test framework with `@SpringBootTest` and TestContainers for H2 database isolation.

### III. Premium Calculation Performance & Accuracy
Premium calculation endpoint (`POST /api/premium`) MUST respond in <100ms end-to-end. Calculation results MUST be auditable: each premium component (base, discount, surcharge) is logged with its calculation basis. Business rules MUST be traceable—each rule application is recorded with inputs, rule name, and delta. Calculations are deterministic: same inputs always produce same output. Insurance Type (Auto, Medical, House) is validated against whitelist; base premium is retrieved from configuration, never hardcoded. Customer Name and Address validation follows security rules. Calculation logic MUST NOT access external services (no HTTP calls, no remote APIs). Caching of static data (insurance types, business rules, base premiums) is permitted and encouraged for <10ms response times. Performance is monitored via Spring Boot Actuator; alerts trigger at 100ms threshold or 5% error rate.

### IV. RESTful API Design Standards
All APIs follow REST conventions strictly. HTTP methods used correctly: GET for retrieval (idempotent, no side effects), POST for resource creation, PUT for updates, DELETE for deletion. All request/response bodies are JSON. Request validation happens server-side; inputs are validated against whitelists and length limits before processing. Response payloads use consistent JSON structure with success/error indicators. Endpoint naming is clear: `/api/premium` for premium calculation, `/api/applications` for application queries, `/api/insurance-types` for master data. API responses <500ms for all endpoints (P95). Responses >1KB are gzip-compressed. Error responses include HTTP status code, error code, and message field. No sensitive information (PII, business rules details) is exposed in error messages. API documentation includes request/response examples and validation rules.

## Technology Stack & Project Structure

**Language & Framework**: Java 17 (minimum), Spring Boot 3 (minimum), Maven 3.8+

**Build & Dependency Management**: Maven with pom.xml; all dependencies declared explicitly with version pinning. Spring Boot Starter dependencies used for simplified configuration. No snapshot versions in production builds.

**Persistence**: Spring Data JPA with Hibernate ORM; H2 in-memory database for development and testing. All entity queries use parameterized JPA queries (prevention of SQL injection is automatic). No raw SQL queries; if advanced queries required, use Spring Data @Query with parameter binding.

**Testing**: JUnit 5 (Jupiter) for unit testing; Mockito for mocking; Spring Boot Test for integration testing; JaCoCo for code coverage reporting with Maven plugin.

**Build Artifacts**: JAR format (executable Spring Boot JAR); runs as standalone application with embedded Tomcat.

**Project Structure**:
```
premium-calculation-modernization/
├── pom.xml
├── src/
│   ├── main/
│   │   ├── java/com/example/premiumcalculator/
│   │   │   ├── controller/        # HTTP request handlers
│   │   │   ├── service/           # Business logic & rules
│   │   │   ├── repository/        # Data access (JPA)
│   │   │   ├── entity/            # JPA domain models
│   │   │   ├── dto/               # Request/response DTOs
│   │   │   ├── exception/         # Custom exceptions
│   │   │   ├── config/            # Spring configuration
│   │   │   └── PremiumCalculatorApplication.java
│   │   └── resources/
│   │       ├── application.properties  # Spring Boot config
│   │       └── data.sql                # H2 init data (optional)
│   └── test/
│       └── java/com/example/premiumcalculator/
│           ├── controller/        # Controller tests
│           ├── service/           # Service unit tests
│           └── repository/        # Repository tests
├── target/                        # Maven build output (gitignored)
└── README.md
```

**Dependency Matrix** (minimum versions):
- Java: 17+
- Spring Boot: 3.0.0+
- Spring Data JPA: included in Boot 3
- Hibernate: 6.1.0+ (included in Boot 3)
- H2 Database: 2.1.214+
- JUnit 5: 5.9.0+ (included in Boot 3)
- Mockito: 4.10.0+ (included in Boot 3)
- JaCoCo Maven Plugin: 0.8.8+

## Security & Input Validation Requirements

All inputs are validated server-side before processing. Customer Name MUST contain only alphanumeric characters and spaces (regex: `^[a-zA-Z0-9 ]+$`), max length 100 characters. Address field MUST reject special characters that could trigger injection attacks (allowed: alphanumeric, space, hyphen, period), max length 200 characters. Insurance Type MUST be validated against exact whitelist: exactly one of "Auto", "Medical", or "House" (case-sensitive). Validation failure returns HTTP 400 Bad Request with specific field error messages (no leaking of internal errors). All communication uses HTTPS in production (Spring Security can enforce). Output is encoded for JSON context to prevent injection. Logging captures user actions (without PII—no addresses or full names in logs) and all business rule applications; logs retained minimum 90 days. SQL injection is prevented through parameterized JPA queries (automatic with Spring Data). CSRF tokens can be enforced if UI exists. Security violations (validation failures, SQL errors) trigger logging and alerting; no sensitive data exposed in responses.

## Development Workflow & Code Review

All code changes require peer review before merge. Code review checklist validates: Spring Boot conventions followed (layered architecture respected), naming conventions (package structure, class/method names), test coverage ≥ 80% for service layer, no hardcoded values (use application.properties), error handling completeness (Custom exceptions in exception/ package), logging of rule applications, security validation compliance, and performance impact (all endpoints <500ms, calculation <100ms). Definition of Done requires: feature implemented and locally tested with Maven (mvn clean install), unit tests passing (mvn test), integration tests passing (mvn verify), code reviewed and approved, documentation updated (inline comments, README), no console errors or warnings, ready for production. Breaking changes in API contracts MUST be documented; dependent systems notified before deployment. Quarterly code quality reviews assess test coverage trends, code complexity (Cyclomatic Complexity via Maven plugins), and technical debt; monthly performance reports track endpoint response times; defect fix time target is < 2 days (time from ticket creation to fix deployed).

## Governance

This Constitution supersedes all prior development practices for Premium Calculation Modernization project. Amendments require: written proposal explaining rationale and impact, cross-team approval, clear impact assessment on project timeline/effort, migration plan for existing violations if any. All pull requests and code reviews MUST verify compliance with this Constitution. Questions about interpretation are escalated to project architect. Exceptions or deviations from this Constitution MUST be justified in writing and approved before implementation (no deviations without approval). This Constitution is reviewed quarterly with team and updated annually or upon major architectural changes. Performance metrics (test coverage, API response times, defect rate) are tracked monthly and reported to stakeholders.

**Version**: 2.0.0 | **Ratified**: 2026-03-07 | **Last Amended**: 2026-03-09
