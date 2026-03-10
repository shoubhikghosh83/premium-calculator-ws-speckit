# Implementation Tasks: Auto Insurance Premium Calculation

**Feature**: Auto Insurance Premium Calculation  
**Branch**: `02-auto-insurance-calculation`  
**Created**: March 9, 2026  
**Status**: Ready for Implementation

---

## Overview

This document breaks down the implementation plan into 38 specific, actionable developer tasks organized by component and phase. Each task includes file targets, acceptance criteria, and estimated effort.

**Total Tasks**: 38 implementation tasks  
**Estimated Duration**: 7 business days (15.5 hours)  
**Team Size**: 2-3 developers

---

## Phase 1: Project Setup (Day 1) - 5 Tasks

### T001 - Create Maven Project Structure
- **Priority**: P0 | **File**: `premium-calculation-modernization/`
- Create directory structure: `src/main/java`, `src/main/resources`, `src/test/java`
- Create all package directories
- **Effort**: 30 min | **Depends**: None

### T002 - Create pom.xml with Dependencies
- **Priority**: P0 | **File**: `pom.xml`
- Spring Boot 3.2.3, JUnit 5, Mockito, JaCoCo
- Java 22, Maven 3.8+
- **Effort**: 45 min | **Depends**: T001

### T003 - Create Spring Boot Application Entry Point
- **Priority**: P0 | **File**: `PremiumCalculatorApplication.java`
- `@SpringBootApplication`, main method
- Run verification: `mvn spring-boot:run`
- **Effort**: 20 min | **Depends**: T002

### T004 - Create application.properties Configuration
- **Priority**: P1 | **File**: `application.properties`
- Server port 8080, context path `/api`
- Business constants (premiums, rates, thresholds)
- **Effort**: 30 min | **Depends**: T003

### T005 - Create PremiumConstants Utility Class
- **Priority**: P1 | **File**: `PremiumConstants.java`
- BASE_PREMIUM_AUTO, DISCOUNT_RATE, SURCHARGE_RATE, METRO_KEYWORD
- All constants with proper types
- **Effort**: 20 min | **Depends**: T002

---

## Phase 2: Data Models (Day 2) - 6 Tasks

### T006 - Create PremiumCalculationRequest DTO
- **Priority**: P0 | **File**: `model/dto/PremiumCalculationRequest.java`
- 3 fields: customerName, customerAddress, insuranceType
- Constructors, getters, setters, JavaDoc
- **Effort**: 20 min | **Depends**: T001

### T007 - Create PremiumCalculationResponse DTO
- **Priority**: P0 | **File**: `model/dto/PremiumCalculationResponse.java`
- Fields: totalPremium, basePremium, discountAmount, surchargeAmount, calculation
- Constructors, getters, setters, JavaDoc
- **Effort**: 20 min | **Depends**: T001

### T008 - Create CalculationDetails Inner DTO
- **Priority**: P0 | **File**: `PremiumCalculationResponse.java` (inner class)
- Fields: nameLength, nameDiscountApplied, metroLocationDetected
- Constructors, getters, setters
- **Effort**: 15 min | **Depends**: T007

### T009 - Create ErrorResponse DTO
- **Priority**: P1 | **File**: `model/error/ErrorResponse.java`
- Fields: errorCode, message, errors (List<FieldError>)
- Multiple constructors, getters, setters
- **Effort**: 15 min | **Depends**: T001

### T010 - Create FieldError DTO
- **Priority**: P1 | **File**: `model/error/FieldError.java`
- Fields: field, message
- Constructor, getters, setters
- **Effort**: 10 min | **Depends**: T001

### T011 - Create InsuranceApplication Entity
- **Priority**: P2 | **File**: `model/entity/InsuranceApplication.java`
- All customer and premium calculation fields
- Ready for future persistence (JPA)
- **Effort**: 25 min | **Depends**: T001

---

## Phase 3: Business Rules (Day 2-3) - 4 Tasks

### T012 - Create PremiumRule Interface
- **Priority**: P0 | **File**: `rules/PremiumRule.java`
- Methods: `apply()`, `isApplicable()`
- Generic interface for all rules
- **Effort**: 10 min | **Depends**: T001, T011

### T013 - Implement NameDiscountRule
- **Priority**: P0 | **File**: `rules/NameDiscountRule.java`
- Implements PremiumRule
- -5% discount if name > 10 characters
- @Component annotation
- **Effort**: 20 min | **Depends**: T012, T011, T005

