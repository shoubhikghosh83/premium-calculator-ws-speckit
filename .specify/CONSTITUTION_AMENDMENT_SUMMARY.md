# Constitution Amendment Summary

**Amendment Date**: March 9, 2026  
**Scope**: Premium Calculation Modernization Project  
**Version Change**: 1.0.0 → 2.0.0 (MAJOR bump)

---

## 1. Overview

The project constitution has been amended to provide clear, enforceable engineering standards for the **Premium Calculation Modernization** project. This Spring Boot backend service will replace the legacy ASP.NET WebForms premium calculator with a modern, scalable REST API.

**Key Focus Areas**:
- Spring Boot 3 / Java 17 / Maven technology stack
- Layered architecture (Controller → Service → Repository)
- 80% test coverage mandate with TDD
- Premium calculation performance (<100ms endpoint response)
- REST API design standards
- Security and input validation
- Code quality and governance

---

## 2. Version Change Rationale

### Previous Version: 1.0.0 (Generic)
- Multi-platform principles (UX/accessibility for web/mobile)
- Generic code quality and performance standards
- Platform-agnostic architecture guidance

### New Version: 2.0.0 (Project-Specific)
- **Removed**: UX accessibility principles (not applicable to backend API)
- **Added**: Spring Boot-specific layered architecture requirements
- **Added**: Maven project structure and build configuration standards
- **Added**: Premium Calculator domain-specific rules and performance targets
- **Added**: Technology stack dependency matrix (Java 17, Spring Boot 3, H2, JPA)
- **Updated**: All principles and sections with concrete Spring Boot/Maven examples

**Rationale**: MAJOR version bump (not MINOR or PATCH) because:
- Architecture fundamentally changed from generic to Spring Boot-specific
- New mandatory technology stack (Java 17, Maven, Spring Data JPA)
- Project structure now fixed (src/main/java/, src/test/java/)
- Principles reframed around controller/service/repository pattern
- New domain-specific principle (Premium Calculation Performance & Accuracy)

---

## 3. Core Changes by Section

### A. Core Principles (4 principles)

| Principle | Change Type | Notes |
|-----------|------------|-------|
| **I. Layered Architecture & SOLID Design** | RENAMED + EXPANDED | Replaced generic "Code Quality". Now explicitly mandates Spring Boot layered pattern: Controller → Service → Repository. Includes package structure, class organization, and naming conventions. |
| **II. Test-First Development** | MAINTAINED + ENHANCED | TDD mandate unchanged. Added Spring Boot Test framework, integration test specifics, JUnit 5 naming patterns, and 80% service-layer coverage target. |
| **III. Premium Calculation Performance & Accuracy** | NEW | Specific to Premium Calculator: <100ms response, auditable results, business rule traceability, deterministic calculations. Replaced generic "UX" principle. |
| **IV. RESTful API Design Standards** | RENAMED + UPDATED | Replaced generic "Performance & Scalability". Now focuses on REST conventions, JSON payloads, endpoint naming (/api/premium, /api/applications), and <500ms response targets. |

### B. Technology Stack Section (NEW)

Complete specification of required technologies:
- **Language**: Java 17 minimum
- **Framework**: Spring Boot 3 minimum
- **Build Tool**: Maven 3.8+
- **Persistence**: Spring Data JPA + Hibernate
- **Database**: H2 (in-memory for dev/test)
- **Testing**: JUnit 5, Mockito, Spring Boot Test, JaCoCo
- **Build Output**: Executable JAR with embedded Tomcat

**Dependency Matrix**: Minimum versions for all key libraries.

### C. Project Structure Section (EXPANDED)

Concrete directory layout under `premium-calculation-modernization/`:
```
src/main/java/com/example/premiumcalculator/
  ├── controller/        (HTTP handlers)
  ├── service/           (business logic)
  ├── repository/        (data access)
  ├── entity/            (JPA models)
  ├── dto/               (request/response)
  ├── exception/         (custom exceptions)
  └── config/            (Spring configuration)

src/test/java/com/example/premiumcalculator/
  ├── controller/        (controller tests)
  ├── service/           (unit tests)
  └── repository/        (repository tests)

src/main/resources/
  ├── application.properties
  └── data.sql
```

