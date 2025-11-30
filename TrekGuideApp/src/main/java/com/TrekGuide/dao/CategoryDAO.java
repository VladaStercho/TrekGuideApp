package com.TrekGuide.dao;

import com.TrekGuide.model.Category;
import com.TrekGuide.util.DatabaseConnector;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CategoryDAO {

    private Category mapCategory(ResultSet rs) throws SQLException {
        Category category = new Category();
        category.setId(rs.getInt("id"));
        category.setName(rs.getString("name"));
        return category;
    }

    public Category findByName(String name) throws SQLException {
        String sql = "SELECT * FROM categories WHERE name = ?";
        Category category = null;
        try (Connection conn = DatabaseConnector.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, name);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                category = mapCategory(rs);
            }
        }
        return category;
    }

    public List<String> findAllNames() throws SQLException {
        String sql = "SELECT name FROM categories";
        List<String> names = new ArrayList<>();
        try (Connection conn = DatabaseConnector.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                names.add(rs.getString("name"));
            }
        }
        return names;
    }

    // ВИПРАВЛЕНО: Додано findAll, як вимагає AdminCategoryController
    public List<Category> findAll() throws SQLException {
        String sql = "SELECT * FROM categories";
        List<Category> categories = new ArrayList<>();
        try (Connection conn = DatabaseConnector.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                categories.add(mapCategory(rs));
            }
        }
        return categories;
    }
}