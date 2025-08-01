package com.example.md05_session03_bai05.controller;

import com.example.md05_session03_bai05.model.StudentDAO;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;

import java.io.IOException;

@WebServlet(name = "StudentListServlet", value = "/students")
public class StudentListServlet extends HttpServlet {
    private StudentDAO studentDAO = new StudentDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("students", studentDAO.getAll());
        request.getRequestDispatcher("/views/list-students.jsp").forward(request, response);
    }
}

