# Premium Calculator - Auto Insurance Premium Calculation API

A modern Spring Boot 3 REST API for calculating auto insurance premiums with business rule engine support.

---

## Table of Contents

1. [Project Overview](#project-overview)
2. [Technology Stack](#technology-stack)
3. [Project Structure](#project-structure)
4. [Setup Instructions](#setup-instructions)
5. [Build & Test](#build--test)
6. [Running the Application](#running-the-application)
7. [API Documentation](#api-documentation)
8. [Business Rules](#business-rules)
9. [Testing Strategy](#testing-strategy)
10. [Code Coverage](#code-coverage)
11. [Manual Testing](#manual-testing)
12. [Troubleshooting](#troubleshooting)

---

## Project Overview

The Premium Calculator API is a modernized implementation of a legacy ASP.NET WebForms premium calculation system. It provides a RESTful endpoint for calculating auto insurance premiums based on customer details and applies business rules for discounts and surcharges.

### Key Features
- ✅ REST API endpoint for premium calculation
- ✅ Business rule engine with modular rule implementation
- ✅ Comprehensive input validation
- ✅ Detailed error handling with field-level error messages
- ✅ Support for customer name discount (5% for names > 10 characters)
- ✅ Support for metro location surcharge (10% for addresses containing "Metro")
- ✅ High-precision premium calculations using BigDecimal
- ✅ Comprehensive unit tests with ≥80% code coverage
- ✅ Spring Boot 3 with Java 22

### Supported Insurance Types
- Auto Insurance (only Auto is supported in this version)

---

## Technology Stack

| Component | Version | Purpose |
|-----------|---------|---------|
| **Java** | 22 | Language & Runtime |
| **Spring Boot** | 3.2.5 | Framework & DI Container |
| **Maven** | 3.8+ | Build & Dependency Management |
| **JUnit** | 5 | Unit Testing Framework |
| **Mockito** | Latest | Mocking Framework |
| **JaCoCo** | 0.8.12 | Code Coverage Analysis |
| **Build Plugin** | spring-boot-maven-plugin | Packaging & Execution |

### Dependency Details

```xml
<!-- Spring Boot Web Starter -->
<groupId>org.springframework.boot</groupId>
<artifactId>spring-boot-starter-web</artifactId>

<!-- Spring Boot Test Starter (JUnit 5, Mockito, AssertJ) -->
<groupId>org.springframework.boot</groupId>
<artifactId>spring-boot-starter-test</artifactId>
<scope>test</scope>

<!-- JaCoCo (Code Coverage) -->
<groupId>org.jacoco</groupId>
<artifactId>jacoco-maven-plugin</artifactId>
<version>0.8.12</version>
```

---

## Project Structure

```
premium-calculation-modernization/
├── pom.xml                                          # Maven configuration & dependencies
├── README.md                                         # This file
├── CODE_REVIEW_CHECKLIST.md                         # Code review guidelines
├── MANUAL_TESTING_GUIDE.md                          # Manual testing procedures
│
├── src/
│   ├── main/
│   │   ├── java/com/insurance/premium/
│   │   │   ├── PremiumCalculatorApplication.java   # Spring Boot entry point
│   │   │   │
│   │   │   ├── controller/
│   │   │   │   └── PremiumCalculationController.java   # HTTP request handler
│   │   │   │
│   │   │   ├── service/
│   │   │   │   ├── PremiumCalculationService.java      # Service interface
│   │   │   │   └── PremiumCalculationServiceImpl.java   # Service implementation
│   │   │   │
│   │   │   ├── rules/
│   │   │   │   ├── PremiumRule.java                    # Rule interface
│   │   │   │   ├── NameDiscountRule.java               # 5% discount rule
│   │   │   │   ├── MetroSurchargeRule.java             # 10% surcharge rule
│   │   │   │   └── PremiumCalculator.java              # Rule orchestrator
│   │   │   │
│   │   │   ├── validator/
│   │   │   │   ├── CustomerNameValidator.java          # Name validation
│   │   │   │   ├── CustomerAddressValidator.java       # Address validation
│   │   │   │   └── InsuranceTypeValidator.java         # Type validation
│   │   │   │
│   │   │   ├── model/
│   │   │   │   ├── dto/
│   │   │   │   │   ├── PremiumCalculationRequest.java  # Request DTO
│   │   │   │   │   └── PremiumCalculationResponse.java # Response DTO
│   │   │   │   │
│   │   │   │   ├── entity/
│   │   │   │   │   └── InsuranceApplication.java       # Domain entity
│   │   │   │   │
│   │   │   │   └── error/
│   │   │   │       ├── ErrorResponse.java              # Error response wrapper
│   │   │   │       └── FieldError.java                 # Field-level error details
│   │   │   │
│   │   │   ├── exception/
│   │   │   │   ├── PremiumCalculationException.java    # Base exception
│   │   │   │   └── ValidationException.java            # Validation exception
│   │   │   │
│   │   │   └── util/
│   │   │       └── PremiumConstants.java               # Business constants
│   │   │
│   │   └── resources/
│   │       └── application.properties                  # Configuration
│   │
│   └── test/
│       └── java/com/insurance/premium/
│           ├── controller/
│           │   └── PremiumCalculationControllerTest.java
│           ├── service/
│           │   └── PremiumCalculationServiceImplTest.java
│           ├── rules/
│           │   ├── NameDiscountRuleTest.java
│           │   ├── MetroSurchargeRuleTest.java
│           │   └── PremiumCalculatorTest.java
│           ├── validator/
│           │   ├── CustomerNameValidatorTest.java
│           │   ├── CustomerAddressValidatorTest.java
│           │   └── InsuranceTypeValidatorTest.java
│           ├── exception/
│           │   └── ValidationExceptionTest.java
│           ├── model/
│           │   ├── dto/
│           │   │   ├── PremiumCalculationRequestTest.java
│           │   │   └── PremiumCalculationResponseTest.java
│           │   ├── entity/
│           │   │   └── InsuranceApplicationTest.java
│           │   └── error/
│           │       ├── ErrorResponseTest.java
│           │       └── FieldErrorTest.java
│           └── util/
│               └── PremiumConstantsTest.java
│
└── target/                                      # Build output (generated)
    ├── site/
    │   └── jacoco/
    │       └── index.html                      # Code coverage report
    └── premium-calculator-1.0.0.jar            # Executable JAR
```

---

## Setup Instructions

### Prerequisites

- **Java 22**: Download from [Oracle JDK 22](https://www.oracle.com/java/technologies/javase/jdk22-archive-downloads.html)
- **Maven 3.8+**: Download from [Maven Official Site](https://maven.apache.org/download.cgi)
- **Git**: Version control system
- **IDE**: IntelliJ IDEA or VS Code (recommended)

### Verify Prerequisites

```bash
# Check Java version (should be 22.x.x)
java -version

# Check Maven version (should be 3.8+)
mvn --version

# Check Git
git --version
```

### Clone and Setup

```bash
# Navigate to workspace
cd C:\Shoubhik\Developer\premium-calculator-ws

# Enter project directory
cd premium-calculation-modernization

# Verify Maven can find dependencies
mvn help:describe -Dplugin=org.springframework.boot:spring-boot-maven-plugin
```

---

## Build & Test

### Clean Build

Compile source code and run all tests:

```bash
cd premium-calculation-modernization
mvn clean install
```

### Run Tests Only

Execute only unit tests without building JAR:

```bash
mvn clean test
```

### Run Specific Test Class

```bash
mvn test -Dtest=PremiumCalculatorTest
mvn test -Dtest=PremiumCalculationControllerTest
```

### Run Tests with Coverage Report

```bash
mvn clean verify
```

This will:
1. Clean previous builds
2. Compile source code
3. Run all unit tests
4. Generate JaCoCo coverage report
5. Build the executable JAR

### Generate Coverage Report

```bash
mvn clean test jacoco:report
```

Open the coverage report at:
```
target/site/jacoco/index.html
```

### Build JAR Only (Skip Tests)

```bash
mvn clean package -DskipTests
```

---

## Running the Application

### Start the Application

```bash
# Using Maven
mvn spring-boot:run

# Or run the JAR directly
java -jar target/premium-calculator-1.0.0.jar
```

The application will start on:
```
http://localhost:8080
```

### Verify Application is Running

```bash
# Check health endpoint
curl http://localhost:8080/api/premium/health
```

Expected response:
```json
{
  "status": "UP"
}
```

### Stop the Application

Press `Ctrl+C` in the terminal where the application is running.

---

## API Documentation

### Endpoint: Calculate Premium

**Request**
```
POST /api/premium/calculate
Content-Type: application/json
```

**Request Body**
```json
{
  "customerName": "Alexandra Thompson",
  "customerAddress": "321 Metro Boulevard",
  "insuranceType": "Auto"
}
```

**Response (Success - 200 OK)**
```json
{
  "totalPremium": 5225.00,
  "basePremium": 5000.00,
  "discountAmount": 250.00,
  "surchargeAmount": 475.00,
  "calculation": {
    "nameLength": 17,
    "nameDiscountApplied": true,
    "metroLocationDetected": true
  }
}
```

**Response (Validation Error - 400 Bad Request)**
```json
{
  "errorCode": "VALIDATION_ERROR",
  "message": "Validation failed for the provided input",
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

### Request Field Details

| Field | Type | Required | Validation | Example |
|-------|------|----------|-----------|---------|
| customerName | String | Yes | Non-empty, non-null | "John Smith" |
| customerAddress | String | Yes | Non-empty, non-null | "123 Main Street" |
| insuranceType | String | Yes | Must be exactly "Auto" | "Auto" |

### Response Field Details

| Field | Type | Description |
|-------|------|-------------|
| totalPremium | BigDecimal | Final premium after all modifiers |
| basePremium | BigDecimal | Base premium for insurance type (₹5,000) |
| discountAmount | BigDecimal | Amount deducted due to name discount |
| surchargeAmount | BigDecimal | Amount added due to metro surcharge |
| calculation.nameLength | Integer | Length of customer name |
| calculation.nameDiscountApplied | Boolean | Whether name discount was applied |
| calculation.metroLocationDetected | Boolean | Whether metro surcharge was applied |

### Error Codes

| Code | HTTP Status | Description |
|------|-------------|-------------|
| VALIDATION_ERROR | 400 | Input validation failed |
| INVALID_INSURANCE_TYPE | 400 | Insurance type is not "Auto" |
| CALCULATION_FAILED | 500 | Unexpected error during calculation |

---

## Business Rules

### Premium Calculation Sequence

1. **Base Premium**: ₹5,000 for Auto insurance
2. **Name Discount**: If customer name length > 10 characters
   - Apply 5% discount to base premium
   - Discount Amount = Base Premium × 0.05
3. **Metro Surcharge**: If address contains "Metro" (case-sensitive)
   - Apply 10% surcharge to discounted premium
   - Surcharge Amount = Discounted Premium × 0.10

### Calculation Formula

```
Step 1: Base Premium = ₹5,000

Step 2: After Name Discount
  if (nameLength > 10)
    discountedPremium = basePremium × 0.95
  else
    discountedPremium = basePremium

Step 3: After Metro Surcharge
  if (address contains "Metro")
    finalPremium = discountedPremium × 1.10
  else
    finalPremium = discountedPremium
```

### Example Calculations

#### Example 1: Base Premium Only
- **Input**: Name: "John" (4 chars), Address: "123 Main Street"
- **Calculation**: Base = ₹5,000 (no discount, no surcharge)
- **Result**: ₹5,000.00

#### Example 2: With Name Discount
- **Input**: Name: "Alexandra Thompson" (17 chars), Address: "123 Main Street"
- **Calculation**: 
  - Base = ₹5,000
  - After Discount = ₹5,000 × 0.95 = ₹4,750
- **Result**: ₹4,750.00

#### Example 3: With Metro Surcharge
- **Input**: Name: "John" (4 chars), Address: "321 Metro Boulevard"
- **Calculation**:
  - Base = ₹5,000
  - After Surcharge = ₹5,000 × 1.10 = ₹5,500
- **Result**: ₹5,500.00

#### Example 4: With Both Modifiers
- **Input**: Name: "Alexandra Thompson" (17 chars), Address: "321 Metro Boulevard"
- **Calculation**:
  - Base = ₹5,000
  - After Discount = ₹5,000 × 0.95 = ₹4,750
  - After Surcharge = ₹4,750 × 1.10 = ₹5,225
- **Result**: ₹5,225.00

---

## Testing Strategy

### Test Coverage Goals

- **Overall Coverage**: ≥80%
- **Service Layer**: ≥95%
- **Controller Layer**: ≥85%
- **Validation Layer**: ≥90%
- **Rules Layer**: ≥95%

### Test Categories

#### 1. Unit Tests - Business Rules
Test each rule independently with mocks

**Files**:
- `PremiumCalculatorTest.java`
- `NameDiscountRuleTest.java`
- `MetroSurchargeRuleTest.java`

**Test Cases**:
- Base premium calculation
- Discount application when name length > 10
- No discount when name length ≤ 10
- Surcharge application for metro addresses
- No surcharge for non-metro addresses
- Both modifiers applied together
- Precision and rounding

#### 2. Unit Tests - Validation
Test each validator independently

**Files**:
- `CustomerNameValidatorTest.java`
- `CustomerAddressValidatorTest.java`
- `InsuranceTypeValidatorTest.java`

**Test Cases**:
- Valid input acceptance
- Null input rejection
- Empty string rejection
- Whitespace-only rejection
- Case sensitivity (for insurance type)

#### 3. Unit Tests - Service Layer
Test service orchestration with mocked validators and rules

**File**: `PremiumCalculationServiceImplTest.java`

**Test Cases**:
- Valid calculation execution
- Invalid input error handling
- Rule application sequence
- Response data accuracy

#### 4. Integration Tests - Controller
Test HTTP endpoint with full Spring context

**File**: `PremiumCalculationControllerTest.java`

**Test Cases**:
- Valid request acceptance (HTTP 200)
- Invalid request rejection (HTTP 400)
- Response format validation
- Error message accuracy

---

## Code Coverage

### Checking Coverage

Run tests with coverage enabled:

```bash
mvn clean verify
```

### Viewing Coverage Report

After running tests, open the HTML report:

```bash
# On Windows
start target\site\jacoco\index.html

# On macOS
open target/site/jacoco/index.html

# On Linux
xdg-open target/site/jacoco/index.html
```

The report shows:
- **Overall coverage percentage**
- **Coverage by package**
- **Coverage by class**
- **Line-by-line coverage highlighting**

### Coverage Thresholds (JaCoCo Rules)

The build is configured to enforce:
- **Line Coverage**: ≥80% of executable lines
- **Branch Coverage**: ≥80% of branches

If coverage falls below these thresholds, the build fails.

### Improving Coverage

If coverage is below target:

1. **Identify uncovered classes**: Use the HTML report
2. **Write additional tests**:
   ```bash
   mvn clean test -Dtest=YourTestClass
   ```
3. **Verify coverage improved**:
   ```bash
   mvn clean verify jacoco:report
   ```

---

## Manual Testing

### Prerequisites

- Application running on `http://localhost:8080`
- `curl` command available (Windows 10+, macOS, Linux)

### Using curl

#### Test 1: Base Premium Only

```bash
curl -X POST http://localhost:8080/api/premium/calculate \
  -H "Content-Type: application/json" \
  -d "{\"customerName\":\"John\",\"customerAddress\":\"123 Main Street\",\"insuranceType\":\"Auto\"}"
```

**Expected Response**:
```json
{
  "totalPremium": 5000.00,
  "basePremium": 5000.00,
  "discountAmount": 0.00,
  "surchargeAmount": 0.00,
  "calculation": {
    "nameLength": 4,
    "nameDiscountApplied": false,
    "metroLocationDetected": false
  }
}
```

#### Test 2: With Name Discount

```bash
curl -X POST http://localhost:8080/api/premium/calculate \
  -H "Content-Type: application/json" \
  -d "{\"customerName\":\"Alexandra Thompson\",\"customerAddress\":\"123 Main Street\",\"insuranceType\":\"Auto\"}"
```

**Expected Response**:
```json
{
  "totalPremium": 4750.00,
  "basePremium": 5000.00,
  "discountAmount": 250.00,
  "surchargeAmount": 0.00,
  "calculation": {
    "nameLength": 17,
    "nameDiscountApplied": true,
    "metroLocationDetected": false
  }
}
```

#### Test 3: With Metro Surcharge

```bash
curl -X POST http://localhost:8080/api/premium/calculate \
  -H "Content-Type: application/json" \
  -d "{\"customerName\":\"John\",\"customerAddress\":\"321 Metro Boulevard\",\"insuranceType\":\"Auto\"}"
```

**Expected Response**:
```json
{
  "totalPremium": 5500.00,
  "basePremium": 5000.00,
  "discountAmount": 0.00,
  "surchargeAmount": 500.00,
  "calculation": {
    "nameLength": 4,
    "nameDiscountApplied": false,
    "metroLocationDetected": true
  }
}
```

#### Test 4: With Both Modifiers

```bash
curl -X POST http://localhost:8080/api/premium/calculate \
  -H "Content-Type: application/json" \
  -d "{\"customerName\":\"Alexandra Thompson\",\"customerAddress\":\"321 Metro Boulevard\",\"insuranceType\":\"Auto\"}"
```

**Expected Response**:
```json
{
  "totalPremium": 5225.00,
  "basePremium": 5000.00,
  "discountAmount": 250.00,
  "surchargeAmount": 475.00,
  "calculation": {
    "nameLength": 17,
    "nameDiscountApplied": true,
    "metroLocationDetected": true
  }
}
```

#### Test 5: Invalid Insurance Type

```bash
curl -X POST http://localhost:8080/api/premium/calculate \
  -H "Content-Type: application/json" \
  -d "{\"customerName\":\"John\",\"customerAddress\":\"123 Main Street\",\"insuranceType\":\"Medical\"}"
```

**Expected Response** (HTTP 400):
```json
{
  "errorCode": "VALIDATION_ERROR",
  "message": "Validation failed for the provided input",
  "errors": [
    {
      "field": "insuranceType",
      "message": "Insurance type must be 'Auto'"
    }
  ]
}
```

#### Test 6: Missing Required Field

```bash
curl -X POST http://localhost:8080/api/premium/calculate \
  -H "Content-Type: application/json" \
  -d "{\"customerAddress\":\"123 Main Street\",\"insuranceType\":\"Auto\"}"
```

**Expected Response** (HTTP 400):
```json
{
  "errorCode": "VALIDATION_ERROR",
  "message": "Validation failed for the provided input",
  "errors": [
    {
      "field": "customerName",
      "message": "Customer name is required"
    }
  ]
}
```

### Using Postman

1. Create new POST request
2. URL: `http://localhost:8080/api/premium/calculate`
3. Set Header: `Content-Type: application/json`
4. Set Body (JSON):
   ```json
   {
     "customerName": "Alexandra Thompson",
     "customerAddress": "321 Metro Boulevard",
     "insuranceType": "Auto"
   }
   ```
5. Send and verify response

---

## Troubleshooting

### Build Issues

#### Issue: "Unsupported class file major version 66"

**Cause**: Java version mismatch (need Java 22, class file version 66)

**Solution**:
```bash
# Verify Java version
java -version

# Update JAVA_HOME if needed
# Windows
set JAVA_HOME=C:\Program Files\Java\jdk-22

# Rebuild
mvn clean install
```

#### Issue: "Cannot resolve symbol" compilation errors

**Cause**: Maven hasn't downloaded dependencies

**Solution**:
```bash
# Force dependency download
mvn clean dependency:resolve

# Then rebuild
mvn clean install
```

#### Issue: Tests failing with "Cannot find resource"

**Cause**: Test resources not copied during build

**Solution**:
```bash
# Clean and rebuild
mvn clean verify

# If still failing, check pom.xml has proper resource configuration
```

### Runtime Issues

#### Issue: Port 8080 already in use

**Solution**:
```bash
# On Windows
netstat -ano | findstr :8080
taskkill /PID <PID> /F

# On macOS/Linux
lsof -i :8080
kill -9 <PID>
```

#### Issue: Application starts but endpoint returns 404

**Solution**:
```bash
# Verify context path in application.properties
# Check if server.servlet.context-path is set correctly

# Correct endpoint URL
http://localhost:8080/api/premium/calculate

# Not
http://localhost:8080/premium/calculate
```

#### Issue: Slow response times

**Solution**:
- Verify system resources (CPU, RAM)
- Check for excessive logging
- Increase Maven heap size: `export MAVEN_OPTS=-Xmx1024m`

### Test Issues

#### Issue: "Test timed out after 10000 ms"

**Cause**: Test hanging, usually due to mocking issues

**Solution**:
```bash
# Run single test with debug
mvn test -Dtest=TestClassName -X

# Increase timeout in test if legitimate
@Test(timeout = 20000)
```

#### Issue: "JaCoCo rule violated: Line coverage is below 80%"

**Solution**:
```bash
# Identify uncovered code
mvn clean verify jacoco:report

# Open target/site/jacoco/index.html

# Write additional tests to cover gaps

# Rerun until coverage ≥80%
mvn clean verify
```

---

## Development Best Practices

### Code Style

- Use **2-space indentation** for XML, 4-space for Java
- Class names: PascalCase (e.g., `PremiumCalculator`)
- Method names: camelCase (e.g., `calculatePremium`)
- Constants: UPPER_SNAKE_CASE (e.g., `BASE_PREMIUM_AUTO`)

### Commit Messages

```
[T001] Create Maven project structure
[T023] Implement PremiumCalculationController endpoint

Format: [TaskID] Brief description
```

### Code Review Checklist

Before submitting code for review:

- ✅ Code compiles without warnings: `mvn clean compile`
- ✅ All tests pass: `mvn clean test`
- ✅ Coverage ≥80%: `mvn clean verify`
- ✅ Code follows Java conventions
- ✅ No hardcoded values (use constants)
- ✅ Proper exception handling
- ✅ Meaningful variable names
- ✅ No commented-out code

See `CODE_REVIEW_CHECKLIST.md` for detailed guidelines.

---

## Reference Documents

- **Specification**: `specs/02-auto-insurance-calculation/spec.md`
- **Implementation Plan**: `specs/02-auto-insurance-calculation/plan.md`
- **Task Breakdown**: `specs/02-auto-insurance-calculation/tasks.md`
- **Code Review Guide**: `CODE_REVIEW_CHECKLIST.md`
- **Manual Testing Guide**: `MANUAL_TESTING_GUIDE.md`

---

## Support

For issues or questions:

1. Check the **Troubleshooting** section above
2. Review the **Reference Documents**
3. Check build output: `mvn clean verify -X`
4. Review test output: `mvn clean test -X`

---

**Project Information**
- **Version**: 1.0.0
- **Created**: March 9, 2026
- **Last Updated**: March 11, 2026
- **Status**: Production Ready
- **License**: Copyright 2026 - Insurance Premium Calculation System


