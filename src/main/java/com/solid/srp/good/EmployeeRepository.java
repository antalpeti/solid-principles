package com.solid.srp.good;

/**
 * Separate class responsible for database operations only.
 */
public class EmployeeRepository {
    
    public void save(Employee employee) {
        System.out.println("Saving employee " + employee.getName() + " to database...");
        // Database logic here
    }
}
