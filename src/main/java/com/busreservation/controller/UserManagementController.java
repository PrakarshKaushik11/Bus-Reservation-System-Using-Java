package com.busreservation.controller;

import com.busreservation.enums.UserStatus;
import com.busreservation.model.User;
import com.busreservation.service.UserService;

import javafx.beans.property.ReadOnlyStringWrapper;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class UserManagementController {

    private final UserService userService = new UserService();
    private TableView<User> table;
    private ObservableList<User> userList;

    public BorderPane createScreen(Stage stage) {
        BorderPane root = new BorderPane();
        root.getStyleClass().add("root");

        root.setTop(ScreenUtil.createHeader("Manage Users", stage));
        root.setLeft(ScreenUtil.createSidebar(stage, "manage-users", true));

        VBox content = new VBox();
        content.getStyleClass().add("content-area");
        content.setSpacing(20);
        content.setPadding(new Insets(20));

        Label pageTitle = new Label("Manage Users");
        pageTitle.getStyleClass().add("page-title");

        HBox toolbar = new HBox();
        toolbar.setAlignment(Pos.CENTER_LEFT);
        toolbar.setSpacing(16);
        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);
        toolbar.getChildren().addAll(pageTitle, spacer);

        table = new TableView<>();
        table.getStyleClass().add("table-view");
        table.setPlaceholder(new Label("No users found."));

        TableColumn<User, String> nameCol = new TableColumn<>("Name");
        nameCol.setCellValueFactory(new PropertyValueFactory<>("fullName"));
        nameCol.setPrefWidth(160);

        TableColumn<User, String> emailCol = new TableColumn<>("Email");
        emailCol.setCellValueFactory(new PropertyValueFactory<>("email"));
        emailCol.setPrefWidth(200);

        TableColumn<User, String> phoneCol = new TableColumn<>("Phone");
        phoneCol.setCellValueFactory(new PropertyValueFactory<>("phone"));
        phoneCol.setPrefWidth(120);

        TableColumn<User, String> roleCol = new TableColumn<>("Role");
        roleCol.setCellValueFactory(cd -> new ReadOnlyStringWrapper(cd.getValue().getRole().getValue()));
        roleCol.setPrefWidth(100);

        TableColumn<User, String> statusCol = new TableColumn<>("Status");
        statusCol.setCellValueFactory(cd -> new ReadOnlyStringWrapper(cd.getValue().getStatus().getValue()));
        statusCol.setPrefWidth(100);
        statusCol.setCellFactory(col -> new TableCell<>() {
            @Override
            protected void updateItem(String item, boolean empty) {
                super.updateItem(item, empty);
                if (empty || item == null) {
                    setText(null);
                    setGraphic(null);
                } else {
                    Label badge = new Label(item);
                    badge.getStyleClass().add("status-badge");
                    badge.getStyleClass().add("status-" + item.toLowerCase());
                    setGraphic(badge);
                    setText(null);
                }
            }
        });

        TableColumn<User, Void> actionsCol = new TableColumn<>("Action");
        actionsCol.setPrefWidth(160);
        actionsCol.setCellFactory(col -> new TableCell<>() {
            private final Button toggleBtn = new Button("Deactivate");

            {
                toggleBtn.getStyleClass().add("danger-button");
                toggleBtn.setStyle("-fx-font-size: 12px; -fx-padding: 4 12;");
            }

            @Override
            protected void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);
                if (empty || getTableRow() == null || getTableRow().getItem() == null) {
                    setGraphic(null);
                } else {
                    User user = getTableRow().getItem();
                    boolean isActive = user.getStatus() == UserStatus.ACTIVE;
                    toggleBtn.setText(isActive ? "Deactivate" : "Activate");
                    toggleBtn.getStyleClass().removeAll("danger-button", "primary-button");
                    toggleBtn.getStyleClass().add(isActive ? "danger-button" : "primary-button");
                    toggleBtn.setOnAction(e -> handleToggleStatus(getTableView().getScene().getWindow() instanceof Stage s ? s : null, user));
                    HBox box = new HBox(toggleBtn);
                    box.setAlignment(Pos.CENTER);
                    setGraphic(box);
                }
            }
        });

        table.getColumns().addAll(nameCol, emailCol, phoneCol, roleCol, statusCol, actionsCol);
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);

        VBox.setVgrow(table, Priority.ALWAYS);
        content.getChildren().addAll(toolbar, table);
        root.setCenter(content);

        loadUserData();
        return root;
    }

    private void loadUserData() {
        try {
            userList = FXCollections.observableArrayList(userService.getAllUsers());
            table.setItems(userList);
        } catch (Exception e) {
            ScreenUtil.showAlert(Alert.AlertType.ERROR, "Error", "Failed to load users: " + e.getMessage());
        }
    }

    private void handleToggleStatus(Stage owner, User user) {
        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION);
        confirm.setTitle("Delete User");
        confirm.setHeaderText(null);
        confirm.setContentText("Are you sure you want to delete user \"" + user.getFullName() + "\"? This will also delete all their bookings.");
        confirm.showAndWait().ifPresent(response -> {
            if (response == ButtonType.OK) {
                try {
                    userService.deleteUser(user.getId());
                    loadUserData();
                } catch (Exception e) {
                    ScreenUtil.showAlert(Alert.AlertType.ERROR, "Error", "Failed to delete: " + e.getMessage());
                }
            }
        });
    }
}
