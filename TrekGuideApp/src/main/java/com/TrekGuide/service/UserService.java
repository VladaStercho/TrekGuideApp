package com.TrekGuide.service;

import com.TrekGuide.dao.UserDAO;
import com.TrekGuide.model.User;
import com.TrekGuide.util.HashUtil;
import java.sql.SQLException;

public class UserService {

    private final UserDAO userDAO = new UserDAO();

    public boolean registerUser(String username, String email, String rawPassword, String role) {
        try {
            // !!! ВИПРАВЛЕНО: Викликаємо findByEmail, бо такий метод є в UserDAO !!!
            if (userDAO.findByEmail(email) != null) {
                return false; // Такий email вже існує
            }

            // Перевірка на унікальність логіну
            if (userDAO.isUsernameTaken(username)) {
                return false; // Такий логін вже існує
            }

            User user = new User();
            user.setUsername(username);
            user.setEmail(email);
            user.setRole(role != null ? role : "USER");
            user.setPasswordHash(HashUtil.hashPassword(rawPassword));
            user.setEmailConfirmed(true);
            user.setThemeName("default");

            return userDAO.save(user);

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}