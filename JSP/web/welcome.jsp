<%
    String user = (String)session.getAttribute("username");

    if(user == null){
        response.sendRedirect("login.jsp");
    }
%>

<html>
<head>
    <title>Welcome Page</title>
</head>

<body>

<h2>Welcome Page</h2>

<h3>Welcome, <%= user %>!</h3>

</body>
</html>