### D. Security & Input Validation (ENHANCED)

Domain-specific whitelist rules for Premium Calculator:
- **Customer Name**: Only alphanumeric + spaces, max 100 chars (regex: `^[a-zA-Z0-9 ]+$`)
- **Address**: Alphanumeric, space, hyphen, period only, max 200 chars
- **Insurance Type**: Exact whitelist match (Auto | Medical | House)
- **Validation**: Server-side only, HTTP 400 on failure
- **SQL Injection**: Prevented via parameterized JPA queries
- **Logging**: No PII in logs, rule application audit trail

### E. Development Workflow (EXPANDED)

**Code Review Checklist**:
- Spring Boot conventions (layered architecture)
- Naming conventions compliance
- Test coverage ≥80% for service layer
- No hardcoded values (use application.properties)
- Error handling completeness
- Performance targets met (endpoints <500ms, calc <100ms)

**Definition of Done**:
- Local testing: `mvn clean install` passes
- Unit tests: `mvn test` passes
- Integration tests: `mvn verify` passes
- Code reviewed and approved
- Documentation updated
- No console errors/warnings
- Ready for production

### F. Governance (UPDATED)

- Constitution is single source of truth for Premium Calc Modernization
- Amendments require written proposal, cross-team approval, impact assessment
- All PRs must verify compliance
- Quarterly reviews, annual updates
- Monthly performance metrics tracking

---

## 4. Implementation Checklist

### Phase 1: Environment Setup (Before Day 1)
- [ ] Java 17 JDK installed and JAVA_HOME configured
- [ ] Maven 3.8+ installed and verified (`mvn --version`)
- [ ] IDE configured (Spring Tool Suite or IntelliJ IDEA with Spring plugins)
- [ ] Git repository cloned and ready

### Phase 2: Project Initialization (Day 1)
- [ ] Create Maven project structure under `/premium-calculation-modernization/`
- [ ] Generate Spring Boot 3 starter project (pom.xml with Spring Web, Data JPA, H2)
- [ ] Setup package structure: controller, service, repository, entity, dto, config, exception
- [ ] Create PremiumCalculatorApplication.java (main entry point)
- [ ] Configure application.properties (H2 connection, JPA settings, logging)

### Phase 3: Quality Tools Configuration (Day 1-2)
- [ ] Configure Maven Surefire plugin for unit tests
- [ ] Configure Maven Failsafe plugin for integration tests
- [ ] Configure JaCoCo Maven plugin for code coverage
- [ ] Setup IDE code inspection rules (Spring conventions, naming)
- [ ] Configure IDE formatter (Google Java Style or similar)

### Phase 4: Development Start (Day 2+)
- [ ] Create JPA entities (InsuranceApplication, InsuranceType, PremiumCalculation)
- [ ] Create repositories (Spring Data JPA interfaces)
- [ ] Implement service layer with business rules (test-first)
- [ ] Implement controllers with REST endpoints
- [ ] Write integration tests for API endpoints

### Phase 5: Governance Setup (Before First PR)
- [ ] Create code review checklist from Constitution (print or wiki)
- [ ] Setup GitHub/GitLab branch protection rules
- [ ] Configure CI/CD pipeline with test coverage gates (80% minimum)
- [ ] Setup performance monitoring (Spring Boot Actuator)

---

## 5. Key Enforcement Points

### Test Coverage
- **Mandatory**: 80% minimum for service layer
- **Tool**: JaCoCo Maven plugin, CI/CD gate on `mvn verify`
- **Failure**: PR cannot merge without 80% coverage proof

### Performance Targets
- **Calculation endpoint** (`POST /api/premium`): <100ms
- **All API endpoints**: <500ms (P95)
- **Monitoring**: Spring Boot Actuator, alerts at 100ms or 5% error rate

