package com.TrekGuide.view;

import com.TrekGuide.controller.LoginController;
import com.TrekGuide.util.SessionManager;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.ColumnConstraints;
import javafx.geometry.Insets;
import javafx.geometry.Pos;

public class LoginView {

    private Scene scene;
    private final Stage stage;
    private final LoginController controller;
    private final TextField usernameField = new TextField();
    private final PasswordField passwordField = new PasswordField();
    private final Button loginButton = new Button("Увійти");
    private final Button registerButton = new Button("Реєстрація");
    private final Label messageLabel = new Label();

    public LoginView(Stage stage) {
        this.stage = stage;
        this.controller = new LoginController();
        initialize();
    }

    private void initialize() {
        VBox mainContainer = new VBox(20);
        mainContainer.setAlignment(Pos.CENTER);
        mainContainer.setPadding(new Insets(40));

        Label titleLabel = new Label("Авторизація");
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

        Label emailLabel = new Label("Email:");
        emailLabel.getStyleClass().add("info-label");
        formGrid.add(emailLabel, 0, 0);
        formGrid.add(usernameField, 1, 0);

        Label passwordLabel = new Label("Пароль:");
        passwordLabel.getStyleClass().add("info-label");
        formGrid.add(passwordLabel, 0, 1);
        formGrid.add(passwordField, 1, 1);

        messageLabel.getStyleClass().add("message-label");
        messageLabel.setWrapText(true);
        formGrid.add(messageLabel, 0, 2, 2, 1);

        loginButton.getStyleClass().add("action-button");
        registerButton.getStyleClass().add("back-button");

        loginButton.setOnAction(e -> handleLogin());
        registerButton.setOnAction(e -> handleRegisterNavigation());

        formGrid.add(loginButton, 1, 3);
        formGrid.add(registerButton, 0, 3);

        mainContainer.getChildren().addAll(titleLabel, formGrid);

        scene = new Scene(mainContainer, 450, 350);
        applyTheme();
        stage.setScene(scene);
    }

    private void handleLogin() {
        String email = usernameField.getText().trim();
        String password = passwordField.getText().trim();

        messageLabel.setText("");
        messageLabel.getStyleClass().removeAll("success-message", "error-message");

        if (email.isEmpty() || password.isEmpty()) {
            messageLabel.setText("Помилка: Заповніть всі поля.");
            messageLabel.getStyleClass().add("error-message");
            return;
        }

        String nextView = controller.handleLogin(email, password);

        if (nextView.equals("MAIN_USER_VIEW") || nextView.equals("ADMIN_DASHBOARD")) {
            new MainUserView(stage).show();
        } else if (nextView.equals("INVALID_CREDENTIALS")) {
            messageLabel.setText("Помилка: Неправильний Email або пароль.");
            messageLabel.getStyleClass().add("error-message");
        } else {
            messageLabel.setText("Невідома помилка входу.");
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

    private void handleRegisterNavigation() {
        new RegisterView(stage).show();
    }

    public void show() {
        stage.setTitle("Авторизація");
        applyTheme();
        stage.show();
    }
}
