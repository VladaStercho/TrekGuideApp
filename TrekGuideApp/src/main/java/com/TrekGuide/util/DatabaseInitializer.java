package com.TrekGuide.util;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseInitializer {
    public static void main(String[] args) {
        String createUsers = "CREATE TABLE IF NOT EXISTS users (" +
                "id SERIAL PRIMARY KEY, " + // Для MySQL використовуйте INT AUTO_INCREMENT
                "username VARCHAR(50) NOT NULL UNIQUE, " +
                "email VARCHAR(100) NOT NULL UNIQUE, " +
                "password_hash VARCHAR(255) NOT NULL, " +
                "role VARCHAR(20) DEFAULT 'USER', " +
                "theme_name VARCHAR(20) DEFAULT 'default', " +
                "is_email_confirmed BOOLEAN DEFAULT TRUE)";

        String createCategories = "CREATE TABLE IF NOT EXISTS categories (" +
                "id SERIAL PRIMARY KEY, " +
                "name VARCHAR(50) UNIQUE NOT NULL)";

        String createTips = "CREATE TABLE IF NOT EXISTS tips (" +
                "id SERIAL PRIMARY KEY, " +
                "author_id INT NOT NULL, " +
                "category_id INT NOT NULL, " +
                "title VARCHAR(150), " +
                "content TEXT, " +
                "like_count INT DEFAULT 0, " +
                "created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP, " +
                "FOREIGN KEY (author_id) REFERENCES users(id), " +
                "FOREIGN KEY (category_id) REFERENCES categories(id))";

        String insertCats = "INSERT INTO categories (name) VALUES ('Trekking'), ('Gear'), ('Safety') ON CONFLICT DO NOTHING";

        try (Connection conn = DatabaseConnector.getConnection();
             Statement stmt = conn.createStatement()) {
            stmt.execute(createUsers);
            stmt.execute(createCategories);
            stmt.execute(createTips);
            stmt.execute(insertCats);
            System.out.println("✅ База даних успішно ініціалізована!");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}