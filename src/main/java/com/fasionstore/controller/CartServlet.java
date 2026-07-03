package com.fasionstore.controller;

import java.io.IOException;

import java.util.List;

import com.fasionstore.dao.CartDAO;
import com.fasionstore.dao.impl.CartDAOImpl;
import com.fasionstore.model.CartItem;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/cart")
public class CartServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private CartDAO cartDAO;
    

    @Override
    public void init() throws ServletException {
        cartDAO = new CartDAOImpl();
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        int userId = 1;

        String action = request.getParameter("action");

        if ("add".equals(action)) {

            int variantId =
                    Integer.parseInt(request.getParameter("variantId"));

            int quantity =
                    Integer.parseInt(request.getParameter("quantity"));

            boolean added =
                    cartDAO.addToCart(userId, variantId, quantity);

            System.out.println("ITEM ADDED = " + added);

            response.sendRedirect(request.getContextPath() + "/cart");
            return;
        }

        if ("remove".equals(action)) {

            int cartItemId =
                    Integer.parseInt(request.getParameter("cartItemId"));

            cartDAO.removeCartItem(cartItemId);

            response.sendRedirect(request.getContextPath() + "/cart");
            return;
        }

        response.sendRedirect(request.getContextPath() + "/cart");
    }

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        int userId = 1;

        List<CartItem> cartItems =
                cartDAO.getCartItems(userId);

        double totalAmount = 0;

        for (CartItem item : cartItems) {

            totalAmount += item.getTotalPrice();
        }

        request.setAttribute("cartItems", cartItems);

        request.setAttribute("totalAmount", totalAmount);

        request.getRequestDispatcher("/WEB-INF/views/cart.jsp")
               .forward(request, response);
    }
}