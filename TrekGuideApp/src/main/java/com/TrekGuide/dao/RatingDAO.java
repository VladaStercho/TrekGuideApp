package com.TrekGuide.dao;
import com.TrekGuide.util.DatabaseConnector;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.UUID;

public class RatingDAO {
    // Усі поля DB_URL, DB_USER, DB_PASSWORD та метод getConnection() ВИДАЛЕНІ

    public boolean hasUserLiked(UUID userId, UUID tipId) throws SQLException {
        String sql = "SELECT COUNT(*) FROM ratings WHERE user_id = ? AND tip_id = ?";
        try (Connection conn = DatabaseConnector.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setObject(1, userId);
            stmt.setObject(2, tipId);
            try (ResultSet rs = stmt.executeQuery()) {
                // Якщо є рядок, то користувач вже лайкнув пораду
                return rs.next() && rs.getInt(1) > 0;
            }
        }
    }

    public void addLike(UUID userId, UUID tipId) throws SQLException {
        String sql = "INSERT INTO ratings (user_id, tip_id) VALUES (?, ?)";
        try (Connection conn = DatabaseConnector.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setObject(1, userId);
            stmt.setObject(2, tipId);
            stmt.executeUpdate();
        }
    }

    public void removeLike(UUID userId, UUID tipId) throws SQLException {
        String sql = "DELETE FROM ratings WHERE user_id = ? AND tip_id = ?";
        try (Connection conn = DatabaseConnector.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setObject(1, userId);
            stmt.setObject(2, tipId);
            stmt.executeUpdate();
        }
    }
}