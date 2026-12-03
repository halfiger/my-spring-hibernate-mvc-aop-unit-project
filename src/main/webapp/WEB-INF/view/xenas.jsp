<%@ taglib prefix="c" uri="http://java.sun.com/jstl/core" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Xena Yoda Page</title>
</head>
<body>

<c:forEach items = "${xenas}" var = "xena" >

    id = ${xena.id} | name = ${xena.name} |
    <a href="${pageContext.request.contextPath}/getXena?id=${xena.id}">show Xena</a> |
    <a href="${pageContext.request.contextPath}/updateXena?id=${xena.id}">show Xena</a> |
    <a href="${pageContext.request.contextPath}/deleteXena?id=${xena.id}">show Xena</a>
    <br>

</c:forEach>

<br>

<a href ="${pageContext.request.contextPath}/createXena">create new Xena</a>

</body>
</html>
