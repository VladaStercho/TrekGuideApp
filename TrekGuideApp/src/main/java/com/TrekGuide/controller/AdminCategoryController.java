package com.TrekGuide.controller;

import com.TrekGuide.dao.CategoryDAO;
import com.TrekGuide.model.Category;
import com.TrekGuide.view.AdminCategoryView;
import javafx.scene.control.Alert;
import javafx.scene.control.SelectionMode;
import java.sql.SQLException;

public class AdminCategoryController {

    private final AdminCategoryView view;
    private final CategoryDAO categoryDAO = new CategoryDAO();

    public AdminCategoryController(AdminCategoryView view) {
        this.view = view;
        loadCategories();
        setupSelectionListener();
    }

    private void loadCategories() {
        try {
            // КРИТИЧНО: Виправлено getCategoriesTable
            view.getCategoriesTable().getItems().clear();
            view.getCategoriesTable().getItems().addAll(categoryDAO.findAll());
        } catch (SQLException e) {
            showAlert(Alert.AlertType.ERROR, "Помилка БД", "Не вдалося завантажити категорії.");
            e.printStackTrace();
        }
    }

    private void setupSelectionListener() {
        view.getCategoriesTable().getSelectionModel().setSelectionMode(SelectionMode.SINGLE);
        view.getCategoriesTable().getSelectionModel().selectedItemProperty().addListener((obs, oldSelection, newSelection) -> {
            if (newSelection != null) {
                // КРИТИЧНО: Виправлено getCategoryNameField
                view.getCategoryNameField().setText(newSelection.getName());
            } else {
                view.getCategoryNameField().clear();
            }
        });
    }

    public void handleCreate(String name) {
        // ... (логіка)
        showAlert(Alert.AlertType.INFORMATION, "Успіх", "Категорію додано."); // Заглушка
    }

    public void handleUpdate(String name) {
        // ... (логіка)
        showAlert(Alert.AlertType.INFORMATION, "Успіх", "Категорію оновлено."); // Заглушка
    }

    public void handleDelete() {
        // ... (логіка)
        showAlert(Alert.AlertType.INFORMATION, "Успіх", "Категорію видалено."); // Заглушка
    }

    private void showAlert(Alert.AlertType type, String title, String message) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}