package com.busreservation;

import com.busreservation.controller.ScreenUtil;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

public class Main extends Application {

    private static final double MIN_WIDTH = 1200;
    private static final double MIN_HEIGHT = 800;

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("Bus Reservation System");
        primaryStage.setMinWidth(MIN_WIDTH);
        primaryStage.setMinHeight(MIN_HEIGHT);

        Scene scene = new Scene(new StackPane(), MIN_WIDTH, MIN_HEIGHT);
        scene.getStylesheets().add(getClass().getResource("/css/main.css").toExternalForm());

        primaryStage.setScene(scene);
        ScreenUtil.navigateTo("login", primaryStage);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
