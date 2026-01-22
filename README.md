# Electronics Store Management System - Software Testing Project

## 1. Project Overview
This repository contains the **Electronics Store Management System**, a Java-based application designed to demonstrate advanced software testing methodologies. The project implements critical business modules—User Management, Inventory, and Billing—and subjects them to a rigorous testing lifecycle including Static Analysis, Unit Testing, and Integration Testing.

## 2. Testing Strategy (Key Highlights)
This project focuses on applying theoretical testing concepts to practical code scenarios.

### Phase 1: Static Testing & Code Reviews
- **Static Analysis**: Applied **SpotBugs** and manual review to identify and fix concurrency issues (added `volatile`), security risks (`SecureRandom`), and data integrity gaps (implemented `equals()`/`hashCode()` for HashMap keys).
- **Refactoring**: Improved code testability by refactoring constructors and adding input validation guard clauses.

### Phase 2: Unit Testing (Logic & Coverage)
We utilized **JUnit 4** to apply specific testing techniques to core components:
- **`AuthenticationService`**: Tested using **Decision Tables** to enforce complex password policies.
- **`ValidationUtil`**: Validated using **Boundary Value Analysis (BVT)** and **Equivalence Class Partitioning** for user inputs (usernames, prices).
- **`Item` (Inventory)**: Verified using **MC/DC (Modified Condition/Decision Coverage)** to ensure robust stock logic.
- **`Bill` (Transactions)**: Tested for correct state transitions and financial calculations.

### Phase 3: Integration & System Testing
- **Integration Tests**: verified the interaction between Controllers (`BillController`, `UserController`) and the underlying Models/Persistence layer.
- **System Tests**: Validated end-to-end user workflows, such as the complete billing cycle (Login -> Add Items -> Finalize Bill).

## 3. Project Structure
*   **Source Code**: `src/main/java/com/store`
    *   `model`: Core business entities (`User`, `Item`, `Bill`).
    *   `controller`: Business logic and data coordination.
    *   `util`: Helper classes for Validation and Security.
    *   `view`: JavaFX UI components.
*   **Test Code**: `src/test/java/com/store`
    *   Unit Tests: `ValidationUtilTest`, `ItemTest`, `BillTest`, `UserTest`.
    *   Integration Tests: `IntegrationTest.java`, `BillControllerTest`.

## 4. How to Run the Tests
To verify the test suite:
1.  Open the project in **Eclipse** or **IntelliJ IDEA**.
2.  Navigate to the `src/test/java` folder.
3.  Right-click on the `com.store` package.
4.  Select **Run As > JUnit Test**.
5.  **Expected Result**: All tests should pass (Green Bar).

---
**Course**: SWE 303 - Software Testing
**Team**: Durim Ceka, Endi Cikalleshi, Endri Dika, Dionis Beçi
