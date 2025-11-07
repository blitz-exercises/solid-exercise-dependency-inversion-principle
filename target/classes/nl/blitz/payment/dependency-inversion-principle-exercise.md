# Dependency Inversion Principle Exercise

## Overview

This exercise demonstrates the **Dependency Inversion Principle (DIP)** through a payment processing system. You'll experience the pain of violating DIP, refactor to follow the principle, and then experience how much easier it becomes to extend the system.

## The Problem

The `PaymentProcessor` class violates the Dependency Inversion Principle by directly depending on concrete payment gateway implementations (`PayPalGateway` and `StripeGateway`). This creates several problems:

1. **Tight Coupling**: The high-level `PaymentProcessor` is tightly coupled to low-level gateway implementations
2. **Hard to Extend**: Adding a new payment gateway requires modifying the `PaymentProcessor` class
3. **Hard to Test**: Cannot easily inject mock implementations for testing
4. **Violates DIP**: High-level module depends on low-level modules instead of abstractions

### Current Violations:

- `PaymentProcessor` directly instantiates `new PayPalGateway()` and `new StripeGateway()`
- No abstraction layer between high-level and low-level modules
- Adding a new gateway (like Google Pay) requires modifying `PaymentProcessor`

## Why This Is a Problem

### Maintenance Issues:
- Every time you need to add a new payment gateway, you must modify the core `PaymentProcessor` class
- Changes to gateway implementations could break the payment processor
- Violates the Open/Closed Principle (open for extension, closed for modification)

### Testing Issues:
- Cannot inject test doubles (mocks) for payment gateways
- Must use real gateway implementations in tests
- Difficult to test error scenarios and edge cases

### Extensibility Issues:
- Adding new payment gateways is painful and error-prone
- Risk of breaking existing functionality when adding new features
- No way to swap implementations at runtime or configuration time

## Your Task

This exercise is divided into **three stages**:

### Stage 1: Experience the Pain 🎯

**Task**: Add support for **Google Pay** payment gateway using the current design.

1. Create a new `GooglePayGateway.java` class similar to `PayPalGateway` and `StripeGateway`
2. Modify `PaymentProcessor.java` to add Google Pay as a payment option
3. Notice how you must modify the `PaymentProcessor` class to add this new feature

**What you'll experience:**
- You need to modify the `PaymentProcessor` class (violates Open/Closed Principle)
- You must add new `if` statements or `switch` cases
- Risk of breaking existing functionality
- The code becomes more complex and harder to maintain

### Stage 2: Refactor to Follow DIP 🔧

**Task**: Refactor the code to follow the Dependency Inversion Principle.

1. **Extract an abstraction**: Create a `PaymentGateway` interface
   - The interface should define the contract for payment operations
   - Methods should include: `processPayment()` and `refundPayment()`

2. **Update concrete implementations**: Make `PayPalGateway` and `StripeGateway` implement `PaymentGateway`
   - Ensure `GooglePayGateway` also implements the interface

3. **Refactor PaymentProcessor**: Invert the dependencies
   - Remove direct instantiation of gateway classes
   - Accept `PaymentGateway` implementations via constructor injection
   - Use dependency injection to receive the appropriate gateway

4. **Update the design**: Consider how to handle multiple gateways
   - Option A: Inject a single gateway instance
   - Option B: Inject a collection/registry of gateways
   - Option C: Use a factory pattern
   - Choose the approach that best fits the `PaymentProcessorService` contract

**Key changes:**
- `PaymentProcessor` should depend on `PaymentGateway` interface, not concrete classes
- Dependencies should be injected, not created internally
- High-level module (`PaymentProcessor`) depends on abstraction (`PaymentGateway`)

### Stage 3: Experience the Benefits ✨

**Task**: Add support for **ApplePay** payment gateway.

1. Create a new `ApplePayGateway.java` class that implements `PaymentGateway`
2. Integrate it into the system

**What you'll experience:**
- No need to modify `PaymentProcessor` class
- Just create the new class and inject it
- Clean, simple, and maintainable
- This is the power of following DIP!

## What Must Remain Unchanged

⚠️ **IMPORTANT**: The following files define the public API contract and must **NOT** be modified:

1. **`PaymentProcessorService.java`** - The service interface defining the public API
   - All methods in this interface must be maintained
   - Method signatures cannot change
   - This is the contract that must be preserved

