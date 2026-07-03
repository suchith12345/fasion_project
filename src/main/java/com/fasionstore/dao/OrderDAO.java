package com.fasionstore.dao;

import com.fasionstore.model.Order;
import com.fasionstore.model.OrderItem;
import java.util.List;

public interface OrderDAO {

    // 🧾 Order
	int placeOrder(Order order);
    Order getOrderById(int id);

    // 📋 Order List
    List<Order> getOrdersByUserId(int userId);

    // 📦 Order Items
    List<OrderItem> getOrderItems(int orderId);
    
    boolean saveOrderItems(int orderId, int userId);

    // 🔄 Status Update
    boolean updateOrderStatus(int orderId, String status);
    boolean deleteOrder(int orderId);
}