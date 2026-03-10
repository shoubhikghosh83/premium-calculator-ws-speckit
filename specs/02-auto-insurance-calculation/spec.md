# Feature Specification: Auto Insurance Premium Calculation

**Feature Branch**: `02-auto-insurance-calculation`  
**Created**: March 9, 2026  
**Status**: Draft  
**Input**: Auto Insurance Premium Calculation requirements

---

## User Scenarios & Testing

### User Story 1 - Calculate Base Premium for Auto Insurance (Priority: P1) 🎯

A customer wants to calculate their auto insurance premium by providing their name, address, and selecting "Auto" insurance type.

**Why this priority**: Core functionality - customers must be able to calculate a basic auto insurance premium. Foundation for all other scenarios.

**Independent Test**: Can be fully tested by submitting a valid auto insurance application with name ≤10 characters and no "Metro" in address, verifying the base premium of ₹5,000 is returned.

**Acceptance Scenarios**:

1. **Given** a customer has basic auto insurance details  
   **When** they submit valid inputs (name: "John", address: "123 Elm Street", insuranceType: "Auto")  
   **Then** the system returns a premium of ₹5,000 (base amount for Auto insurance)

2. **Given** a customer with a short name applies for auto insurance  
   **When** they submit a valid application (name: "Alex", address: "456 Oak Avenue", insuranceType: "Auto")  
   **Then** the system returns ₹5,000 (base premium, no discount as name length ≤ 10)

