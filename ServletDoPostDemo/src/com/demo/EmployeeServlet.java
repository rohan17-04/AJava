package com.demo;

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import javax.servlet.ServletException;

@WebServlet("/employee")
public class EmployeeServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String name = request.getParameter("name");
        String salary = request.getParameter("salary");
        String department = request.getParameter("department");

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        out.println("<html><body>");
        out.println("<h2>Employee Details</h2>");
        out.println("<table border='1' cellpadding='8'>");

        out.println("<tr>");
        out.println("<th>Name</th>");
        out.println("<th>Salary</th>");
        out.println("<th>Department</th>");
        out.println("</tr>");

        out.println("<tr>");
        out.println("<td>" + name + "</td>");
        out.println("<td>" + salary + "</td>");
        out.println("<td>" + department + "</td>");
        out.println("</tr>");

        out.println("</table>");
        out.println("</body></html>");
    }
}