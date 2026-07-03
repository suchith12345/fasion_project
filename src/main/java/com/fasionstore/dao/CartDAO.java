package com.fasionstore.dao;

import com.fasionstore.model.Cart;
import com.fasionstore.model.CartItem;
import java.util.List;

public interface CartDAO {

    // 🛒 Cart
    Cart getCartByUserId(int userId);
    boolean createCart(int userId);

    // 🧾 Cart Items
    boolean addToCart(int userId, int variantId, int quantity);
    boolean updateCartItem(int cartItemId, int quantity);
    boolean removeCartItem(int cartItemId);

    List<CartItem> getCartItems(int userId);
    

    // 🧹 Clear cart
    boolean clearCart(int userId);
}