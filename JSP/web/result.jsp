<%
    String n1 = request.getParameter("num1");
    String n2 = request.getParameter("num2");

    int num1 = Integer.parseInt(n1);
    int num2 = Integer.parseInt(n2);

    int sum = num1 + num2;
%>

<html>
<head>
    <title>Addition Result</title>
</head>

<body>

<h2>Addition Result</h2>

Number 1: <%= num1 %> <br>
Number 2: <%= num2 %> <br><br>

Sum = <b><%= sum %></b>

</body>
</html>