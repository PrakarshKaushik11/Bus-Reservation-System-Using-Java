package com.busreservation.controller;

import com.busreservation.enums.RouteStatus;
import com.busreservation.model.Route;
import com.busreservation.service.RouteService;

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
import javafx.scene.Scene;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.math.BigDecimal;

public class RouteManagementController {

    private final RouteService routeService = new RouteService();
    private TableView<Route> table;
    private ObservableList<Route> routeList;

    public BorderPane createScreen(Stage stage) {
        BorderPane root = new BorderPane();
        root.getStyleClass().add("root");

        root.setTop(ScreenUtil.createHeader("Manage Routes", stage));
        root.setLeft(ScreenUtil.createSidebar(stage, "manage-routes", true));

        VBox content = new VBox();
        content.getStyleClass().add("content-area");
        content.setSpacing(20);
        content.setPadding(new Insets(20));

        Label pageTitle = new Label("Manage Routes");
        pageTitle.getStyleClass().add("page-title");

        Button addBtn = new Button("+ ADD ROUTE");
        addBtn.getStyleClass().add("primary-button");
        addBtn.setOnAction(e -> showRouteDialog(stage, null));

        HBox toolbar = new HBox();
        toolbar.setAlignment(Pos.CENTER_LEFT);
        toolbar.setSpacing(16);
        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);
        toolbar.getChildren().addAll(pageTitle, spacer, addBtn);

        table = new TableView<>();
        table.getStyleClass().add("table-view");
        table.setPlaceholder(new Label("No routes found."));

        TableColumn<Route, String> sourceCol = new TableColumn<>("Source");
        sourceCol.setCellValueFactory(new PropertyValueFactory<>("source"));
        sourceCol.setPrefWidth(140);

        TableColumn<Route, String> destCol = new TableColumn<>("Destination");
        destCol.setCellValueFactory(new PropertyValueFactory<>("destination"));
        destCol.setPrefWidth(140);

        TableColumn<Route, String> distCol = new TableColumn<>("Distance");
        distCol.setCellValueFactory(cd -> new ReadOnlyStringWrapper(cd.getValue().getDistanceKm() + " km"));
        distCol.setPrefWidth(110);

        TableColumn<Route, String> durCol = new TableColumn<>("Duration");
        durCol.setCellValueFactory(cd -> new ReadOnlyStringWrapper(cd.getValue().getEstimatedDurationMinutes() + " min"));
        durCol.setPrefWidth(110);

        TableColumn<Route, String> statusCol = new TableColumn<>("Status");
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

