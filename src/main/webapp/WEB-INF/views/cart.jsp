<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ page import="java.util.List" %>
<%@ page import="com.fasionstore.model.CartItem" %>

<!DOCTYPE html>
<html>
<head>

<meta charset="UTF-8">

<title>Cart | FashionStore</title>

<link rel="stylesheet"
href="${pageContext.request.contextPath}/assets/css/style.css">

<link rel="stylesheet"
href="${pageContext.request.contextPath}/assets/css/cart.css">

</head>

<body>

<jsp:include page="/WEB-INF/partials/navbar.jsp"/>

<section class="cart-page">

    <h1>Your Shopping Cart</h1>

    <div class="cart-box">

        <%
            List<CartItem> cartItems =
            (List<CartItem>) request.getAttribute("cartItems");

            Double totalAmount =
            (Double) request.getAttribute("totalAmount");

            if(cartItems != null && !cartItems.isEmpty()) {

                for(CartItem item : cartItems){
        %>

        <!-- CART ITEM -->

        <div class="cart-item">

            <div>

                <h3>
                    <%= item.getProduct().getName() %>
                </h3>

                <p>
                    Size:
                    <%= item.getVariant().getSize() %>

                    |

                    Color:
                    <%= item.getVariant().getColor() %>
                </p>

                <p>
                    Quantity:
                    <%= item.getQuantity() %>
                </p>

            </div>

            <div>

                <h3>
                    ₹<%= item.getTotalPrice() %>
                </h3>
                
                <form action="${pageContext.request.contextPath}/cart"
      method="post"
      style="display:inline;">

    <input type="hidden" name="action" value="remove">

    <input type="hidden" name="cartItemId" value="<%= item.getId() %>">

    <button type="submit" class="remove-btn">
        Remove
    </button>

</form>

            </div>

        </div>

        <%
                }
            }
            else{
        %>

            <h2>Your cart is empty.</h2>

        <%
            }
        %>

        <!-- SUMMARY -->

        <div class="cart-summary">

            <h2>Order Summary</h2>

            <p>
                Total Amount:
                ₹<%= totalAmount != null ? totalAmount : 0 %>
            </p>

            <form action="${pageContext.request.contextPath}/checkout"
             method="post">

            <button type="submit"
            class="checkout-btn">

        Buy Now

    </button>

</form>   

        </div>

    </div>

</section>

</body>
</html>