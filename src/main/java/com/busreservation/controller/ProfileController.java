package com.busreservation.controller;

import com.busreservation.model.User;
import com.busreservation.service.UserService;
import com.busreservation.util.SessionManager;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class ProfileController {

    public static Parent createContent(Stage stage) {
        User user = SessionManager.getInstance().getCurrentUser();

        VBox content = new VBox();
        content.getStyleClass().add("content-area");
        content.setSpacing(16);
        content.setAlignment(Pos.CENTER);
        content.setPadding(new Insets(20));

        Label pageTitle = new Label("My Profile");
        pageTitle.getStyleClass().add("page-title");

        VBox profileCard = new VBox();
        profileCard.getStyleClass().add("card");
        profileCard.setSpacing(16);
        profileCard.setMaxWidth(420);
        profileCard.setPadding(new Insets(24));

        if (user == null) {
            Label errorLabel = new Label("Please log in to view your profile.");
            errorLabel.getStyleClass().add("error-label");
            profileCard.getChildren().add(errorLabel);
            content.getChildren().addAll(pageTitle, profileCard);
            return content;
        }

        Label nameLabel = new Label("Full Name");
        nameLabel.getStyleClass().add("form-label");
        TextField nameField = new TextField(user.getFullName());
        nameField.getStyleClass().add("form-field");
        nameField.setMaxWidth(Double.MAX_VALUE);

        Label emailLabel = new Label("Email");
        emailLabel.getStyleClass().add("form-label");
        TextField emailField = new TextField(user.getEmail());
        emailField.getStyleClass().add("form-field");
        emailField.setMaxWidth(Double.MAX_VALUE);
        emailField.setEditable(false);
        emailField.setDisable(true);

        Label phoneLabel = new Label("Phone");
        phoneLabel.getStyleClass().add("form-label");
        TextField phoneField = new TextField(user.getPhone());
        phoneField.getStyleClass().add("form-field");
        phoneField.setMaxWidth(Double.MAX_VALUE);

        Label errorLabel = new Label("");
        errorLabel.getStyleClass().add("error-label");
        errorLabel.setVisible(false);

        Label successLabel = new Label("");
        successLabel.getStyleClass().add("success-label");
        successLabel.setVisible(false);

        HBox buttons = new HBox();
        buttons.setSpacing(12);
        buttons.setAlignment(Pos.CENTER);

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        Button saveBtn = new Button("Save Changes");
        saveBtn.getStyleClass().add("primary-button");
        saveBtn.setOnAction(e -> {
            String fullName = nameField.getText().trim();
            String phone = phoneField.getText().trim();

            errorLabel.setVisible(false);
            successLabel.setVisible(false);

            if (fullName.isEmpty() || phone.isEmpty()) {
                errorLabel.setText("Please fill in all fields");
                errorLabel.setVisible(true);
                return;
            }

            try {
                UserService userService = new UserService();
                user.setFullName(fullName);
                user.setPhone(phone);
                userService.updateProfile(user);
                SessionManager.getInstance().setCurrentUser(user);

                successLabel.setText("Profile updated successfully");
                successLabel.setVisible(true);
            } catch (Exception ex) {
                errorLabel.setText("Failed to update profile: " + ex.getMessage());
                errorLabel.setVisible(true);
            }
        });

        buttons.getChildren().addAll(saveBtn);

        profileCard.getChildren().addAll(nameLabel, nameField, emailLabel, emailField,
                phoneLabel, phoneField, errorLabel, successLabel, buttons);

        content.getChildren().addAll(pageTitle, profileCard);

        return content;
    }
}
