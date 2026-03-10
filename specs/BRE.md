# Business Rule Extraction (BRE) Document
## Premium Calculator Legacy System Analysis

**Document Version:** 1.0  
**Analysis Date:** March 8, 2026  
**Source System:** Legacy ASP.NET MVC Premium Calculator  
**Target System:** Spring Boot API (Future Modernization)

---

## 1. Feature Overview

The Premium Calculator is a web-based insurance application that computes insurance premiums based on:
- **Insurance Type** (Auto, Medical, or House)
- **Customer Characteristics** (Name length, Address location)

The system applies base premiums and conditional business rules (discounts and surcharges) to generate the final premium amount. The application stores all submitted applications in memory for display.

**Key Attributes:**
- Single-page submission form
- Immediate premium calculation upon submission
- Application persistence within session lifetime
- Three insurance types with distinct pricing models

---

## 2. User Workflow

### Primary User Flow: Calculate and Submit Insurance Premium

1. **Access Application**
   - User navigates to the Insurance Application page (`/Insurance/Index`)
   - Page displays an empty form and list of previously submitted applications

2. **Enter Customer Information**
   - User enters **Customer Name** (text field)
   - User enters **Customer Address** (text field)
   - User selects **Insurance Type** from dropdown menu (Auto, Medical, or House)

3. **Submit Application**
   - User clicks "Submit" button
   - Form posts to `/Insurance/Submit` endpoint with POST method

4. **Validation & Calculation (Backend)**
   - System validates all three fields are provided
   - If validation fails: user is redirected to form page with error message
   - If validation passes: system calculates premium based on business rules
   - System creates application record with calculated premium

5. **View Results**
   - User is redirected to Insurance Application page
   - New application appears in the submitted applications table
   - Table displays: ID, Customer Name, Address, Insurance Type, Premium, Creation Date
   - User can submit additional applications by repeating steps 2-5

### Error Handling Path

If any required field is missing:
- Error message: "All fields are required."
- User is redirected to form (form data is lost)

If insurance type is invalid (edge case):
- Error message: "Invalid insurance type."
- User is redirected to form

---

## 3. Input Parameters

| Parameter | Field Name | Data Type | Required | Validation Rules | UI Component |
|-----------|-----------|-----------|----------|------------------|--------------|
| Customer Name | `customerName` | String | Yes | Non-empty, no length limit enforced at input | Text input field |
| Customer Address | `customerAddress` | String | Yes | Non-empty, no length limit enforced at input | Text input field |
| Insurance Type | `insuranceType` | String (Enum) | Yes | Must be one of: "Auto Insurance", "Medical Insurance", "House Insurance" | Dropdown select |

**Notes:**
- Frontend provides dropdown (no free-text entry for insurance type)
- Validation is server-side only (no client-side validation)
- All parameters are passed via form POST with `application/x-www-form-urlencoded` content type
- Parameter names are case-sensitive in the controller action

---

## 4. Business Rules

### 4.1 Base Premium by Insurance Type

The system assigns a base premium based on the selected insurance type before applying any modifiers.

| Insurance Type | Base Premium | Business Rationale |
|----------------|--------------|-------------------|
| Auto Insurance | ₹5,000 | Standard automotive coverage base rate |
| Medical Insurance | ₹7,000 | Higher base due to unpredictable medical costs |
| House Insurance | ₹10,000 | Highest base reflecting property value protection |

**Rule ID:** BR-001  
**Execution Order:** Step 1 (Applied first, before modifiers)  
**Implementation:** Direct assignment in if-else chain

---

### 4.2 Customer Name Length Discount

**Rule ID:** BR-002  
**Condition:** `customerName.Length > 10`  
**Action:** Apply 5% discount on the current premium  
**Formula:** `Premium = Premium - (Premium × 0.05)`  
**Business Rationale:** Names longer than 10 characters receive a premium discount (possibly loyalty or bulk-customer incentive)  
**Execution Order:** Step 2 (Applied after base premium, before location surcharge)  

