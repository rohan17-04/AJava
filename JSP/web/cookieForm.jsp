<%@ page import="javax.servlet.http.Cookie" %>

<html>
<head>
    <title>Cookie Form</title>
</head>

<body>

<h2>Enter User Details</h2>

<form action="cookieForm.jsp" method="post">
    Name: <input type="text" name="name"><br><br>
    Email: <input type="text" name="email"><br><br>
    <input type="submit" value="Save Cookie">
</form>

<%
    String name = request.getParameter("name");
    String email = request.getParameter("email");

    if(name != null && email != null){

        Cookie c1 = new Cookie("username", name);
        Cookie c2 = new Cookie("useremail", email);

        c1.setMaxAge(3600); // 1 hour
        c2.setMaxAge(3600);

        response.addCookie(c1);
        response.addCookie(c2);

        out.println("<p>Cookie Saved Successfully!</p>");
        out.println("<a href='showCookie.jsp'>Go to Next Page</a>");
    }
%>

</body>
</html>
</html>