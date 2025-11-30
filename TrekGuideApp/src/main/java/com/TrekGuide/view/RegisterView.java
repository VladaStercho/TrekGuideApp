package com.TrekGuide.view;

import com.TrekGuide.controller.RegisterController;
import com.TrekGuide.util.SessionManager;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.layout.Priority;
import javafx.scene.layout.ColumnConstraints;

public class RegisterView {

    private Scene scene;
    private final Stage stage;
    private final RegisterController controller;

    private final TextField usernameField = new TextField();
    private final TextField emailField = new TextField();
    private final PasswordField passwordField = new PasswordField();
    private final ComboBox<String> roleComboBox = new ComboBox<>();

    private final Button registerButton = new Button("Зареєструватись");
    private final Button backButton = new Button("Авторизація");
    private final Label messageLabel = new Label();

    public RegisterView(Stage stage) {
        this.stage = stage;
        this.controller = new RegisterController();
        initialize();
    }

    private void initialize() {
        VBox mainContainer = new VBox(20);
        mainContainer.setAlignment(Pos.CENTER);
        mainContainer.setPadding(new Insets(40));

        Label titleLabel = new Label("Реєстрація");
        titleLabel.getStyleClass().add("form-title");

        GridPane formGrid = new GridPane();
        formGrid.setPadding(new Insets(20));
        formGrid.setHgap(10);
        formGrid.setVgap(15);
        formGrid.getStyleClass().add("form-container");
        formGrid.setAlignment(Pos.CENTER);

        ColumnConstraints col1 = new ColumnConstraints();
        col1.setHgrow(Priority.NEVER);
        ColumnConstraints col2 = new ColumnConstraints();
        col2.setHgrow(Priority.ALWAYS);
        formGrid.getColumnConstraints().addAll(col1, col2);

        int row = 0;

        Label usernameLabel = new Label("Логін:");
        usernameLabel.getStyleClass().add("info-label");
        usernameField.setPromptText("Введіть логін");
        formGrid.add(usernameLabel, 0, row);
        formGrid.add(usernameField, 1, row++);

        Label emailLabel = new Label("Email:");
        emailLabel.getStyleClass().add("info-label");
        emailField.setPromptText("Введіть email");
        formGrid.add(emailLabel, 0, row);
        formGrid.add(emailField, 1, row++);

        Label passwordLabel = new Label("Пароль:");
        passwordLabel.getStyleClass().add("info-label");
        passwordField.setPromptText("Введіть пароль");
        formGrid.add(passwordLabel, 0, row);
        formGrid.add(passwordField, 1, row++);

        Label roleLabel = new Label("Роль:");
        roleLabel.getStyleClass().add("info-label");
        roleComboBox.getItems().addAll("USER", "ADMIN");
        roleComboBox.setValue("USER");
        roleComboBox.setMaxWidth(Double.MAX_VALUE);
        formGrid.add(roleLabel, 0, row);
        formGrid.add(roleComboBox, 1, row++);

        messageLabel.getStyleClass().add("message-label");
        messageLabel.setWrapText(true);
        formGrid.add(messageLabel, 0, row++, 2, 1);

        registerButton.getStyleClass().add("action-button");
        backButton.getStyleClass().add("back-button");

        registerButton.setOnAction(e -> handleRegister());
        backButton.setOnAction(e -> handleBackToLogin());

        formGrid.add(registerButton, 1, row);
        formGrid.add(backButton, 0, row);

        mainContainer.getChildren().addAll(titleLabel, formGrid);

        scene = new Scene(mainContainer, 480, 400);
        applyTheme();
        stage.setScene(scene);
    }

    private void handleRegister() {
        String username = usernameField.getText().trim();
        String email = emailField.getText().trim();
        String password = passwordField.getText().trim();
        String role = roleComboBox.getValue();

        messageLabel.setText("");
        messageLabel.getStyleClass().removeAll("success-message", "error-message");

        if (username.isEmpty() || email.isEmpty() || password.isEmpty()) {
            messageLabel.setText("Помилка: Всі поля мають бути заповнені.");
            messageLabel.getStyleClass().add("error-message");
            return;
        }

        String nextView = controller.handleRegister(username, email, password, role);

        if (nextView.equals("LOGIN_VIEW")) {
            messageLabel.setText("Реєстрація успішна! Тепер увійдіть.");
            messageLabel.getStyleClass().add("success-message");
            new LoginView(stage).show();
        } else if (nextView.equals("REGISTER_VIEW")) {
            messageLabel.setText("Помилка: Логін або Email вже зайняті.");
            messageLabel.getStyleClass().add("error-message");
        }
    }

    private void applyTheme() {
        String themePath = "/styles/" + SessionManager.getCurrentThemeName() + ".css";
        scene.getStylesheets().clear();
        if (getClass().getResource(themePath) != null) {
            scene.getStylesheets().add(getClass().getResource(themePath).toExternalForm());
        }
    }

    private void handleBackToLogin() {
        new LoginView(stage).show();
    }

    public void show() {
        stage.setTitle("Реєстрація");
        applyTheme();
        stage.show();
    }
}
