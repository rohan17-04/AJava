package com.demo;

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import javax.servlet.ServletException;

@WebServlet("/hidden")
public class HiddenFieldServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        String name = request.getParameter("name");
        String userId = request.getParameter("userId");

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        out.println("<html><body>");
        out.println("<h2>Hidden Field Result</h2>");
        out.println("<p>Name: " + name + "</p>");
        out.println("<p>User ID (hidden value): " + userId + "</p>");
        out.println("</body></html>");
    }
}