package com.library.dao;

import com.library.model.Student;
import com.library.util.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Data Access Object for the Student entity.
 * Handles database operations related to the 'students' table.
 */
public class StudentDAO {

    /**
     * Adds a new student to the database.
     *
     * @param student The Student object containing the new student's information.
     * @return
     */
    public boolean addStudent(Student student) {
        String sql = "INSERT INTO students (roll_no, name, email, department, birthdate, address) VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, student.getRollNo());
            statement.setString(2, student.getName());
            statement.setString(3, student.getEmail());
            statement.setString(4, student.getDepartment());
            statement.setDate(5, new java.sql.Date(student.getBirthdate().getTime()));
            statement.setString(6, student.getAddress());

            // CORRECTED: Check the number of rows affected by the update.
            int rowsAffected = statement.executeUpdate();

            // If rowsAffected is 1, it means the insert was successful.
            return rowsAffected > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            // If an exception occurs, we return false.
            return false;
        }
    }

    /**
     * Retrieves a list of all students from the database.
     *
     * @return A list of Student objects.
     */
    public List<Student> getAllStudents() {
        List<Student> students = new ArrayList<>();
        String sql = "SELECT * FROM students";

        try (Connection connection = DatabaseConnection.getConnection();
             Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery(sql)) {

            while (resultSet.next()) {
                Student student = new Student();
                student.setStudentId(resultSet.getInt("student_id"));
                student.setRollNo(resultSet.getString("roll_no"));
                student.setName(resultSet.getString("name"));
                student.setEmail(resultSet.getString("email"));
                student.setDepartment(resultSet.getString("department"));
                student.setBirthdate(resultSet.getDate("birthdate"));
                student.setAddress(resultSet.getString("address"));
                students.add(student);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return students;
    }
}
