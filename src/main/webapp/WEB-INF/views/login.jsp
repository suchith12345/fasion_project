<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Login | FashionStore</title>

<link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/style.css">
<link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/auth.css">

</head>
<body>

<jsp:include page="/WEB-INF/partials/navbar.jsp"/>

<section class="auth-page">

    <div class="auth-box">

        <h1>Login</h1>

        <% String error = (String) request.getAttribute("error"); %>

        <% if(error != null) { %>
            <p style="color:red;"><%= error %></p>
        <% } %>

        <form action="${pageContext.request.contextPath}/login" method="post">

            <input type="email" name="email" placeholder="Enter Email" required>

            <input type="password" name="password" placeholder="Enter Password" required>

            <button type="submit">Login</button>

        </form>

        <p>
            New user?
            <a href="${pageContext.request.contextPath}/register">Register here</a>
        </p>

    </div>

</section>

</body>
</html>