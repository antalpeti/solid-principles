package com.solid.dip.bad;

/**
 * Problem: This class is tightly coupled to MySQLConnection.
 * If we want to use PostgreSQL or MongoDB, we need to modify this class.
 */
public class PasswordReminder {
    private MySQLConnection dbConnection;

    public PasswordReminder() {
        this.dbConnection = new MySQLConnection();
    }

    public void sendPasswordResetEmail(String email) {
        dbConnection.connect();
        // Note: In real implementation, pass email as parameter to prevent SQL injection
        // This is a demonstration with a mock query method
        dbConnection.query("SELECT * FROM users WHERE email = ?");
        System.out.println("Sending password reset email to: " + email);
        dbConnection.disconnect();
    }
}
