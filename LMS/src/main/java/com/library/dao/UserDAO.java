package com.library.dao;

import com.library.model.User;
import com.library.util.DatabaseConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * Data Access Object for the User entity.
 * Handles database operations related to the 'librarian' table.
 */
public class UserDAO {

    /**
     * Validates a user's credentials against the database.
     *
     * @param username The username provided by the user.
     * @param password The password provided by the user.
     * @return A User object if the credentials are valid, otherwise null.
     */
    public User validateUser(String username, String password) {
        // CORRECTED: SQL query now points to the 'librarian' table and 'username' column.
        String sql = "SELECT * FROM librarian WHERE username = ? AND password = ?";
        User user = null;

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, username);
            statement.setString(2, password);

            ResultSet resultSet = statement.executeQuery();

            if (resultSet.next()) {
                user = new User();
                // CORRECTED: Column names now match the 'librarian' table schema.
                user.setUserId(resultSet.getInt("librarian_id"));
                user.setUsername(resultSet.getString("username"));
                user.setPassword(resultSet.getString("password"));
                user.setRole(resultSet.getString("role"));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return user;
    }
}