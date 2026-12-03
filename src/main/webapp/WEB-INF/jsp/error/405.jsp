<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="fn" uri="jakarta.tags.functions" %>
<html>
<head>
  <title>Method not allowed</title>
</head>
<body>
<h1>Method not allowed</h1>
<p>The method <code>${fn:escapeXml(pageContext.request.method)}</code> is not supported
  for <code>${fn:escapeXml(requestScope['jakarta.servlet.error.request_uri'])}</code>.</p>
<a href="${pageContext.request.contextPath}/">Go to home page</a>
</body>
</html>