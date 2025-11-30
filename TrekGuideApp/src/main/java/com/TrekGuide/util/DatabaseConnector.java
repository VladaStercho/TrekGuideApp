package com.TrekGuide.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnector {
    // !!! ЗМІНІТЬ ЦІ ДАНІ НА ВАШІ !!!
    private static final String URL = "jdbc:postgresql://localhost:5432/trek_db"; // Або ваша назва БД
    private static final String USER = "postgres"; // Ваш логін до БД
    private static final String PASSWORD = "8888"; // Ваш пароль до БД

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}