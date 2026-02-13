package com.solid.srp.bad;

/**
 * BAD EXAMPLE: Violates Single Responsibility Principle
 * 
 * This class has multiple responsibilities:
 * 1. Managing employee data
 * 2. Calculating salary
 * 3. Saving to database
 * 4. Generating reports
 * 
 * Problem: Any change in salary calculation, database, or reporting logic
 * requires modifying this class, making it fragile and hard to maintain.
 */
public class Employee {
    private String name;
    private String role;
    private double salary;

    public Employee(String name, String role, double salary) {
        this.name = name;
        this.role = role;
        this.salary = salary;
    }

    // Employee data management
    public String getName() {
        return name;
    }

    public String getRole() {
        return role;
    }

    public double getSalary() {
        return salary;
    }

    // Responsibility 1: Salary calculation
    public double calculateBonus() {
        if (role.equals("Manager")) {
            return salary * 0.2;
        } else if (role.equals("Developer")) {
            return salary * 0.1;
        }
        return salary * 0.05;
    }

    // Responsibility 2: Database operations
    public void saveToDatabase() {
        System.out.println("Saving employee " + name + " to database...");
        // Database logic here
    }

    // Responsibility 3: Report generation
    public String generateReport() {
        return "Employee Report:\n" +
               "Name: " + name + "\n" +
               "Role: " + role + "\n" +
               "Salary: $" + salary + "\n" +
               "Bonus: $" + calculateBonus();
    }
}