**Examples:**
- Base premium: ₹5,000 | Name: "Christopher" (11 chars) → Discount applied: ₹5,000 - ₹250 = ₹4,750
- Base premium: ₹5,000 | Name: "John Smith" (10 chars, excluding space) → No discount (not > 10)
- Base premium: ₹5,000 | Name: "Robert James" (12 chars) → Discount applied: ₹5,000 - ₹250 = ₹4,750

---

### 4.3 Metro Location Surcharge

**Rule ID:** BR-003  
**Condition:** `customerAddress.Contains("Metro")`  
**Action:** Apply 10% surcharge on the current premium  
**Formula:** `Premium = Premium + (Premium × 0.10)`  
**Business Rationale:** Metropolitan locations incur higher premiums due to increased risk factors (traffic density, crime rates, etc.)  
**Execution Order:** Step 3 (Applied after name discount)  
**Case Sensitivity:** Case-sensitive string matching (only "Metro" with capital M matches)  

**Examples:**
- Current premium: ₹4,750 | Address: "123 Metro Center, City" → Surcharge applied: ₹4,750 + ₹475 = ₹5,225
- Current premium: ₹5,000 | Address: "123 metro center, city" (lowercase) → No surcharge
- Current premium: ₹5,000 | Address: "456 Metropolitan Avenue" → No surcharge (contains "Metropol" not "Metro" as substring)
- Current premium: ₹5,000 | Address: "Metro Station, Downtown" → Surcharge applied: ₹5,000 + ₹500 = ₹5,500

---

### 4.4 Rule Combination Logic

**Multiple Rules Can Apply:** Both BR-002 and BR-003 can apply to the same application.

**Execution Sequence:**
1. Assign base premium (BR-001)
2. Apply name discount if applicable (BR-002)
3. Apply metro surcharge if applicable (BR-003)

**Modifier Interaction:** Each rule applies to the already-modified premium from previous rules (compounding effect).

**Example Calculation Chain:**
```
Customer: "Christopher Washington" (21 chars)
Address: "456 Metro Street, Mumbai"
Type: "Auto Insurance"

Step 1: Base Premium = ₹5,000 (Auto Insurance)
Step 2: Name > 10? Yes (21 chars) → Premium = ₹5,000 - ₹250 = ₹4,750
Step 3: Address contains "Metro"? Yes → Premium = ₹4,750 + ₹475 = ₹5,225

Final Premium: ₹5,225
```

---

## 5. Premium Calculation Logic

### 5.1 Calculation Algorithm

```plaintext
FUNCTION CalculatePremium(insuranceType, customerName, customerAddress)
    
    // Step 1: Determine Base Premium
    IF insuranceType == "Auto Insurance" THEN
        basePremium = 5000
    ELSE IF insuranceType == "Medical Insurance" THEN
        basePremium = 7000
    ELSE IF insuranceType == "House Insurance" THEN
        basePremium = 10000
    ELSE
        RAISE ERROR "Invalid insurance type"
    END IF
    
    currentPremium = basePremium
    
    // Step 2: Apply Name Length Discount
    IF LENGTH(customerName) > 10 THEN
        discount = currentPremium * 0.05
        currentPremium = currentPremium - discount
    END IF
    
    // Step 3: Apply Metro Location Surcharge
    IF customerAddress CONTAINS "Metro" THEN
        surcharge = currentPremium * 0.10
        currentPremium = currentPremium + surcharge
    END IF
    
    RETURN currentPremium
    
END FUNCTION
```

### 5.2 Mathematical Formulas

**Name Discount Formula:**
```
DiscountedPremium = BasePremium × (1 - 0.05)
                  = BasePremium × 0.95
```

**Metro Surcharge Formula:**
```
SurchargedPremium = PreviousPremium × (1 + 0.10)
                  = PreviousPremium × 1.10
```

**Combined Formula (when both apply):**
```
FinalPremium = BasePremium × 0.95 × 1.10
             = BasePremium × 1.045
```

### 5.3 Premium Range by Type

