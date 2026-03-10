<%@ page import="java.util.Date" %>

<html>
<head>
    <title>Current Date and Time</title>
</head>

<body>

<h2>Current Date and Time</h2>

<%
    Date now = new Date();
%>

Current Date and Time: <b><%= now %></b>

</body>
</html>