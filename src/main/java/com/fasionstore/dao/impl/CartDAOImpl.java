package com.fasionstore.dao.impl;

import com.fasionstore.dao.CartDAO;
import com.fasionstore.model.Product;
import com.fasionstore.model.ProductVariant;
import com.fasionstore.model.Cart;
import com.fasionstore.model.CartItem;
import com.fasionstore.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CartDAOImpl implements CartDAO {

    // 🛒 Get Cart by User ID
    @Override
    public Cart getCartByUserId(int userId) {
        String sql = "SELECT * FROM cart WHERE user_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                Cart cart = new Cart();
                cart.setId(rs.getInt("id"));
                cart.setUserId(rs.getInt("user_id"));
                cart.setCreatedAt(rs.getTimestamp("created_at"));
                cart.setUpdatedAt(rs.getTimestamp("updated_at"));
                return cart;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    // 🛒 Create Cart
    @Override
    public boolean createCart(int userId) {
        String sql = "INSERT INTO cart (user_id) VALUES (?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);
            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    // ➕ Add to Cart
    @Override
    public boolean addToCart(int userId, int variantId, int quantity) {

        Cart cart = getCartByUserId(userId);

        // If cart doesn't exist → create it
        if (cart == null) {
            createCart(userId);
            cart = getCartByUserId(userId);
        }

        String sql = "INSERT INTO cart_items (cart_id, variant_id, quantity, price) VALUES (?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, cart.getId());
            ps.setInt(2, variantId);
            ps.setInt(3, quantity);
            ps.setDouble(4, getVariantPrice(variantId)); // fetch price

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    // 🔄 Update Cart Item
    @Override
    public boolean updateCartItem(int cartItemId, int quantity) {
        String sql = "UPDATE cart_items SET quantity=? WHERE id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, quantity);
            ps.setInt(2, cartItemId);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    // ❌ Remove Cart Item
    @Override
    public boolean removeCartItem(int cartItemId) {
        String sql = "DELETE FROM cart_items WHERE id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, cartItemId);
            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    // 📋 Get Cart Items
    @Override
    public List<CartItem> getCartItems(int userId) {
        List<CartItem> list = new ArrayList<>();

        String sql =
        		"SELECT ci.*, " +
        		"p.name AS product_name, " +
        		"pv.size, pv.color " +

        		"FROM cart_items ci " +

        		"JOIN cart c ON ci.cart_id = c.id " +

        		"JOIN product_variants pv ON ci.variant_id = pv.id " +

        		"JOIN products p ON pv.product_id = p.id " +

        		"WHERE c.user_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                CartItem item = new CartItem();

                item.setId(rs.getInt("id"));

                item.setCartId(rs.getInt("cart_id"));

                item.setVariantId(rs.getInt("variant_id"));

                item.setQuantity(rs.getInt("quantity"));

                item.setPrice(rs.getDouble("price"));

                item.setAddedAt(rs.getTimestamp("added_at"));

                // PRODUCT OBJECT

                Product product = new Product();

                product.setName(rs.getString("product_name"));

                // VARIANT OBJECT

                ProductVariant variant = new ProductVariant();

                variant.setSize(rs.getString("size"));

                variant.setColor(rs.getString("color"));

                // SET OBJECTS

                item.setProduct(product);

                item.setVariant(variant);

                // TOTAL PRICE

                item.setTotalPrice(
                    item.getPrice() * item.getQuantity()
                );

                list.add(item);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    // 🧹 Clear Cart
    @Override
    public boolean clearCart(int userId) {

        boolean cleared = false;

        String sql =
            "DELETE ci FROM cart_items ci " +
            "JOIN cart c ON ci.cart_id = c.id " +
            "WHERE c.user_id = ?";

        try {
            java.sql.Connection con = com.fasionstore.util.DBConnection.getConnection();

            java.sql.PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, userId);

            cleared = ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return cleared;
    }

    // 🔍 Helper: Get Variant Price
    private double getVariantPrice(int variantId) {
        String sql = "SELECT price FROM product_variants WHERE id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, variantId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getDouble("price");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return 0;
    }
}