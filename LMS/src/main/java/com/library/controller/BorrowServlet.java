package com.library.controller;

import com.google.gson.Gson;
import com.library.dao.BorrowDAO;
import com.library.model.Borrow;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet("/borrow")
public class BorrowServlet extends HttpServlet {
    private BorrowDAO borrowDAO;
    private Gson gson;

    @Override
    public void init() {
        borrowDAO = new BorrowDAO();
        gson = new Gson();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<Borrow> borrowList = borrowDAO.getAllBorrowRecords();
        String borrowJson = gson.toJson(borrowList);

        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        response.getWriter().write(borrowJson);
    }
}