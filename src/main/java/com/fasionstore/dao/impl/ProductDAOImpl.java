package com.fasionstore.dao.impl;

import com.fasionstore.dao.ProductDAO;
import com.fasionstore.model.Product;
import com.fasionstore.model.ProductVariant;
import com.fasionstore.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProductDAOImpl implements ProductDAO {

    // 📦 Add Product
    @Override
    public boolean addProduct(Product product) {
        String sql = "INSERT INTO products (name, category, brand, description, material, gender, image, is_active) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, product.getName());
            ps.setString(2, product.getCategory());
            ps.setString(3, product.getBrand());
            ps.setString(4, product.getDescription());
            ps.setString(5, product.getMaterial());
            ps.setString(6, product.getGender());
            ps.setString(7, product.getImage());
            ps.setBoolean(8, product.isActive());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    // ✏️ Update Product
    @Override
    public boolean updateProduct(Product product) {
        String sql = "UPDATE products SET name=?, category=?, brand=?, description=?, material=?, gender=?, image=?, is_active=? WHERE id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, product.getName());
            ps.setString(2, product.getCategory());
            ps.setString(3, product.getBrand());
            ps.setString(4, product.getDescription());
            ps.setString(5, product.getMaterial());
            ps.setString(6, product.getGender());
            ps.setString(7, product.getImage());
            ps.setBoolean(8, product.isActive());
            ps.setInt(9, product.getId());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    // ❌ Delete Product
    @Override
    public boolean deleteProduct(int id) {
        String sql = "DELETE FROM products WHERE id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    // 🔍 Get Product by ID
    @Override
    public Product getProductById(int id) {
        String sql = "SELECT * FROM products WHERE id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return mapProduct(rs);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    // 📋 Get All Products
    @Override
    public List<Product> getAllProducts() {
        List<Product> list = new ArrayList<>();
        String sql = "SELECT * FROM products WHERE is_active=1";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(mapProduct(rs));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public List<Product> getProductsByCategory(String category) {

        List<Product> list = new ArrayList<>();

        String sql =
            "SELECT * FROM products " +
            "WHERE LOWER(TRIM(category)) = LOWER(TRIM(?)) " +
            "AND is_active = 1";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, category);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                list.add(mapProduct(rs));
            }

            System.out.println("DAO CATEGORY = " + category);
            System.out.println("DAO LIST SIZE = " + list.size());

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
    @Override
    public List<Product> getProductsByGender(String gender) {

        List<Product> list = new ArrayList<>();

        String sql =
            "SELECT * FROM products " +
            "WHERE LOWER(TRIM(gender)) = LOWER(TRIM(?)) " +
            "AND is_active = 1";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, gender);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                list.add(mapProduct(rs));
            }

            System.out.println("DAO GENDER = " + gender);
            System.out.println("DAO GENDER LIST SIZE = " + list.size());

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    // 🔁 Mapping Method
    private Product mapProduct(ResultSet rs) throws SQLException {
        Product p = new Product();

        p.setId(rs.getInt("id"));
        p.setName(rs.getString("name"));
        p.setCategory(rs.getString("category"));
        p.setBrand(rs.getString("brand"));
        p.setDescription(rs.getString("description"));
        p.setMaterial(rs.getString("material"));
        p.setGender(rs.getString("gender"));
        p.setImage(rs.getString("image"));
        p.setActive(rs.getBoolean("is_active"));
        p.setCreatedAt(rs.getTimestamp("created_at"));

        return p;
    }

  

    public boolean addVariant(ProductVariant v) {
        String sql = "INSERT INTO product_variants (product_id, size, color, sku, price, discount_price, stock) VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, v.getProductId());
            ps.setString(2, v.getSize());
            ps.setString(3, v.getColor());
            ps.setString(4, v.getSku());
            ps.setDouble(5, v.getPrice());
            ps.setDouble(6, v.getDiscountPrice());
            ps.setInt(7, v.getStock());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public List<ProductVariant> getVariantsByProductId(int productId) {
        List<ProductVariant> list = new ArrayList<>();
        String sql = "SELECT * FROM product_variants WHERE product_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, productId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                ProductVariant v = new ProductVariant();

                v.setId(rs.getInt("id"));
                v.setProductId(rs.getInt("product_id"));
                v.setSize(rs.getString("size"));
                v.setColor(rs.getString("color"));
                v.setSku(rs.getString("sku"));
                v.setPrice(rs.getDouble("price"));
                v.setDiscountPrice(rs.getDouble("discount_price"));
                v.setStock(rs.getInt("stock"));
                v.setCreatedAt(rs.getTimestamp("created_at"));

                list.add(v);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
}
