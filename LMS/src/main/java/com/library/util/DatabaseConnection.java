package com.library.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {

    // --- Database Connection Details ---
    // Make sure to change the USERNAME and PASSWORD to your own MySQL credentials
    private static final String URL = "jdbc:mysql://localhost:3306/library_db?useSSL=false&serverTimezone=UTC";
    private static final String USERNAME = "root"; // <-- IMPORTANT: Change this to your MySQL username
    private static final String PASSWORD = "252005"; // <-- IMPORTANT: Change this to your MySQL password

    // Static block to load the MySQL JDBC driver
    static {
        try {
            // This line loads the MySQL driver into the JVM
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            // This error occurs if the MySQL Connector/J JAR is not in the classpath
            throw new RuntimeException("Failed to load MySQL JDBC driver", e);
        }
    }

    /**
     * Establishes and returns a connection to the database.
     * @return A Connection object to the database.
     * @throws SQLException if a database access error occurs.
     */
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USERNAME, PASSWORD);
    }

    /**
     * A simple main method to test the database connection.
     * Run this to verify your credentials are correct.
     */
    public static void main(String[] args) {
        try (Connection connection = getConnection()) {
            if (connection != null) {
                System.out.println("Database connection successful!");
            }
        } catch (SQLException e) {
            System.err.println("Database connection failed!");
            e.printStackTrace();
        }
    }
}
