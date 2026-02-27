package com.demo;

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import javax.servlet.ServletException;

@WebServlet("/feedback")
public class FeedbackServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String name = request.getParameter("name");
        String comments = request.getParameter("comments");

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        out.println("<html><body>");
        out.println("<h2>Feedback Submitted Successfully!</h2>");
        out.println("<hr>");
        out.println("<p><strong>Name:</strong> " + name + "</p>");
        out.println("<p><strong>Comments:</strong></p>");
        out.println("<p>" + comments + "</p>");
        out.println("</body></html>");
    }
}