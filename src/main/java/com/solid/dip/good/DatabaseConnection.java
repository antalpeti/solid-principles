package com.solid.dip.good;

/**
 * GOOD EXAMPLE: Follows Dependency Inversion Principle
 * 
 * Create an abstraction (interface) that both high-level and low-level
 * modules depend on.
 */
public interface DatabaseConnection {
    void connect();
    void disconnect();
    void query(String sql);
}
