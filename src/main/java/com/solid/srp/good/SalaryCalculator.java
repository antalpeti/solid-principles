package com.solid.srp.good;

/**
 * Separate class responsible for salary calculations only.
 */
public class SalaryCalculator {
    
    public double calculateBonus(Employee employee) {
        String role = employee.getRole();
        double salary = employee.getSalary();
        
        if (role.equals("Manager")) {
            return salary * 0.2;
        } else if (role.equals("Developer")) {
            return salary * 0.1;
        }
        return salary * 0.05;
    }
}
