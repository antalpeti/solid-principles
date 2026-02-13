package com.solid.srp.good;

/**
 * Separate class responsible for report generation only.
 */
public class EmployeeReportGenerator {
    private SalaryCalculator salaryCalculator;

    public EmployeeReportGenerator(SalaryCalculator salaryCalculator) {
        this.salaryCalculator = salaryCalculator;
    }

    public String generate(Employee employee) {
        return "Employee Report:\n" +
               "Name: " + employee.getName() + "\n" +
               "Role: " + employee.getRole() + "\n" +
               "Salary: $" + employee.getSalary() + "\n" +
               "Bonus: $" + salaryCalculator.calculateBonus(employee);
    }
}