| Insurance Type | Min Premium | Max Premium | Notes |
|---|---|---|---|
| Auto | ₹4,750 | ₹5,225 | Base ₹5,000: -5% to +10.5% |
| Medical | ₹6,650 | ₹7,315 | Base ₹7,000: -5% to +10.5% |
| House | ₹9,500 | ₹10,450 | Base ₹10,000: -5% to +10.5% |

---

## 6. Data Flow Architecture

### 6.1 Request Flow Diagram

```
┌─────────────────┐
│   User Browser  │
└────────┬────────┘
         │ 1. GET /Insurance/Index
         ▼
┌─────────────────────────────────┐
│  InsuranceController.Index()    │
│  - Returns view with list       │
│  - Populates InsuranceTypes     │
└────────┬────────────────────────┘
         │ 2. Renders Index.cshtml
         ▼
┌─────────────────────────────────┐
│   Views/Insurance/Index.cshtml  │
│  - Form with 3 input fields     │
│  - Displays submitted apps      │
└─────────────────────────────────┘
         │ 3. User fills form & clicks Submit
         │    POST /Insurance/Submit
         ▼
┌──────────────────────────────────┐
│ InsuranceController.Submit()     │
│  - Validates inputs             │
│  - Calculates premium (BR-001-3)│
│  - Creates InsuranceApplication │
│  - Stores in _applications list │
└────────┬─────────────────────────┘
         │ 4. Redirect to Index
         ▼
┌──────────────────────────────────┐
│ InsuranceController.Index()      │
│  - Returns updated list          │
└────────┬─────────────────────────┘
         │ 5. Renders updated view
         ▼
┌─────────────────┐
│   User Browser  │
│ (sees new app)  │
└─────────────────┘
```

### 6.2 Data Structure Flow

```
HTML Form Input
    │
    ├─ customerName: string
    ├─ customerAddress: string
    └─ insuranceType: string
    
    │ (HTTP POST)
    ▼
    
InsuranceController.Submit(string, string, string)
    │
    ├─ [Validation Layer]
    │   └─ Check: All fields non-empty
    │
    ├─ [Business Logic Layer]
    │   ├─ Base Premium Assignment (BR-001)
    │   ├─ Name Discount Application (BR-002)
    │   └─ Metro Surcharge Application (BR-003)
    │
    ├─ [Model Creation]
    │   └─ new InsuranceApplication {
    │       Id: int,
    │       CustomerName: string,
    │       CustomerAddress: string,
    │       InsuranceType: string,
    │       Premium: decimal,
    │       CreatedDate: DateTime
    │     }
    │
    └─ [Storage Layer]
        └─ _applications.Add(application)
        └─ Return RedirectToAction("Index")
        
Index() retrieves _applications and passes to view
    │
    ▼
View iterates InsuranceApplication models
    │
    └─ Renders HTML table with all applications
```

### 6.3 Data Persistence Model

**Current Implementation:**
- In-memory static list: `static List<InsuranceApplication> _applications`
- Thread-unsafe storage (no locking mechanism)
- Data persists only during application lifetime
- Data is lost when application restarts or recycles

**Limitations:**
- Single-instance only (not suitable for scaled deployment)
- No database backing
- No user session isolation
- All users see all applications

---

## 7. Key Entities

### 7.1 InsuranceApplication Model

**Entity Name:** InsuranceApplication  
**Storage Location:** Models/InsuranceApplication.cs  
**Primary Key:** Id (integer, auto-increment via _idCounter)

| Property | Type | Nullable | Notes |
|----------|------|----------|-------|
| Id | int | No | Auto-generated, starts at 1, increments per submission |
| CustomerName | string | No (validated) | User-provided, no length constraint |
| CustomerAddress | string | No (validated) | User-provided, contains location data for surcharge logic |
| InsuranceType | string | No (validated) | One of three values: "Auto Insurance", "Medical Insurance", "House Insurance" |
| Premium | decimal | No | Calculated value, result of business rules BR-001 through BR-003 |
| CreatedDate | DateTime | No | System timestamp, set to DateTime.Now at submission time |

**Relationships:** None (standalone entity)

