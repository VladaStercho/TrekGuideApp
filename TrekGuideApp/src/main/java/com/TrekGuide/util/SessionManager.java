package com.TrekGuide.util;

import com.TrekGuide.model.User;

public class SessionManager {
    private static User currentUser;
    public static final String ROLE_ADMIN = "ADMIN";

    // ВИПРАВЛЕНО: setCurrentUser
    public static void setCurrentUser(User user) {
        currentUser = user;
    }

    public static User getCurrentUser() {
        return currentUser;
    }

    // ВИПРАВЛЕНО: endSession без аргументів
    public static void endSession() {
        currentUser = null;
    }

    // ВИПРАВЛЕНО: isLoggedIn
    public static boolean isLoggedIn() {
        return currentUser != null;
    }

    // ВИПРАВЛЕНО: getCurrentUserId повертає int
    public static int getCurrentUserId() {
        return currentUser != null ? currentUser.getId() : -1;
    }

    public static String getCurrentThemeName() {
        return currentUser != null ? currentUser.getThemeName() : "default";
    }

    // ВИПРАВЛЕНО: isAdmin
    public static boolean isAdmin() {
        return currentUser != null && ROLE_ADMIN.equals(currentUser.getRole());
    }
}