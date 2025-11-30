package com.TrekGuide.controller;

import com.TrekGuide.service.UserService;

public class RegisterController {

    private final UserService userService = new UserService();

    // Метод тепер приймає 4 аргументи: username, email, password, ROLE
    public String handleRegister(String username, String email, String password, String role) {
        // Передаємо вибрану роль у сервіс
        if (userService.registerUser(username, email, password, role)) {
            return "LOGIN_VIEW";
        } else {
            return "REGISTER_VIEW";
        }
    }

    public String handleBackToLogin() {
        return "LOGIN_VIEW";
    }
}