package com.TrekGuide.dao;

import com.TrekGuide.model.Tip;
import com.TrekGuide.util.DatabaseConnector;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.time.LocalDateTime;

public class TipDAO {

    private Tip mapTip(ResultSet rs) throws SQLException {
        Tip tip = new Tip();
        tip.setId(rs.getInt("id"));
        tip.setAuthorId(rs.getInt("author_id"));
        tip.setCategoryId(rs.getInt("category_id"));
        tip.setTitle(rs.getString("title"));
        tip.setContent(rs.getString("content"));

        Timestamp ts = rs.getTimestamp("created_at");
        if (ts != null) {
            tip.setCreatedAt(ts.toLocalDateTime()); // ВИПРАВЛЕНО: setCreatedAt
        } else {
            tip.setCreatedAt(LocalDateTime.now());
        }

        tip.setLikeCount(rs.getInt("like_count"));

        try {
            tip.setAuthorName(rs.getString("username"));
            tip.setCategoryName(rs.getString("category_name"));
        } catch (SQLException ignored) {}
        return tip;
    }

    public boolean save(Tip tip) throws SQLException {
        String sql = "INSERT INTO tips (author_id, category_id, title, content, created_at, like_count) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseConnector.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setInt(1, tip.getAuthorId());
            stmt.setInt(2, tip.getCategoryId());
            stmt.setString(3, tip.getTitle());
            stmt.setString(4, tip.getContent());
            stmt.setTimestamp(5, Timestamp.valueOf(tip.getCreatedAt() != null ? tip.getCreatedAt() : LocalDateTime.now()));
            stmt.setInt(6, tip.getLikeCount());

            int affectedRows = stmt.executeUpdate();

            if (affectedRows > 0) {
                try (ResultSet rs = stmt.getGeneratedKeys()) {
                    if (rs.next()) {
                        tip.setId(rs.getInt(1));
                    }
                }
                return true;
            }
            return false;
        }
    }

    public List<Tip> findAllWithDetails() throws SQLException {
        String sql = "SELECT t.*, u.username, c.name AS category_name " +
                "FROM tips t " +
                "JOIN users u ON t.author_id = u.id " +
                "JOIN categories c ON t.category_id = c.id " +
                "ORDER BY t.created_at DESC";

        List<Tip> tips = new ArrayList<>();
        try (Connection conn = DatabaseConnector.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                tips.add(mapTip(rs));
            }
        }
        return tips;
    }

    // ВИПРАВЛЕНО: Логіка заглушки для лайка
    public boolean toggleLike(int userId, int tipId) throws SQLException {
        // Припускаємо, що RatingDAO ще не існує, але нам потрібна логіка, що кидає SQLException
        String sql = "INSERT INTO ratings (user_id, tip_id) VALUES (?, ?) ON CONFLICT DO NOTHING";
        try (Connection conn = DatabaseConnector.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, userId);
            stmt.setInt(2, tipId);

            return stmt.executeUpdate() > 0;
        }
    }
}