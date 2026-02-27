package com.demo;

import java.io.IOException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import javax.servlet.ServletException;

@WebServlet("/redirectLogin")
public class RedirectLoginServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String username = request.getParameter("username");
        String password = request.getParameter("password");

        if ("admin".equals(username) && "1234".equals(password)) {

            // Redirect to success page
            response.sendRedirect("success.html");

        } else {

            response.setContentType("text/html");
            response.getWriter().println(
                    "<h2 style='color:red;'>Invalid Login</h2>"
            );
        }
    }
}