---

## 8. Identified Dependencies & Constraints

### 8.1 Technical Dependencies

| Dependency | Version | Usage | Criticality |
|-----------|---------|-------|-------------|
| ASP.NET MVC | (unspecified) | Web framework for controller/view pattern | Critical |
| .NET Framework | (unspecified) | Runtime and base libraries (System, System.Web.Mvc) | Critical |
| Linq | (unspecified) | List operations (implicitly used) | Medium |

### 8.2 Business Logic Constraints

| Constraint | Impact | Notes |
|-----------|--------|-------|
| Base premiums are fixed values | Premium calculation must use ₹5000/7000/10000 | Hard-coded, no configuration available |
| Discount rate is fixed at 5% | Name length discount cannot be parameterized | Hard-coded in BR-002 |
| Surcharge rate is fixed at 10% | Metro location surcharge cannot be parameterized | Hard-coded in BR-003 |
| Name length threshold is 10 characters | Discount boundary is fixed | Hard-coded, no flexibility |
| Metro location is exact substring match | Location matching is case-sensitive | Hard-coded, no fuzzy matching |
| Insurance types are fixed set | Only 3 types supported; no extensibility | Hard-coded in controller and view |

### 8.3 System Constraints & Risks

| Risk | Severity | Description |
|------|----------|-------------|
| **Data Loss on Restart** | High | In-memory storage with no persistence layer means all data is lost when application restarts |
| **Thread Safety** | High | Static list with no synchronization mechanisms; concurrent requests may cause data corruption |
| **No Authentication** | High | Any user can view all submitted applications; no user isolation or access control |
| **Limited Scalability** | High | In-memory storage unsuitable for production or multi-instance deployment |
| **No Audit Trail** | Medium | No logging of calculation steps or rule application for debugging/compliance |
| **Hardcoded Business Rules** | Medium | Rules embedded in code; changing rules requires code changes and redeployment |
| **Input Validation Gaps** | Medium | No validation of name/address length; no regex validation for address format |
| **Silent Failures** | Low | Empty form redirects without clear error messaging; user may not understand what went wrong |

---

## 9. Calculation Examples & Test Cases

### Example 1: Auto Insurance - No Modifiers

**Input:**
- Customer Name: "John"
- Customer Address: "123 Elm Street"
- Insurance Type: "Auto Insurance"

**Calculation:**
1. Base Premium (Auto) = ₹5,000
2. Name Length = 4 chars → Not > 10 → No discount
3. Address contains "Metro"? No → No surcharge

**Output:** Premium = **₹5,000**

---

### Example 2: Medical Insurance - With Name Discount

**Input:**
- Customer Name: "Christopher"
- Customer Address: "456 Oak Avenue"
- Insurance Type: "Medical Insurance"

**Calculation:**
1. Base Premium (Medical) = ₹7,000
2. Name Length = 11 chars → > 10 → Apply 5% discount
   - Discount amount = ₹7,000 × 0.05 = ₹350
   - Premium after discount = ₹7,000 - ₹350 = ₹6,650
3. Address contains "Metro"? No → No surcharge

**Output:** Premium = **₹6,650**

---

### Example 3: House Insurance - With Metro Surcharge

**Input:**
- Customer Name: "Alex"
- Customer Address: "789 Metro Center, Mumbai"
- Insurance Type: "House Insurance"

**Calculation:**
1. Base Premium (House) = ₹10,000
2. Name Length = 4 chars → Not > 10 → No discount
3. Address contains "Metro"? Yes → Apply 10% surcharge
   - Surcharge amount = ₹10,000 × 0.10 = ₹1,000
   - Premium after surcharge = ₹10,000 + ₹1,000 = ₹11,000

**Output:** Premium = **₹11,000**

---

### Example 4: Auto Insurance - With Both Modifiers

**Input:**
- Customer Name: "Alexandra Thompson"
- Customer Address: "321 Metro Boulevard, Downtown"
- Insurance Type: "Auto Insurance"

