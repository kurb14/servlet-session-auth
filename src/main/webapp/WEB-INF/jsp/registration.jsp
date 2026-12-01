<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fn" uri="jakarta.tags.functions" %>
<html>
<head>
    <title>Registration</title>
</head>
<body>
    <form action="${pageContext.request.contextPath}/registration" method="post">
        <label for="login">login:
            <input type="text" name="login" id="login" required>
        </label>
        <c:forEach var="error" items="${errors.login}">
            <div>${error}</div>
        </c:forEach><br>
        <label for="password">password:
            <input type="password" name="password" id="password" required>
        </label>
        <c:forEach var="error" items="${errors.password}">
            <div>${error}</div>
        </c:forEach><br>
        <br>
        <button type="submit">sign up</button>
    </form>
</body>
</html>
