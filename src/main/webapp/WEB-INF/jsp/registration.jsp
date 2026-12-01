<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/fmt" %>
<html>
<head>
    <title>Registration</title>
</head>
<body>
    <form action="${pageContext.request.contextPath}/registration" method="post">
        <label for="login">login:
            <input type="text" name="login" id="login" required>
        </label><br>
        <label for="password">password:
            <input type="password" name="password" id="password" required>
        </label><br>
        <button type="submit">sign up</button>
    </form>
</body>
</html>
