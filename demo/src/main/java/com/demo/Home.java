package com.demo;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet(name = "home", value = "/home")
// 1 chú thích để đánh dấu rằng đây là 1 severlet sẽ nhận các HTTP request từ client thông
// qua đường dẫn có hậu tố là /home
public class Home extends HttpServlet {
//    @Override
//    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
//        // Hàm này sẽ được gọi khi người dùng gửi request lến với method GET
//        PrintWriter printWriter = resp.getWriter();
//        printWriter.println("<h1>Input your name: </h1>" +
//                "<form action=\"/home\" method=\"POST\">\n" +
//                "    <input type=\"text\" placeholder=\"Input in here\" name=\"data\">\n" +
//                "    <button>Submit</button>\n" +
//                "</form>");
//    }
//
//    // HTTP Request Method POST với data = Linh
//    @Override
//    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
//        String name = req.getParameter("data");
//        PrintWriter prinWriter = resp.getWriter();
//        prinWriter.println("<h1>Your name: " + name + "</h1>");
//    }


    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        PrintWriter printWriter = resp.getWriter();
        printWriter.println("<h1>Mời bạn nhập</h1>" +
                "<form action=\"/home\" method=\"post\">\n" +
                "    <input type=\"text\" name=\"input1\" placeholder=\"số 1\"/> \n" +
                "    <input type=\"text\" name=\"input2\" placeholder=\"số 2\"/> \n" +
                "    <button type=\"submit\">Submit</button>" +
                "</form>");
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        PrintWriter printWriter = resp.getWriter();
        int num1 = Integer.parseInt(req.getParameter("input1"));
        int num2 = Integer.parseInt(req.getParameter("input2"));

        int sum = num1 + num2;
        int diff = num1 - num2;
        int avg = (num1 + num2) / 2;

        printWriter.println("<p>Tổng: " + sum + "</p>");
        printWriter.println("<p> Hiệu: " + diff + "</p>");
        printWriter.println("<p> Trung bình: " + avg + "</p>");
    }
}

// Cho 2 nguời dùng nhập 2 số và in ra tổng, hiệu, giá trị trung bình của 2 số đó.