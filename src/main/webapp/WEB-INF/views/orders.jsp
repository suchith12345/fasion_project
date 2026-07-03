<%@ page language="java"
contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>

<%@ page import="java.util.List" %>
<%@ page import="com.fasionstore.model.Order" %>
<%@ page import="com.fasionstore.model.OrderItem" %>
<%@ page import="java.util.Map" %>

<%
    List<Order> orders =
    (List<Order>) request.getAttribute("orders");
%>
<%
    Map<Integer, List<OrderItem>> orderItemsMap =
        (Map<Integer, List<OrderItem>>) request.getAttribute("orderItemsMap");
%>

<!DOCTYPE html>
<html>
<head>

<meta charset="UTF-8">

<title>My Orders | FashionStore</title>


<link rel="stylesheet"
href="${pageContext.request.contextPath}/assets/css/style.css">

<link rel="stylesheet"
href="${pageContext.request.contextPath}/assets/css/orders.css">

</head>

<body>

<jsp:include page="/WEB-INF/partials/navbar.jsp"/>

<section class="orders-page">

    <h1>My Orders</h1>

    <div class="orders-container">

        <%
            if(orders != null && !orders.isEmpty()) {

                for(Order order : orders){
        %>

        <div class="order-card">

    <div class="order-left">

        <%
            List<OrderItem> items = orderItemsMap.get(order.getId());

            if(items != null && !items.isEmpty()) {
                for(OrderItem item : items) {
        %>

        <div class="order-product">
            <h2><%= item.getProductName() %></h2>
            <p>Size: <%= item.getSize() %></p>
            <p>Color: <%= item.getColor() %></p>
            <p>Qty: <%= item.getQuantity() %></p>
            <p>₹<%= item.getTotalPrice() %></p>
        </div>

        <%
                }
            } else {
        %>

        <h2>Product details not found</h2>

        <%
            }
        %>

        <p>Payment: <%= order.getPaymentMethod() %></p>
        <p>Status: <%= order.getOrderStatus() %></p>

        <%
            double orderTotal = 0;

            if(items != null && !items.isEmpty()) {
                for(OrderItem item : items) {
                    orderTotal += item.getTotalPrice();
                }
            }
        %>

        

    </div>

    <div class="order-right">
    
       <p class="total-price">Total: ₹<%= orderTotal %></p>

        <form action="${pageContext.request.contextPath}/orders"
              method="post">

            <input type="hidden" name="action" value="cancel">

            <input type="hidden"
                   name="orderId"
                   value="<%= order.getId() %>">
             <button type="submit" class="placed-btn">
                Order placed
            </button>
            <button type="submit" class="cancel-btn">
                Cancel Order
            </button>

        </form>

    </div>

</div>

        <%
                }
            }
            else{
        %>

            <h2>No orders found.</h2>

        <%
            }
        %>

    </div>

</section>

</body>
</html>