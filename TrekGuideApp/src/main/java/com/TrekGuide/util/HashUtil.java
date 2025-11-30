package com.TrekGuide.util;

import org.mindrot.jbcrypt.BCrypt;

public class HashUtil {

    // Сіль генерується автоматично, складність 12
    public static String hashPassword(String password) {
        return BCrypt.hashpw(password, BCrypt.gensalt(12));
    }

    public static boolean verifyPassword(String password, String hash) {
        return BCrypt.checkpw(password, hash);
    }
}
// ПРИМІТКА: Для роботи цього класу потрібна бібліотека jbcrypt у pom.xml або build.gradle.