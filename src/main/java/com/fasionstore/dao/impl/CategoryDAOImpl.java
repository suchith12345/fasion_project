package com.fasionstore.dao.impl;

import com.fasionstore.dao.CategoryDAO;
import com.fasionstore.model.Category;
import com.fasionstore.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CategoryDAOImpl implements CategoryDAO {

    // ➕ Add Category
    @Override
    public boolean addCategory(Category category) {

        String sql = "INSERT INTO categories (name, description, image) VALUES (?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, category.getName());
            ps.setString(2, category.getDescription());
            ps.setString(3, category.getImage());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    // ✏️ Update Category
    @Override
    public boolean updateCategory(Category category) {

        String sql = "UPDATE categories SET name=?, description=?, image=? WHERE id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, category.getName());
            ps.setString(2, category.getDescription());
            ps.setString(3, category.getImage());
            ps.setInt(4, category.getId());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    // ❌ Delete Category
    @Override
    public boolean deleteCategory(int id) {

        String sql = "DELETE FROM categories WHERE id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    // 🔍 Get Category by ID
    @Override
    public Category getCategoryById(int id) {

        String sql = "SELECT * FROM categories WHERE id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return mapCategory(rs);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    // 📋 Get All Categories
    @Override
    public List<Category> getAllCategories() {

        List<Category> list = new ArrayList<>();
        String sql = "SELECT * FROM categories";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(mapCategory(rs));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    // 🔁 Mapping Method
    private Category mapCategory(ResultSet rs) throws SQLException {

        Category c = new Category();

        c.setId(rs.getInt("id"));
        c.setName(rs.getString("name"));
        c.setDescription(rs.getString("description"));
        c.setImage(rs.getString("image"));
        c.setCreatedAt(rs.getTimestamp("created_at"));

        return c;
    }
}