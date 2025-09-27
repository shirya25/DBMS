package com.library.dao;

import com.library.model.Book;
import com.library.util.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BookDAO {

    public boolean addBook(Book book, List<String> authorNames, String publisherName, String categoryName) {
        Connection conn = null;
        try {
            conn = DatabaseConnection.getConnection();
            conn.setAutoCommit(false); // Start transaction

            int publisherId = getOrCreateId(conn, "publishers", "publisher_id", "name", publisherName);
            int categoryId = getOrCreateId(conn, "categories", "category_id", "name", categoryName);

            String bookSql = "INSERT INTO books (title, publisher_id, category_id, total_copies, available_copies) VALUES (?, ?, ?, ?, ?)";
            int bookId;

            try (PreparedStatement bookStmt = conn.prepareStatement(bookSql, Statement.RETURN_GENERATED_KEYS)) {
                bookStmt.setString(1, book.getTitle());
                bookStmt.setInt(2, publisherId);
                bookStmt.setInt(3, categoryId);
                bookStmt.setInt(4, book.getCopies());
                bookStmt.setInt(5, book.getCopies());
                bookStmt.executeUpdate();
                try (ResultSet rs = bookStmt.getGeneratedKeys()) {
                    if (rs.next()) {
                        bookId = rs.getInt(1);
                    } else {
                        throw new SQLException("Creating book failed, no ID obtained.");
                    }
                }
            }

            String linkAuthorSql = "INSERT INTO book_authors (book_id, author_id) VALUES (?, ?)";
            try (PreparedStatement linkStmt = conn.prepareStatement(linkAuthorSql)) {
                for (String authorName : authorNames) {
                    int authorId = getOrCreateId(conn, "authors", "author_id", "name", authorName);
                    linkStmt.setInt(1, bookId);
                    linkStmt.setInt(2, authorId);
                    linkStmt.addBatch();
                }
                linkStmt.executeBatch();
            }

            conn.commit(); // Commit transaction
            return true;

        } catch (SQLException e) {
            e.printStackTrace();
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
            }
            return false;
        } finally {
            if (conn != null) {
                try {
                    conn.setAutoCommit(true);
                    conn.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    private int getOrCreateId(Connection conn, String table, String idColumn, String nameColumn, String name) throws SQLException {
        String selectSql = "SELECT " + idColumn + " FROM " + table + " WHERE " + nameColumn + " = ?";
        try (PreparedStatement selectStmt = conn.prepareStatement(selectSql)) {
            selectStmt.setString(1, name);
            try (ResultSet rs = selectStmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(idColumn);
                }
            }
        }

        String insertSql = "INSERT INTO " + table + "(" + nameColumn + ") VALUES (?)";
        try (PreparedStatement insertStmt = conn.prepareStatement(insertSql, Statement.RETURN_GENERATED_KEYS)) {
            insertStmt.setString(1, name);
            insertStmt.executeUpdate();
            try (ResultSet rs = insertStmt.getGeneratedKeys()) {
                if (rs.next()) {
                    return rs.getInt(1);
                } else {
                    throw new SQLException("Creating " + name + " failed, no ID obtained.");
                }
            }
        }
    }

    // getAllBooks() method can be added here later if needed.
}