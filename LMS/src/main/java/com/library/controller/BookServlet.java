package com.library.controller;

import com.google.gson.Gson;
import com.library.dao.BookDAO;
import com.library.model.Book;
import com.library.model.Student;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;

@WebServlet("/books")
public class BookServlet extends HttpServlet {
    private BookDAO bookDAO;
    private Gson gson;

    @Override
    public void init() {
        bookDAO = new BookDAO();
        gson = new Gson();
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Get all parameters from the form
        String title = request.getParameter("title");
        String authorsStr = request.getParameter("authors");
        String category = request.getParameter("category");
        String publisher = request.getParameter("publisher");
        int copies = Integer.parseInt(request.getParameter("copies"));

        // Create a new book object
        Book newBook = new Book();
        newBook.setTitle(title);
        newBook.setCopies(copies);

        // Split the authors string into a list
        List<String> authorNames = Arrays.asList(authorsStr.split("\\s*,\\s*"));

        // Call the new addBook method with the correct parameters
        boolean success = bookDAO.addBook(newBook, authorNames, publisher, category);

        if (success) {
            response.sendRedirect("dashboard.html?bookAdded=true");
        } else {
            response.sendRedirect("dashboard.html?bookAdded=false");
        }
    }

    // doGet() method for fetching books can be added here later.
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // CORRECT: Use the instance 'bookDAO' to call the non-static method
        List<Book> bookList = this.bookDAO.getAllBooks();

        String booksJson = gson.toJson(bookList);

        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        response.getWriter().write(booksJson);
    }
}
