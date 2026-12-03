<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="fn" uri="jakarta.tags.functions" %>
<html>
<head>
    <title>Not found</title>
</head>
<body>
<h1>Page not found</h1>
<p>The page <code>${fn:escapeXml(requestScope['jakarta.servlet.error.request_uri'])}</code> does not exist.</p>
<a href="${pageContext.request.contextPath}/">Go to home page</a>
</body>
</html>