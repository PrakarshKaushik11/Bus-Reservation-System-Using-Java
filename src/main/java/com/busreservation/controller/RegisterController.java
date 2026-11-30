package com.busreservation.controller;

import com.busreservation.model.User;
import com.busreservation.service.AuthService;
import com.busreservation.util.ValidationUtil;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Hyperlink;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class RegisterController {

    private final AuthService authService = new AuthService();

    public VBox createRegisterScreen(Stage stage) {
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

        Label tagline = new Label("Join us and start traveling");
        tagline.setStyle("-fx-text-fill: #a0aec0; -fx-font-size: 14px;");

        leftPanel.getChildren().addAll(busIcon, systemTitle, tagline);

        // ── Right Panel (white form) ──
        VBox rightPanel = new VBox();
        rightPanel.getStyleClass().add("login-right-panel");
        rightPanel.setAlignment(Pos.CENTER);
        rightPanel.setSpacing(10);
        rightPanel.setPadding(new Insets(40));
        rightPanel.setMinWidth(420);
        HBox.setHgrow(rightPanel, Priority.ALWAYS);

        Label registerHeading = new Label("Create Account");
        registerHeading.setStyle("-fx-font-size: 28px; -fx-font-weight: bold; -fx-text-fill: #1a2332;");

        Label welcomeText = new Label("Fill in your details to create an account.");
        welcomeText.setStyle("-fx-text-fill: #6b7280; -fx-font-size: 13px;");

        // Full Name
        VBox nameRow = new VBox();
        nameRow.getStyleClass().add("form-row");
        nameRow.setSpacing(4);
        Label nameLabel = new Label("Full Name");
        nameLabel.getStyleClass().add("form-label");
        TextField nameField = new TextField();
        nameField.setPromptText("Enter your full name");
        nameField.getStyleClass().add("form-field");
        nameRow.getChildren().addAll(nameLabel, nameField);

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

        // Phone
        VBox phoneRow = new VBox();
        phoneRow.getStyleClass().add("form-row");
        phoneRow.setSpacing(4);
        Label phoneLabel = new Label("Phone");
        phoneLabel.getStyleClass().add("form-label");
        TextField phoneField = new TextField();
        phoneField.setPromptText("Enter your phone number");
        phoneField.getStyleClass().add("form-field");
        phoneRow.getChildren().addAll(phoneLabel, phoneField);

        // Password
        VBox passwordRow = new VBox();
        passwordRow.getStyleClass().add("form-row");
        passwordRow.setSpacing(4);
        Label passwordLabel = new Label("Password");
        passwordLabel.getStyleClass().add("form-label");
        PasswordField passwordField = new PasswordField();
        passwordField.setPromptText("Min 6 characters");
        passwordField.getStyleClass().add("form-field");
        passwordRow.getChildren().addAll(passwordLabel, passwordField);

        // Confirm Password
        VBox confirmRow = new VBox();
        confirmRow.getStyleClass().add("form-row");
        confirmRow.setSpacing(4);
        Label confirmLabel = new Label("Confirm Password");
        confirmLabel.getStyleClass().add("form-label");
        PasswordField confirmPasswordField = new PasswordField();
        confirmPasswordField.setPromptText("Confirm your password");
        confirmPasswordField.getStyleClass().add("form-field");
        confirmRow.getChildren().addAll(confirmLabel, confirmPasswordField);

        // Error / Success labels
        Label errorLabel = new Label("");
        errorLabel.getStyleClass().add("error-label");
        errorLabel.setVisible(false);

        Label successLabel = new Label("");
        successLabel.getStyleClass().add("success-label");
        successLabel.setVisible(false);

        // Register Button
        Button registerButton = new Button("REGISTER");
        registerButton.getStyleClass().add("primary-button");
        registerButton.setMaxWidth(Double.MAX_VALUE);
        registerButton.setStyle("-fx-background-color: #1a2332; -fx-text-fill: white; -fx-font-size: 14px; -fx-font-weight: bold; -fx-padding: 12 0; -fx-background-radius: 6; -fx-cursor: hand;");
        registerButton.setOnAction(e -> {
            String name = nameField.getText().trim();
            String email = emailField.getText().trim();
            String phone = phoneField.getText().trim();
            String password = passwordField.getText();
            String confirmPassword = confirmPasswordField.getText();

            errorLabel.setVisible(false);
            successLabel.setVisible(false);

            if (name.isEmpty() || email.isEmpty() || phone.isEmpty()
                    || password.isEmpty() || confirmPassword.isEmpty()) {
                errorLabel.setText("Please fill in all fields");
                errorLabel.setVisible(true);
                return;
            }

            if (name.length() < 2) {
                errorLabel.setText("Name must be at least 2 characters");
                errorLabel.setVisible(true);
                return;
            }

            if (!ValidationUtil.isValidEmail(email)) {
                errorLabel.setText("Please enter a valid email address");
                errorLabel.setVisible(true);
                return;
            }

            if (!ValidationUtil.isValidPhone(phone)) {
                errorLabel.setText("Phone must be exactly 10 digits");
                errorLabel.setVisible(true);
                return;
            }

            if (!password.equals(confirmPassword)) {
                errorLabel.setText("Passwords do not match");
                errorLabel.setVisible(true);
                return;
            }

            if (password.length() < 6) {
                errorLabel.setText("Password must be at least 6 characters");
                errorLabel.setVisible(true);
                return;
            }

            try {
                User user = new User();
                user.setFullName(name);
                user.setEmail(email);
                user.setPhone(phone);
                user.setPasswordHash(password);

                authService.registerUser(user);

                successLabel.setText("Account created successfully! Redirecting to login...");
                successLabel.setVisible(true);

                ScreenUtil.navigateTo("login", stage);
            } catch (Exception ex) {
                errorLabel.setText(ex.getMessage());
                errorLabel.setVisible(true);
            }
        });

        // Login link
        HBox loginLink = new HBox();
        loginLink.setAlignment(Pos.CENTER);
        loginLink.setSpacing(4);
        Label loginText = new Label("Already have an account?");
        loginText.setStyle("-fx-text-fill: #6b7280; -fx-font-size: 13px;");
        Hyperlink loginLinkBtn = new Hyperlink("Login here");
        loginLinkBtn.setStyle("-fx-font-size: 13px;");
        loginLinkBtn.setOnAction(e -> ScreenUtil.navigateTo("login", stage));
        loginLink.getChildren().addAll(loginText, loginLinkBtn);

        rightPanel.getChildren().addAll(
                registerHeading, welcomeText,
                nameRow, emailRow, phoneRow,
                passwordRow, confirmRow,
                errorLabel, successLabel,
                registerButton, loginLink
        );

        splitLayout.getChildren().addAll(leftPanel, rightPanel);
        root.getChildren().add(splitLayout);

        return root;
    }
}
