package com.solid.dip.good;

/**
 * High-level module depends on abstraction (DatabaseConnection interface)
 * instead of concrete implementations. We can now easily swap database
 * implementations without changing this class!
 */
public class PasswordReminder {
    private DatabaseConnection dbConnection;

    // Dependency injection through constructor
    public PasswordReminder(DatabaseConnection dbConnection) {
        this.dbConnection = dbConnection;
    }

    public void sendPasswordResetEmail(String email) {
        dbConnection.connect();
        // Using parameterized query to prevent SQL injection
        dbConnection.query("SELECT * FROM users WHERE email = ?"); // Parameter: email
        System.out.println("Sending password reset email to: " + email);
        dbConnection.disconnect();
    }
}