3. **Given** a customer in a non-metro location applies for auto insurance  
   **When** they submit a valid application (name: "John", address: "555 Main Street", insuranceType: "Auto")  
   **Then** the system returns ₹5,000 (base premium, no surcharge as address doesn't contain "Metro")

---

### User Story 2 - Calculate Auto Premium with Name Discount (Priority: P1) 🎯

A customer with a name longer than 10 characters wants to receive the name length discount when calculating auto insurance premium.

**Why this priority**: Essential business rule for Auto insurance calculation. Must be tested and accurate.

**Independent Test**: Can be fully tested by submitting auto insurance applications with name length > 10 characters and no "Metro" in address, verifying the 5% discount is correctly applied to the base premium.

**Acceptance Scenarios**:

1. **Given** a customer with a longer name (11+ characters) applies for auto insurance  
   **When** they submit a valid application (name: "Christopher" [11 chars], address: "456 Oak Avenue", insuranceType: "Auto")  
   **Then** the system applies 5% discount and returns ₹4,750 (₹5,000 - ₹250)

2. **Given** a customer with a name exactly 10 characters long applies for auto insurance  
   **When** they submit a valid application (name: "Robert Lee" [10 chars], address: "789 Main St", insuranceType: "Auto")  
   **Then** the system returns ₹5,000 (no discount as condition is > 10, not >= 10)

3. **Given** a customer with a much longer name applies for auto insurance  
   **When** they submit a valid application (name: "Alexandra Thompson" [17 chars], address: "321 Pine Avenue", insuranceType: "Auto")  
   **Then** the system applies 5% discount and returns ₹4,750 (₹5,000 × 0.95)

---

### User Story 3 - Calculate Auto Premium with Metro Surcharge (Priority: P1) 🎯

A customer living in a metro location wants the system to apply a surcharge when calculating their auto insurance premium.

**Why this priority**: Essential business rule for Auto insurance. Must be accurately implemented and tested.

**Independent Test**: Can be fully tested by submitting auto insurance applications with "Metro" in address and name length ≤10, verifying the 10% surcharge is correctly applied to the base premium.

**Acceptance Scenarios**:

1. **Given** a customer in a metro location applies for auto insurance  
   **When** they submit a valid application (name: "John", address: "321 Metro Center", insuranceType: "Auto")  
   **Then** the system applies 10% surcharge and returns ₹5,500 (₹5,000 + ₹500)

2. **Given** a customer with address containing "Metro" applies for auto insurance  
   **When** they submit a valid application (name: "Alex", address: "456 Metro Boulevard, Mumbai", insuranceType: "Auto")  
   **Then** the system applies 10% surcharge and returns ₹5,500 (₹5,000 × 1.10)

3. **Given** a customer in a metro location but with lowercase "metro" in address  
   **When** they submit a valid application (name: "John", address: "789 metro street", insuranceType: "Auto")  
   **Then** the system returns ₹5,000 (no surcharge as "metro" lowercase doesn't match case-sensitive "Metro")

---

### User Story 4 - Calculate Auto Premium with Both Modifiers (Priority: P1) 🎯

A customer with a longer name living in a metro location wants to receive both the discount and surcharge applied to their auto insurance premium.

**Why this priority**: Tests the compounding of multiple business rules. Essential to ensure modifiers interact correctly.

**Independent Test**: Can be fully tested by submitting auto insurance applications with name length > 10 AND "Metro" in address, verifying both discount and surcharge are applied in correct sequence.

**Acceptance Scenarios**:

1. **Given** a customer with both name discount and metro surcharge qualifies for auto insurance  
   **When** they submit (name: "Alexandra Thompson" [17 chars], address: "321 Metro Boulevard", insuranceType: "Auto")  
   **Then** the system compounds modifiers and returns ₹5,225 (₹5,000 - 5% = ₹4,750 + 10% = ₹5,225)

2. **Given** a customer with a longer name in a metro location applies for auto insurance  
   **When** they submit (name: "Christopher Martin" [18 chars], address: "789 Metro Center, Mumbai", insuranceType: "Auto")  
   **Then** the system applies discount first (₹5,000 - ₹250 = ₹4,750), then surcharge (₹4,750 + ₹475 = ₹5,225)

3. **Given** a customer meets both modifier conditions  
   **When** they submit (name: "Elizabeth" [9 chars], address: "Metro Station", insuranceType: "Auto")  
   **Then** the system returns ₹5,500 (no discount as name ≤ 10, but surcharge applied: ₹5,000 + ₹500)

---

### User Story 5 - Validate Required Input Fields (Priority: P2)

The system must validate that all required fields (customer name, address, and insurance type) are provided before calculating premium.

**Why this priority**: Essential for data quality. Prevents calculation with incomplete data. Slightly lower priority than P1 as it's error handling rather than core calculation.

**Independent Test**: Can be tested by submitting incomplete forms (missing name, address, or insuranceType) and verifying appropriate validation errors are returned.

**Acceptance Scenarios**:

1. **Given** a customer submits a form without a customer name  
   **When** they submit with (name: "", address: "123 Main St", insuranceType: "Auto")  
   **Then** the system returns a validation error indicating "Customer name is required"

2. **Given** a customer submits a form without an address  
   **When** they submit with (name: "John", address: "", insuranceType: "Auto")  
   **Then** the system returns a validation error indicating "Customer address is required"

3. **Given** a customer submits without selecting an insurance type  
   **When** they submit with (name: "John", address: "123 Main St", insuranceType: "")  
   **Then** the system returns a validation error indicating "Insurance type is required"

4. **Given** a customer submits an insurance type other than "Auto"  
   **When** they submit with (name: "John", address: "123 Main St", insuranceType: "Medical")  
   **Then** the system returns a validation error indicating "Insurance type must be 'Auto'"

---

### Edge Cases

- What happens when a customer name is exactly 10 characters? (Name discount condition is > 10, so exactly 10 should NOT receive discount)
- What happens when an address contains "Metro" in a different case, like "metro"? (String matching is case-sensitive; "metro" should NOT trigger surcharge)
- What happens when an address contains "Metro" as part of a larger word? (Substring matching for exact "Metro" occurrence; "Metropolitan" does NOT contain "Metro" as a distinct occurrence)
- What happens when a customer name is empty or contains only whitespace? (Must be rejected as required field validation)

---

## Requirements

### Functional Requirements

- **FR-001**: System MUST accept three input parameters: customerName (string), customerAddress (string), and insuranceType (string)

- **FR-002**: System MUST validate that customerName is provided (non-empty)

- **FR-003**: System MUST validate that customerAddress is provided (non-empty)

- **FR-004**: System MUST validate that insuranceType is provided and equals exactly "Auto"

- **FR-005**: System MUST assign a base premium of ₹5,000 for Auto insurance

- **FR-006**: System MUST apply a 5% discount to the current premium if customer name length is greater than 10 characters

- **FR-007**: System MUST apply a 10% surcharge to the current premium if customer address contains the substring "Metro" (case-sensitive)

- **FR-008**: System MUST apply modifiers in sequential order: first name discount (if applicable), then metro surcharge (if applicable), with each modifier applied to the result of previous calculation

- **FR-009**: System MUST calculate and return the final premium as the result of applying base premium and all applicable modifiers

- **FR-010**: System MUST return validation error messages with specific field information when required inputs are missing or invalid (e.g., "Customer name is required", "Insurance type must be 'Auto'")

---

## Key Entities

- **AutoInsuranceCalculation**: Represents the calculation request and result with properties:
  - customerName (required, string) - User-provided name
  - customerAddress (required, string) - User-provided address, evaluated for "Metro" substring
  - insuranceType (required, string) - Must be exactly "Auto"
  - basePremium (₹5,000 for Auto) - Business constant
  - discountAmount (0 or 5% of base) - Calculated conditionally
  - surchargeAmount (0 or 10% of discounted premium) - Calculated conditionally
  - totalPremium (final result) - Base - discount + surcharge

---

## Success Criteria

The Auto Insurance Premium Calculation feature is successful when:

1. **Auto Insurance Calculation**: Auto insurance base premium of ₹5,000 is correctly assigned and used as the starting point for calculation.

2. **Name Discount Application**: The 5% discount is correctly applied when customer name length > 10 characters; not applied when name length ≤ 10.

3. **Metro Surcharge Application**: The 10% surcharge is correctly applied when address contains "Metro" (case-sensitive); not applied for "metro" or "Metropolitan".

4. **Modifier Compounding**: When both discount and surcharge apply, they compound correctly in sequence: base → discount first → surcharge second, with each modifier applied to the result of the previous step.

5. **Calculation Accuracy**: All premium calculations match expected results for all documented test cases and edge cases without rounding errors or precision loss.

6. **Input Validation**: Invalid or incomplete input is rejected with specific, user-friendly error messages indicating which field is missing or invalid.

7. **Deterministic Results**: The same inputs always produce the same premium output; calculations are reproducible and auditable.

8. **Performance**: Premium calculation completes in under 100 milliseconds with no external service dependencies or I/O delays.

9. **Business Rule Compliance**: All three documented business rules (base premium, name discount, metro surcharge) are implemented exactly as specified with no deviations.

---

## Assumptions & Design Decisions

| Assumption | Rationale | Impact |
|-----------|-----------|--------|
| Premium amounts are in Indian Rupees (₹) | Extracted from legacy system | Prices displayed and calculated in INR |
| Only "Auto" insurance type is in scope | Explicitly stated in requirements | Medical and House types are excluded from this feature |
| Name length uses standard string length | Aligns with programming language behavior | Character count includes spaces and all characters |
| "Metro" substring matching is case-sensitive | Aligns with legacy system behavior (C# default) | Address must contain capital "M" and lowercase "etro" exactly |
| Modifiers compound (each applies to previous result) | Sequential rule application order specified | Final premium reflects all applicable rules in order |
| Discount is 5% and surcharge is 10% (fixed rates) | Rates extracted from legacy system | Rates are business constants, not user-configurable |
| Name length threshold is > 10 characters (not >= 10) | Extracted from legacy code condition | Exactly 10 characters does NOT receive discount |
| No database persistence required | Explicitly excluded from scope | Feature focuses on calculation logic only |
| Decimal precision in calculations | Currency calculations require high precision | No rounding to nearest rupee; full decimal precision maintained |

---

## Acceptance Criteria Mapping

| Acceptance Criterion | Requirement ID | Test Coverage |
|-----------|-----------|-------|
| Base premium calculation for Auto insurance | FR-005 | US1 Scenarios 1-3 |
| Premium calculation with name discount | FR-006, FR-008 | US2 Scenarios 1-3 |
| Premium calculation with metro surcharge | FR-007, FR-008 | US3 Scenarios 1-3 |
| Premium calculation with both modifiers | FR-006, FR-007, FR-008 | US4 Scenarios 1-3 |
| Validation errors when required fields are missing | FR-001 through FR-004, FR-010 | US5 Scenarios 1-4 |

---

## Out of Scope

The following are explicitly out of scope for this feature specification:

- **Medical Insurance Premium Calculation**: Only Auto insurance in scope
- **House Insurance Premium Calculation**: Only Auto insurance in scope
- **Application Persistence**: No database storage or retrieval
- **Application Listing/Retrieval**: Cannot view submitted applications
- **User Authentication & Authorization**: No login or user identification
- **Multi-insurance Type Support**: Only "Auto" type supported; other types must be rejected
- **Business Rule Configuration**: Fixed rates and thresholds; no configuration UI
- **Calculation Breakdown Display**: Detailed breakdown of premium components not required
- **API Documentation Generation**: Swagger/OpenAPI docs are implementation detail
- **Performance Optimization**: Caching and optimization are implementation concerns
- **Audit Trail Storage**: No persistence of calculations
- **Error Logging**: Logging is implementation detail

---

## Notes & Clarifications

1. **Insurance Type Validation**: Only the exact string "Auto" is valid. Any other value (including "Auto Insurance", "AUTO", "auto") must be rejected with a validation error.

2. **Name Discount Boundary**: The condition is `length > 10`, not `>= 10`. A name with exactly 10 characters does NOT receive a discount. An 11-character name DOES receive the discount.

3. **Metro Surcharge Specificity**: The substring match is for exactly "Metro" (capital M and lowercase etro). The address must contain "Metro" as a contiguous substring. "metro" (lowercase) does NOT match. "Metropolitan" does NOT contain "Metro" as a distinct substring for matching purposes.

4. **Rounding & Precision**: Premiums are calculated using full precision decimal arithmetic. No rounding to nearest rupee is required unless specified. The examples show precise calculations (₹5,225 not ₹5,225.00).

5. **Field Validation Order**: Validation should occur in this sequence:
   - Check customerName is provided
   - Check customerAddress is provided
   - Check insuranceType is provided and equals "Auto"
   - Only after all validations pass, proceed to calculation

6. **Determinism Requirement**: Premium calculations MUST be deterministic (same inputs = same output always). No random values or time-dependent logic should affect premiums.

---

## Calculation Examples

### Example 1: Auto Insurance - Base Premium Only
**Input**: Name: "John" (4 chars), Address: "123 Elm Street", Type: "Auto"  
**Calculation**:
- Base Premium: ₹5,000
- Name discount: Not applicable (4 ≤ 10)
- Metro surcharge: Not applicable ("Elm Street" doesn't contain "Metro")

**Output**: **₹5,000** ✓

---

### Example 2: Auto Insurance - With Name Discount
**Input**: Name: "Christopher" (11 chars), Address: "456 Oak Avenue", Type: "Auto"  
**Calculation**:
- Base Premium: ₹5,000
- Name discount: Yes (11 > 10) → ₹5,000 × 0.05 = ₹250 discount
- After discount: ₹5,000 - ₹250 = ₹4,750
- Metro surcharge: Not applicable (no "Metro" in address)

**Output**: **₹4,750** ✓

---

### Example 3: Auto Insurance - With Metro Surcharge
**Input**: Name: "John" (4 chars), Address: "321 Metro Boulevard", Type: "Auto"  
**Calculation**:
- Base Premium: ₹5,000
- Name discount: Not applicable (4 ≤ 10)
- Metro surcharge: Yes (address contains "Metro") → ₹5,000 × 0.10 = ₹500 surcharge
- After surcharge: ₹5,000 + ₹500 = ₹5,500

**Output**: **₹5,500** ✓

---

### Example 4: Auto Insurance - Both Modifiers
**Input**: Name: "Alexandra Thompson" (17 chars), Address: "321 Metro Boulevard", Type: "Auto"  
**Calculation**:
- Base Premium: ₹5,000
- Name discount: Yes (17 > 10) → ₹5,000 × 0.05 = ₹250 discount
- After discount: ₹5,000 - ₹250 = ₹4,750
- Metro surcharge: Yes (contains "Metro") → ₹4,750 × 0.10 = ₹475 surcharge
- After surcharge: ₹4,750 + ₹475 = ₹5,225

**Output**: **₹5,225** ✓

---

### Example 5: Edge Case - Name Exactly 10 Characters
**Input**: Name: "Robert Lee" (10 chars), Address: "555 Main St", Type: "Auto"  
**Calculation**:
- Base Premium: ₹5,000
- Name discount: Not applicable (10 is NOT > 10)
- Metro surcharge: Not applicable (no "Metro")

**Output**: **₹5,000** ✓ (Note: no discount because exactly 10, not greater than 10)

---

### Example 6: Edge Case - Case-Sensitive Metro Detection
**Input**: Name: "John" (4 chars), Address: "789 metro station", Type: "Auto"  
**Calculation**:
- Base Premium: ₹5,000
- Name discount: Not applicable (4 ≤ 10)
- Metro surcharge: Not applicable ("metro" lowercase doesn't match case-sensitive "Metro")

**Output**: **₹5,000** ✓ (Note: no surcharge because "metro" is lowercase)

---

### Example 7: Validation Error - Missing Name
**Input**: Name: "", Address: "123 Main St", Type: "Auto"  
**Output**: Validation Error: **"Customer name is required"** ✓

---

### Example 8: Validation Error - Invalid Insurance Type
**Input**: Name: "John", Address: "123 Main St", Type: "Medical"  
**Output**: Validation Error: **"Insurance type must be 'Auto'"** ✓

---
## Clarifications

### API Contract

Endpoint:
POST /api/v1/premium/calculate

Request:
- name
- address
- insuranceType

Response:
- premium

### Validation Rules

- name must not be empty or whitespace
- address must not be empty or whitespace
- name max length: 100
- address max length: 250
- insuranceType max length: 20

### Insurance Type Handling

Insurance type comparison is case-insensitive.

### Surcharge Rule

If address contains the word "Metro", a surcharge of ₹500 is applied once.

### Error Response Format

Errors should follow this structure:

{
"error": "VALIDATION_ERROR",
"message": "...",
"field": "..."
}

---

## Document Control

| Version | Date | Author | Changes |
|---------|------|--------|---------|
| 1.0 | 2026-03-09 | GitHub Copilot | Initial specification for Auto Insurance Premium Calculation feature (scope-limited to Auto type only) |

**Status**: Draft - Awaiting team review and approval before planning phase

**Next Steps**:
1. Team review of all 5 user stories and acceptance scenarios
2. Confirmation of no ambiguous requirements (max 3 clarifications per Constitution)
3. Sign-off by product owner and technical lead
4. Proceed to `/speckit.plan` phase for implementation planning

