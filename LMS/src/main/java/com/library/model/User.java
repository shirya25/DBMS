package com.library.model;

/**
 * This class represents a user from the 'userlogin' table in the database.
 * It's a Plain Old Java Object (POJO) used to hold user data.
 */
public class User {

    private int userId;
    private String username;
    private String password; // In a real application, this should never be stored in plain text.
    private String role;

    // Default constructor
    public User() {
    }

    // --- Getters and Setters ---
    // These methods are used to access and modify the private fields of the object.

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }
}
