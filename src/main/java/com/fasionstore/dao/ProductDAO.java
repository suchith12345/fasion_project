package com.fasionstore.dao;

import com.fasionstore.model.Product;
import java.util.List;

public interface ProductDAO {

    // 📦 Product CRUD
    boolean addProduct(Product product);
    boolean updateProduct(Product product);
    boolean deleteProduct(int id);

    // 🔍 Fetch
    Product getProductById(int id);
    List<Product> getAllProducts();

    // 🔎 Filters
    List<Product> getProductsByCategory(String category);
    List<Product> getProductsByGender(String gender);
}