**Calculation:**
1. Base Premium (Auto) = ₹5,000
2. Name Length = 17 chars → > 10 → Apply 5% discount
   - Discount amount = ₹5,000 × 0.05 = ₹250
   - Premium after discount = ₹5,000 - ₹250 = ₹4,750
3. Address contains "Metro"? Yes → Apply 10% surcharge
   - Surcharge amount = ₹4,750 × 0.10 = ₹475
   - Premium after surcharge = ₹4,750 + ₹475 = ₹5,225

**Output:** Premium = **₹5,225**

---

### Example 5: Edge Case - Exact Name Length of 10

**Input:**
- Customer Name: "Robert Lee" (exactly 10 characters, excluding space)
- Customer Address: "555 Main St"
- Insurance Type: "Medical Insurance"

**Calculation:**
1. Base Premium (Medical) = ₹7,000
2. Name Length = 10 chars → Not > 10 (condition is strictly >) → No discount
3. Address contains "Metro"? No → No surcharge

**Output:** Premium = **₹7,000**

---

## 10. Assumptions & Design Decisions

| Assumption | Rationale | Impact |
|-----------|-----------|--------|
| Premium amounts are in Indian Rupees (₹) | Legacy system appears to use currency symbol and rates consistent with INR | Price display and calculations assume INR denomination |
| Discount is calculated on base premium first, then surcharge applies | Order of operations follows code sequence: discount then surcharge | Modifiers compound correctly |
| Name length includes all characters except spaces (standard string.Length behavior in C#) | C# string.Length counts Unicode characters | Character boundary at exactly 10 chars (> 10 means 11+) |
| "Metro" substring match is case-sensitive | C#'s string.Contains() is case-sensitive by default | Address must contain capital "M" for surcharge to apply |
| Premium is calculated in decimal with no rounding | Money operations use C# decimal type (128-bit precision) | No precision loss or rounding errors expected |
| One application per form submission | Single submit action processes one application | Batch submissions not supported |
| Invalid insurance type check is defensive | System validates against only three known types | Prevents erroneous premium calculations |
| All users are treated equally | No role-based access control or user differentiation | All users see all applications |

---

## 11. Comparison to Business Requirements

**System Capabilities:**
- ✅ Calculates premiums based on insurance type
- ✅ Applies discounts based on customer characteristics
- ✅ Applies surcharges based on location
- ✅ Displays calculation results
- ✅ Maintains audit trail of submissions

**System Limitations:**
- ❌ No user authentication or authorization
- ❌ No data persistence across application restarts
- ❌ No configuration management for business rules
- ❌ No detailed calculation breakdown for users
- ❌ No ability to modify or cancel applications

---

## 12. Modernization Readiness Assessment

### For Spring Boot API Migration:

**Extracted Business Rules (Ready for Implementation):**
- BR-001: Base Premium Assignment ✅
- BR-002: Name Length Discount (5%, threshold > 10) ✅
- BR-003: Metro Location Surcharge (10%, case-sensitive) ✅

**Required Enhancements:**
1. Database persistence (replace in-memory storage)
2. Authentication & Authorization layer
3. Input validation framework
4. Business rule engine abstraction
5. API request/response models
6. Error handling and logging
7. Unit tests for calculation logic
8. Configuration management for rates and thresholds

**Critical Findings for Migration:**
- Business rules are straightforward and clearly implemented
- No complex state management or workflows
- Suitable for RESTful API exposure
- Recommend separating business logic into service layer (separate from API layer)

---

## Document Summary

This BRE document comprehensively captures the legacy Premium Calculator's business logic, enabling a modernized Spring Boot API implementation that preserves all existing rules and behaviors while improving architecture, scalability, and maintainability.

**Key Deliverables:**
1. ✅ User workflow documented
2. ✅ Input parameters and validation rules identified
3. ✅ All business rules (BR-001, BR-002, BR-003) explicitly documented
4. ✅ Premium calculation logic with examples
5. ✅ Data flow architecture described
6. ✅ Key entities and relationships identified
7. ✅ Dependencies and constraints catalogued
8. ✅ Test cases provided for validation

