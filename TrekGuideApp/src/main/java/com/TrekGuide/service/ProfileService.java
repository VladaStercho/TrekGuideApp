package com.TrekGuide.service;

import com.TrekGuide.dao.UserDAO;
import com.TrekGuide.model.User;
import com.TrekGuide.util.HashUtil;
import java.sql.SQLException;

public class ProfileService {
    private final UserDAO userDAO = new UserDAO();

    // ВИПРАВЛЕНО: int ID
    public boolean changePassword(int userId, String oldPassword, String newPassword) {
        try {
            User user = userDAO.findById(userId);

            if (user == null) {
                return false;
            }

            // ВИПРАВЛЕНО: user.getPasswordHash()
            if (!HashUtil.verifyPassword(oldPassword, user.getPasswordHash())) {
                return false;
            }

            String newPasswordHash = HashUtil.hashPassword(newPassword);

            return userDAO.updatePassword(userId, newPasswordHash);
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // ВИПРАВЛЕНО: int ID
    public boolean changeTheme(int userId, String newThemeName) {
        try {
            return userDAO.updateTheme(userId, newThemeName);
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}