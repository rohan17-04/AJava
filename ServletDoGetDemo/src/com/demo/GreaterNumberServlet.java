package com.demo;

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import javax.servlet.ServletException;

@WebServlet("/greater")
public class GreaterNumberServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        double num1 = Double.parseDouble(request.getParameter("num1"));
        double num2 = Double.parseDouble(request.getParameter("num2"));

        double greater;

        if (num1 > num2) {
            greater = num1;
        } else if (num2 > num1) {
            greater = num2;
        } else {
            greater = num1; // both equal
        }

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        out.println("<html><body>");
        out.println("<h2>Greater Number Result</h2>");
        out.println("<p>Number 1: " + num1 + "</p>");
        out.println("<p>Number 2: " + num2 + "</p>");

        if (num1 == num2) {
            out.println("<h3>Both numbers are equal.</h3>");
        } else {
            out.println("<h3>Greater Number: " + greater + "</h3>");
        }

        out.println("</body></html>");
    }
}