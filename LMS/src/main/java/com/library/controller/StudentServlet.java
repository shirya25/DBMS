package com.library.controller;

import com.google.gson.Gson;
import com.library.dao.StudentDAO;
import com.library.model.Student;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.List;

/**
 * Servlet to handle student-related actions like adding and retrieving students.
 */
@WebServlet("/students")
public class StudentServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private StudentDAO studentDAO;
    private Gson gson;

    @Override
    public void init() {
        studentDAO = new StudentDAO();
        gson = new Gson();
    }

    /**
     * Handles POST requests to add a new student.
     * This version includes validation and debugging logs.
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Step 1: Get the raw data from the form
        String rollNo = request.getParameter("roll_no");
        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String department = request.getParameter("department");
        String birthdateStr = request.getParameter("birthdate");
        String address = request.getParameter("address");

        // Step 2: Print the received data for debugging purposes
        System.out.println("=========================================");
        System.out.println("SERVLET RECEIVED THE FOLLOWING DATA:");
        System.out.println("Roll No:    " + rollNo);
        System.out.println("Name:       " + name);
        System.out.println("Email:      " + email);
        System.out.println("Department: " + department);
        System.out.println("Birthdate:  " + birthdateStr);
        System.out.println("Address:    " + address);
        System.out.println("=========================================");

        // Step 3: Validate the essential data
        if (name == null || rollNo == null || name.trim().isEmpty() || rollNo.trim().isEmpty()) {
            System.out.println("VALIDATION FAILED: Name or Roll No is null or empty. Redirecting.");
            response.sendRedirect("dashboard.html?studentAdded=false&error=missingFields");
            return; // Stop processing because required data is missing
        }

        // Step 4: Create and populate the Student object
        Student newStudent = new Student();
        newStudent.setRollNo(rollNo.trim());
        newStudent.setName(name.trim());
        newStudent.setEmail(email.trim());
        newStudent.setDepartment(department.trim());
        newStudent.setAddress(address.trim());

        // Step 5: Safely parse and set the birthdate (it's optional)
        try {
            // Only try to parse the date if the string is not null and not empty
            if (birthdateStr != null && !birthdateStr.isEmpty()) {
                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
                java.util.Date utilDate = sdf.parse(birthdateStr);
                newStudent.setBirthdate(new java.sql.Date(utilDate.getTime()));
                System.out.println("Successfully parsed birthdate.");
            } else {
                System.out.println("Birthdate field was empty, skipping.");
            }
        } catch (ParseException e) {
            System.out.println("DATE PARSE FAILED: Invalid date format.");
            e.printStackTrace();
            response.sendRedirect("dashboard.html?error=invalidDate");
            return;
        }

        // Step 6: Call the DAO to add the student to the database
        boolean success = studentDAO.addStudent(newStudent);

        // Step 7: Redirect based on the result from the DAO
        if (success) {
            System.out.println("SUCCESS: DAO reported student was added.");
            response.sendRedirect("dashboard.html?studentAdded=true");
        } else {
            System.out.println("FAILURE: DAO reported student was NOT added. Check DAO logs/logic.");
            response.sendRedirect("dashboard.html?studentAdded=false");
        }
    }

    /**
     * Handles GET requests to retrieve a list of all students.
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<Student> studentList = studentDAO.getAllStudents();
        String studentJson = gson.toJson(studentList);

        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        response.getWriter().write(studentJson);
    }
}