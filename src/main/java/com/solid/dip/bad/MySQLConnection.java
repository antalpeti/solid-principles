package com.solid.dip.bad;

/**
 * BAD EXAMPLE: Violates Dependency Inversion Principle
 * 
 * Problem: High-level class (PasswordReminder) depends directly on
 * low-level class (MySQLConnection). This creates tight coupling.
 */
public class MySQLConnection {
    
    public void connect() {
        System.out.println("Connecting to MySQL database...");
    }

    public void disconnect() {
        System.out.println("Disconnecting from MySQL database...");
    }

    public void query(String sql) {
        System.out.println("Executing MySQL query: " + sql);
    }
}
