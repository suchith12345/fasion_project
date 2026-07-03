<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Register | FashionStore</title>

<link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/style.css">
<link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/auth.css">

</head>
<body>

<jsp:include page="/WEB-INF/partials/navbar.jsp"/>

<section class="auth-page">

    <div class="auth-box">

        <h1>Create Account</h1>

        <form action="${pageContext.request.contextPath}/register" method="post">

    <input type="text"
           name="name"
           placeholder="Full Name"
           pattern="[A-Za-z ]+"
           title="Only alphabets are allowed"
           required>

    <input type="email"
           name="email"
           placeholder="Email"
           required>

    <input type="password"
           name="password"
           placeholder="Password"
           required>

    <input type="text"
           name="phone"
           placeholder="Phone Number"
           pattern="[0-9]{10}"
           title="Enter 10 digit phone number">

    <select name="gender">
        <option value="">Select Gender</option>
        <option value="Male">Male</option>
        <option value="Female">Female</option>
    </select>

    <input type="date" name="dob">

    <input type="text"
           name="address"
           placeholder="Address">

    <input type="text"
           name="city"
           placeholder="City"
           pattern="[A-Za-z ]+"
           title="Only alphabets are allowed">

    <input type="text"
           name="state"
           placeholder="State"
           pattern="[A-Za-z ]+"
           title="Only alphabets are allowed">

    <input type="text"
           name="pincode"
           placeholder="Pincode"
           pattern="[0-9]{6}"
           title="Enter valid 6 digit pincode">

    <button type="submit">Register</button>

</form>

        <p>
            Already have account?
            <a href="${pageContext.request.contextPath}/login">Login here</a>
        </p>

    </div>

</section>

</body>
</html>