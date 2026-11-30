package com.busreservation.controller;

import com.busreservation.enums.BusStatus;
import com.busreservation.enums.BusType;
import com.busreservation.model.Bus;
import com.busreservation.service.BusService;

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

public class BusManagementController {

    private final BusService busService = new BusService();
    private TableView<Bus> table;
    private ObservableList<Bus> busList;

    public BorderPane createScreen(Stage stage) {
        BorderPane root = new BorderPane();
        root.getStyleClass().add("root");

        root.setTop(ScreenUtil.createHeader("Manage Buses", stage));
        root.setLeft(ScreenUtil.createSidebar(stage, "manage-buses", true));

        VBox content = new VBox();
        content.getStyleClass().add("content-area");
        content.setSpacing(20);
        content.setPadding(new Insets(20));

        Label pageTitle = new Label("Manage Buses");
        pageTitle.getStyleClass().add("page-title");

        Button addBtn = new Button("+ ADD BUS");
        addBtn.getStyleClass().add("primary-button");
        addBtn.setOnAction(e -> showBusDialog(stage, null));

        HBox toolbar = new HBox();
        toolbar.setAlignment(Pos.CENTER_LEFT);
        toolbar.setSpacing(16);
        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);
        toolbar.getChildren().addAll(pageTitle, spacer, addBtn);

        table = new TableView<>();
        table.getStyleClass().add("table-view");
        table.setPlaceholder(new Label("No buses found."));

        TableColumn<Bus, String> busNumCol = new TableColumn<>("Bus No.");
        busNumCol.setCellValueFactory(new PropertyValueFactory<>("busNumber"));
        busNumCol.setPrefWidth(120);

        TableColumn<Bus, String> busNameCol = new TableColumn<>("Bus Name");
        busNameCol.setCellValueFactory(new PropertyValueFactory<>("busName"));
        busNameCol.setPrefWidth(160);

        TableColumn<Bus, String> typeCol = new TableColumn<>("Type");
        typeCol.setCellValueFactory(cd -> new ReadOnlyStringWrapper(cd.getValue().getBusType().getValue()));
        typeCol.setPrefWidth(120);

        TableColumn<Bus, String> seatsCol = new TableColumn<>("Seats");
        seatsCol.setCellValueFactory(cd -> new ReadOnlyStringWrapper(String.valueOf(cd.getValue().getTotalSeats())));
        seatsCol.setPrefWidth(80);

        TableColumn<Bus, String> statusCol = new TableColumn<>("Status");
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

