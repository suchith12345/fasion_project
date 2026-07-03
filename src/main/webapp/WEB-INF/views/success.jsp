<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">

<title>Order Success | FashionStore</title>

<link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/style.css">
<link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/checkout.css">

</head>
<body>

<jsp:include page="/WEB-INF/partials/navbar.jsp"/>

<section class="success-page">

    <div class="success-box">
         <div class="success-icon">✓</div>
        <h1> Order Placed Successfully!</h1>


        <a href="${pageContext.request.contextPath}/products" class="checkout-btn">
           <button class="success-shopping-view-order">Continue Shopping</button> 
        </a>

        <a href="${pageContext.request.contextPath}/orders" class="checkout-btn">
            <button class="success-shopping-view-order">View Orders</button>
        </a>

    </div>

</section>

</body>
</html>