### Code Review
- Every PR requires code review before merge
- Reviewer checks:
  - Layered architecture (no business logic in controller)
  - Test coverage ≥80% for modified service classes
  - No hardcoded values
  - Security validation present
  - Performance targets met

### Architecture Compliance
- **Controller**: HTTP handling only, delegates to Service
- **Service**: Contains business rules, calls Repository
- **Repository**: Data access only via Spring Data JPA
- **Entity**: Domain model with JPA annotations, NO business logic
- **DTO**: Request/response serialization (separate from Entity)

---

## 6. Files Impacted & Status

### Constitution File
- ✅ `.specify/memory/constitution.md` — Updated to v2.0.0

### Templates (Status: Ready to Use)
- ✅ `.specify/templates/plan-template.md` — Already supports Spring Boot projects
- ✅ `.specify/templates/spec-template.md` — Already supports service layer test coverage
- ✅ `.specify/templates/tasks-template.md` — Already includes Maven task examples

### Project Documentation
- 📄 `/premium-calculation-modernization/pom.xml` — **TO CREATE**
- 📄 `/premium-calculation-modernization/README.md` — **TO CREATE**
- 📄 `/premium-calculation-modernization/src/main/resources/application.properties` — **TO CREATE**

### Reference Documents
- ✅ `/specs/BRE.md` — Business Rule Extraction (already created, aligns with constitution)

---

## 7. Next Steps for Development Teams

1. **Distribute**: Share this amendment summary and the Constitution (`.specify/memory/constitution.md`) with all team members
2. **Review**: Team walks through Constitution Principles I-IV and signs off
3. **Setup**: Follow Implementation Checklist Phases 1-3
4. **Create**: Initialize Spring Boot 3 project under `/premium-calculation-modernization/`
5. **Configure**: Setup Maven, JUnit 5, JaCoCo, and IDE rules per Governance section
6. **Start Development**: Begin with User Story P1, following TDD (tests first)
7. **Review**: Use Code Review Checklist for all PRs
8. **Monitor**: Track coverage, performance metrics monthly

---

## 8. Rollback / Future Amendments

If significant issues arise with this amendment:
1. Document issues and impact
2. Propose amendment with rationale
3. Team discussion and approval
4. Update Constitution version accordingly

This is expected to be stable for the project lifetime. Quarterly reviews (Q2 2026 onwards) will assess compliance and suggest refinements.

---

## 9. Key Questions & Answers

### Q: Why Spring Boot 3 and not 2.x?
**A**: Spring Boot 3 requires Java 17+ (our mandate). It provides modern features, better Spring Data integration, and longer support. 2.x is end-of-life for commercial support after Q4 2023.

### Q: Why H2 and not PostgreSQL?
**A**: H2 is sufficient for dev/demo purposes. If production requires PostgreSQL, update the pom.xml dependency and application.properties. Constitution allows this flexibility.

### Q: Can we use Spring Security for authentication?
**A**: Constitution does not require it currently (stateless API). If needed, Spring Security can be added as a separate amendment. Document the proposal and get approval.

### Q: What if our endpoint response exceeds 100ms?
**A**: This is a MUST per Principle III. If unavoidable, document root cause, propose caching/optimization strategy, and escalate to project architect for approval. Exceptions require written justification.

### Q: Do we need to cover integration tests at 80%?
**A**: No. 80% mandate applies to **service layer unit tests** only. Integration tests are separate and should verify API contracts; coverage target is 60-70%.

---

## 10. Commit Message Template

When creating PRs that claim to be "Constitution Compliant", use:

```
feat: [description of feature] 

- Layered architecture: Controller → Service → Repository
- Service layer test coverage: 80% (JaCoCo report)
- API endpoint response: [actual time]ms (<500ms required)
- Business rules auditable: [yes/no + details]
- Security validation: [passed/failed + details]

Closes #[issue]
```

---

**Document prepared by**: GitHub Copilot  
**Date**: March 9, 2026  
**Constitution Version**: 2.0.0

