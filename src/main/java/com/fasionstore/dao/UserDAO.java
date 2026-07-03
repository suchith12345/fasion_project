package com.fasionstore.dao;

import com.fasionstore.model.User;
import java.util.List;

public interface UserDAO {

    // 🔐 Authentication
    boolean registerUser(User user);
    User loginUser(String email, String password);

    // 👤 User Management
    User getUserById(int id);
    User getUserByEmail(String email);
    boolean updateUser(User user);
    boolean deleteUser(int id);

    // 📋 Admin / Utility (optional but useful)
    List<User> getAllUsers();
}
