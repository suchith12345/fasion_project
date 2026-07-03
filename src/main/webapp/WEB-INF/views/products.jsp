<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ page import="java.util.List" %>
<%@ page import="com.fasionstore.model.Product" %>
<%@ page import="com.fasionstore.model.User" %>


<%
System.out.println("JSP LOADED");
System.out.println(request.getAttribute("products"));
%>
<!DOCTYPE html>
<html>

<head>
<meta charset="UTF-8">

<title>Products | FashionStore</title>

<link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/style.css">
<link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/home.css">

</head>

<body>

<jsp:include page="/WEB-INF/partials/navbar.jsp"/>

<section class="products-page">

    <div class="products-heading">

        <h1>Fashion Products</h1>

        <p>
            <%
                String selectedCategory = (String) request.getAttribute("selectedCategory");

                if (selectedCategory == null || selectedCategory.trim().isEmpty()) {
            %>
                    Explore all fashion collections
            <%
                } else {
            %>
                    Showing products for <%= selectedCategory %>
            <%
                }
            %>
        </p>

    </div>

    <div class="products-grid">

        <%
            List<Product> products = (List<Product>) request.getAttribute("products");

            if (products != null && !products.isEmpty()) {

                for (Product p : products) {
        %>

        <div class="product-card">

            <div class="product-image-box">

    <img src="${pageContext.request.contextPath}/assets/images/<%= p.getImage() %>"
         alt="<%= p.getName() %>">

</div>

            <div class="product-info">

                <h3><strong><%= p.getName() %></strong></h3>

                <p><strong><%= p.getBrand() %></strong></p>

                <p><strong><%= p.getCategory() %></strong></p>

                <%
    User user = (User) session.getAttribute("user");

    if (user != null) {
%>

 <a class="details-btn"
           href="${pageContext.request.contextPath}/products?action=details&id=<%= p.getId() %>">

           View Details

        </a>

<%
    } else {
%>

<a href="${pageContext.request.contextPath}/login?redirect=products"
   class="details-btn">
    Login to View Details
</a>

<%
    }
%>

            </div>

        </div>

        <%
                }

            } else {
        %>

        <p>No products found.</p>

        <%
            }
        %>

    </div>

</section>


</body>

</html>