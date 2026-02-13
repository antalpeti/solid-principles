package com.solid.srp.good;

/**
 * GOOD EXAMPLE: Follows Single Responsibility Principle
 * 
 * This class has only ONE responsibility: Managing employee data.
 * Other responsibilities are delegated to separate classes.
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

    public String getName() {
        return name;
    }

    public String getRole() {
        return role;
    }

    public double getSalary() {
        return salary;
    }
}
