package com.TrekGuide.controller;

import com.TrekGuide.dao.UserDAO;
import com.TrekGuide.model.User;
import com.TrekGuide.util.HashUtil;
import com.TrekGuide.util.SessionManager;
import java.sql.SQLException;

public class LoginController {
    private final UserDAO userDAO = new UserDAO();

    public String handleLogin(String email, String password) {
        try {
            // Тепер цей метод існує в UserDAO
            User user = userDAO.findByEmail(email);

            if (user == null) {
                return "INVALID_CREDENTIALS";
            }

            if (HashUtil.verifyPassword(password, user.getPasswordHash())) {

                if (!user.isEmailConfirmed()) {
                    return "EMAIL_NOT_CONFIRMED";
                }

                SessionManager.setCurrentUser(user);

                switch (user.getRole()) {
                    case "ADMIN":
                        return "ADMIN_DASHBOARD";
                    default:
                        return "MAIN_USER_VIEW";
                }
            } else {
                return "INVALID_CREDENTIALS";
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return "ERROR";
        }
    }
}