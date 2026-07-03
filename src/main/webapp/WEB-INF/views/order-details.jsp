<%@ page language="java" contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>

<%@ page import="com.fasionstore.model.Order" %>

<%
    Order order = (Order) request.getAttribute("order");
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Order Details | FashionStore</title>

<link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/style.css">
<link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/orders.css">

</head>
<body>

<jsp:include page="/WEB-INF/partials/navbar.jsp"/>

<section class="orders-page">

    <h1>Order Details</h1>

    <% if(order != null) { %>

        <div class="order-card">

            <h2>Order # <%= order.getOrderNumber() %></h2>

            <p><b>Payment:</b> <%= order.getPaymentMethod() %></p>

            <p><b>Payment Status:</b> <%= order.getPaymentStatus() %></p>

            <p><b>Order Status:</b> <%= order.getOrderStatus() %></p>

            <p><b>Total:</b> ₹<%= order.getTotalAmount() %></p>

            <p><b>Address:</b> <%= order.getAddress() %>, <%= order.getCity() %>, <%= order.getState() %> - <%= order.getPincode() %></p>

            <a href="${pageContext.request.contextPath}/orders">
                View All Orders
            </a>

        </div>

    <% } else { %>

        <h2>Order not found.</h2>

    <% } %>

</section>

</body>
</html>