        TableColumn<Bus, Void> actionsCol = new TableColumn<>("Action");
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
                    Bus bus = getTableRow().getItem();
                    editBtn.setOnAction(e -> showBusDialog(getTableView().getScene().getWindow() instanceof Stage s ? s : null, bus));
                    deleteBtn.setOnAction(e -> handleDeactivate(getTableView().getScene().getWindow() instanceof Stage s ? s : null, bus));
                    HBox box = new HBox(8, editBtn, deleteBtn);
                    box.setAlignment(Pos.CENTER);
                    setGraphic(box);
                }
            }
        });

        table.getColumns().addAll(busNumCol, busNameCol, typeCol, seatsCol, statusCol, actionsCol);
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);

        VBox.setVgrow(table, Priority.ALWAYS);
        content.getChildren().addAll(toolbar, table);
        root.setCenter(content);

        loadBusData();
        return root;
    }

    private void loadBusData() {
        try {
            busList = FXCollections.observableArrayList(busService.getAllBuses());
            table.setItems(busList);
        } catch (Exception e) {
            ScreenUtil.showAlert(Alert.AlertType.ERROR, "Error", "Failed to load buses: " + e.getMessage());
        }
    }

    private void showBusDialog(Stage owner, Bus existingBus) {
        Stage dialog = new Stage();
        dialog.initModality(Modality.APPLICATION_MODAL);
        if (owner != null) dialog.initOwner(owner);
        dialog.setTitle(existingBus != null ? "Edit Bus" : "Add Bus");

        VBox form = new VBox();
        form.setSpacing(12);
        form.setPadding(new Insets(24));
        form.getStyleClass().add("card");
        form.setMinWidth(400);

        Label dialogTitle = new Label(existingBus != null ? "Edit Bus" : "Add New Bus");
        dialogTitle.getStyleClass().add("page-title");

        TextField busNumberField = new TextField();
        busNumberField.getStyleClass().add("form-field");
        busNumberField.setPromptText("e.g. KA-01-AB-1234");

        ComboBox<BusType> busTypeCombo = new ComboBox<>(FXCollections.observableArrayList(BusType.values()));
        busTypeCombo.getStyleClass().add("combo-box");
        busTypeCombo.setPromptText("Select bus type");

        TextField busNameField = new TextField();
        busNameField.getStyleClass().add("form-field");
        busNameField.setPromptText("Enter bus name");

        TextField seatsField = new TextField();
        seatsField.getStyleClass().add("form-field");
        seatsField.setPromptText("e.g. 40");

        ComboBox<BusStatus> statusCombo = new ComboBox<>(FXCollections.observableArrayList(BusStatus.values()));
        statusCombo.getStyleClass().add("combo-box");
        statusCombo.setPromptText("Select status");

        if (existingBus != null) {
            busNumberField.setText(existingBus.getBusNumber());
            busNameField.setText(existingBus.getBusName());
            busTypeCombo.setValue(existingBus.getBusType());
            seatsField.setText(String.valueOf(existingBus.getTotalSeats()));
            statusCombo.setValue(existingBus.getStatus());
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
            String busNumber = busNumberField.getText().trim();
            String busName = busNameField.getText().trim();
            BusType busType = busTypeCombo.getValue();
            String seatsText = seatsField.getText().trim();
            BusStatus status = statusCombo.getValue();

            if (busNumber.isEmpty() || busName.isEmpty() || busType == null || seatsText.isEmpty()) {
                errorLabel.setText("Please fill in all required fields");
                errorLabel.setVisible(true);
                return;
            }

            int seats;
            try {
                seats = Integer.parseInt(seatsText);
                if (seats <= 0) throw new NumberFormatException();
            } catch (NumberFormatException ex) {
                errorLabel.setText("Seats must be a positive integer");
                errorLabel.setVisible(true);
                return;
            }

            try {
                Bus bus = existingBus != null ? existingBus : new Bus();
                bus.setBusNumber(busNumber);
                bus.setBusName(busName);
                bus.setBusType(busType);
                bus.setTotalSeats(seats);
                if (status != null) bus.setStatus(status);

                if (existingBus != null) {
                    busService.updateBus(bus);
                } else {
                    busService.addBus(bus);
                }
                dialog.close();
                loadBusData();
            } catch (Exception ex) {
                errorLabel.setText(ex.getMessage());
                errorLabel.setVisible(true);
            }
        });

        cancelBtn.setOnAction(e -> dialog.close());

        form.getChildren().addAll(dialogTitle,
                createFormRow("Bus Number *", busNumberField),
                createFormRow("Bus Name *", busNameField),
                createFormRow("Bus Type *", busTypeCombo),
                createFormRow("Total Seats *", seatsField),
                createFormRow("Status", statusCombo),
                errorLabel, buttons);

        Scene scene = new Scene(form);
        scene.getStylesheets().add(getClass().getResource("/css/main.css").toExternalForm());
        dialog.setScene(scene);
        dialog.showAndWait();
    }

    private void handleDeactivate(Stage owner, Bus bus) {
        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION);
        confirm.setTitle("Delete Bus");
        confirm.setHeaderText(null);
        confirm.setContentText("Are you sure you want to delete bus \"" + bus.getBusNumber() + "\"? This will also delete all its schedules, bookings, and seats.");
        confirm.showAndWait().ifPresent(response -> {
            if (response == ButtonType.OK) {
                try {
                    busService.deleteBus(bus.getId());
                    loadBusData();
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
