package com.demo;
import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import javax.servlet.ServletException;

@WebServlet("/servlet1")
public class servlet1 extends HttpServlet {

    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        String name = request.getParameter("name");

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        out.println("<html><body>");
        out.println("<h2>Inside Servlet 1</h2>");
        out.println("<p>Name: " + name + "</p>");

        // Passing name to servlet2
        out.println("<a href='servlet2?name=" + name + "'>");
        out.println("Go to Servlet 2</a>");

        out.println("</body></html>");
    }
}