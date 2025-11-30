package com.TrekGuide.view;

import com.TrekGuide.controller.MainUserController;
import com.TrekGuide.controller.NewTipController;
import com.TrekGuide.util.SessionManager;
import javafx.stage.Stage;
import javafx.stage.Modality;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import java.util.List;

public class NewTipView {

    private Scene scene;
    private final Stage stage;
    private final MainUserController mainUserController;
    private final NewTipController controller;

    private final TextField titleField = new TextField();
    private final TextArea contentArea = new TextArea();
    private final ComboBox<String> categoryComboBox = new ComboBox<>();
    private final Label messageLabel = new Label();
    private final Button saveButton = new Button("Зберегти Пораду");
    private final Button cancelButton = new Button("Скасувати");

    public NewTipView(Stage parentStage, MainUserController mainUserController) {
        this.stage = new Stage();
        this.mainUserController = mainUserController;
        this.controller = new NewTipController(this);
        initialize(parentStage);
        loadCategories();
    }

    private void initialize(Stage parentStage) {
        stage.setTitle("Нова Порада");
        stage.initModality(Modality.WINDOW_MODAL);
        stage.initOwner(parentStage);

        VBox mainContainer = new VBox(20);
        mainContainer.setPadding(new Insets(30));
        mainContainer.setAlignment(Pos.TOP_CENTER);
        mainContainer.getStyleClass().add("form-container");

        Label titleLabel = new Label("Створення нової поради");
        titleLabel.getStyleClass().add("form-title");

        GridPane formGrid = new GridPane();
        formGrid.setHgap(10);
        formGrid.setVgap(15);
        formGrid.setAlignment(Pos.CENTER);

        Label labelTitle = new Label("Заголовок:");
        labelTitle.getStyleClass().add("info-label");
        titleField.setPromptText("Введіть заголовок поради");
        titleField.setPrefWidth(350);
        formGrid.add(labelTitle, 0, 0);
        formGrid.add(titleField, 1, 0);

        Label labelCategory = new Label("Категорія:");
        labelCategory.getStyleClass().add("info-label");
        categoryComboBox.setPrefWidth(350);
        formGrid.add(labelCategory, 0, 1);
        formGrid.add(categoryComboBox, 1, 1);

        Label labelContent = new Label("Зміст:");
        labelContent.getStyleClass().add("info-label");
        contentArea.setPromptText("Введіть зміст поради");
        contentArea.setPrefWidth(350);
        contentArea.setPrefHeight(200);
        contentArea.setWrapText(true);
        formGrid.add(labelContent, 0, 2);
        formGrid.add(contentArea, 1, 2);

        messageLabel.getStyleClass().add("message-label");
        messageLabel.setWrapText(true);

        saveButton.getStyleClass().add("action-button");
        cancelButton.getStyleClass().add("back-button");

        saveButton.setOnAction(e -> handleSaveTip());
        cancelButton.setOnAction(e -> stage.close());

        VBox buttonBox = new VBox(10, saveButton, cancelButton);
        buttonBox.setAlignment(Pos.CENTER);

        mainContainer.getChildren().addAll(titleLabel, formGrid, messageLabel, buttonBox);

        scene = new Scene(mainContainer, 550, 550);
        applyTheme();
        stage.setScene(scene);
    }

    private void loadCategories() {
        List<String> categories = controller.loadCategoryNames();
        if (categories != null) {
            categoryComboBox.getItems().addAll(categories);
            if (!categories.isEmpty()) {
                categoryComboBox.setValue(categories.get(0));
            }
        }
    }

    private void handleSaveTip() {
        String title = titleField.getText().trim();
        String content = contentArea.getText().trim();
        String category = categoryComboBox.getValue();

        messageLabel.setText("");
        messageLabel.getStyleClass().removeAll("success-message", "error-message");

        if (title.isEmpty() || content.isEmpty() || category == null) {
            messageLabel.setText("Помилка: Заповніть всі поля!");
            messageLabel.getStyleClass().add("error-message");
            return;
        }

        controller.handleSaveTip(title, content, category, mainUserController);
    }

    private void applyTheme() {
        String themePath = "/styles/" + SessionManager.getCurrentThemeName() + ".css";
        scene.getStylesheets().clear();
        if (getClass().getResource(themePath) != null) {
            scene.getStylesheets().add(getClass().getResource(themePath).toExternalForm());
        }
    }

    public void showSuccess(String message) {
        messageLabel.setText(message);
        messageLabel.getStyleClass().add("success-message");
    }

    public void showError(String message) {
        messageLabel.setText(message);
        messageLabel.getStyleClass().add("error-message");
    }

    public void show() {
        applyTheme();
        stage.showAndWait();
    }

    public Stage getStage() {
        return stage;
    }
}
