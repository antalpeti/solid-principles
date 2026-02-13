# SOLID Principles Demonstration

A comprehensive project demonstrating the five SOLID principles of object-oriented design through practical Java examples.

## Table of Contents
- [What are SOLID Principles?](#what-are-solid-principles)
- [Prerequisites](#prerequisites)
- [Running the Project](#running-the-project)
- [The Five SOLID Principles](#the-five-solid-principles)
  - [1. Single Responsibility Principle (SRP)](#1-single-responsibility-principle-srp)
  - [2. Open/Closed Principle (OCP)](#2-openclosed-principle-ocp)
  - [3. Liskov Substitution Principle (LSP)](#3-liskov-substitution-principle-lsp)
  - [4. Interface Segregation Principle (ISP)](#4-interface-segregation-principle-isp)
  - [5. Dependency Inversion Principle (DIP)](#5-dependency-inversion-principle-dip)
- [Project Structure](#project-structure)
- [Benefits of SOLID Principles](#benefits-of-solid-principles)

## What are SOLID Principles?

SOLID is an acronym for five design principles intended to make software designs more understandable, flexible, and maintainable. These principles were introduced by Robert C. Martin (Uncle Bob) and are fundamental to object-oriented programming.

## Prerequisites

- Java 11 or higher
- Maven 3.6 or higher

## Running the Project

```bash
# Compile the project
mvn clean compile

# Run the demonstration
mvn exec:java -Dexec.mainClass="com.solid.SolidPrinciplesDemo"
```

## The Five SOLID Principles

### 1. Single Responsibility Principle (SRP)

**Definition:** A class should have only ONE reason to change. Each class should have only one responsibility or job.

**Why it matters:**
- Makes code easier to understand and maintain
- Reduces the impact of changes
- Improves code reusability
- Makes testing easier

**Example in this project:**

❌ **Bad Example** (`com.solid.srp.bad.Employee`):
```java
public class Employee {
    // Handles employee data
    // Calculates salary
    // Saves to database
    // Generates reports
    // Too many responsibilities!
}
```

✅ **Good Example** (`com.solid.srp.good`):
```java
public class Employee { /* Only manages employee data */ }
public class SalaryCalculator { /* Only calculates salaries */ }
public class EmployeeRepository { /* Only handles database operations */ }
public class EmployeeReportGenerator { /* Only generates reports */ }
```

**Key Takeaway:** Each class has a single, well-defined responsibility, making the code modular and easier to maintain.

---

### 2. Open/Closed Principle (OCP)

**Definition:** Software entities (classes, modules, functions) should be OPEN for extension but CLOSED for modification.

**Why it matters:**
- Prevents breaking existing code when adding new features
- Promotes code stability
- Encourages abstraction and polymorphism
- Reduces risk in production systems

**Example in this project:**

❌ **Bad Example** (`com.solid.ocp.bad.AreaCalculator`):
```java
public double calculateArea(Object shape) {
    if (shape instanceof Circle) { ... }
    else if (shape instanceof Rectangle) { ... }
    // Need to modify this method to add new shapes!
}
```

✅ **Good Example** (`com.solid.ocp.good`):
```java
public interface Shape {
    double calculateArea();
}

// Add new shapes without modifying existing code
public class Circle implements Shape { ... }
public class Rectangle implements Shape { ... }
public class Triangle implements Shape { ... }
```

**Key Takeaway:** Use abstraction (interfaces/abstract classes) to allow new functionality without modifying existing code.

---

### 3. Liskov Substitution Principle (LSP)

**Definition:** Objects of a superclass should be replaceable with objects of a subclass without breaking the application.

**Why it matters:**
- Ensures correct inheritance hierarchies
- Prevents subtle bugs from improper substitution
- Maintains behavioral compatibility
- Enables true polymorphism

**Example in this project:**

❌ **Bad Example** (`com.solid.lsp.bad`):
```java
public class Rectangle {
    void setWidth(int width) { this.width = width; }
    void setHeight(int height) { this.height = height; }
}

public class Square extends Rectangle {
    void setWidth(int width) { 
        this.width = width; 
        this.height = width; // Changes behavior!
    }
    // Violates LSP - Square can't properly substitute Rectangle
}
```

✅ **Good Example** (`com.solid.lsp.good`):
```java
public interface Shape {
    int getArea();
}

public class Rectangle implements Shape { ... }
public class Square implements Shape { ... }
// Both implement Shape contract properly
```

**Key Takeaway:** Inheritance should not change the expected behavior. If substitution breaks behavior, use composition or separate hierarchies instead.

---

### 4. Interface Segregation Principle (ISP)

**Definition:** No client should be forced to depend on methods it does not use. Split large interfaces into smaller, more specific ones.

**Why it matters:**
- Prevents "fat" interfaces with unnecessary methods
- Improves code clarity and modularity
- Reduces coupling between classes
- Makes systems more flexible

**Example in this project:**

❌ **Bad Example** (`com.solid.isp.bad.Worker`):
```java
public interface Worker {
    void work();
    void eat();
    void sleep();
}

public class RobotWorker implements Worker {
    void work() { ... }
    void eat() { throw new UnsupportedOperationException(); }
    void sleep() { throw new UnsupportedOperationException(); }
    // Robot forced to implement methods it doesn't need!
}
```

✅ **Good Example** (`com.solid.isp.good`):
```java
public interface Workable { void work(); }
public interface Eatable { void eat(); }
public interface Sleepable { void sleep(); }

public class HumanWorker implements Workable, Eatable, Sleepable { ... }
public class RobotWorker implements Workable { ... } // Only what it needs!
```

**Key Takeaway:** Design small, focused interfaces so clients only depend on methods they actually use.

---

### 5. Dependency Inversion Principle (DIP)

**Definition:** High-level modules should not depend on low-level modules. Both should depend on abstractions. Abstractions should not depend on details; details should depend on abstractions.

**Why it matters:**
- Reduces coupling between components
- Makes code more flexible and testable
- Enables easy swapping of implementations
- Facilitates dependency injection

**Example in this project:**

❌ **Bad Example** (`com.solid.dip.bad`):
```java
public class PasswordReminder {
    private MySQLConnection dbConnection; // Tightly coupled!
    
    public PasswordReminder() {
        this.dbConnection = new MySQLConnection();
    }
    // Can't easily switch to PostgreSQL or MongoDB
}
```

✅ **Good Example** (`com.solid.dip.good`):
```java
public interface DatabaseConnection { ... }

public class PasswordReminder {
    private DatabaseConnection dbConnection; // Depends on abstraction!
    
    public PasswordReminder(DatabaseConnection dbConnection) {
        this.dbConnection = dbConnection;
    }
    // Can use MySQLConnection, PostgreSQLConnection, or any implementation!
}
```

**Key Takeaway:** Depend on abstractions (interfaces) rather than concrete implementations. Use dependency injection to provide implementations.

---

## Project Structure

```
solid-principles/
├── src/main/java/com/solid/
│   ├── SolidPrinciplesDemo.java    # Main demonstration class
│   ├── srp/                         # Single Responsibility Principle
│   │   ├── bad/                     # Violation example
│   │   └── good/                    # Correct implementation
│   ├── ocp/                         # Open/Closed Principle
│   │   ├── bad/                     # Violation example
│   │   └── good/                    # Correct implementation
│   ├── lsp/                         # Liskov Substitution Principle
│   │   ├── bad/                     # Violation example
│   │   └── good/                    # Correct implementation
│   ├── isp/                         # Interface Segregation Principle
│   │   ├── bad/                     # Violation example
│   │   └── good/                    # Correct implementation
│   └── dip/                         # Dependency Inversion Principle
│       ├── bad/                     # Violation example
│       └── good/                    # Correct implementation
├── pom.xml
└── README.md
```

## Benefits of SOLID Principles

When properly applied, SOLID principles provide numerous benefits:

1. **Maintainability:** Code is easier to understand and modify
2. **Testability:** Smaller, focused classes are easier to test
3. **Flexibility:** Systems can adapt to changing requirements
4. **Reusability:** Well-designed components can be reused across projects
5. **Scalability:** Systems can grow without becoming unwieldy
6. **Reduced Bugs:** Clear responsibilities and contracts reduce errors
7. **Better Collaboration:** Teams can work on different components independently

## Learning Resources

- [Clean Code by Robert C. Martin](https://www.amazon.com/Clean-Code-Handbook-Software-Craftsmanship/dp/0132350882)
- [Agile Software Development, Principles, Patterns, and Practices](https://www.amazon.com/Software-Development-Principles-Patterns-Practices/dp/0135974445)

## License

This project is created for educational purposes to demonstrate SOLID principles.

---

**Remember:** SOLID principles are guidelines, not rigid rules. Apply them thoughtfully based on your specific context and requirements.