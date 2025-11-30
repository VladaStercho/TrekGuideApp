package com.TrekGuide.view;

import com.TrekGuide.controller.AdminCategoryController;
import com.TrekGuide.model.Category;
import com.TrekGuide.util.SessionManager;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;

public class AdminCategoryView {

    private Scene scene;
    private final Stage stage;
    private final AdminCategoryController controller;

    private TableView<Category> categoriesTable;
    private TextField categoryNameField;

    public AdminCategoryView(Stage parentStage) {
        this.stage = new Stage();
        this.controller = new AdminCategoryController(this);
        initialize(parentStage);
    }

    private void initialize(Stage parentStage) {
        stage.setTitle("Керування категоріями");
        stage.initModality(Modality.WINDOW_MODAL);
        stage.initOwner(parentStage);

        VBox root = new VBox(15);
        root.setPadding(new Insets(20));
        root.setAlignment(Pos.TOP_CENTER);
        root.getStyleClass().add("modal-container");

        Label titleLabel = new Label("Список категорій");
        titleLabel.getStyleClass().add("section-title");

        categoriesTable = createCategoriesTable();
        HBox manageBox = createManageBox();

        root.getChildren().addAll(titleLabel, categoriesTable, new Separator(), manageBox);

        scene = new Scene(root, 400, 450);
        applyTheme();
        stage.setScene(scene);
    }

    private TableView<Category> createCategoriesTable() {
        TableView<Category> table = new TableView<>();

        TableColumn<Category, String> nameCol = new TableColumn<>("Назва категорії");
        nameCol.setCellValueFactory(new PropertyValueFactory<>("name"));
        nameCol.setPrefWidth(350);

        table.getColumns().add(nameCol);
        return table;
    }

    private HBox createManageBox() {
        categoryNameField = new TextField();
        categoryNameField.setPromptText("Назва категорії");

        Button createBtn = new Button("Створити");
        Button updateBtn = new Button("Оновити");
        Button deleteBtn = new Button("Видалити");

        createBtn.setOnAction(e -> controller.handleCreate(categoryNameField.getText()));
        updateBtn.setOnAction(e -> controller.handleUpdate(categoryNameField.getText()));
        deleteBtn.setOnAction(e -> controller.handleDelete());

        HBox box = new HBox(10, categoryNameField, createBtn, updateBtn, deleteBtn);
        box.setAlignment(Pos.CENTER);
        return box;
    }

    private void applyTheme() {
        String themePath = "/styles/" + SessionManager.getCurrentThemeName() + ".css";
        scene.getStylesheets().clear();
        if (getClass().getResource(themePath) != null) {
            scene.getStylesheets().add(getClass().getResource(themePath).toExternalForm());
        }
    }

    public void refreshTheme() {
        applyTheme();
    }

    public TableView<Category> getCategoriesTable() {
        return categoriesTable;
    }

    public TextField getCategoryNameField() {
        return categoryNameField;
    }

    public void show() {
        applyTheme();
        stage.show();
    }
}
