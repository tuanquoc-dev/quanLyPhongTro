package com.demojsp;

import java.io.*;


import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(name = "hello", value = "/hello")
public class HelloServlet extends HttpServlet {


    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException, ServletException {
        String name = "Tuấn";
        String[] names = {"Hùng", "Linh", "lâm"};
        Student student1 = new Student(1, "Tuấn", 21);
        Student student2 = new Student(2, "Linh", 24);
        Student student3 = new Student(3, "Bảo Anh", 22);

        request.setAttribute("student", student1);
        request.setAttribute("student", student2);
        request.setAttribute("student", student3);
        request.setAttribute("names", names);
        request.setAttribute("name", name);
        RequestDispatcher dispatcher = request.getRequestDispatcher("test.jsp");
        dispatcher.forward(request, response);
    }
}