        TableColumn<Route, Void> actionsCol = new TableColumn<>("Action");
        actionsCol.setPrefWidth(200);
        actionsCol.setCellFactory(col -> new TableCell<>() {
            private final Button editBtn = new Button("Edit");
            private final Button deleteBtn = new Button("Delete");

            {
                editBtn.getStyleClass().add("secondary-button");
                deleteBtn.getStyleClass().add("danger-button");
                editBtn.setStyle("-fx-font-size: 12px; -fx-padding: 4 12;");
                deleteBtn.setStyle("-fx-font-size: 12px; -fx-padding: 4 12;");
            }

            @Override
            protected void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);
                if (empty || getTableRow() == null || getTableRow().getItem() == null) {
                    setGraphic(null);
                } else {
                    Route route = getTableRow().getItem();
                    editBtn.setOnAction(e -> showRouteDialog(getTableView().getScene().getWindow() instanceof Stage s ? s : null, route));
                    deleteBtn.setOnAction(e -> handleDeactivate(getTableView().getScene().getWindow() instanceof Stage s ? s : null, route));
                    HBox box = new HBox(8, editBtn, deleteBtn);
                    box.setAlignment(Pos.CENTER);
                    setGraphic(box);
                }
            }
        });

        table.getColumns().addAll(sourceCol, destCol, distCol, durCol, statusCol, actionsCol);
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);

        VBox.setVgrow(table, Priority.ALWAYS);
        content.getChildren().addAll(toolbar, table);
        root.setCenter(content);

        loadRouteData();
        return root;
    }

    private void loadRouteData() {
        try {
            routeList = FXCollections.observableArrayList(routeService.getAllRoutes());
            table.setItems(routeList);
        } catch (Exception e) {
            ScreenUtil.showAlert(Alert.AlertType.ERROR, "Error", "Failed to load routes: " + e.getMessage());
        }
    }

    private void showRouteDialog(Stage owner, Route existingRoute) {
        Stage dialog = new Stage();
        dialog.initModality(Modality.APPLICATION_MODAL);
        if (owner != null) dialog.initOwner(owner);
        dialog.setTitle(existingRoute != null ? "Edit Route" : "Add Route");

        VBox form = new VBox();
        form.setSpacing(12);
        form.setPadding(new Insets(24));
        form.getStyleClass().add("card");
        form.setMinWidth(400);

        Label dialogTitle = new Label(existingRoute != null ? "Edit Route" : "Add New Route");
        dialogTitle.getStyleClass().add("page-title");

        TextField sourceField = new TextField();
        sourceField.getStyleClass().add("form-field");
        sourceField.setPromptText("e.g. Bangalore");

        TextField destField = new TextField();
        destField.getStyleClass().add("form-field");
        destField.setPromptText("e.g. Mysore");

        TextField distField = new TextField();
        distField.getStyleClass().add("form-field");
        distField.setPromptText("e.g. 150");

        TextField durField = new TextField();
        durField.getStyleClass().add("form-field");
        durField.setPromptText("e.g. 180");

        ComboBox<RouteStatus> statusCombo = new ComboBox<>(FXCollections.observableArrayList(RouteStatus.values()));
        statusCombo.getStyleClass().add("combo-box");
        statusCombo.setPromptText("Select status");

        if (existingRoute != null) {
            sourceField.setText(existingRoute.getSource());
            destField.setText(existingRoute.getDestination());
            distField.setText(String.valueOf(existingRoute.getDistanceKm()));
            durField.setText(String.valueOf(existingRoute.getEstimatedDurationMinutes()));
            statusCombo.setValue(existingRoute.getStatus());
        }

        Label errorLabel = new Label("");
        errorLabel.getStyleClass().add("error-label");
        errorLabel.setVisible(false);

        Button saveBtn = new Button("Save");
        saveBtn.getStyleClass().add("primary-button");
        Button cancelBtn = new Button("Cancel");
        cancelBtn.getStyleClass().add("secondary-button");

        HBox buttons = new HBox(12, saveBtn, cancelBtn);
        buttons.setAlignment(Pos.CENTER_RIGHT);

        saveBtn.setOnAction(e -> {
            String source = sourceField.getText().trim();
            String dest = destField.getText().trim();
            String distText = distField.getText().trim();
            String durText = durField.getText().trim();
            RouteStatus status = statusCombo.getValue();

            if (source.isEmpty() || dest.isEmpty() || distText.isEmpty() || durText.isEmpty()) {
                errorLabel.setText("Please fill in all required fields");
                errorLabel.setVisible(true);
                return;
            }

            if (source.equalsIgnoreCase(dest)) {
                errorLabel.setText("Source and destination cannot be the same");
                errorLabel.setVisible(true);
                return;
            }

            BigDecimal distance;
            try {
                distance = new BigDecimal(distText);
                if (distance.signum() <= 0) throw new NumberFormatException();
            } catch (NumberFormatException ex) {
                errorLabel.setText("Distance must be a positive number");
                errorLabel.setVisible(true);
                return;
            }

            int duration;
            try {
                duration = Integer.parseInt(durText);
                if (duration <= 0) throw new NumberFormatException();
            } catch (NumberFormatException ex) {
                errorLabel.setText("Duration must be a positive integer");
                errorLabel.setVisible(true);
                return;
            }

            try {
                Route route = existingRoute != null ? existingRoute : new Route();
                route.setSource(source);
                route.setDestination(dest);
                route.setDistanceKm(distance);
                route.setEstimatedDurationMinutes(duration);
                if (status != null) route.setStatus(status);

                if (existingRoute != null) {
                    routeService.updateRoute(route);
                } else {
                    routeService.addRoute(route);
                }
                dialog.close();
                loadRouteData();
            } catch (Exception ex) {
                errorLabel.setText(ex.getMessage());
                errorLabel.setVisible(true);
            }
        });

        cancelBtn.setOnAction(e -> dialog.close());

        form.getChildren().addAll(dialogTitle,
                createFormRow("Source *", sourceField),
                createFormRow("Destination *", destField),
                createFormRow("Distance (km) *", distField),
                createFormRow("Duration (minutes) *", durField),
                createFormRow("Status", statusCombo),
                errorLabel, buttons);

        Scene scene = new Scene(form);
        scene.getStylesheets().add(getClass().getResource("/css/main.css").toExternalForm());
        dialog.setScene(scene);
        dialog.showAndWait();
    }

    private void handleDeactivate(Stage owner, Route route) {
        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION);
        confirm.setTitle("Delete Route");
        confirm.setHeaderText(null);
        confirm.setContentText("Are you sure you want to delete route from \"" + route.getSource() + "\" to \"" + route.getDestination() + "\"? This will also delete all schedules and bookings on this route.");
        confirm.showAndWait().ifPresent(response -> {
            if (response == ButtonType.OK) {
                try {
                    routeService.deleteRoute(route.getId());
                    loadRouteData();
                } catch (Exception e) {
                    ScreenUtil.showAlert(Alert.AlertType.ERROR, "Error", "Failed to delete: " + e.getMessage());
                }
            }
        });
    }

    private VBox createFormRow(String labelText, javafx.scene.control.Control control) {
        Label label = new Label(labelText);
        label.getStyleClass().add("form-label");
        VBox row = new VBox();
        row.getStyleClass().add("form-row");
        row.getChildren().addAll(label, control);
        return row;
    }
}
