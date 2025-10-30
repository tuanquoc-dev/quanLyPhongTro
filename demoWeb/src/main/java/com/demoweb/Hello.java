package com.demoweb;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet(name = "hello", value = "/hello")
// Annotation khai báo rằng đây là 1 severlet sẵn sàng tiếp nhận các request có hậu tố là /hello
public class Hello extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        super.doGet(req, resp);
        // Sẽ có nv tiếp nhận các HTTP Request được gửi lên theo method GET
        System.out.println("Function doGet");
    }
}
