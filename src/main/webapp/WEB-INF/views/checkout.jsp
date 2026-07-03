<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">

<title>Checkout | FashionStore</title>

<link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/style.css">
<link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/checkout.css">

</head>
<body>

<jsp:include page="/WEB-INF/partials/navbar.jsp"/>

<section class="checkout-page">

    <h1>Checkout</h1>

    <div class="checkout-container">

        <div class="checkout-form-box">

            <h2>Delivery Details</h2>

            <form action="${pageContext.request.contextPath}/orders" method="post">

                <input type="hidden" name="action" value="placeOrder">
                
                <%
    Object amountObj = request.getAttribute("totalAmount");
    double totalAmount = 0;

    if(amountObj != null) {
        totalAmount = (Double) amountObj;
    }
%>

<input type="hidden" name="totalAmount" value="<%= totalAmount %>">

                <label>Full Name</label>
                <input type="text" name="fullName" placeholder="Enter your full name" required>

                <label>Phone Number</label>
                <input type="text" name="phone" placeholder="Enter phone number" required>

                <label>Address</label>
                <textarea name="address" placeholder="Enter full delivery address" required></textarea>

                <label>City</label>
                <input type="text" name="city" placeholder="Enter city" required>

                <label>State</label>
                <input type="text" name="state" placeholder="Enter state" required>

                <label>Pincode</label>
                <input type="text" name="pincode" placeholder="Enter pincode" required>

                <label>Payment Method</label>
                <select name="paymentMethod" required>
                    <option value="COD">Cash On Delivery</option>
                    <option value="UPI">UPI</option>
                    <option value="CARD">Card</option>
                </select>

                <button type="submit">Place Order</button>

            </form>

        </div>

        <div class="checkout-summary">

            <h2>Order Summary</h2>

            <p>Please confirm your delivery details and place your order.</p>

            <div class="summary-note">
                Your cart items will be moved to orders after placing order.
            </div>

        </div>

    </div>

</section>

</body>
</html>