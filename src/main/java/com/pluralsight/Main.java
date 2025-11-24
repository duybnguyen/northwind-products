package com.pluralsight;

import java.sql.*;

public class Main {
    public static void main(String[] args) {
        try (Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/northwind", "root", "")) {
            String query = "SELECT ProductName FROM products";

            PreparedStatement stmt = conn.prepareStatement(query);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                System.out.println(rs.getString("ProductName"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}