package com.busreservation.controller;

import com.busreservation.enums.UserRole;
import com.busreservation.model.User;
import com.busreservation.service.AuthService;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Hyperlink;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class LoginController {

    private final AuthService authService = new AuthService();

    public VBox createLoginScreen(Stage stage) {
        VBox root = new VBox();
        root.getStyleClass().add("login-container");
        root.setAlignment(Pos.CENTER);
        root.setPadding(Insets.EMPTY);
        root.setMinWidth(900);
        root.setMinHeight(600);

        HBox splitLayout = new HBox();
        splitLayout.getStyleClass().add("split-layout");
        splitLayout.setAlignment(Pos.CENTER);

        // ── Left Panel (dark navy) ──
        VBox leftPanel = new VBox();
        leftPanel.getStyleClass().add("login-left-panel");
        leftPanel.setAlignment(Pos.CENTER);
        leftPanel.setSpacing(16);
        HBox.setHgrow(leftPanel, Priority.ALWAYS);
        leftPanel.setPrefWidth(450);

        Label busIcon = new Label("\uD83D\uDE8C");
        busIcon.setStyle("-fx-font-size: 80px;");

        Label systemTitle = new Label("BUS RESERVATION\nSYSTEM");
        systemTitle.setStyle("-fx-text-fill: white; -fx-font-size: 24px; -fx-font-weight: bold; -fx-text-alignment: center;");

        Label tagline = new Label("Book your journey with ease");
        tagline.setStyle("-fx-text-fill: #a0aec0; -fx-font-size: 14px;");

        leftPanel.getChildren().addAll(busIcon, systemTitle, tagline);

        // ── Right Panel (white form) ──
        VBox rightPanel = new VBox();
        rightPanel.getStyleClass().add("login-right-panel");
        rightPanel.setAlignment(Pos.CENTER);
        rightPanel.setSpacing(14);
        rightPanel.setPadding(new Insets(50));
        rightPanel.setMinWidth(420);
        HBox.setHgrow(rightPanel, Priority.ALWAYS);

        Label loginHeading = new Label("Login");
        loginHeading.setStyle("-fx-font-size: 28px; -fx-font-weight: bold; -fx-text-fill: #1a2332;");

        Label welcomeText = new Label("Welcome back! Please enter your credentials.");
        welcomeText.setStyle("-fx-text-fill: #6b7280; -fx-font-size: 13px;");

        // Email
        VBox emailRow = new VBox();
        emailRow.getStyleClass().add("form-row");
        emailRow.setSpacing(4);
        Label emailLabel = new Label("Email");
        emailLabel.getStyleClass().add("form-label");
        TextField emailField = new TextField();
        emailField.setPromptText("Enter your email");
        emailField.getStyleClass().add("form-field");
        emailRow.getChildren().addAll(emailLabel, emailField);

        // Password
        VBox passwordRow = new VBox();
        passwordRow.getStyleClass().add("form-row");
        passwordRow.setSpacing(4);
        Label passwordLabel = new Label("Password");
        passwordLabel.getStyleClass().add("form-label");
        PasswordField passwordField = new PasswordField();
        passwordField.setPromptText("Enter your password");
        passwordField.getStyleClass().add("form-field");
        passwordRow.getChildren().addAll(passwordLabel, passwordField);

        // Remember Me + Forgot Password
        HBox optionsRow = new HBox();
        optionsRow.setAlignment(Pos.CENTER_LEFT);
        optionsRow.setSpacing(10);
        CheckBox rememberMe = new CheckBox("Remember Me");
        rememberMe.setStyle("-fx-text-fill: #6b7280; -fx-font-size: 13px;");
        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);
        Hyperlink forgotPassword = new Hyperlink("Forgot Password?");
        forgotPassword.setStyle("-fx-font-size: 13px;");
        optionsRow.getChildren().addAll(rememberMe, spacer, forgotPassword);

        // Error / Success labels
        Label errorLabel = new Label("");
        errorLabel.getStyleClass().add("error-label");
        errorLabel.setVisible(false);

        Label successLabel = new Label("");
        successLabel.getStyleClass().add("success-label");
        successLabel.setVisible(false);

        // Login Button
        Button loginButton = new Button("LOGIN");
        loginButton.getStyleClass().add("primary-button");
        loginButton.setMaxWidth(Double.MAX_VALUE);
        loginButton.setStyle("-fx-background-color: #1a2332; -fx-text-fill: white; -fx-font-size: 14px; -fx-font-weight: bold; -fx-padding: 12 0; -fx-background-radius: 6; -fx-cursor: hand;");
        loginButton.setOnAction(e -> {
            String email = emailField.getText().trim();
            String password = passwordField.getText();

            if (email.isEmpty() || password.isEmpty()) {
                errorLabel.setText("Please fill in all fields");
                errorLabel.setVisible(true);
                successLabel.setVisible(false);
                return;
            }

            errorLabel.setVisible(false);

            try {
                User user = authService.login(email, password);
                successLabel.setText("Login successful! Redirecting...");
                successLabel.setVisible(true);

                if (user.getRole() == UserRole.ADMIN) {
                    ScreenUtil.navigateTo("admin-dashboard", stage);
                } else {
                    ScreenUtil.navigateTo("passenger-dashboard", stage);
                }
            } catch (Exception ex) {
                errorLabel.setText(ex.getMessage());
                errorLabel.setVisible(true);
                successLabel.setVisible(false);
            }
        });

        // Register link
        HBox registerLink = new HBox();
        registerLink.setAlignment(Pos.CENTER);
        registerLink.setSpacing(4);
        Label registerText = new Label("Don't have an account?");
        registerText.setStyle("-fx-text-fill: #6b7280; -fx-font-size: 13px;");
        Hyperlink registerLinkBtn = new Hyperlink("Register here");
        registerLinkBtn.setStyle("-fx-font-size: 13px;");
        registerLinkBtn.setOnAction(e -> ScreenUtil.navigateTo("register", stage));
        registerLink.getChildren().addAll(registerText, registerLinkBtn);

        rightPanel.getChildren().addAll(
                loginHeading, welcomeText,
                emailRow, passwordRow,
                optionsRow,
                errorLabel, successLabel,
                loginButton, registerLink
        );

        splitLayout.getChildren().addAll(leftPanel, rightPanel);
        root.getChildren().add(splitLayout);

        return root;
    }
}
