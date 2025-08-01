package com.example.md05_session03_bai05.controller;


import com.example.md05_session03_bai05.model.Student;
import com.example.md05_session03_bai05.model.StudentDAO;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;

import java.io.IOException;

@WebServlet(name = "EditStudentServlet", value = "/edit-student")
public class EditStudentServlet extends HttpServlet {
    private StudentDAO studentDAO = new StudentDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        Student student = studentDAO.findById(id);
        request.setAttribute("student", student);
        request.getRequestDispatcher("/views/edit-student.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        String name = request.getParameter("name");
        int age = Integer.parseInt(request.getParameter("age"));
        String address = request.getParameter("address");

        Student updated = new Student(id, name, age, address);
        studentDAO.update(updated);

        response.sendRedirect("students");
    }
}