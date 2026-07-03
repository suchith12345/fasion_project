<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ page import="com.fasionstore.model.User" %>

<%
    User user = (User) session.getAttribute("user");
%>

<link rel="stylesheet"
href="${pageContext.request.contextPath}/assets/css/style.css">

<div class="navbar-container">

    <div class="logo-section" onclick="window.location.href='${pageContext.request.contextPath}/'">
        <h2>SkyMimunWear</h2>
    </div>

    <div class="menu-section">

        <a href="${pageContext.request.contextPath}/products?category=Men">Men</a>
        <a href="${pageContext.request.contextPath}/products?category=Women">Women</a>
        <a href="${pageContext.request.contextPath}/products?category=Kids">Kids</a>
        <a href="${pageContext.request.contextPath}/products?category=Accessories">Accessories</a>

    </div>

    <div class="action-section">

        <div class="action-section">

    <% if(user != null) { %>

        <a href="${pageContext.request.contextPath}/profile">
            Profile
        </a>

    <% } else { %>

        <a href="${pageContext.request.contextPath}/login">
            Login
        </a>

        <a href="${pageContext.request.contextPath}/register">
            Register
        </a>

    <% } %>

</div>

    </div>

</div>