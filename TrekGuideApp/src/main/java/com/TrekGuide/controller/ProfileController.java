package com.TrekGuide.controller;

import com.TrekGuide.model.User;
import com.TrekGuide.service.ProfileService;
import com.TrekGuide.util.SessionManager;

public class ProfileController {

    private final ProfileService profileService = new ProfileService();

    public User getCurrentUser() {
        return SessionManager.getCurrentUser();
    }

    // ВИПРАВЛЕНО: handleUpdateTheme
    public boolean handleUpdateTheme(String newTheme) {
        User user = SessionManager.getCurrentUser();
        if (user != null) {
            boolean success = profileService.changeTheme(user.getId(), newTheme);
            if (success) {
                user.setThemeName(newTheme);
                return true;
            }
        }
        return false;
    }

    // ВИПРАВЛЕНО: handleChangePassword
    public boolean handleChangePassword(String oldPassword, String newPassword, String confirmPassword) {
        if (!newPassword.equals(confirmPassword)) {
            return false;
        }
        User user = SessionManager.getCurrentUser();
        if (user != null) {
            // ВИПРАВЛЕНО: int ID
            return profileService.changePassword(user.getId(), oldPassword, newPassword);
        }
        return false;
    }
}