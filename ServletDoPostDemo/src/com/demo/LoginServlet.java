package com.demo;

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import javax.servlet.ServletException;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String username = request.getParameter("username");
        String password = request.getParameter("password");

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        out.println("<html><body>");

        // Simple validation
        if ("24CSE366".equals(username) && "24@15751".equals(password)) {
            out.println("<h2 style='color:green;'>Login Successful!</h2>");
        } else {
            out.println("<h2 style='color:red;'>Invalid Username or Password</h2>");
        }

        out.println("</body></html>");
    }
}