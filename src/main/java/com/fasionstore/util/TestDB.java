package com.fasionstore.util;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class TestDB {

    public static void main(String[] args) {

        try {
            Connection con = DBConnection.getConnection();

            if (con != null) {
                System.out.println("SUCCESS: Connected to fashion_store DB");
            }

            String sql = "SELECT id, name, category, brand FROM products";

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                System.out.println(
                    rs.getInt("id") + " | " +
                    rs.getString("name") + " | " +
                    rs.getString("category") + " | " +
                    rs.getString("brand")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}