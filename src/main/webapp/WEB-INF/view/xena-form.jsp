<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Xena form</title>
</head>
<body>

<form:form action="${pageContext.request.contextPath}${url}" modelAttribute="xena" method="POST">

    <form:hidden path = "id"/> <br>
    <form:input path = "name"/> <br>
    <form:input path = "color"/> <br>
    <form:input path = "age"/> <br>
    <input type="submit" value ="ok">
</form:form>

</body>
</html>