### T014 - Implement MetroSurchargeRule
- **Priority**: P0 | **File**: `rules/MetroSurchargeRule.java`
- Implements PremiumRule
- +10% surcharge if "Metro" in address (case-sensitive)
- @Component annotation
- **Effort**: 20 min | **Depends**: T012, T011, T005

### T015 - Implement PremiumCalculator Orchestrator
- **Priority**: P0 | **File**: `rules/PremiumCalculator.java`
- Applies rules in sequence: base → discount → surcharge
- Tracks discount and surcharge amounts separately
- @Component annotation, inject both rules
- **Effort**: 40 min | **Depends**: T013, T014, T005, T011

---

## Phase 4: Validation (Day 3) - 5 Tasks

### T016 - Create ValidationException
- **Priority**: P1 | **File**: `exception/ValidationException.java`
- Extends Exception
- Field: List<FieldError> fieldErrors
- Getter, constructor
- **Effort**: 15 min | **Depends**: T010

### T017 - Create PremiumCalculationException
- **Priority**: P1 | **File**: `exception/PremiumCalculationException.java`
- Extends Exception
- Constructors with message and cause
- **Effort**: 10 min | **Depends**: T001

### T018 - Create CustomerNameValidator
- **Priority**: P1 | **File**: `validator/CustomerNameValidator.java`
- Validate: non-empty, not whitespace, max 100 chars
- Return FieldError or null
- @Component annotation
- **Effort**: 20 min | **Depends**: T010

### T019 - Create CustomerAddressValidator
- **Priority**: P1 | **File**: `validator/CustomerAddressValidator.java`
- Validate: non-empty, not whitespace, max 200 chars
- Return FieldError or null
- @Component annotation
- **Effort**: 20 min | **Depends**: T010

### T020 - Create InsuranceTypeValidator
- **Priority**: P1 | **File**: `validator/InsuranceTypeValidator.java`
- Validate: non-empty, exactly "Auto" (case-sensitive)
- Return FieldError or null
- @Component annotation
- **Effort**: 20 min | **Depends**: T010

---

## Phase 5: Service & Controller (Day 4) - 3 Tasks

### T021 - Create PremiumCalculationService Interface
- **Priority**: P0 | **File**: `service/PremiumCalculationService.java`
- Method: `calculatePremium(request)` throws ValidationException
- Contract definition
- **Effort**: 10 min | **Depends**: T006, T007, T016

### T022 - Implement PremiumCalculationServiceImpl
- **Priority**: P0 | **File**: `service/PremiumCalculationServiceImpl.java`
- Implements PremiumCalculationService
- Inject validators and calculator
- Validate inputs → Calculate premium → Build response
- @Service annotation
- **Effort**: 45 min | **Depends**: T021, T015, T018, T019, T020, T006, T007

### T023 - Implement PremiumCalculationController
- **Priority**: P0 | **File**: `controller/PremiumCalculationController.java`
- POST endpoint: `/api/v1/premium/calculate`
- Inject service
- Exception handlers for ValidationException (400), general Exception (500)
- @RestController, @RequestMapping("/api")
- **Effort**: 40 min | **Depends**: T022, T009, T016, T017

---

## Phase 6: Unit Tests (Day 5) - 8 Tasks

### T024 - Create NameDiscountRuleTest
- **Priority**: P0 | **File**: `test/rules/NameDiscountRuleTest.java`
- Test isApplicable() for > 10, = 10, < 10 cases
- Test apply() returns 95% of premium
- 100% coverage
- **Effort**: 30 min | **Depends**: T013

### T025 - Create MetroSurchargeRuleTest
- **Priority**: P0 | **File**: `test/rules/MetroSurchargeRuleTest.java`
- Test isApplicable() for "Metro", "metro", "Metropolitan"
- Test apply() returns 110% of premium
- Case-sensitivity verification
- 100% coverage
- **Effort**: 30 min | **Depends**: T014

### T026 - Create PremiumCalculatorTest
- **Priority**: P0 | **File**: `test/rules/PremiumCalculatorTest.java`
- Test all 4 calculation scenarios (base, discount, surcharge, both)
- Test edge case (name = 10)
- Verify modifier sequence
- 100% coverage, all examples pass
- **Effort**: 45 min | **Depends**: T015, T013, T014

### T027 - Create Validator Tests (Name, Address, Type)
- **Priority**: P1 | **Files**: `test/validator/*ValidatorTest.java`
- CustomerNameValidatorTest, CustomerAddressValidatorTest, InsuranceTypeValidatorTest
- All validation scenarios
- Boundary conditions (max length, empty, whitespace)
- 95% coverage each
- **Effort**: 75 min | **Depends**: T018, T019, T020

