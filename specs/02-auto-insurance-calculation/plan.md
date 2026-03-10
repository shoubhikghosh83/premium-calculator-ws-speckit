# Implementation Plan: Auto Insurance Premium Calculation

**Feature**: Auto Insurance Premium Calculation  
**Branch**: `02-auto-insurance-calculation`  
**Date**: March 9, 2026  
**Spec**: specs/02-auto-insurance-calculation/spec.md

---

## Executive Summary

This plan outlines the technical implementation of the Auto Insurance Premium Calculation API using Spring Boot 3, Java 22, and Maven. The implementation will follow a layered architecture (Controller → Service → Rules/Repository) with comprehensive error handling, input validation, and unit test coverage ≥80%.

**Key Deliverables**:
- REST API endpoint for premium calculation
- Business rule engine for modifiers (discount, surcharge)
- Input validation framework
- Error handling with specific error messages
- Comprehensive unit tests (≥80% coverage)

**Timeline**: 2-3 weeks (design, development, testing, code review)

---

## 1. Architecture Overview

### 1.1 Layered Architecture Pattern

The implementation will follow Spring Boot best practices with strict separation of concerns:

```
HTTP Request
    ↓
┌─────────────────────────────────────┐
│  Controller Layer                   │
│  (HTTP handling, validation)        │
│  PremiumCalculationController       │
└────────────┬────────────────────────┘
             ↓
┌─────────────────────────────────────┐
│  Service Layer                      │
│  (Business logic orchestration)     │
│  PremiumCalculationService          │
└────────────┬────────────────────────┘
             ↓
┌─────────────────────────────────────┐
│  Rules/Calculation Layer            │
│  (Business rule implementations)    │
│  - NameDiscountRule                 │
│  - MetroSurchargeRule               │
│  - PremiumCalculator                │
└────────────┬────────────────────────┘
             ↓
┌─────────────────────────────────────┐
│  Model Layer                        │
│  (Data structures)                  │
│  - PremiumCalculationRequest (DTO)  │
│  - PremiumCalculationResponse (DTO) │
│  - InsuranceApplication (Entity)    │
└─────────────────────────────────────┘
```

### 1.2 Design Principles

- **Single Responsibility**: Each class has one reason to change
- **Dependency Injection**: Spring manages all dependencies
- **Interface-based**: Abstract rule implementations via interfaces
- **Testability**: All layers independently testable with mocks
- **Error Handling**: Custom exceptions for business and validation errors

### 1.3 Key Components

| Component | Responsibility | Location |
|-----------|---|---|
| **Controller** | HTTP request/response, parameter extraction | controller/ |
| **Service** | Orchestration, validation, calculation flow | service/ |
| **Rules** | Business logic (discount, surcharge) | rules/ |
| **Models** | Request/response DTOs, entities | model/ |
| **Exceptions** | Custom exception types | exception/ |

---

## 2. REST API Design

### 2.1 Endpoint Definition

**Endpoint**: `POST /api/premium`

**Purpose**: Calculate auto insurance premium based on customer details

### 2.2 Request Contract

**Content-Type**: `application/json`

**Request Body**:
```json
{
  "customerName": "Alexandra Thompson",
  "customerAddress": "321 Metro Boulevard",
  "insuranceType": "Auto"
}
```

**Request DTO Fields**:
- `customerName` (String, required): Customer's full name (non-empty, max 100 chars)
- `customerAddress` (String, required): Customer's address (non-empty, max 200 chars)
- `insuranceType` (String, required): Must be exactly "Auto"

### 2.3 Response Contract - Success (HTTP 200)

**Content-Type**: `application/json`

**Response Body**:
```json
{
  "totalPremium": 5225,
  "basePremium": 5000,
  "discountAmount": 250,
  "surchargeAmount": 475,
  "calculation": {
    "nameLength": 17,
    "nameDiscountApplied": true,
    "metroLocationDetected": true
  }
}
```

**Response DTO Fields**:
- `totalPremium` (BigDecimal, required): Final calculated premium in ₹
- `basePremium` (BigDecimal, required): Base amount before modifiers
- `discountAmount` (BigDecimal, required): Discount applied (0 if none)
- `surchargeAmount` (BigDecimal, required): Surcharge applied (0 if none)
- `calculation` (Object, required): Calculation details for auditability
  - `nameLength` (Integer): Customer name character count
  - `nameDiscountApplied` (Boolean): Whether discount was applied
  - `metroLocationDetected` (Boolean): Whether "Metro" detected in address

