<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fn" uri="jakarta.tags.functions" %>
<html>
<head>
    <title>Login</title>
</head>
<body>
<c:if test="${not empty sessionScope.flash}">
    <div style="color: green">${sessionScope.flash}</div>
    <c:remove var="flash" scope="session"/>
</c:if>

<c:forEach var="error" items="${errors.login}">
    <div style="color: red">${error}</div>
</c:forEach>

<form action="${pageContext.request.contextPath}/login" method="post">
    <label for="login">login:
        <input type="text" name="login" id="login" value="${fn:escapeXml(login)}" required>
    </label><br>
    <label for="password">password:
        <input type="password" name="password" id="password" required>
    </label><br>
    <button type="submit">sign in</button>
</form>
</body>
</html>