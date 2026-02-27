package com.demo;

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import javax.servlet.ServletException;

@WebServlet("/validate")
public class ValidationServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String name = request.getParameter("name");
        String email = request.getParameter("email");

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        out.println("<html><body>");

        boolean hasError = false;

        if (name == null || name.trim().isEmpty()) {
            out.println("<p style='color:red;'>Name cannot be empty.</p>");
            hasError = true;
        }

        if (email == null || email.trim().isEmpty()) {
            out.println("<p style='color:red;'>Email cannot be empty.</p>");
            hasError = true;
        }

        if (!hasError) {
            out.println("<h2 style='color:green;'>Form Submitted Successfully!</h2>");
            out.println("<p>Name: " + name + "</p>");
            out.println("<p>Email: " + email + "</p>");
        }

        out.println("</body></html>");
    }
}