### 2.4 Response Contract - Validation Error (HTTP 400)

**Response Body**:
```json
{
  "errorCode": "VALIDATION_ERROR",
  "message": "Validation failed",
  "errors": [
    {
      "field": "customerName",
      "message": "Customer name is required"
    }
  ]
}
```

**Error Response Fields**:
- `errorCode` (String): Machine-readable error identifier
- `message` (String): Human-readable summary
- `errors` (Array): List of field-level errors
  - `field` (String): Field name that failed validation
  - `message` (String): Specific error message

### 2.5 Response Contract - System Error (HTTP 500)

**Response Body**:
```json
{
  "errorCode": "INTERNAL_SERVER_ERROR",
  "message": "An unexpected error occurred during premium calculation"
}
```

---

## 3. Package Structure

### 3.1 Complete Directory Layout

```
premium-calculation-modernization/
│
├── pom.xml                                  (Maven configuration)
├── README.md                                (Project documentation)
│
└── src/
    │
    ├── main/
    │   │
    │   ├── java/com/insurance/premium/
    │   │   │
    │   │   ├── PremiumCalculatorApplication.java
    │   │   │                                 (Spring Boot entry point)
    │   │   │
    │   │   ├── controller/
    │   │   │   └── PremiumCalculationController.java
    │   │   │       - POST /api/premium handler
    │   │   │       - Input extraction and validation
    │   │   │       - Response formatting
    │   │   │
    │   │   ├── service/
    │   │   │   ├── PremiumCalculationService.java (interface)
    │   │   │   └── PremiumCalculationServiceImpl.java
    │   │   │       - Orchestrates calculation flow
    │   │   │       - Applies business rules
    │   │   │       - Handles service-level errors
    │   │   │
    │   │   ├── rules/
    │   │   │   ├── PremiumRule.java (interface)
    │   │   │   ├── NameDiscountRule.java
    │   │   │   │   - 5% discount if name > 10 chars
    │   │   │   ├── MetroSurchargeRule.java
    │   │   │   │   - 10% surcharge if "Metro" in address
    │   │   │   └── PremiumCalculator.java
    │   │   │       - Orchestrates rule application
    │   │   │       - Applies in sequence: base → discount → surcharge
    │   │   │
    │   │   ├── model/
    │   │   │   ├── dto/
    │   │   │   │   ├── PremiumCalculationRequest.java
    │   │   │   │   │   - Incoming request DTO
    │   │   │   │   └── PremiumCalculationResponse.java
    │   │   │   │       - Success response DTO
    │   │   │   ├── error/
    │   │   │   │   ├── ErrorResponse.java
    │   │   │   │   │   - Error response wrapper
    │   │   │   │   └── FieldError.java
    │   │   │   │       - Field-level error details
    │   │   │   └── entity/
    │   │   │       └── InsuranceApplication.java (optional)
    │   │   │           - Entity for future persistence
    │   │   │
    │   │   ├── exception/
    │   │   │   ├── ValidationException.java
    │   │   │   │   - Thrown on input validation failure
    │   │   │   ├── InvalidInsuranceTypeException.java
    │   │   │   │   - Specific to insurance type validation
    │   │   │   └── PremiumCalculationException.java
    │   │   │       - Generic calculation error
    │   │   │
    │   │   ├── validator/
    │   │   │   ├── PremiumCalculationValidator.java (interface)
    │   │   │   ├── CustomerNameValidator.java
    │   │   │   ├── CustomerAddressValidator.java
    │   │   │   └── InsuranceTypeValidator.java
    │   │   │
    │   │   ├── config/
    │   │   │   ├── WebConfig.java
    │   │   │   │   - Spring MVC configuration
    │   │   │   └── PremiumRulesConfig.java
    │   │   │       - Bean definitions for rules
    │   │   │
    │   │   └── util/
    │   │       └── PremiumConstants.java
    │   │           - Business constants (rates, thresholds)
    │   │
    │   └── resources/
    │       ├── application.properties
    │       │   - Spring Boot configuration
    │       └── application-dev.properties
    │           - Development-specific config
    │
    └── test/
        └── java/com/insurance/premium/
            │
            ├── controller/
            │   └── PremiumCalculationControllerTest.java
            │       - Integration tests for HTTP endpoint
            │       - Request/response validation
            │       - All acceptance scenarios
            │
            ├── service/
            │   ├── PremiumCalculationServiceImplTest.java
            │   │   - Service logic tests
            │   │   - Error handling tests
            │   │   - Rule orchestration tests
            │   │
            │   └── PremiumCalculatorTest.java
            │       - Premium calculation accuracy
            │       - Rule application order
            │       - Modifier compounding
            │
            ├── rules/
            │   ├── NameDiscountRuleTest.java
            │   │   - Discount calculation (5%)
            │   │   - Boundary condition (exactly 10 chars)
            │   ├── MetroSurchargeRuleTest.java
            │   │   - Surcharge calculation (10%)
            │   │   - Case sensitivity ("Metro" vs "metro")
            │   │   - Substring matching
            │   └── PremiumCalculatorRuleOrderTest.java
            │       - Sequence validation (base → discount → surcharge)
            │       - Modifier compounding accuracy
            │
            ├── validator/
            │   ├── CustomerNameValidatorTest.java
            │   ├── CustomerAddressValidatorTest.java
            │   └── InsuranceTypeValidatorTest.java
            │
            └── testdata/
                └── TestDataBuilder.java
                    - Helper for creating test fixtures
```

