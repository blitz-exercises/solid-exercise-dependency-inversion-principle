# SOLID Principles Exercise Repository

This repository contains exercises for learning and practicing SOLID design principles in Java.

## What is the Dependency Inversion Principle (DIP)?

The **Dependency Inversion Principle** states:

> **High-level modules should not depend on low-level modules. Both should depend on abstractions.**

Additionally:

> **Abstractions should not depend on details. Details should depend on abstractions.**

### Key Concepts:

- **High-level modules** contain the core business logic of an application
- **Low-level modules** contain implementation details (e.g., database access, file I/O, external services)
- **Abstractions** are interfaces or abstract classes that define contracts
- DIP requires that high-level modules depend on abstractions, not concrete implementations

### Benefits of Following DIP:

1. **Flexibility**: Easy to swap implementations without changing high-level code
2. **Testability**: Can inject mocks or test doubles for dependencies
3. **Maintainability**: Changes to low-level modules don't affect high-level modules
4. **Extensibility**: Adding new implementations is straightforward
5. **Decoupling**: Reduces tight coupling between modules

### Violations of DIP:

- High-level classes directly instantiating low-level classes
- High-level classes depending on concrete classes instead of interfaces
- Difficult to test because dependencies are hard-coded
- Adding new features requires modifying existing code

## Exercises

### [Payment Processor Exercise](src/main/java/nl/blitz/payment/dependency-inversion-principle-exercise.md)

Learn how to apply the Dependency Inversion Principle by refactoring a payment processing system that directly depends on concrete payment gateway implementations.

**Learning Objectives:**
- Understand the pain of violating DIP (hard to extend)
- Extract abstractions (interfaces) from concrete implementations
- Apply dependency injection to invert dependencies
- Experience the benefits of following DIP (easy to extend)

## Project Structure

```
├── README.md                                    # This file
├── pom.xml                                      # Maven configuration
├── dependency-inversion-principle-exercise.md  # Exercise instructions
└── src/
    ├── main/
    │   └── java/
    │       └── nl/
    │           └── blitz/
    │               └── payment/
    │                   ├── PaymentProcessorService.java    # Interface (UNTOUCHED)
    │                   ├── PaymentProcessor.java           # Violates DIP (refactor this)
    │                   ├── PayPalGateway.java             # Concrete implementation
    │                   ├── StripeGateway.java              # Concrete implementation
    │                   ├── Payment.java                    # Data class
    │                   ├── PaymentResult.java             # Data class
    │                   └── User.java                      # Data class
    └── test/
        └── java/
            └── nl/
                └── blitz/
                    └── payment/
                        └── PaymentProcessorIntegrationTest.java  # Tests (UNTOUCHED)
```

## How to Run Tests

Run all tests:
```bash
mvn test
```

Run tests for a specific exercise:
```bash
mvn test -Dtest=PaymentProcessorIntegrationTest
```

## Getting Started

1. Clone this repository
2. Navigate to the exercise you want to work on
3. Read the exercise-specific documentation (e.g., `dependency-inversion-principle-exercise.md`)
4. Run the tests to see the current state: `mvn test`
5. Follow the exercise instructions to refactor the code
6. Run tests again to verify your refactoring maintains functionality

## Requirements

- Java 11 or higher
- Maven 3.6 or higher



