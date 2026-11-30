package com.busreservation.controller;

import com.busreservation.util.SessionManager;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class PassengerDashboardController {

    public VBox createDashboard(Stage stage) {
        VBox content = new VBox();
        content.getStyleClass().add("content-area");
        content.setSpacing(20);
        content.setPadding(new Insets(20));

        SessionManager session = SessionManager.getInstance();
        String userName = session.getCurrentUser() != null ? session.getCurrentUser().getFullName() : "Passenger";

        Label pageTitle = new Label("Welcome, " + userName + " \uD83D\uDC4B");
        pageTitle.getStyleClass().add("page-title");

        Label subtitle = new Label("What would you like to do today?");
        subtitle.getStyleClass().add("section-title");
        subtitle.setStyle("-fx-text-fill: #6b7280;");

        GridPane cardsGrid = new GridPane();
        cardsGrid.setHgap(16);
        cardsGrid.setVgap(16);
        cardsGrid.setPadding(new Insets(10, 0, 0, 0));

        cardsGrid.add(createActionCard("\uD83D\uDD0D", "Search Bus", "Search and book bus tickets", () ->
                ScreenUtil.navigateTo("search-bus", stage)), 0, 0);
        cardsGrid.add(createActionCard("\uD83D\uDCCB", "My Bookings", "View your bookings", () ->
                ScreenUtil.navigateTo("my-bookings", stage)), 1, 0);
        cardsGrid.add(createActionCard("\uD83C\uDFAB", "My Tickets", "View your issued tickets", () ->
                ScreenUtil.navigateTo("my-bookings", stage)), 0, 1);
        cardsGrid.add(createActionCard("\uD83D\uDC64", "Profile", "Manage your profile", () ->
                ScreenUtil.navigateTo("profile", stage)), 1, 1);

        Region spacer = new Region();
        VBox.setVgrow(spacer, Priority.ALWAYS);

        content.getChildren().addAll(pageTitle, subtitle, cardsGrid, spacer);

        return content;
    }

    private VBox createActionCard(String icon, String title, String description, Runnable action) {
        VBox card = new VBox();
        card.getStyleClass().add("action-card");
        card.setSpacing(8);
        card.setPadding(new Insets(20));
        card.setAlignment(Pos.CENTER_LEFT);
        card.setMinWidth(220);
        card.setPrefWidth(280);
        card.setPrefHeight(120);
        card.setStyle("-fx-cursor: hand; -fx-background-color: white; -fx-background-radius: 12; " +
                "-fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.08), 8, 0, 0, 2);");

        card.setOnMouseClicked(e -> action.run());

        Label iconLabel = new Label(icon);
        iconLabel.setStyle("-fx-font-size: 28px;");

        Label titleLabel = new Label(title);
        titleLabel.setStyle("-fx-font-size: 16px; -fx-font-weight: bold; -fx-text-fill: #1f2937;");

        Label descLabel = new Label(description);
        descLabel.setStyle("-fx-font-size: 12px; -fx-text-fill: #6b7280;");
        descLabel.setWrapText(true);

        Region pushDown = new Region();
        VBox.setVgrow(pushDown, Priority.ALWAYS);

        card.getChildren().addAll(iconLabel, titleLabel, descLabel, pushDown);

        card.setOnMouseEntered(e -> card.setStyle(card.getStyleClass().toString() +
                " -fx-background-color: #f0f9ff; -fx-background-radius: 12; -fx-cursor: hand; " +
                "-fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.12), 12, 0, 0, 4);"));
        card.setOnMouseExited(e -> card.setStyle("-fx-cursor: hand; -fx-background-color: white; " +
                "-fx-background-radius: 12; -fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.08), 8, 0, 0, 2);"));

        return card;
    }
}