### 3.2 Package Naming Convention

```
com.insurance.premium              (Base package)
├── controller                     (Web layer)
├── service                        (Business layer)
├── rules                          (Business rules)
├── model
│   ├── dto                        (Request/response)
│   ├── entity                     (Domain models)
│   └── error                      (Error responses)
├── exception                      (Custom exceptions)
├── validator                      (Input validation)
├── config                         (Spring configuration)
└── util                           (Utilities, constants)
```

---

## 4. Controller Layer Design

### 4.1 PremiumCalculationController

**Responsibility**: Handle HTTP requests/responses, extract parameters, validate inputs (basic)

**Annotation**: `@RestController` with `@RequestMapping("/api/premium")`

```java
public class PremiumCalculationController {
    
    @PostMapping
    public ResponseEntity<PremiumCalculationResponse> calculatePremium(
        @RequestBody PremiumCalculationRequest request
    ) {
        // 1. Validate request (delegated to service)
        // 2. Call service to calculate premium
        // 3. Return response with HTTP 200
        // 4. Exception handlers convert errors to HTTP 400/500
    }
}
```

**Key Methods**:
- `calculatePremium(PremiumCalculationRequest)`: POST endpoint handler
  - Input: Request DTO with customerName, address, type
  - Output: ResponseEntity<PremiumCalculationResponse> (HTTP 200)
  - Throws: ValidationException (HTTP 400), PremiumCalculationException (HTTP 500)

**Exception Handling**:
- Use `@ExceptionHandler` for ValidationException → HTTP 400
- Use `@ExceptionHandler` for other exceptions → HTTP 500
- Return structured ErrorResponse for all errors

**Validation Responsibility**:
- Controller does NOT validate inputs
- Delegates to Service layer
- Catches exceptions and formats as HTTP responses

---

## 5. Service Layer Design

### 5.1 PremiumCalculationService (Interface)

**Purpose**: Define service contract

```java
public interface PremiumCalculationService {
    PremiumCalculationResponse calculatePremium(
        PremiumCalculationRequest request
    ) throws ValidationException;
}
```

### 5.2 PremiumCalculationServiceImpl (Implementation)

**Responsibility**: Orchestrate validation, calculation, and error handling

**Key Methods**:

1. **validateInput(PremiumCalculationRequest)**
   - Validates all three fields
   - Throws ValidationException with field-level errors
   - Called BEFORE calculation

2. **calculatePremium(PremiumCalculationRequest)**
   - Validates input
   - Delegates to PremiumCalculator
   - Builds response with calculation details
   - Returns PremiumCalculationResponse

**Validation Order** (as per spec):
1. Check customerName is provided and not empty
2. Check customerAddress is provided and not empty
3. Check insuranceType is provided and equals exactly "Auto"
4. Only if all pass, proceed to calculation

**Error Handling**:
- Catch ValidationException and re-throw (controller handles)
- Catch unexpected errors and wrap in PremiumCalculationException

---

## 6. Business Rule Implementation

### 6.1 Rule Architecture

**Interface**: `PremiumRule`
```java
public interface PremiumRule {
    BigDecimal apply(BigDecimal currentPremium, InsuranceApplication app);
    boolean isApplicable(InsuranceApplication app);
}
```

### 6.2 NameDiscountRule

**Purpose**: Apply 5% discount if name length > 10

