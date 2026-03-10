<%
    String name = request.getParameter("name");

    if(name != null){
        session.setAttribute("username", name);
        response.sendRedirect("welcome.jsp");
    }
%>

<html>
<head>
    <title>Login Page</title>
</head>

<body>

<h2>Enter Your Name</h2>

<form method="post">
    Name: <input type="text" name="name">
    <br><br>

    <input type="submit" value="Login">

</form>

</body>
</html>