### T028 - Create PremiumCalculationServiceImplTest
- **Priority**: P0 | **File**: `test/service/PremiumCalculationServiceImplTest.java`
- Test valid request → returns response
- Test invalid inputs → throws ValidationException
- Test multiple validation errors collected
- 100% coverage
- **Effort**: 40 min | **Depends**: T022, T018, T019, T020

### T029 - Create PremiumCalculationControllerTest
- **Priority**: P0 | **File**: `test/controller/PremiumCalculationControllerTest.java`
- Integration tests with MockMvc
- Test all 8 calculation examples (4 success + 4 validation errors)
- Verify HTTP status codes (200, 400)
- Response JSON format validation
- **Effort**: 50 min | **Depends**: T023, T022

### T030 - Verify Unit Tests Passing
- **Priority**: P1 | **Command**: `mvn clean test`
- Run all unit tests
- Verify all pass
- No failures or errors
- **Effort**: 15 min | **Depends**: T024-T029

### T031 - Verify Integration Tests Passing
- **Priority**: P1 | **Command**: `mvn clean verify`
- Run full test suite (unit + integration)
- Verify all pass
- Check test execution time
- **Effort**: 15 min | **Depends**: T030

---

## Phase 7: Code Review & Finalization (Day 6-7) - 7 Tasks

### T032 - Generate Code Coverage Report
- **Priority**: P1 | **Command**: `mvn clean test jacoco:report`
- Generate coverage report
- Verify ≥80% overall, ≥95% service layer
- Open `target/site/jacoco/index.html`
- Document results
- **Effort**: 20 min | **Depends**: T031

### T033 - Run Manual API Tests
- **Priority**: P1 | **Command**: `mvn spring-boot:run` + curl
- Start application
- Test all 8 calculation examples manually
- Verify response JSON format
- Measure response times (<100ms)
- **Effort**: 30 min | **Depends**: T023

### T034 - Code Review Against Constitution Checklist
- **Priority**: P0 | **Reference**: `CODE_REVIEW_CHECKLIST.md`
- Review architecture (layering, separation of concerns)
- Review naming conventions, test coverage, security
- Review REST API design, performance, documentation
- Zero violations required
- **Effort**: 60 min | **Depends**: All implementation tasks

### T035 - Update README Documentation
- **Priority**: P1 | **File**: `README.md`
- Project description, tech stack
- Setup instructions, build/test commands
- API documentation with examples
- Project structure, testing section
- **Effort**: 30 min | **Depends**: T023

### T036 - Final Build Verification
- **Priority**: P1 | **Command**: `mvn clean install`
- Clean build from scratch
- All tests pass
- No compiler warnings
- JAR built successfully
- **Effort**: 20 min | **Depends**: T032-T035

### T037 - Final Local Testing
- **Priority**: P1 | **Commands**: Full cycle
- Clean build, tests, coverage, run app, manual tests
- Verify all 8 examples pass
- Performance <100ms
- No errors or warnings
- **Effort**: 30 min | **Depends**: T036

### T038 - Prepare for Code Review
- **Priority**: P1 | **Task**: Cleanup & PR prep
- Remove debug code, ensure production-ready
- Generate final coverage report
- Create PR description
- Link to spec, plan, and tasks
- **Effort**: 20 min | **Depends**: T037

---

## Task Summary

| Phase | Tasks | Effort | Days |
|-------|-------|--------|------|
| 1. Setup | T001-T005 | 2h | 1 |
| 2. Models | T006-T011 | 1.5h | 1 |
| 3. Rules | T012-T015 | 1.5h | 1-2 |
| 4. Validation | T016-T020 | 1.5h | 1 |
| 5. Service & Controller | T021-T023 | 1.5h | 1 |
| 6. Tests | T024-T031 | 4.5h | 1 |
| 7. Review & Finalize | T032-T038 | 2.5h | 2 |
| **Total** | **38 tasks** | **15.5h** | **7 days** |

---

## Quality Gates

✅ Code compiles without errors  
✅ All tests pass (`mvn clean verify`)  
✅ Code coverage ≥80% (JaCoCo)  
✅ Service layer coverage ≥95%  
✅ All 8 calculation examples pass  
✅ All 5 validation scenarios work  
✅ API endpoint tested manually  
✅ Constitution checklist 100%  
✅ Documentation complete  
✅ Performance <100ms  

---

**Tasks Created**: March 9, 2026  
**Total Tasks**: 38  
**Estimated Effort**: 15.5 hours  
**Status**: READY FOR IMPLEMENTATION

