package com.library.dao;

import com.library.model.Borrow;
import com.library.util.DatabaseConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class BorrowDAO {

    /**
     * Retrieves a detailed list of all borrow records by joining multiple tables.
     *
     * @return A list of Borrow objects, each populated with details for display.
     */
    public List<Borrow> getAllBorrowRecords() {
        List<Borrow> borrowList = new ArrayList<>();
        // CORRECTED: SQL alias for f.paid is now 'fine_paid' for clarity
        String sql = "SELECT " +
                "br.borrow_id, br.borrow_date, br.return_date, br.status, " +
                "s.name AS student_name, " +
                "b.title AS book_title, " +
                "f.amount AS fine_amount, f.paid AS fine_paid " + // Changed alias
                "FROM borrow br " +
                "JOIN students s ON br.student_id = s.student_id " +
                "JOIN books b ON br.book_id = b.book_id " +
                "LEFT JOIN fines f ON br.borrow_id = f.borrow_id " +
                "ORDER BY br.borrow_date DESC";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Borrow borrow = new Borrow();
                borrow.setBorrowId(rs.getInt("borrow_id"));
                borrow.setBorrowDate(rs.getDate("borrow_date"));
                borrow.setReturnDate(rs.getDate("return_date"));
                borrow.setStatus(rs.getString("status"));
                borrow.setStudentName(rs.getString("student_name"));
                borrow.setBookTitle(rs.getString("book_title"));
                borrow.setFineAmount(rs.getDouble("fine_amount"));

                // CORRECTED: Use getBoolean for a BOOLEAN column and the updated method
                borrow.setFinePaid(rs.getBoolean("fine_paid"));

                borrowList.add(borrow);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return borrowList;
    }
}