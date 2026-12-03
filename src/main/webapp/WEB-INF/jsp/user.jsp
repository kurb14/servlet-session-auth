<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="fn" uri="jakarta.tags.functions" %>
<html>
<head><title>Profile</title></head>
<body>
<h1>Hello, ${fn:escapeXml(sessionScope.user.login)}!</h1>

<form action="${pageContext.request.contextPath}/logout" method="post">
    <button type="submit">Sign out</button>
</form>
</body>
</html>