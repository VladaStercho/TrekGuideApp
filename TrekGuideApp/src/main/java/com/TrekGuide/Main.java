package com.TrekGuide;

import com.TrekGuide.view.LoginView;
import javafx.application.Application;
import javafx.stage.Stage;

public class Main extends Application {
    @Override
    public void start(Stage stage) {
        // Запускаємо вікно авторизації
        new LoginView(stage).show();
    }

    public static void main(String[] args) {
        launch();
    }
}