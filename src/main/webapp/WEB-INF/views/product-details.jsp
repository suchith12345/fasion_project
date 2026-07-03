<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ page import="com.fasionstore.model.Product" %>
<%@ page import="com.fasionstore.model.ProductVariant" %>
<%@ page import="java.util.List" %>

<%
    Product product = (Product) request.getAttribute("product");
    List<ProductVariant> variants =
        (List<ProductVariant>) request.getAttribute("variants");
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Product Details | FashionStore</title>

<link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/style.css">
<link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/home.css">
</head>

<body>

<jsp:include page="/WEB-INF/partials/navbar.jsp"/>

<% if(product == null) { %>

    <h1 style="padding:40px;">Product Not Found</h1>

<% } else { %>

<section class="details-page">

    <div class="details-image-box">
        <img src="${pageContext.request.contextPath}/assets/images/<%= product.getImage() %>"
             alt="<%= product.getName() %>">
    </div>

    <div class="details-info">

        <h1><%= product.getName() %></h1>

        <p><b>Brand:</b> <%= product.getBrand() %></p>
        <p><b>Category:</b> <%= product.getCategory() %></p>
        <p><b>Material:</b> <%= product.getMaterial() %></p>
        <p><b>Description:</b> <%= product.getDescription() %></p>

        <h3>Available Variants</h3>

        <form method="post">

            <input type="hidden" name="action" value="add">

            <input type="hidden"
                   name="productId"
                   value="<%= product.getId() %>">

            <select name="variantId" required>
                <option value="">Select Size / Color</option>

                <% if(variants != null) {
                    for(ProductVariant v : variants) {
                %>

                <option value="<%= v.getId() %>">
                    Size: <%= v.getSize() %> |
                    Color: <%= v.getColor() %> |
                    ₹<%= v.getDiscountPrice() %>
                </option>

                <% } } %>
            </select>

            <input type="number"
                   name="quantity"
                   value="1"
                   min="1">

            <button type="submit"
                    formaction="${pageContext.request.contextPath}/cart">
                Add to Cart
            </button>

            <button type="submit"
                    formaction="${pageContext.request.contextPath}/checkout">
                Buy Now
            </button>

        </form>

    </div>

</section>

<% } %>

</body>
</html>