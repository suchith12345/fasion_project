<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<section class="hero-section">

    <div class="hero-content">

        <!-- Hero background image fills 100% of the box -->
        <img
            src="${pageContext.request.contextPath}/assets/images/shreeleela.jpg"
            alt="Hero Background"
            class="hero-bg-img"
        >
        <!-- Right-side dark overlay for text readability -->
        <div class="hero-overlay"></div>

        <!-- Text block overlapping on the RIGHT side of the image -->
        <div class="hero-text">
            <p class="hero-small-title">New Season Collection</p>
            <h1>Find Your Perfect Fashion Style</h1>
            <p class="hero-description">
                Explore stylish outfits for Men, Women, Kids and Accessories with a modern shopping experience.
            </p>
            <div class="hero-buttons">
                <a href="${pageContext.request.contextPath}/products" class="hero-primary-btn">Design</a>
                <a href="${pageContext.request.contextPath}/products" class="hero-secondary-btn">Explore product</a>
            </div>
        </div>

    </div>

    <div class="hero-category-section">

        <a href="${pageContext.request.contextPath}/products?category=Men" class="hero-category-card">
            <img src="${pageContext.request.contextPath}/assets/images/men-hero.png" alt="Men">
            <h3>Men</h3>
        </a>

        <a href="${pageContext.request.contextPath}/products?category=Women" class="hero-category-card">
            <img src="${pageContext.request.contextPath}/assets/images/women-hero.png" alt="Women">
            <h3>Women</h3>
        </a>

        <a href="${pageContext.request.contextPath}/products?category=Kids" class="hero-category-card">
            <img src="${pageContext.request.contextPath}/assets/images/kids-hero.png" alt="Kids">
            <h3>Kids</h3>
        </a>
 
        <a href="${pageContext.request.contextPath}/products?category=Accessories" class="hero-category-card">
            <img src="${pageContext.request.contextPath}/assets/images/accessories-hero.png" alt="Accessories">
            <h3>Accessories</h3>
        </a>

    </div>

</section>