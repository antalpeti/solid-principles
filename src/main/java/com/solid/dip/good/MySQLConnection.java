package com.solid.dip.good;

/**
 * Low-level module implementing the abstraction
 */
public class MySQLConnection implements DatabaseConnection {
    
    @Override
    public void connect() {
        System.out.println("Connecting to MySQL database...");
    }

    @Override
    public void disconnect() {
        System.out.println("Disconnecting from MySQL database...");
    }

    @Override
    public void query(String sql) {
        System.out.println("Executing MySQL query: " + sql);
    }
}
