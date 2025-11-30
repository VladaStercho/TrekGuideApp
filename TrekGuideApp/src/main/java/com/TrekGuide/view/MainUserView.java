package com.TrekGuide.view;

import com.TrekGuide.controller.MainUserController;
import com.TrekGuide.model.Tip;
import com.TrekGuide.util.SessionManager;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.BorderPane;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.beans.property.ReadOnlyStringWrapper;
import java.util.List;

public class MainUserView {

    private Scene scene;
    private final Stage stage;
    private final MainUserController controller;

    private final ObservableList<Tip> tipList = FXCollections.observableArrayList();
    private final TableView<Tip> tipsTable = new TableView<>();

    public MainUserView(Stage stage) {
        this.stage = stage;
        this.controller = new MainUserController(this);
        initialize();
        controller.loadTips();
    }

    private void initialize() {
        BorderPane root = new BorderPane();

        MenuBar menuBar = createMenuBar();
        root.setTop(menuBar);

        setupTable();
        root.setCenter(tipsTable);

        scene = new Scene(root, 800, 600);
        applyTheme();
        stage.setScene(scene);
    }

    private MenuBar createMenuBar() {
        MenuBar menuBar = new MenuBar();
        Menu menuFile = new Menu("Файл");
        Menu menuUser = new Menu("Користувач");

        MenuItem refresh = new MenuItem("Оновити");
        MenuItem newTip = new MenuItem("Нова Порада");
        MenuItem profile = new MenuItem("Профіль");
        MenuItem logout = new MenuItem("Вихід");

        refresh.setOnAction(e -> controller.handleRefresh());
        newTip.setOnAction(e -> handleNewTip());
        profile.setOnAction(e -> handleProfile());
        logout.setOnAction(e -> handleLogout());

        menuFile.getItems().addAll(refresh, newTip);
        menuUser.getItems().addAll(profile, logout);

        if (controller.isAdmin()) {
            MenuItem manageCategories = new MenuItem("Керування Категоріями");
            manageCategories.setOnAction(e -> controller.handleManageCategories());
            menuFile.getItems().add(manageCategories);
        }

        menuBar.getMenus().addAll(menuFile, menuUser);
        return menuBar;
    }

    private void setupTable() {
        TableColumn<Tip, String> titleCol = new TableColumn<>("Назва");
        titleCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getTitle()));
        titleCol.setPrefWidth(250);

        TableColumn<Tip, String> authorCol = new TableColumn<>("Автор");
        authorCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(cellData.getValue().getAuthorName()));
        authorCol.setPrefWidth(150);

        TableColumn<Tip, String> likesCol = new TableColumn<>("Лайки");
        likesCol.setCellValueFactory(cellData -> new ReadOnlyStringWrapper(String.valueOf(cellData.getValue().getLikeCount())));
        likesCol.setPrefWidth(100);

        TableColumn<Tip, Void> actionCol = new TableColumn<>("Дія");
        actionCol.setPrefWidth(150);
        actionCol.setCellFactory(param -> new TableCell<Tip, Void>() {
            private final Button btn = new Button("Лайк");
            {
                btn.getStyleClass().add("action-button");
                btn.setOnAction(event -> {
                    Tip tip = getTableView().getItems().get(getIndex());
                    controller.toggleLike(tip.getId());
                });
            }

            @Override
            public void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);
                if (empty) {
                    setGraphic(null);
                } else {
                    setGraphic(btn);
                }
            }
        });

        tipsTable.getColumns().addAll(titleCol, authorCol, likesCol, actionCol);
        tipsTable.setItems(tipList);
    }

    public void updateTips(List<Tip> tips) {
        tipList.clear();
        if (tips != null) {
            tipList.addAll(tips);
        }
    }

    private void handleLogout() {
        controller.handleLogout();
        new LoginView(stage).show();
    }

    private void handleNewTip() {
        new NewTipView(stage, controller).show();
    }

    private void handleProfile() {
        new ProfileView(stage).show();
        applyTheme();
    }

    public void refreshTheme() {
        applyTheme();
    }

    private void applyTheme() {
        String themePath = "/styles/" + SessionManager.getCurrentThemeName() + ".css";
        scene.getStylesheets().clear();
        if (getClass().getResource(themePath) != null) {
            scene.getStylesheets().add(getClass().getResource(themePath).toExternalForm());
        }
    }

    public void show() {
        stage.setTitle("Головна");
        applyTheme();
        stage.show();
    }
}
