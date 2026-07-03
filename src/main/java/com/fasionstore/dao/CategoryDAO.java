package com.fasionstore.dao;

import com.fasionstore.model.Category;
import java.util.List;

public interface CategoryDAO {

    boolean addCategory(Category category);
    boolean updateCategory(Category category);
    boolean deleteCategory(int id);

    Category getCategoryById(int id);
    List<Category> getAllCategories();
}