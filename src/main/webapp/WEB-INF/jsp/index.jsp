<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fn" uri="jakarta.tags.functions" %>
<html>
<head>
    <title>Servlet Auth</title>
</head>
<body>
<h1>Servlet Auth</h1>

<c:choose>
    <c:when test="${not empty sessionScope.user}">
        <p>You are signed in as ${fn:escapeXml(sessionScope.user.login)}.</p>
        <a href="${pageContext.request.contextPath}/user">Profile</a>
    </c:when>
    <c:otherwise>
        <a href="${pageContext.request.contextPath}/login">Sign in</a> |
        <a href="${pageContext.request.contextPath}/registration">Sign up</a>
    </c:otherwise>
</c:choose>
</body>
</html>