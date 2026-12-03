
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Welcome</title>

    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/welcome.css">
</head>
<body>

    <div class="welcome-container">
        <h1>WELCOME TO THE FLOWERS CASTLE</h1>

        <a href="${pageContext.request.contextPath}/index" class="welcome-button">
            Go to DashBoard
        </a>
    </div>

</body>
</html>
