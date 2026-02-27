package com.demo;

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import javax.servlet.ServletException;

@WebServlet("/rectangle")
public class RectangleServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        double length = Double.parseDouble(request.getParameter("length"));
        double width = Double.parseDouble(request.getParameter("width"));

        double area = length * width;

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        out.println("<html><body>");
        out.println("<h2>Rectangle Area Result</h2>");
        out.println("<p>Length: " + length + "</p>");
        out.println("<p>Width: " + width + "</p>");
        out.println("<hr>");
        out.println("<h3>Area: " + area + "</h3>");
        out.println("</body></html>");
    }
}