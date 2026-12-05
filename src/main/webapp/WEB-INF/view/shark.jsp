<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>get Shark by id</title>
</head>
<body>

id = ${shark.id} <br>
name = ${shark.name} <br>
color = ${shark.color} <br>
age = ${shark.age} <br>

<a href="${pageContext.request.contextPath}/getAllSharks">
go home
</a>

</body>
</html>
