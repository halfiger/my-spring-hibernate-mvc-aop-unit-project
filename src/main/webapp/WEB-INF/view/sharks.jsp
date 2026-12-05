<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Home page</title>
</head>
<body>

<c:forEach items = "${sharks}" var="shark">
    id = ${shark.id}
    name = ${shark.name}
    <a href="${pageContext.request.contextPath}/getShark?id={shark.id}">view shark</a>
    <a href="${pageContext.request.contextPath}/deleteShark?id={shark.id}">delete shark</a>
    <a href="${pageContext.request.contextPath}/updateShark?id={shark.id}">update shark</a>
    <br>
</c:forEach>
<br>
<a href = "${pageContext.request.contextPath}/createShark"> create new shark </a>

</body>
</html>
