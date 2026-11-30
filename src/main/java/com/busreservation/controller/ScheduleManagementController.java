package com.busreservation.controller;

import com.busreservation.enums.ScheduleStatus;
import com.busreservation.model.Bus;
import com.busreservation.model.Route;
import com.busreservation.model.Schedule;
import com.busreservation.service.BusService;
import com.busreservation.service.RouteService;
import com.busreservation.service.ScheduleService;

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
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public class ScheduleManagementController {

    private final ScheduleService scheduleService = new ScheduleService();
    private final BusService busService = new BusService();
    private final RouteService routeService = new RouteService();
    private TableView<Schedule> table;
    private ObservableList<Schedule> scheduleList;

    public BorderPane createScreen(Stage stage) {
        BorderPane root = new BorderPane();
        root.getStyleClass().add("root");

        root.setTop(ScreenUtil.createHeader("Manage Schedules", stage));
        root.setLeft(ScreenUtil.createSidebar(stage, "manage-schedules", true));

        VBox content = new VBox();
        content.getStyleClass().add("content-area");
        content.setSpacing(20);
        content.setPadding(new Insets(20));

        Label pageTitle = new Label("Manage Schedules");
        pageTitle.getStyleClass().add("page-title");

        Button addBtn = new Button("+ ADD SCHEDULE");
        addBtn.getStyleClass().add("primary-button");
        addBtn.setOnAction(e -> showScheduleDialog(stage, null));

        HBox toolbar = new HBox();
        toolbar.setAlignment(Pos.CENTER_LEFT);
        toolbar.setSpacing(16);
        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);
        toolbar.getChildren().addAll(pageTitle, spacer, addBtn);

        table = new TableView<>();
        table.getStyleClass().add("table-view");
        table.setPlaceholder(new Label("No schedules found."));

        TableColumn<Schedule, String> busCol = new TableColumn<>("Bus");
        busCol.setCellValueFactory(cd -> {
            Bus bus = cd.getValue().getBus();
            return new ReadOnlyStringWrapper(bus != null ? bus.getBusNumber() : String.valueOf(cd.getValue().getBusId()));
        });
        busCol.setPrefWidth(120);

        TableColumn<Schedule, String> routeCol = new TableColumn<>("Route");
        routeCol.setCellValueFactory(cd -> {
            Route route = cd.getValue().getRoute();
            if (route != null) {
                return new ReadOnlyStringWrapper(route.getSource() + " → " + route.getDestination());
            }
            return new ReadOnlyStringWrapper(String.valueOf(cd.getValue().getRouteId()));
        });
        routeCol.setPrefWidth(180);

        TableColumn<Schedule, String> dateCol = new TableColumn<>("Date");
        dateCol.setCellValueFactory(cd -> {
            LocalDate d = cd.getValue().getTravelDate();
            return new ReadOnlyStringWrapper(d != null ? d.toString() : "");
        });
        dateCol.setPrefWidth(110);

        TableColumn<Schedule, String> depCol = new TableColumn<>("Departure");
        depCol.setCellValueFactory(cd -> {
            LocalTime t = cd.getValue().getDepartureTime();
            return new ReadOnlyStringWrapper(t != null ? t.format(DateTimeFormatter.ofPattern("HH:mm")) : "");
        });
        depCol.setPrefWidth(90);

        TableColumn<Schedule, String> arrCol = new TableColumn<>("Arrival");
        arrCol.setCellValueFactory(cd -> {
            LocalTime t = cd.getValue().getArrivalTime();
            return new ReadOnlyStringWrapper(t != null ? t.format(DateTimeFormatter.ofPattern("HH:mm")) : "");
        });
        arrCol.setPrefWidth(90);

        TableColumn<Schedule, String> fareCol = new TableColumn<>("Fare");
        fareCol.setCellValueFactory(cd -> {
            BigDecimal f = cd.getValue().getFare();
            return new ReadOnlyStringWrapper(f != null ? "\u20B9" + f.toString() : "");
        });
        fareCol.setPrefWidth(90);

        TableColumn<Schedule, String> statusCol = new TableColumn<>("Status");
        statusCol.setCellValueFactory(cd -> new ReadOnlyStringWrapper(cd.getValue().getStatus().getValue()));
        statusCol.setPrefWidth(110);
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
                    String cssClass = switch (item) {
                        case "SCHEDULED" -> "status-scheduled";
                        case "CANCELLED" -> "status-cancelled";
                        case "COMPLETED" -> "status-active";
                        default -> "status-pending";
                    };
                    badge.getStyleClass().add(cssClass);
                    setGraphic(badge);
                    setText(null);
                }
            }
        });

        TableColumn<Schedule, Void> actionsCol = new TableColumn<>("Action");
        actionsCol.setPrefWidth(200);
        actionsCol.setCellFactory(col -> new TableCell<>() {
            private final Button editBtn = new Button("Edit");
            private final Button cancelBtn = new Button("Cancel");

            {
                editBtn.getStyleClass().add("secondary-button");
                cancelBtn.getStyleClass().add("danger-button");
                editBtn.setStyle("-fx-font-size: 12px; -fx-padding: 4 12;");
                cancelBtn.setStyle("-fx-font-size: 12px; -fx-padding: 4 12;");
            }

            @Override
            protected void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);
                if (empty || getTableRow() == null || getTableRow().getItem() == null) {
                    setGraphic(null);
                } else {
                    Schedule sched = getTableRow().getItem();
                    editBtn.setOnAction(e -> showScheduleDialog(getTableView().getScene().getWindow() instanceof Stage s ? s : null, sched));
                    cancelBtn.setOnAction(e -> handleCancel(getTableView().getScene().getWindow() instanceof Stage s ? s : null, sched));
                    HBox box = new HBox(8, editBtn, cancelBtn);
                    box.setAlignment(Pos.CENTER);
                    setGraphic(box);
                }
            }
        });

        table.getColumns().addAll(busCol, routeCol, dateCol, depCol, arrCol, fareCol, statusCol, actionsCol);
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);

        VBox.setVgrow(table, Priority.ALWAYS);
        content.getChildren().addAll(toolbar, table);
        root.setCenter(content);

        loadScheduleData();
        return root;
    }

    private void loadScheduleData() {
        try {
            ObservableList<Schedule> schedules = FXCollections.observableArrayList(scheduleService.getAllSchedules());
            for (Schedule s : schedules) {
                try { s.setBus(busService.getBus(s.getBusId())); } catch (Exception ignored) {}
                try { s.setRoute(routeService.getRoute(s.getRouteId())); } catch (Exception ignored) {}
            }
            scheduleList = schedules;
            table.setItems(scheduleList);
        } catch (Exception e) {
            ScreenUtil.showAlert(Alert.AlertType.ERROR, "Error", "Failed to load schedules: " + e.getMessage());
        }
    }

    private void showScheduleDialog(Stage owner, Schedule existingSchedule) {
        Stage dialog = new Stage();
        dialog.initModality(Modality.APPLICATION_MODAL);
        if (owner != null) dialog.initOwner(owner);
        dialog.setTitle(existingSchedule != null ? "Edit Schedule" : "Add Schedule");

        VBox form = new VBox();
        form.setSpacing(12);
        form.setPadding(new Insets(24));
        form.getStyleClass().add("card");
        form.setMinWidth(450);

        Label dialogTitle = new Label(existingSchedule != null ? "Edit Schedule" : "Add New Schedule");
        dialogTitle.getStyleClass().add("page-title");

        ComboBox<Bus> busCombo = new ComboBox<>();
        busCombo.getStyleClass().add("combo-box");
        busCombo.setPromptText("Select bus");
        busCombo.setCellFactory(lv -> new ListCell<>() {
            @Override
            protected void updateItem(Bus item, boolean empty) {
                super.updateItem(item, empty);
                setText(empty || item == null ? null : item.getBusNumber() + " - " + item.getBusName());
            }
        });
        busCombo.setButtonCell(new ListCell<>() {
            @Override
            protected void updateItem(Bus item, boolean empty) {
                super.updateItem(item, empty);
                setText(empty || item == null ? null : item.getBusNumber() + " - " + item.getBusName());
            }
        });

        ComboBox<Route> routeCombo = new ComboBox<>();
        routeCombo.getStyleClass().add("combo-box");
        routeCombo.setPromptText("Select route");
        routeCombo.setCellFactory(lv -> new ListCell<>() {
            @Override
            protected void updateItem(Route item, boolean empty) {
                super.updateItem(item, empty);
                setText(empty || item == null ? null : item.getSource() + " → " + item.getDestination());
            }
        });
        routeCombo.setButtonCell(new ListCell<>() {
            @Override
            protected void updateItem(Route item, boolean empty) {
                super.updateItem(item, empty);
                setText(empty || item == null ? null : item.getSource() + " → " + item.getDestination());
            }
        });

        DatePicker datePicker = new DatePicker();
        datePicker.getStyleClass().add("date-picker");

        TextField depField = new TextField();
        depField.getStyleClass().add("form-field");
        depField.setPromptText("HH:MM (e.g. 08:30)");

        TextField arrField = new TextField();
        arrField.getStyleClass().add("form-field");
        arrField.setPromptText("HH:MM (e.g. 14:30)");

        TextField fareField = new TextField();
        fareField.getStyleClass().add("form-field");
        fareField.setPromptText("e.g. 500.00");

        ComboBox<ScheduleStatus> statusCombo = new ComboBox<>(FXCollections.observableArrayList(ScheduleStatus.values()));
        statusCombo.getStyleClass().add("combo-box");
        statusCombo.setPromptText("Select status");

        try {
            ObservableList<Bus> buses = FXCollections.observableArrayList(busService.getActiveBuses());
            busCombo.setItems(buses);
            ObservableList<Route> routes = FXCollections.observableArrayList(routeService.getActiveRoutes());
            routeCombo.setItems(routes);
        } catch (Exception e) {
            ScreenUtil.showAlert(Alert.AlertType.ERROR, "Error", "Failed to load data: " + e.getMessage());
        }

        if (existingSchedule != null) {
            for (Bus b : busCombo.getItems()) {
                if (b.getId().equals(existingSchedule.getBusId())) {
                    busCombo.setValue(b);
                    break;
                }
            }
            for (Route r : routeCombo.getItems()) {
                if (r.getId().equals(existingSchedule.getRouteId())) {
                    routeCombo.setValue(r);
                    break;
                }
            }
            datePicker.setValue(existingSchedule.getTravelDate());
            if (existingSchedule.getDepartureTime() != null)
                depField.setText(existingSchedule.getDepartureTime().format(DateTimeFormatter.ofPattern("HH:mm")));
            if (existingSchedule.getArrivalTime() != null)
                arrField.setText(existingSchedule.getArrivalTime().format(DateTimeFormatter.ofPattern("HH:mm")));
            if (existingSchedule.getFare() != null) fareField.setText(existingSchedule.getFare().toString());
            statusCombo.setValue(existingSchedule.getStatus());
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
            Bus selectedBus = busCombo.getValue();
            Route selectedRoute = routeCombo.getValue();
            LocalDate travelDate = datePicker.getValue();
            String depText = depField.getText().trim();
            String arrText = arrField.getText().trim();
            String fareText = fareField.getText().trim();
            ScheduleStatus status = statusCombo.getValue();

            if (selectedBus == null || selectedRoute == null || travelDate == null
                    || depText.isEmpty() || arrText.isEmpty() || fareText.isEmpty()) {
                errorLabel.setText("Please fill in all required fields");
                errorLabel.setVisible(true);
                return;
            }

            LocalTime departure, arrival;
            try {
                departure = LocalTime.parse(depText, DateTimeFormatter.ofPattern("HH:mm"));
            } catch (DateTimeParseException ex) {
                errorLabel.setText("Invalid departure time. Use HH:MM format");
                errorLabel.setVisible(true);
                return;
            }
            try {
                arrival = LocalTime.parse(arrText, DateTimeFormatter.ofPattern("HH:mm"));
            } catch (DateTimeParseException ex) {
                errorLabel.setText("Invalid arrival time. Use HH:MM format");
                errorLabel.setVisible(true);
                return;
            }

            BigDecimal fare;
            try {
                fare = new BigDecimal(fareText);
                if (fare.signum() <= 0) throw new NumberFormatException();
            } catch (NumberFormatException ex) {
                errorLabel.setText("Fare must be a positive number");
                errorLabel.setVisible(true);
                return;
            }

            try {
                Schedule schedule = existingSchedule != null ? existingSchedule : new Schedule();
                schedule.setBusId(selectedBus.getId());
                schedule.setRouteId(selectedRoute.getId());
                schedule.setTravelDate(travelDate);
                schedule.setDepartureTime(departure);
                schedule.setArrivalTime(arrival);
                schedule.setFare(fare);
                schedule.setBus(selectedBus);
                schedule.setRoute(selectedRoute);
                if (status != null) schedule.setStatus(status);

                if (existingSchedule != null) {
                    scheduleService.updateSchedule(schedule);
                } else {
                    scheduleService.createSchedule(schedule);
                }
                dialog.close();
                loadScheduleData();
            } catch (Exception ex) {
                errorLabel.setText(ex.getMessage());
                errorLabel.setVisible(true);
            }
        });

        cancelBtn.setOnAction(e -> dialog.close());

        form.getChildren().addAll(dialogTitle,
                createFormRow("Bus *", busCombo),
                createFormRow("Route *", routeCombo),
                createFormRow("Travel Date *", datePicker),
                createFormRow("Departure Time (HH:MM) *", depField),
                createFormRow("Arrival Time (HH:MM) *", arrField),
                createFormRow("Fare *", fareField),
                createFormRow("Status", statusCombo),
                errorLabel, buttons);

        Scene scene = new Scene(form);
        scene.getStylesheets().add(getClass().getResource("/css/main.css").toExternalForm());
        dialog.setScene(scene);
        dialog.showAndWait();
    }

    private void handleCancel(Stage owner, Schedule schedule) {
        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION);
        confirm.setTitle("Delete Schedule");
        confirm.setHeaderText(null);
        confirm.setContentText("Are you sure you want to delete this schedule? This will also delete all bookings on this schedule.");
        confirm.showAndWait().ifPresent(response -> {
            if (response == ButtonType.OK) {
                try {
                    scheduleService.deleteSchedule(schedule.getId());
                    loadScheduleData();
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
