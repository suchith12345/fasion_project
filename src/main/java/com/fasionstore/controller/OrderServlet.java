package com.fasionstore.controller;

import java.io.IOException;
import java.util.List;

import com.fasionstore.dao.OrderDAO;
import com.fasionstore.dao.impl.OrderDAOImpl;
import com.fasionstore.model.Order;
import com.fasionstore.dao.CartDAO;
import com.fasionstore.dao.impl.CartDAOImpl;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/orders")
public class OrderServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private OrderDAO orderDAO;
    private CartDAO cartDAO;

    @Override
    public void init() throws ServletException {
        orderDAO = new OrderDAOImpl();
        cartDAO = new CartDAOImpl();
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        int userId = 1;

        String action = request.getParameter("action");

        if ("placeOrder".equals(action)) {

            Order order = new Order();

            order.setUserId(userId);
            order.setAddress(request.getParameter("address"));
            order.setCity(request.getParameter("city"));
            order.setState(request.getParameter("state"));
            order.setPincode(request.getParameter("pincode"));
            order.setPaymentMethod(request.getParameter("paymentMethod"));
            
            String totalAmountStr = request.getParameter("totalAmount");

            double totalAmount = 0;

            if (totalAmountStr != null && !totalAmountStr.trim().isEmpty()
                    && !"null".equals(totalAmountStr)) {

                totalAmount = Double.parseDouble(totalAmountStr);
            }

            order.setTotalAmount(totalAmount);

            int orderId = orderDAO.placeOrder(order);
            if (orderId > 0) {

                orderDAO.saveOrderItems(orderId, userId);

                cartDAO.clearCart(userId);

                response.sendRedirect(request.getContextPath() + "/orders?action=success");

            } else {

                response.sendRedirect(request.getContextPath() + "/checkout");
            }
        }
        else if ("cancel".equals(action)) {

            int orderId =
            Integer.parseInt(request.getParameter("orderId"));

            orderDAO.deleteOrder(orderId);

            response.sendRedirect(
            request.getContextPath() + "/orders");
        }
    }

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        int userId = 1;

        String action = request.getParameter("action");

        if ("success".equals(action)) {

            request.getRequestDispatcher("/WEB-INF/views/success.jsp")
                   .forward(request, response);

        }else if ("view".equals(action)) {

            int orderId = Integer.parseInt(request.getParameter("id"));

            Order order = orderDAO.getOrderById(orderId);

            request.setAttribute("order", order);

            request.getRequestDispatcher("/WEB-INF/views/order-details.jsp")
                   .forward(request, response);
        } else {

            List<Order> orders = orderDAO.getOrdersByUserId(userId);

            request.setAttribute("orders", orders);
            
            java.util.Map<Integer, java.util.List<com.fasionstore.model.OrderItem>> orderItemsMap =
                    new java.util.HashMap<>();

            for (Order order : orders) {
                orderItemsMap.put(order.getId(), orderDAO.getOrderItems(order.getId()));
            }

            request.setAttribute("orderItemsMap", orderItemsMap);

            request.getRequestDispatcher("/WEB-INF/views/orders.jsp")
                   .forward(request, response);
        }
    }
}