package com.solid;

import com.solid.srp.good.*;
import com.solid.ocp.good.*;
import com.solid.lsp.bad.LspViolationDemo;
import com.solid.isp.good.*;
import com.solid.dip.good.*;

/**
 * Main class to demonstrate all SOLID principles with examples
 */
public class SolidPrinciplesDemo {

    public static void main(String[] args) {
        System.out.println("==================================================");
        System.out.println("         SOLID PRINCIPLES DEMONSTRATION");
        System.out.println("==================================================\n");

        demonstrateSRP();
        demonstrateOCP();
        demonstrateLSP();
        demonstrateISP();
        demonstrateDIP();

        System.out.println("\n==================================================");
        System.out.println("       All SOLID Principles Demonstrated!");
        System.out.println("==================================================");
    }

    private static void demonstrateSRP() {
        System.out.println("1. SINGLE RESPONSIBILITY PRINCIPLE (SRP)");
        System.out.println("--------------------------------------------------");
        System.out.println("Definition: A class should have only ONE reason to change.");
        System.out.println("Each class should have only one responsibility.\n");

        // Good example
        Employee employee = new Employee("John Doe", "Developer", 80000);
        SalaryCalculator calculator = new SalaryCalculator();
        EmployeeRepository repository = new EmployeeRepository();
        EmployeeReportGenerator reportGenerator = new EmployeeReportGenerator(calculator);

        System.out.println("Creating employee with separate responsibilities:");
        System.out.println(reportGenerator.generate(employee));
        repository.save(employee);
        
        System.out.println("\nBenefit: Each class has one reason to change.");
        System.out.println("- Employee: Only changes if employee data structure changes");
        System.out.println("- SalaryCalculator: Only changes if salary rules change");
        System.out.println("- EmployeeRepository: Only changes if database logic changes");
        System.out.println("- EmployeeReportGenerator: Only changes if report format changes\n");
    }

    private static void demonstrateOCP() {
        System.out.println("2. OPEN/CLOSED PRINCIPLE (OCP)");
        System.out.println("--------------------------------------------------");
        System.out.println("Definition: Software entities should be OPEN for extension");
        System.out.println("but CLOSED for modification.\n");

        AreaCalculator areaCalculator = new AreaCalculator();
        
        Shape circle = new Circle(5);
        Shape rectangle = new Rectangle(4, 6);
        Shape triangle = new Triangle(3, 4);

        System.out.println("Calculating areas without modifying existing code:");
        System.out.println("Circle area: " + areaCalculator.calculateArea(circle));
        System.out.println("Rectangle area: " + areaCalculator.calculateArea(rectangle));
        System.out.println("Triangle area: " + areaCalculator.calculateArea(triangle));
        
        System.out.println("\nBenefit: We can add new shapes (extensions) without modifying");
        System.out.println("the AreaCalculator class (closed for modification).\n");
    }

    private static void demonstrateLSP() {
        System.out.println("3. LISKOV SUBSTITUTION PRINCIPLE (LSP)");
        System.out.println("--------------------------------------------------");
        System.out.println("Definition: Objects of a superclass should be replaceable");
        System.out.println("with objects of a subclass without breaking the application.\n");

        System.out.println("Bad Example - Testing LSP violation:");
        com.solid.lsp.bad.Rectangle rectangle = new com.solid.lsp.bad.Rectangle();
        LspViolationDemo.testRectangle(rectangle);
        
        System.out.println("\nWith Square (breaks LSP):");
        com.solid.lsp.bad.Square square = new com.solid.lsp.bad.Square();
        LspViolationDemo.testRectangle(square);
        
        System.out.println("\nGood Example - Following LSP:");
        com.solid.lsp.good.Rectangle goodRectangle = new com.solid.lsp.good.Rectangle(5, 4);
        com.solid.lsp.good.Square goodSquare = new com.solid.lsp.good.Square(5);
        
        System.out.println("Rectangle area: " + goodRectangle.getArea());
        System.out.println("Square area: " + goodSquare.getArea());
        
        System.out.println("\nBenefit: By not forcing Square to inherit from Rectangle,");
        System.out.println("we maintain proper substitutability through the Shape interface.\n");
    }

    private static void demonstrateISP() {
        System.out.println("4. INTERFACE SEGREGATION PRINCIPLE (ISP)");
        System.out.println("--------------------------------------------------");
        System.out.println("Definition: No client should be forced to depend on methods");
        System.out.println("it does not use. Split large interfaces into smaller ones.\n");

        HumanWorker human = new HumanWorker();
        RobotWorker robot = new RobotWorker();

        System.out.println("Human worker (implements all interfaces):");
        human.work();
        human.eat();
        human.sleep();

        System.out.println("\nRobot worker (implements only Workable):");
        robot.work();
        System.out.println("Robot doesn't need to implement eat() or sleep()!");
        
        System.out.println("\nBenefit: Robots aren't forced to implement methods they don't need.");
        System.out.println("Each interface is specific to its purpose.\n");
    }

    private static void demonstrateDIP() {
        System.out.println("5. DEPENDENCY INVERSION PRINCIPLE (DIP)");
        System.out.println("--------------------------------------------------");
        System.out.println("Definition: High-level modules should not depend on low-level");
        System.out.println("modules. Both should depend on abstractions.\n");

        // Can easily swap between different database implementations
        DatabaseConnection mysqlDb = new MySQLConnection();
        PasswordReminder reminderWithMySQL = new PasswordReminder(mysqlDb);
        
        System.out.println("Using MySQL database:");
        reminderWithMySQL.sendPasswordResetEmail("user@example.com");

        DatabaseConnection postgresDb = new PostgreSQLConnection();
        PasswordReminder reminderWithPostgres = new PasswordReminder(postgresDb);
        
        System.out.println("\nSwitching to PostgreSQL database:");
        reminderWithPostgres.sendPasswordResetEmail("user@example.com");
        
        System.out.println("\nBenefit: We can switch database implementations without");
        System.out.println("modifying the PasswordReminder class. It depends on the");
        System.out.println("DatabaseConnection abstraction, not concrete implementations.\n");
    }
}
