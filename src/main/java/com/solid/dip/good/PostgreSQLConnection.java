package com.solid.dip.good;

/**
 * Another low-level module implementing the same abstraction
 */
public class PostgreSQLConnection implements DatabaseConnection {
    
    @Override
    public void connect() {
        System.out.println("Connecting to PostgreSQL database...");
    }

    @Override
    public void disconnect() {
        System.out.println("Disconnecting from PostgreSQL database...");
    }

    @Override
    public void query(String sql) {
        System.out.println("Executing PostgreSQL query: " + sql);
    }
}
