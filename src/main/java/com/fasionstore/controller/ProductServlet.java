package com.fasionstore.controller;

import java.io.IOException;
import java.util.List;

import com.fasionstore.dao.ProductDAO;
import com.fasionstore.dao.impl.ProductDAOImpl;
import com.fasionstore.model.Product;
import com.fasionstore.model.ProductVariant;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/products")
public class ProductServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private ProductDAO productDAO;
    private ProductDAOImpl productDAOImpl;

    @Override
    public void init() throws ServletException {
        productDAO = new ProductDAOImpl();
        productDAOImpl = new ProductDAOImpl();
    }

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");

        if ("details".equals(action)) {
            showProductDetails(request, response);
        } else {
            showProducts(request, response);
        }
    }

    private void showProducts(HttpServletRequest request,
            HttpServletResponse response)
         throws ServletException, IOException {

        String category = request.getParameter("category");
        String gender = request.getParameter("gender");
        String action = request.getParameter("action");

        // If category is not set, but action is (e.g., ?action=Men), use action as category
        if (category == null && action != null && !action.equals("details") && !action.trim().isEmpty()) {
            category = action;
        }

        List<Product> products;

        if (gender != null && !gender.trim().isEmpty()) {
            products = productDAO.getProductsByGender(gender);
        } else if (category != null && !category.trim().isEmpty()) {
            products = productDAO.getProductsByCategory(category);
        } else {
            products = productDAO.getAllProducts();
        }

System.out.println("CATEGORY = " + category);
System.out.println("GENDER = " + gender);
System.out.println("PRODUCTS SIZE = " + products.size());

request.setAttribute("products", products);
request.setAttribute("selectedCategory", category != null ? category : gender);

// Debugging
System.out.println("Products attribute = " + request.getAttribute("products"));

request.getRequestDispatcher("/WEB-INF/views/products.jsp")
       .forward(request, response);
}

    private void showProductDetails(HttpServletRequest request,
                                    HttpServletResponse response)
            throws ServletException, IOException {

        int id = Integer.parseInt(request.getParameter("id"));

        Product product = productDAO.getProductById(id);

        List<ProductVariant> variants =
                productDAOImpl.getVariantsByProductId(id);

        request.setAttribute("product", product);
        request.setAttribute("variants", variants);

        request.getRequestDispatcher("/WEB-INF/views/product-details.jsp")
               .forward(request, response);
    }
}