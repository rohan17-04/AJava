package com.demo;

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import javax.servlet.ServletException;

@WebServlet("/interest")
public class SimpleInterestServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        double principal = Double.parseDouble(request.getParameter("principal"));
        double rate = Double.parseDouble(request.getParameter("rate"));
        double time = Double.parseDouble(request.getParameter("time"));

        double simpleInterest = (principal * rate * time) / 100;

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        out.println("<html><body>");
        out.println("<h2>Simple Interest Result</h2>");
        out.println("<p>Principal: " + principal + "</p>");
        out.println("<p>Rate: " + rate + "%</p>");
        out.println("<p>Time: " + time + " years</p>");
        out.println("<hr>");
        out.println("<h3>Simple Interest: " + simpleInterest + "</h3>");
        out.println("</body></html>");
    }
}