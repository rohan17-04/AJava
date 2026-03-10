<%@ page import="javax.servlet.http.Cookie" %>

<html>
<head>
    <title>Show Cookie</title>
</head>

<body>

<h2>Stored User Information</h2>

<%
    Cookie cookies[] = request.getCookies();

    String name = "";
    String email = "";

    if(cookies != null){
        for(Cookie c : cookies){
            if(c.getName().equals("username")){
                name = c.getValue();
            }
            if(c.getName().equals("useremail")){
                email = c.getValue();
            }
        }
    }
%>

Name: <%= name %> <br><br>
Email: <%= email %>

</body>
</html>