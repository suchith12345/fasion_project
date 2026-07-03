<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ page import="com.fasionstore.model.User" %>

<%
    User user = (User) request.getAttribute("user");
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Profile | FashionStore</title>

<link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/style.css">
<link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/auth.css">

</head>
<body>

<jsp:include page="/WEB-INF/partials/navbar.jsp"/>

<section class="auth-page">

    <div class="auth-box">
    

        <h1>My Profile</h1>

        <% if(user != null) { %>

            <p><b>Name:</b> <%= user.getName() %></p>
            <p><b>Email:</b> <%= user.getEmail() %></p>
            <p><b>Phone:</b> <%= user.getPhone() %></p>
            <p><b>Gender:</b> <%= user.getGender() %></p>
            <p><b>Date of Birth:</b> <%= user.getDob() %></p>
            <p><b>Address:</b> <%= user.getAddress() %></p>
            <p><b>City:</b> <%= user.getCity() %></p>
            <p><b>State:</b> <%= user.getState() %></p>
            <p><b>Pincode:</b> <%= user.getPincode() %></p>

            <br>

            <a href="${pageContext.request.contextPath}/products">
                Continue Shopping
            </a>
            
            <a href="${pageContext.request.contextPath}/">
                Logout
            </a>

        <% } else { %>

            <p>User details not found.</p>

        <% } %>
        

    </div>

</section>

</body>
</html>