**Implementation Details**:
- Check: `name.length() > 10`
- Calculation: `premium * 0.95` (or `premium - (premium * 0.05)`)
- Returns: Discounted amount
- Edge case: Exactly 10 characters → NO discount (boundary: > not >=)

**Unit Test Cases**:
1. Name with 11 characters → 5% discount applied
2. Name with exactly 10 characters → NO discount
3. Name with 20+ characters → 5% discount applied
4. Discount calculation accuracy (₹5,000 → ₹4,750)

### 6.3 MetroSurchargeRule

**Purpose**: Apply 10% surcharge if address contains "Metro" (case-sensitive)

**Implementation Details**:
- Check: `address.contains("Metro")` (case-sensitive, exact substring)
- Calculation: `premium * 1.10` (or `premium + (premium * 0.10)`)
- Returns: Surcharged amount
- Edge cases:
  - "metro" (lowercase) → NO surcharge
  - "Metropolitan" → NO surcharge (doesn't contain exact "Metro")
  - Multiple "Metro" occurrences → Apply surcharge ONCE (not multiple times)

**Unit Test Cases**:
1. Address with "Metro" → 10% surcharge applied
2. Address with "metro" (lowercase) → NO surcharge
3. Address with "Metropolitan" → NO surcharge
4. Surcharge calculation accuracy (₹5,000 → ₹5,500)

### 6.4 PremiumCalculator (Orchestrator)

**Purpose**: Apply rules in correct sequence to calculate final premium

**Algorithm**:
```
1. Start with base premium (₹5,000 for Auto)
2. Apply NameDiscountRule (if applicable)
3. Apply MetroSurchargeRule to result from step 2 (if applicable)
4. Return final premium
```

**Key Method**:
```java
public PremiumCalculationResponse calculate(
    InsuranceApplication app
) {
    BigDecimal premium = BASE_PREMIUM_AUTO; // ₹5,000
    BigDecimal discountAmount = BigDecimal.ZERO;
    BigDecimal surchargeAmount = BigDecimal.ZERO;
    
    // Apply discount first
    if (nameDiscountRule.isApplicable(app)) {
        BigDecimal discountedPremium = nameDiscountRule.apply(premium, app);
        discountAmount = premium.subtract(discountedPremium);
        premium = discountedPremium;
    }
    
    // Apply surcharge to discounted amount
    if (metroSurchargeRule.isApplicable(app)) {
        BigDecimal surchargedPremium = metroSurchargeRule.apply(premium, app);
        surchargeAmount = surchargedPremium.subtract(premium);
        premium = surchargedPremium;
    }
    
    return buildResponse(premium, discountAmount, surchargeAmount, app);
}
```

**Test Cases**:
1. Base only (no modifiers)
2. Discount only
3. Surcharge only
4. Both modifiers (compounding)
5. All calculation examples from spec

---

## 7. Data Models (DTOs & Entities)

### 7.1 Request DTO: PremiumCalculationRequest

```java
public class PremiumCalculationRequest {
    private String customerName;      // Required, non-empty, max 100 chars
    private String customerAddress;   // Required, non-empty, max 200 chars
    private String insuranceType;     // Required, must be "Auto"
    
    // Getters, setters, constructors
}
```

**Validation**:
- None here (delegated to validators)
- Fields are simple strings

**Serialization**: Jackson annotations for JSON deserialization

### 7.2 Response DTO: PremiumCalculationResponse

```java
public class PremiumCalculationResponse {
    private BigDecimal totalPremium;     // Final calculated amount
    private BigDecimal basePremium;      // ₹5,000
    private BigDecimal discountAmount;   // 0 if no discount
    private BigDecimal surchargeAmount;  // 0 if no surcharge
    private CalculationDetails calculation;
    
    // Getters, setters, constructors
}

public class CalculationDetails {
    private Integer nameLength;           // Customer name char count
    private Boolean nameDiscountApplied;  // true/false
    private Boolean metroLocationDetected; // true/false
}
```

**Serialization**: Jackson annotations for JSON serialization

### 7.3 Error Response DTO: ErrorResponse

```java
public class ErrorResponse {
    private String errorCode;       // Machine-readable error code
    private String message;         // Human-readable summary
    private List<FieldError> errors; // Field-level errors (may be null)
    
    // Getters, setters, constructors
}

public class FieldError {
    private String field;           // Field name
    private String message;         // Field-specific error message
}
```

### 7.4 Entity: InsuranceApplication

```java
public class InsuranceApplication {
    private String customerName;
    private String customerAddress;
    private String insuranceType;
    private BigDecimal basePremium;
    private BigDecimal discountAmount;
    private BigDecimal surchargeAmount;
    private BigDecimal totalPremium;
    private LocalDateTime createdAt;
}
```

**Purpose**: Support future persistence (out of scope for this feature, but structure ready)

---

## 8. Validation Strategy

### 8.1 Validator Interface

```java
public interface PremiumCalculationValidator {
    ValidationResult validate(PremiumCalculationRequest request);
}
```

### 8.2 Component Validators

#### CustomerNameValidator
- Check non-empty and not whitespace-only
- Max length: 100 characters
- Allowed characters: alphanumeric, spaces, hyphens (per spec assumptions)
- Error message: "Customer name is required" OR specific message

#### CustomerAddressValidator
- Check non-empty and not whitespace-only
- Max length: 200 characters
- Allowed characters: alphanumeric, spaces, hyphens, periods, commas
- Error message: "Customer address is required" OR specific message

#### InsuranceTypeValidator
- Check non-empty
- Must be exactly "Auto" (case-sensitive)
- Error messages:
  - "Insurance type is required" (if empty)
  - "Insurance type must be 'Auto'" (if wrong value)

### 8.3 Validation Flow

```
PremiumCalculationService.validateInput(request)
    ↓
1. CustomerNameValidator.validate(request.getName())
   → Collects errors if any
    ↓
2. CustomerAddressValidator.validate(request.getAddress())
   → Collects errors if any
    ↓
3. InsuranceTypeValidator.validate(request.getType())
   → Collects errors if any
    ↓
4. If ANY errors collected:
   → Throw ValidationException(errors)
   → HTTP 400 with error details
    ↓
5. If NO errors:
   → Return ValidationResult.valid()
   → Proceed to calculation
```

### 8.4 Validation Exception Structure

```java
public class ValidationException extends Exception {
    private List<FieldError> fieldErrors;
    
    public ValidationException(List<FieldError> fieldErrors) {
        this.fieldErrors = fieldErrors;
    }
    
    public List<FieldError> getFieldErrors() {
        return fieldErrors;
    }
}
```

---

## 9. Error Handling Strategy

### 9.1 Exception Hierarchy

```
Exception
├── ValidationException (extends Exception)
│   ├── InvalidInsuranceTypeException (optional subclass)
│   └── [field-level validation errors list]
│
└── PremiumCalculationException (extends Exception)
    ├── Calculation logic errors
    └── Unexpected runtime errors
```

### 9.2 Exception Handling in Controller

**Exception Handler 1: ValidationException → HTTP 400**
```java
@ExceptionHandler(ValidationException.class)
public ResponseEntity<ErrorResponse> handleValidationException(
    ValidationException ex
) {
    return ResponseEntity
        .status(HttpStatus.BAD_REQUEST)
        .body(new ErrorResponse(
            "VALIDATION_ERROR",
            "Validation failed",
            ex.getFieldErrors()
        ));
}
```

**Exception Handler 2: PremiumCalculationException → HTTP 500**
```java
@ExceptionHandler(PremiumCalculationException.class)
public ResponseEntity<ErrorResponse> handleCalculationException(
    PremiumCalculationException ex
) {
    return ResponseEntity
        .status(HttpStatus.INTERNAL_SERVER_ERROR)
        .body(new ErrorResponse(
            "CALCULATION_ERROR",
            "An error occurred during premium calculation",
            null
        ));
}
```

**Exception Handler 3: Generic Exception → HTTP 500**
```java
@ExceptionHandler(Exception.class)
public ResponseEntity<ErrorResponse> handleGenericException(
    Exception ex
) {
    return ResponseEntity
        .status(HttpStatus.INTERNAL_SERVER_ERROR)
        .body(new ErrorResponse(
            "INTERNAL_SERVER_ERROR",
            "An unexpected error occurred",
            null
        ));
}
```

### 9.3 Error Response Examples

**Validation Error (HTTP 400)**:
```json
{
  "errorCode": "VALIDATION_ERROR",
  "message": "Validation failed",
  "errors": [
    {
      "field": "customerName",
      "message": "Customer name is required"
    }
  ]
}
```

**Multiple Validation Errors (HTTP 400)**:
```json
{
  "errorCode": "VALIDATION_ERROR",
  "message": "Validation failed",
  "errors": [
    {
      "field": "customerName",
      "message": "Customer name is required"
    },
    {
      "field": "insuranceType",
      "message": "Insurance type must be 'Auto'"
    }
  ]
}
```

**System Error (HTTP 500)**:
```json
{
  "errorCode": "INTERNAL_SERVER_ERROR",
  "message": "An unexpected error occurred during premium calculation",
  "errors": null
}
```

---

## 10. Unit Testing Strategy

### 10.1 Test Coverage Target

**Overall**: ≥80% coverage for service layer

**By Component**:
- Service layer: 95%+ (critical business logic)
- Rules layer: 100% (simple, deterministic)
- Validators: 90%+ (all edge cases)
- Controller: 80%+ (integration tests via MockMvc)

### 10.2 Test Framework & Tools

- **Unit Testing**: JUnit 5 (Jupiter)
- **Mocking**: Mockito
- **Assertions**: AssertJ
- **HTTP Testing**: MockMvc (Spring Test)
- **Coverage Reporting**: JaCoCo

### 10.3 Test Organization

**Controller Tests** (Integration-style)

File: `PremiumCalculationControllerTest.java`

Test cases:
1. **Base Premium Calculation** (US1)
   - Input: name="John", address="123 Elm St", type="Auto"
   - Expected: totalPremium=5000, discountAmount=0, surchargeAmount=0
   - HTTP Status: 200

2. **Name Discount Calculation** (US2)
   - Input: name="Christopher" (11 chars), address="456 Oak Ave", type="Auto"
   - Expected: totalPremium=4750, discountAmount=250
   - HTTP Status: 200
   
3. **Metro Surcharge Calculation** (US3)
   - Input: name="John", address="321 Metro Boulevard", type="Auto"
   - Expected: totalPremium=5500, surchargeAmount=500
   - HTTP Status: 200

4. **Both Modifiers** (US4)
   - Input: name="Alexandra Thompson" (17 chars), address="321 Metro Boulevard", type="Auto"
   - Expected: totalPremium=5225, discountAmount=250, surchargeAmount=475
   - HTTP Status: 200

5. **Validation Errors** (US5)
   - Missing name → HTTP 400, "Customer name is required"
   - Missing address → HTTP 400, "Customer address is required"
   - Missing type → HTTP 400, "Insurance type is required"
   - Wrong type → HTTP 400, "Insurance type must be 'Auto'"

**Service Tests**

File: `PremiumCalculationServiceImplTest.java`

Test cases:
- Valid request → returns response with correct values
- Invalid name → throws ValidationException
- Invalid address → throws ValidationException
- Invalid type → throws ValidationException
- Orchestration: validator called before calculator

File: `PremiumCalculatorTest.java`

Test cases:
- Base premium assigned correctly (₹5,000)
- Discount rule applied when name > 10
- Surcharge rule applied when "Metro" in address
- Modifier sequence: discount first, surcharge second
- Compounding accuracy (Example 4: ₹5,225)

**Rule Tests**

File: `NameDiscountRuleTest.java`
- isApplicable returns true when name > 10, false when ≤ 10
- apply() returns 95% of input premium
- Edge case: Exactly 10 characters → isApplicable = false
- Discount amount calculation (₹5,000 → ₹250 discount)

File: `MetroSurchargeRuleTest.java`
- isApplicable returns true when "Metro" in address
- isApplicable returns false when "metro" (lowercase)
- isApplicable returns false when "Metropolitan"
- apply() returns 110% of input premium
- Surcharge amount calculation (₹5,000 → ₹500 surcharge)

File: `PremiumCalculatorRuleOrderTest.java`
- Verify discount applied BEFORE surcharge
- Verify surcharge applied to discounted amount (not base)
- All modifier combinations tested

**Validator Tests**

File: `CustomerNameValidatorTest.java`
- Empty string → invalid
- Whitespace only → invalid
- Valid short name → valid
- Valid long name (> 10 chars) → valid
- Max length boundary (100 chars) → valid
- Over max length → invalid (if enforced)

File: `CustomerAddressValidatorTest.java`
- Empty string → invalid
- Whitespace only → invalid
- Valid address → valid
- Max length boundary (200 chars) → valid
- Over max length → invalid (if enforced)

File: `InsuranceTypeValidatorTest.java`
- Empty string → invalid with "Insurance type is required"
- "Auto" → valid
- "AUTO" (uppercase) → invalid
- "auto" (lowercase) → invalid
- "Medical" → invalid with "Insurance type must be 'Auto'"
- "House" → invalid with "Insurance type must be 'Auto'"

### 10.4 Test Data Patterns

**Pattern 1: Builder Pattern**
```java
PremiumCalculationRequest request = new PremiumCalculationRequestBuilder()
    .withCustomerName("John")
    .withCustomerAddress("123 Elm Street")
    .withInsuranceType("Auto")
    .build();
```

**Pattern 2: Parameterized Tests**
```java
@ParameterizedTest
@CsvSource({
    "John,123 Elm Street,5000",
    "Christopher,456 Oak Avenue,4750",
    "Alexandra Thompson,321 Metro Boulevard,5225"
})
void testCalculatePremium(String name, String address, BigDecimal expected) {
    // Test logic
}
```

**Pattern 3: Test Fixtures**
- Create @BeforeEach fixtures for common objects
- Reuse validators, rules, calculator instances
- Reset mocks between tests

### 10.5 Coverage Goals by File

| Class | Target | Priority |
|-------|--------|----------|
| PremiumCalculationServiceImpl | 100% | Critical |
| PremiumCalculator | 100% | Critical |
| NameDiscountRule | 100% | Critical |
| MetroSurchargeRule | 100% | Critical |
| PremiumCalculationValidator | 95% | High |
| PremiumCalculationController | 80% | Medium |
| DTOs/Models | 60% | Low |

---

## 11. Implementation Phases

### Phase 1: Setup & Configuration (Day 1)

**Tasks**:
- [ ] Create Maven project structure with pom.xml
- [ ] Add Spring Boot 3, JUnit 5, Mockito dependencies
- [ ] Create base package structure (all directories)
- [ ] Configure Spring Boot application class
- [ ] Setup application.properties

**Deliverable**: Buildable project with `mvn clean install` succeeding

### Phase 2: Models & DTOs (Day 2)

**Tasks**:
- [ ] Create PremiumCalculationRequest DTO
- [ ] Create PremiumCalculationResponse DTO
- [ ] Create CalculationDetails DTO
- [ ] Create ErrorResponse & FieldError DTOs
- [ ] Create InsuranceApplication entity

**Deliverable**: All models compile and serialize/deserialize correctly

### Phase 3: Business Rules (Day 2-3)

**Tasks**:
- [ ] Implement PremiumRule interface
- [ ] Implement NameDiscountRule with unit tests
- [ ] Implement MetroSurchargeRule with unit tests
- [ ] Implement PremiumCalculator with unit tests

**Deliverable**: All rules tested independently, 100% coverage

### Phase 4: Validation (Day 3)

**Tasks**:
- [ ] Implement CustomerNameValidator with unit tests
- [ ] Implement CustomerAddressValidator with unit tests
- [ ] Implement InsuranceTypeValidator with unit tests
- [ ] Implement ValidationException

**Deliverable**: All validators tested, error messages verified

### Phase 5: Service & Controller (Day 4)

**Tasks**:
- [ ] Implement PremiumCalculationService interface
- [ ] Implement PremiumCalculationServiceImpl with unit tests
- [ ] Implement PremiumCalculationController
- [ ] Add exception handlers to controller
- [ ] Create controller integration tests

**Deliverable**: All acceptance scenarios passing

### Phase 6: Testing & Coverage (Day 5)

**Tasks**:
- [ ] Verify ≥80% coverage with JaCoCo
- [ ] Test all 8 calculation examples from spec
- [ ] Test all 5 edge cases
- [ ] Performance test (<100ms response time)
- [ ] Manual API testing with curl/Postman

**Deliverable**: All tests passing, coverage target met

### Phase 7: Code Review & Finalization (Day 6-7)

**Tasks**:
- [ ] Code review against Constitution checklist (120+ items)
- [ ] Refactor any violations
- [ ] Documentation updates (README, code comments)
- [ ] Final local verification
- [ ] Ready for merge

**Deliverable**: Production-ready code

---

## 12. Build Configuration (pom.xml)

### Dependencies to Include

```xml
<dependencies>
    <!-- Spring Boot 3 -->
    <dependency>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-web</artifactId>
        <version>3.2.3</version>
    </dependency>
    
    <!-- Testing -->
    <dependency>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-test</artifactId>
        <version>3.2.3</version>
        <scope>test</scope>
    </dependency>
    
    <!-- JUnit 5 (included in starter-test) -->
    <!-- Mockito (included in starter-test) -->
</dependencies>

<build>
    <plugins>
        <!-- Spring Boot Maven Plugin -->
        <!-- Maven Surefire Plugin (test execution) -->
        <!-- JaCoCo Maven Plugin (code coverage) -->
    </plugins>
</build>
```

---

## 13. Configuration Files

### application.properties

```properties
# Server
server.port=8080
server.servlet.context-path=/api

# Application name
spring.application.name=premium-calculator

# Logging
logging.level.root=INFO
logging.level.com.insurance.premium=DEBUG
logging.pattern.console=%d{yyyy-MM-dd HH:mm:ss} - %logger{36} - %msg%n

# Business Constants
premium.base-amount.auto=5000
premium.discount-rate=0.05
premium.discount-threshold-name-length=10
premium.surcharge-rate=0.10
premium.surcharge-metro-keyword=Metro
```

---

## 14. Development Workflow

### Local Development

1. **Setup**
   ```bash
   cd premium-calculation-modernization
   mvn clean install
   ```

2. **Run Application**
   ```bash
   mvn spring-boot:run
   ```

3. **Run Tests**
   ```bash
   mvn clean test
   ```

4. **Generate Coverage Report**
   ```bash
   mvn clean test jacoco:report
   # Open target/site/jacoco/index.html
   ```

5. **Manual Testing**
   ```bash
   curl -X POST http://localhost:8080/api/premium \
     -H "Content-Type: application/json" \
     -d '{"customerName":"Alexandra Thompson","customerAddress":"321 Metro Boulevard","insuranceType":"Auto"}'
   ```

### Code Review Gates

Before merge to main:
- [ ] All unit tests passing (mvn test)
- [ ] All integration tests passing (mvn verify)
- [ ] Code coverage ≥80% (JaCoCo report)
- [ ] Code review checklist 100% (Constitution compliance)
- [ ] Performance test <100ms
- [ ] API contract verified (request/response examples)

---

## 15. Success Criteria

The implementation is complete when:

✅ **Functional Requirements**: All 10 FRs implemented and testable  
✅ **User Stories**: All 5 stories pass acceptance scenarios (16 scenarios total)  
✅ **Calculation Accuracy**: All 8 examples from spec produce exact results  
✅ **Business Rules**: All 3 rules (base, discount, surcharge) working  
✅ **Input Validation**: All 5 validation scenarios return correct errors  
✅ **API Contract**: Matches spec (request/response formats, status codes)  
✅ **Test Coverage**: ≥80% overall, 95%+ for service layer  
✅ **Performance**: Premium calculation <100ms end-to-end  
✅ **Code Quality**: Passes Constitution Code Review Checklist (120+ items)  
✅ **Error Handling**: All error paths tested, specific error messages  

---

## 16. Risk Mitigation

| Risk | Mitigation |
|------|-----------|
| Modifier compounding order confusion | Unit test explicitly validates order (discount first, surcharge second) |
| Precision/rounding issues | Use BigDecimal exclusively, no floating point |
| Case sensitivity bugs | Specific test case for "metro" vs "Metro" |
| Boundary condition errors | Test exactly 10 characters explicitly |
| Missing validation | All 5 validation scenarios tested before approval |
| Performance regression | Performance test part of acceptance criteria |

---

## 17. Documentation Requirements

**Code Documentation**:
- Javadoc for all public methods
- Inline comments for complex logic
- Clear class-level responsibilities

**External Documentation**:
- README with setup instructions
- API documentation (request/response examples)
- Unit test patterns as examples

**Commit Messages**:
```
feat: implement auto insurance premium calculation

- Service layer with validation and orchestration
- Rules for name discount (5%) and metro surcharge (10%)
- REST endpoint POST /api/premium
- Full unit test coverage ≥80%
- All acceptance scenarios passing

Closes #[issue-number]
```

---

## Summary

This implementation plan provides a complete technical blueprint for the Auto Insurance Premium Calculation API. It follows Spring Boot best practices, ensures strict separation of concerns, and includes comprehensive testing and error handling strategies. The layered architecture is designed for testability, maintainability, and future extensibility to support additional insurance types.

**Total Estimated Effort**: 7 days (design + development + testing)  
**Team Size**: 2-3 developers  
**Quality Target**: ≥80% test coverage, 100% specification compliance

---

**Plan Prepared**: March 9, 2026  
**Constitution Reference**: v2.0.0  
**Status**: Ready for Development Kickoff

