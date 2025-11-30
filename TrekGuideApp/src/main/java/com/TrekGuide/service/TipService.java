package com.TrekGuide.service;

import com.TrekGuide.dao.CategoryDAO;
import com.TrekGuide.dao.TipDAO;
import com.TrekGuide.model.Tip;
import com.TrekGuide.model.Category;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.List;

public class TipService {

    private final TipDAO tipDAO = new TipDAO();
    private final CategoryDAO categoryDAO = new CategoryDAO();

    public boolean saveTip(int authorId, String title, String content, String categoryName) throws SQLException {
        Category category = categoryDAO.findByName(categoryName);
        if (category == null) {
            return false;
        }

        Tip tip = new Tip();
        tip.setAuthorId(authorId);
        tip.setTitle(title);
        tip.setContent(content);
        tip.setCategoryId(category.getId());
        tip.setCreatedAt(LocalDateTime.now());
        tip.setLikeCount(0);

        return tipDAO.save(tip);
    }

    public boolean toggleTipLike(int userId, int tipId) throws SQLException {
        return tipDAO.toggleLike(userId, tipId);
    }

    // ВИПРАВЛЕНО: Повертає список рядків (імен)
    public List<String> getAllCategoryNames() throws SQLException {
        return categoryDAO.findAllNames();
    }

    public List<Tip> getAllTips() throws SQLException {
        return tipDAO.findAllWithDetails();
    }
}