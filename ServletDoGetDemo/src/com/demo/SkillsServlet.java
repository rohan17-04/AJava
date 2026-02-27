package com.demo;

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import javax.servlet.ServletException;

@WebServlet("/skills")
public class SkillsServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        String name = request.getParameter("name");
        String[] skills = request.getParameterValues("skills");

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        out.println("<html><body>");
        out.println("<h2>Selected Skills</h2>");
        out.println("<p>Name: " + name + "</p>");

        if (skills != null) {
            out.println("<p>Skills:</p>");
            out.println("<ul>");
            for (String skill : skills) {
                out.println("<li>" + skill + "</li>");
            }
            out.println("</ul>");
        } else {
            out.println("<p>No skills selected.</p>");
        }

        out.println("</body></html>");
    }
}