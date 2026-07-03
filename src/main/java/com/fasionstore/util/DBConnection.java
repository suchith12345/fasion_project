package com.fasionstore.util;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    private static final String URL = "jdbc:mysql://localhost:3306/fashion_store";
    private static final String USERNAME = "root";
    private static final String PASSWORD = "root123";

    public static Connection getConnection() {

        Connection con = null;

        try {
        	Class.forName("com.mysql.cj.jdbc.Driver");

            con = DriverManager.getConnection(URL, USERNAME, PASSWORD);

            System.out.println("DB CONNECTED SUCCESSFULLY");

        } catch (Exception e) {
            e.printStackTrace();
        }

        return con;
    }
}