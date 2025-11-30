package com.TrekGuide.model;

public class User {
    private int id;
    private String username;
    private String email;
    private String passwordHash;
    private String role;
    private String themeName;

    private boolean isEmailConfirmed = true;
    private String confirmationCode;
    private long codeExpiryTime;

    public User() {}

    // --- Getters and Setters ---
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    // ВИПРАВЛЕНО: Використовуємо getPasswordHash, а не getPassword
    public String getPasswordHash() { return passwordHash; }
    public void setPasswordHash(String passwordHash) { this.passwordHash = passwordHash; }

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }

    // ВИПРАВЛЕНО: Використовуємо getThemeName
    public void setThemeName(String themeName) { this.themeName = themeName; }
    public String getThemeName() { return this.themeName; }

    public boolean isEmailConfirmed() { return isEmailConfirmed; }
    public void setEmailConfirmed(boolean emailConfirmed) { this.isEmailConfirmed = emailConfirmed; }
    public String getConfirmationCode() { return confirmationCode; }
    public void setConfirmationCode(String confirmationCode) { this.confirmationCode = confirmationCode; }
    public long getCodeExpiryTime() { return codeExpiryTime; }
    public void setCodeExpiryTime(long codeExpiryTime) { this.codeExpiryTime = codeExpiryTime; }
}