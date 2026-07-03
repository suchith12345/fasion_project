package com.fasionstore.dao.impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.List;

import com.fasionstore.dao.OrderDAO;
import com.fasionstore.model.Order;
import com.fasionstore.util.DBConnection;


public class OrderDAOImpl implements OrderDAO {

    @Override
    public int placeOrder(Order order) {

        int orderId = 0;

        try {

            Connection con = DBConnection.getConnection();

            String sql =
            "INSERT INTO orders " +
            "(user_id, order_number, total_amount, payment_method, payment_status, order_status, address, city, state, pincode) " +
            "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

            PreparedStatement ps =
            con.prepareStatement(sql, java.sql.Statement.RETURN_GENERATED_KEYS);

            ps.setInt(1, order.getUserId());
            ps.setString(2, "ORD" + System.currentTimeMillis());
            ps.setDouble(3, order.getTotalAmount());
            ps.setString(4, order.getPaymentMethod());
            ps.setString(5, "Pending");
            ps.setString(6, "Placed");
            ps.setString(7, order.getAddress());
            ps.setString(8, order.getCity());
            ps.setString(9, order.getState());
            ps.setString(10, order.getPincode());

            int row = ps.executeUpdate();

            if (row > 0) {
                java.sql.ResultSet rs = ps.getGeneratedKeys();

                if (rs.next()) {
                    orderId = rs.getInt(1);
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return orderId;
    }
        
    @Override
    public Order getOrderById(int id) {

        Order order = null;

        String sql = "SELECT * FROM orders WHERE id=?";

        try {
            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);

            java.sql.ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                order = new Order();

                order.setId(rs.getInt("id"));
                order.setUserId(rs.getInt("user_id"));
                order.setOrderNumber(rs.getString("order_number"));
                order.setTotalAmount(rs.getDouble("total_amount"));
                order.setPaymentMethod(rs.getString("payment_method"));
                order.setPaymentStatus(rs.getString("payment_status"));
                order.setOrderStatus(rs.getString("order_status"));
                order.setAddress(rs.getString("address"));
                order.setCity(rs.getString("city"));
                order.setState(rs.getString("state"));
                order.setPincode(rs.getString("pincode"));
                order.setOrderDate(rs.getTimestamp("order_date"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return order;
    }
        @Override
        public List<Order> getOrdersByUserId(int userId) {

            List<Order> orders = new java.util.ArrayList<>();

            String sql =
            		"SELECT * FROM orders WHERE user_id=? ORDER BY order_date DESC ";
            try {
                Connection con = DBConnection.getConnection();

                PreparedStatement ps = con.prepareStatement(sql);

                ps.setInt(1, userId);

                java.sql.ResultSet rs = ps.executeQuery();

                while (rs.next()) {

                    Order order = new Order();

                    order.setId(rs.getInt("id"));
                    order.setUserId(rs.getInt("user_id"));
                    order.setOrderNumber(rs.getString("order_number"));
                    order.setTotalAmount(rs.getDouble("total_amount"));
                    order.setPaymentMethod(rs.getString("payment_method"));
                    order.setPaymentStatus(rs.getString("payment_status"));
                    order.setOrderStatus(rs.getString("order_status"));
                    order.setAddress(rs.getString("address"));
                    order.setCity(rs.getString("city"));
                    order.setState(rs.getString("state"));
                    order.setPincode(rs.getString("pincode"));
                    order.setOrderDate(rs.getTimestamp("order_date"));

                    orders.add(order);
                }

            } catch (Exception e) {
                e.printStackTrace();
            }

            return orders;
        }

        @Override
        public java.util.List<com.fasionstore.model.OrderItem> getOrderItems(int orderId) {

            java.util.List<com.fasionstore.model.OrderItem> items =
                    new java.util.ArrayList<>();

            String sql =
            "SELECT oi.*, p.name AS product_name, pv.size, pv.color " +
            "FROM order_items oi " +
            "JOIN product_variants pv ON oi.variant_id = pv.id " +
            "JOIN products p ON pv.product_id = p.id " +
            "WHERE oi.order_id=?";

            try {

                Connection con = DBConnection.getConnection();

                PreparedStatement ps = con.prepareStatement(sql);

                ps.setInt(1, orderId);

                java.sql.ResultSet rs = ps.executeQuery();

                while (rs.next()) {

                    com.fasionstore.model.OrderItem item =
                            new com.fasionstore.model.OrderItem();

                    item.setId(rs.getInt("id"));
                    item.setOrderId(rs.getInt("order_id"));
                    item.setVariantId(rs.getInt("variant_id"));
                    item.setQuantity(rs.getInt("quantity"));
                    item.setPrice(rs.getDouble("price"));
                    item.setTotalPrice(rs.getDouble("total_price"));

                    item.setProductName(rs.getString("product_name"));
                    item.setSize(rs.getString("size"));
                    item.setColor(rs.getString("color"));

                    items.add(item);
                }

            } catch (Exception e) {
                e.printStackTrace();
            }

            return items;
        }
        
        @Override
        public boolean saveOrderItems(int orderId, int userId) {

            boolean saved = false;

            String sql =
                "INSERT INTO order_items(order_id, variant_id, quantity, price, total_price) " +
                "SELECT ?, ci.variant_id, ci.quantity, ci.price, (ci.quantity * ci.price) " +
                "FROM cart_items ci " +
                "JOIN cart c ON ci.cart_id = c.id " +
                "WHERE c.user_id = ?";

            try {

                Connection con = DBConnection.getConnection();

                PreparedStatement ps = con.prepareStatement(sql);

                ps.setInt(1, orderId);
                ps.setInt(2, userId);

                saved = ps.executeUpdate() > 0;

            } catch (Exception e) {
                e.printStackTrace();
            }

            return saved;
        }

        @Override
        public boolean updateOrderStatus(int orderId, String status) {

            boolean updated = false;

            String sql = "UPDATE orders SET order_status=? WHERE id=?";

            try {

                Connection con = DBConnection.getConnection();

                PreparedStatement ps = con.prepareStatement(sql);

                ps.setString(1, status);
                ps.setInt(2, orderId);

                updated = ps.executeUpdate() > 0;

            } catch (Exception e) {
                e.printStackTrace();
            }

            return updated;
        }
        
        @Override
        public boolean deleteOrder(int orderId) {

            boolean deleted = false;

            String deleteItemsSql = "DELETE FROM order_items WHERE order_id=?";
            String deleteOrderSql = "DELETE FROM orders WHERE id=?";

            try {

                Connection con = DBConnection.getConnection();

                PreparedStatement ps1 = con.prepareStatement(deleteItemsSql);
                ps1.setInt(1, orderId);
                ps1.executeUpdate();

                PreparedStatement ps2 = con.prepareStatement(deleteOrderSql);
                ps2.setInt(1, orderId);

                deleted = ps2.executeUpdate() > 0;

            } catch (Exception e) {
                e.printStackTrace();
            }

            return deleted;
        }
}