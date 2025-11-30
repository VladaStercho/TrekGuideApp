package com.TrekGuide.controller;

import com.TrekGuide.service.TipService;
import com.TrekGuide.util.SessionManager;
import com.TrekGuide.view.NewTipView;
import javafx.scene.control.Alert;

import java.sql.SQLException;
import java.util.List;

public class NewTipController {

    private final NewTipView view;
    private final TipService tipService = new TipService();

    public NewTipController(NewTipView view) {
        this.view = view;
    }

    // ВИПРАВЛЕНО: Метод повертає список рядків, а не лізе в ComboBox
    public List<String> loadCategoryNames() {
        try {
            return tipService.getAllCategoryNames();
        } catch (SQLException e) {
            showAlert(Alert.AlertType.ERROR, "Помилка БД", "Не вдалося завантажити категорії.");
            e.printStackTrace();
            return List.of();
        }
    }

    public void handleSaveTip(String title, String content, String categoryName, MainUserController mainUserController) {
        if (title == null || title.trim().isEmpty() ||
                content == null || content.trim().isEmpty() ||
                categoryName == null || categoryName.isEmpty()) {
            showAlert(Alert.AlertType.WARNING, "Помилка", "Усі поля мають бути заповнені.");
            return;
        }

        if (!SessionManager.isLoggedIn()) {
            showAlert(Alert.AlertType.ERROR, "Помилка", "Потрібна авторизація.");
            return;
        }

        try {
            int authorId = SessionManager.getCurrentUserId();
            if (authorId == -1) {
                showAlert(Alert.AlertType.ERROR, "Помилка", "Помилка сесії.");
                return;
            }

            boolean success = tipService.saveTip(authorId, title, content, categoryName);

            if (success) {
                showAlert(Alert.AlertType.INFORMATION, "Успіх", "Порада успішно збережена.");

                // Оновлюємо головне вікно
                if (mainUserController != null) {
                    mainUserController.loadTips();
                }
                // Закриваємо вікно
                view.getStage().close();
            } else {
                showAlert(Alert.AlertType.ERROR, "Помилка", "Не вдалося зберегти пораду.");
            }

        } catch (SQLException e) {
            showAlert(Alert.AlertType.ERROR, "Помилка бази даних", "Збій підключення.");
            e.printStackTrace();
        }
    }

    private void showAlert(Alert.AlertType type, String title, String message) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}