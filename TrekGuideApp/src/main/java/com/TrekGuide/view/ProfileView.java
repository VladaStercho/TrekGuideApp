package com.TrekGuide.view;

import com.TrekGuide.controller.ProfileController;
import com.TrekGuide.model.User;
import com.TrekGuide.util.SessionManager;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.geometry.Insets;
import javafx.geometry.Pos;

public class ProfileView {

    private Scene scene;
    private final Stage stage;
    private final Stage parentStage;
    private final ProfileController controller;
    private final User currentUser;

    private final PasswordField oldPasswordField = new PasswordField();
    private final PasswordField newPasswordField = new PasswordField();
    private final PasswordField confirmPasswordField = new PasswordField();
    private final ComboBox<String> themeComboBox = new ComboBox<>();
    private final Label messageLabel = new Label();
    private final Button changePasswordButton = new Button("Змінити Пароль");
    private final Button updateThemeButton = new Button("Оновити Тему");
    private final Button backButton = new Button("Назад");

    public ProfileView(Stage parentStage) {
        this.parentStage = parentStage;
        this.stage = new Stage();
        this.controller = new ProfileController();
        this.currentUser = controller.getCurrentUser();
        if (this.currentUser == null) {
            throw new IllegalStateException("Користувач не увійшов для відображення профілю.");
        }
        initialize();
    }

    private void initialize() {
        VBox mainContainer = new VBox(20);
        mainContainer.setPadding(new Insets(30));
        mainContainer.setAlignment(Pos.TOP_CENTER);
        mainContainer.getStyleClass().add("profile-container");

        Label titleLabel = new Label("Профіль користувача");
        titleLabel.getStyleClass().add("profile-title");

        VBox infoSection = createInfoSection();
        VBox passwordSection = createPasswordSection();
        VBox themeSection = createThemeSection();

        messageLabel.getStyleClass().add("message-label");
        messageLabel.setWrapText(true);

        backButton.getStyleClass().add("back-button");
        backButton.setOnAction(e -> handleBack());

        mainContainer.getChildren().addAll(
                titleLabel,
                infoSection,
                new Separator(),
                passwordSection,
                new Separator(),
                themeSection,
                messageLabel,
                backButton
        );

        scene = new Scene(mainContainer, 500, 650);
        applyTheme();
        stage.setScene(scene);
    }

    private VBox createInfoSection() {
        VBox section = new VBox(10);
        section.getStyleClass().add("profile-section");

        Label sectionTitle = new Label("Інформація про акаунт");
        sectionTitle.getStyleClass().add("section-title");

        GridPane grid = new GridPane();
        grid.setHgap(15);
        grid.setVgap(12);
        grid.getStyleClass().add("info-grid");

        Label usernameLabel = new Label("Логін:");
        usernameLabel.getStyleClass().add("info-label");
        Label usernameValue = new Label(currentUser.getUsername());
        usernameValue.getStyleClass().add("info-value");

        Label emailLabel = new Label("Email:");
        emailLabel.getStyleClass().add("info-label");
        Label emailValue = new Label(currentUser.getEmail());
        emailValue.getStyleClass().add("info-value");

        Label roleLabel = new Label("Роль:");
        roleLabel.getStyleClass().add("info-label");
        Label roleValue = new Label(currentUser.getRole());
        roleValue.getStyleClass().add("info-value");

        grid.add(usernameLabel, 0, 0);
        grid.add(usernameValue, 1, 0);
        grid.add(emailLabel, 0, 1);
        grid.add(emailValue, 1, 1);
        grid.add(roleLabel, 0, 2);
        grid.add(roleValue, 1, 2);

        section.getChildren().addAll(sectionTitle, grid);
        return section;
    }

    private VBox createPasswordSection() {
        VBox section = new VBox(10);
        section.getStyleClass().add("profile-section");

        Label sectionTitle = new Label("Зміна пароля");
        sectionTitle.getStyleClass().add("section-title");

        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(12);

        oldPasswordField.setPromptText("Введіть старий пароль");
        oldPasswordField.getStyleClass().add("profile-input");

        newPasswordField.setPromptText("Введіть новий пароль");
        newPasswordField.getStyleClass().add("profile-input");

        confirmPasswordField.setPromptText("Підтвердіть новий пароль");
        confirmPasswordField.getStyleClass().add("profile-input");

        grid.add(new Label("Старий пароль:"), 0, 0);
        grid.add(oldPasswordField, 1, 0);
        grid.add(new Label("Новий пароль:"), 0, 1);
        grid.add(newPasswordField, 1, 1);
        grid.add(new Label("Підтвердження:"), 0, 2);
        grid.add(confirmPasswordField, 1, 2);

        changePasswordButton.getStyleClass().add("action-button");
        changePasswordButton.setOnAction(e -> handleChangePassword());

        section.getChildren().addAll(sectionTitle, grid, changePasswordButton);
        return section;
    }

    private VBox createThemeSection() {
        VBox section = new VBox(10);
        section.getStyleClass().add("profile-section");

        Label sectionTitle = new Label("Налаштування теми");
        sectionTitle.getStyleClass().add("section-title");

        themeComboBox.getItems().addAll("default", "dark", "light");
        themeComboBox.setValue(currentUser.getThemeName());
        themeComboBox.getStyleClass().add("theme-combo");
        themeComboBox.setMaxWidth(Double.MAX_VALUE);

        updateThemeButton.getStyleClass().add("action-button");
        updateThemeButton.setOnAction(e -> handleUpdateTheme());

        section.getChildren().addAll(sectionTitle, themeComboBox, updateThemeButton);
        return section;
    }

    private void handleChangePassword() {
        String oldP = oldPasswordField.getText().trim();
        String newP = newPasswordField.getText().trim();
        String confirmP = confirmPasswordField.getText().trim();

        messageLabel.setText("");
        messageLabel.getStyleClass().removeAll("success-message", "error-message");

        if (oldP.isEmpty() || newP.isEmpty() || confirmP.isEmpty()) {
            showError("Всі поля мають бути заповнені.");
            return;
        }

        if (controller.handleChangePassword(oldP, newP, confirmP)) {
            showSuccess("Пароль успішно змінено!");
            oldPasswordField.clear();
            newPasswordField.clear();
            confirmPasswordField.clear();
        } else {
            showError("Помилка: Перевірте старий пароль або підтвердження.");
        }
    }

    private void handleUpdateTheme() {
        String newTheme = themeComboBox.getValue();

        messageLabel.setText("");
        messageLabel.getStyleClass().removeAll("success-message", "error-message");

        if (controller.handleUpdateTheme(newTheme)) {
            applyTheme();
            showSuccess("Тему успішно оновлено!");
        } else {
            showError("Помилка при оновленні теми.");
        }
    }

    private void handleBack() {
        stage.close();
    }

    private void showSuccess(String message) {
        messageLabel.setText(message);
        messageLabel.getStyleClass().add("success-message");
    }

    private void showError(String message) {
        messageLabel.setText(message);
        messageLabel.getStyleClass().add("error-message");
    }

    private void applyTheme() {
        String themePath = "/styles/" + SessionManager.getCurrentThemeName() + ".css";
        scene.getStylesheets().clear();
        if (getClass().getResource(themePath) != null) {
            scene.getStylesheets().add(getClass().getResource(themePath).toExternalForm());
        }
    }

    public void show() {
        stage.setTitle("Профіль користувача");
        stage.initOwner(parentStage);
        stage.initModality(Modality.WINDOW_MODAL);
        applyTheme();
        stage.showAndWait();
    }
}
