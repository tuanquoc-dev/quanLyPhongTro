package com.demojsp;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@WebServlet(name = "student", value = "/student")
public class StudentServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        List<Student> students = new ArrayList<>();
        students.add(new Student(1, "Nguyễn Văn A", 21));
        students.add(new Student(2, "Nguyễn Văn B", 24));
        students.add(new Student(3, "Nguyễn Văn C", 22));

        req.setAttribute("students", students);
        req.getRequestDispatcher("student.jsp").forward(req, resp);
    }
}
