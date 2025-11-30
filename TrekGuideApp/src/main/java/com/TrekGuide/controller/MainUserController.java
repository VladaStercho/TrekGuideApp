package com.TrekGuide.controller;

import com.TrekGuide.service.TipService;
import com.TrekGuide.util.SessionManager;
import com.TrekGuide.view.MainUserView;
import javafx.scene.control.Alert;

import java.sql.SQLException;

/**
 * Контролер для головного вікна користувача (MainUserView).
 * Обробляє завантаження даних, вихід, дії користувача (наприклад, лайки).
 */
public class MainUserController {

    private final TipService tipService = new TipService();
    // Посилання на View, щоб контролер міг оновити таблицю
    private final MainUserView view;

    /**
     * Конструктор контролера.
     * @param view Посилання на MainUserView.
     */
    public MainUserController(MainUserView view) {
        this.view = view;
    }

    /**
     * Ініціює завантаження всіх порад і оновлює таблицю у View.
     */
    public void loadTips() {
        try {
            // view.updateTips очікує List<Tip>, і service.getAllTips() повертає List<Tip>
            view.updateTips(tipService.getAllTips());
        } catch (java.sql.SQLException e) {
            e.printStackTrace();
        }
    }

    /**
     * Обробляє подію "Оновити" (Refresh).
     */
    public void handleRefresh() {
        loadTips();
    }

    /**
     * Перевіряє, чи має поточний користувач права адміністратора.
     * @return true, якщо адміністратор.
     */
    public boolean isAdmin() {
        // ВИПРАВЛЕНО: Виклик методу із SessionManager
        return SessionManager.isAdmin();
    }

    /**
     * Завершує поточну сесію користувача.
     */
    public void handleLogout() {
        // ВИПРАВЛЕНО: Виклик методу із SessionManager
        SessionManager.endSession();
    }

    /**
     * Здійснює перемикання лайка (додавання/видалення) для поради.
     * @param tipId ID поради.
     * @return true, якщо операція пройшла успішно.
     */
    public boolean toggleLike(int tipId) {
        // ВИПРАВЛЕНО: Виклик getCurrentUserId повертає int
        int userId = SessionManager.getCurrentUserId();

        if (userId == -1) {
            showAlert(Alert.AlertType.WARNING, "Авторизація", "Для цієї дії потрібно увійти.");
            return false;
        }

        try {
            // ВИПРАВЛЕНО: Виклик toggleTipLike із TipService
            boolean success = tipService.toggleTipLike(userId, tipId);

            if (success) {
                // Оновлюємо список після успішного лайка/дизлайка
                loadTips();
                return true;
            }
            return false;

        } catch (SQLException e) {
            showAlert(Alert.AlertType.ERROR, "Помилка БД", "Не вдалося виконати операцію 'Лайк'.");
            e.printStackTrace();
            return false;
        }
    }

    // --- Методи-заглушки для навігації ---
    // Навігаційна логіка має бути реалізована у View, але контролер дає команду.

    /**
     * Сигналізує View про перехід до вікна створення нової поради.
     */
    public void handleNewTip() {
        // У MainUserView буде викликано new NewTipView(stage, this).show();
    }

    /**
     * Сигналізує View про перехід до вікна керування профілем.
     */
    public void handleProfile() {
        // У MainUserView буде викликано new ProfileView(stage).show();
    }

    /**
     * Сигналізує View про перехід до вікна керування категоріями (тільки для Admin).
     */
    public void handleManageCategories() {
        // У MainUserView буде викликано new AdminCategoryView(stage).show();
    }

    // --- Допоміжний метод ---
    private void showAlert(Alert.AlertType type, String title, String message) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}