2. **`PaymentProcessorIntegrationTest.java`** - Integration tests
   - These tests verify the complete functionality
   - They ensure the contract is maintained after refactoring
   - Do not modify these tests

3. **Data Classes** - Simple POJOs that remain unchanged:
   - `Payment.java`
   - `PaymentResult.java`
   - `User.java`

**You CAN modify:**
- `PaymentProcessor.java` - This is what you'll refactor
- Gateway classes - You can refactor them to implement the new interface
- You can create new classes (interfaces, implementations) as needed

## Expected Structure After Refactoring

```
src/main/java/com/example/payment/
├── PaymentProcessorService.java      # Interface (UNTOUCHED)
├── PaymentProcessor.java             # Refactored - depends on PaymentGateway interface
├── PaymentGateway.java               # NEW - Abstraction (interface)
├── PayPalGateway.java                # Implements PaymentGateway
├── StripeGateway.java                # Implements PaymentGateway
├── GooglePayGateway.java              # NEW - Implements PaymentGateway (Stage 1)
├── ApplePayGateway.java              # NEW - Implements PaymentGateway (Stage 3)
├── Payment.java                      # Data class (UNTOUCHED)
├── PaymentResult.java                # Data class (UNTOUCHED)
└── User.java                         # Data class (UNTOUCHED)
```

## Success Criteria

✅ **Stage 1 Complete:**
- Google Pay gateway added and working
- Tests pass
- You've experienced the pain of modifying core classes

✅ **Stage 2 Complete:**
- `PaymentGateway` interface created
- All gateways implement the interface
- `PaymentProcessor` uses dependency injection
- No direct instantiation of concrete gateway classes in `PaymentProcessor`
- All tests pass
- `PaymentProcessor` depends on `PaymentGateway` abstraction

✅ **Stage 3 Complete:**
- ApplePay gateway added without modifying `PaymentProcessor`
- All tests pass
- You've experienced the benefits of following DIP

## Evaluation

### Before Refactoring (Stage 1):
- ❌ `PaymentProcessor` directly creates `new PayPalGateway()` and `new StripeGateway()`
- ❌ Adding Google Pay requires modifying `PaymentProcessor`
- ❌ Tight coupling between high-level and low-level modules
- ❌ Hard to test (cannot inject mocks)

### After Refactoring (Stage 2 & 3):
- ✅ `PaymentProcessor` depends on `PaymentGateway` interface
- ✅ Gateways are injected via constructor
- ✅ Adding ApplePay requires only creating a new class
- ✅ Loose coupling through abstraction
- ✅ Easy to test (can inject mocks)

## Benefits of Following DIP

1. **Flexibility**: Can swap payment gateways without changing `PaymentProcessor`
2. **Testability**: Can inject mock gateways for unit testing
3. **Extensibility**: Adding new gateways is simple and doesn't require modifying existing code
4. **Maintainability**: Changes to gateway implementations don't affect `PaymentProcessor`
5. **Configuration**: Can configure which gateway to use at runtime
6. **SOLID Compliance**: Works together with other SOLID principles (especially OCP)

## Getting Started

1. **Read the code**: Start by examining `PaymentProcessor.java` and the gateway classes
2. **Run the tests**: `mvn test` to see the current state
3. **Stage 1**: Add Google Pay gateway using the current design (experience the pain)
4. **Stage 2**: Refactor to follow DIP (extract interface, inject dependencies)
5. **Stage 3**: Add ApplePay gateway (experience the benefits)
6. **Verify**: Run tests after each stage to ensure everything works

## Running Tests

```bash
# Run all tests
mvn test

# Run specific test class
mvn test -Dtest=PaymentProcessorIntegrationTest
```

## Notes

- Focus on the dependency inversion: high-level modules should depend on abstractions
- Consider how the `PaymentProcessorService` contract affects your design choices
- Think about how to handle the selection of which gateway to use
- The tests should guide you - they define what behavior must be preserved

## Hints

- Start by identifying what the abstraction should look like (what methods do all gateways share?)
- Consider constructor injection as the mechanism for dependency injection
- Think about how `PaymentProcessor` selects which gateway to use - this might require a parameter or configuration
- Remember: the goal is to make `PaymentProcessor` depend on `PaymentGateway` interface, not concrete classes



