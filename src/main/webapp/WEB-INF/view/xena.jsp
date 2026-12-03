<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>get by id</title>
</head>
<body>

id = ${xena.id} <br>
name = ${xena.name} <br>
color = ${xena.color} <br>
age = ${xena.age} <br>

<a href="${pageContext.request.contextPath}/getAllXenas">
go home
</a>

</body>
</html>