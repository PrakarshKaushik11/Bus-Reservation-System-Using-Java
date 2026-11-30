package com.busreservation.controller;

import com.busreservation.enums.BookingStatus;
import com.busreservation.model.Booking;
import com.busreservation.model.Schedule;
import com.busreservation.model.Seat;
import com.busreservation.service.BookingService;
import com.busreservation.service.ScheduleService;
import com.busreservation.service.SeatService;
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
import javafx.scene.Scene;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.time.format.DateTimeFormatter;

public class BookingManagementController {

    private final BookingService bookingService = new BookingService();
    private final ScheduleService scheduleService = new ScheduleService();
    private final UserService userService = new UserService();
    private TableView<Booking> table;
    private ObservableList<Booking> bookingList;

    public BorderPane createScreen(Stage stage) {
        BorderPane root = new BorderPane();
        root.getStyleClass().add("root");

        root.setTop(ScreenUtil.createHeader("Manage Bookings", stage));
        root.setLeft(ScreenUtil.createSidebar(stage, "manage-bookings", true));

        VBox content = new VBox();
        content.getStyleClass().add("content-area");
        content.setSpacing(20);
        content.setPadding(new Insets(20));

        Label pageTitle = new Label("Manage Bookings");
        pageTitle.getStyleClass().add("page-title");

        HBox toolbar = new HBox();
        toolbar.setAlignment(Pos.CENTER_LEFT);
        toolbar.setSpacing(16);
        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);
        toolbar.getChildren().addAll(pageTitle, spacer);

        table = new TableView<>();
        table.getStyleClass().add("table-view");
        table.setPlaceholder(new Label("No bookings found."));

        TableColumn<Booking, String> refCol = new TableColumn<>("Booking Ref");
        refCol.setCellValueFactory(new PropertyValueFactory<>("bookingReference"));
        refCol.setPrefWidth(140);

        TableColumn<Booking, String> passengerCol = new TableColumn<>("Passenger");
        passengerCol.setCellValueFactory(new PropertyValueFactory<>("passengerName"));
        passengerCol.setPrefWidth(140);

        TableColumn<Booking, String> busCol = new TableColumn<>("Bus");
        busCol.setCellValueFactory(cd -> {
            Schedule sched = cd.getValue().getSchedule();
            if (sched != null && sched.getBus() != null) {
                return new ReadOnlyStringWrapper(sched.getBus().getBusNumber());
            }
            return new ReadOnlyStringWrapper("-");
        });
        busCol.setPrefWidth(100);

        TableColumn<Booking, String> routeCol = new TableColumn<>("Route");
        routeCol.setCellValueFactory(cd -> {
            Schedule sched = cd.getValue().getSchedule();
            if (sched != null && sched.getRoute() != null) {
                return new ReadOnlyStringWrapper(sched.getRoute().getSource() + " → " + sched.getRoute().getDestination());
            }
            return new ReadOnlyStringWrapper("-");
        });
        routeCol.setPrefWidth(180);

        TableColumn<Booking, String> dateCol = new TableColumn<>("Date");
        dateCol.setCellValueFactory(cd -> {
            Schedule sched = cd.getValue().getSchedule();
            if (sched != null && sched.getTravelDate() != null) {
                return new ReadOnlyStringWrapper(sched.getTravelDate().toString());
            }
            return new ReadOnlyStringWrapper("-");
        });
        dateCol.setPrefWidth(110);

        TableColumn<Booking, String> seatCol = new TableColumn<>("Seat");
        seatCol.setCellValueFactory(cd -> {
            Seat seat = cd.getValue().getSeat();
            return new ReadOnlyStringWrapper(seat != null ? seat.getSeatNumber() : String.valueOf(cd.getValue().getSeatId()));
        });
        seatCol.setPrefWidth(70);

        TableColumn<Booking, String> amountCol = new TableColumn<>("Amount");
        amountCol.setCellValueFactory(cd -> {
            if (cd.getValue().getTotalAmount() != null) {
                return new ReadOnlyStringWrapper("\u20B9" + cd.getValue().getTotalAmount());
            }
            return new ReadOnlyStringWrapper("-");
        });
        amountCol.setPrefWidth(90);

        TableColumn<Booking, String> statusCol = new TableColumn<>("Status");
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
                        case "CONFIRMED" -> "status-confirmed";
                        case "CANCELLED" -> "status-cancelled";
                        case "PENDING" -> "status-pending";
                        default -> "";
                    };
                    badge.getStyleClass().add(cssClass);
                    setGraphic(badge);
                    setText(null);
                }
            }
        });

        TableColumn<Booking, Void> actionsCol = new TableColumn<>("Action");
        actionsCol.setPrefWidth(200);
        actionsCol.setCellFactory(col -> new TableCell<>() {
            private final Button viewBtn = new Button("View Details");
            private final Button cancelBtn = new Button("Cancel");

            {
                viewBtn.getStyleClass().add("secondary-button");
                cancelBtn.getStyleClass().add("danger-button");
                viewBtn.setStyle("-fx-font-size: 12px; -fx-padding: 4 12;");
                cancelBtn.setStyle("-fx-font-size: 12px; -fx-padding: 4 12;");
            }

            @Override
            protected void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);
                if (empty || getTableRow() == null || getTableRow().getItem() == null) {
                    setGraphic(null);
                } else {
                    Booking booking = getTableRow().getItem();
                    viewBtn.setOnAction(e -> showBookingDetails(getTableView().getScene().getWindow() instanceof Stage s ? s : null, booking));
                    cancelBtn.setOnAction(e -> handleCancel(getTableView().getScene().getWindow() instanceof Stage s ? s : null, booking));
                    cancelBtn.setVisible(booking.getStatus() == BookingStatus.CONFIRMED);
                    cancelBtn.setManaged(booking.getStatus() == BookingStatus.CONFIRMED);
                    HBox box = new HBox(8, viewBtn, cancelBtn);
                    box.setAlignment(Pos.CENTER);
                    setGraphic(box);
                }
            }
        });

        table.getColumns().addAll(refCol, passengerCol, busCol, routeCol, dateCol, seatCol, amountCol, statusCol, actionsCol);
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);

        VBox.setVgrow(table, Priority.ALWAYS);
        content.getChildren().addAll(toolbar, table);
        root.setCenter(content);

        loadBookingData();
        return root;
    }

    private void loadBookingData() {
        try {
            ObservableList<Booking> bookings = FXCollections.observableArrayList(bookingService.getAllBookings());
            for (Booking b : bookings) {
                try {
                    Schedule sched = scheduleService.getSchedule(b.getScheduleId());
                    if (sched.getBus() == null) {
                        try { sched.setBus(new com.busreservation.service.BusService().getBus(sched.getBusId())); } catch (Exception ignored) {}
                    }
                    if (sched.getRoute() == null) {
                        try { sched.setRoute(new com.busreservation.service.RouteService().getRoute(sched.getRouteId())); } catch (Exception ignored) {}
                    }
                    b.setSchedule(sched);
                } catch (Exception ignored) {}
                try {
                    b.setUser(userService.getUserById(b.getUserId()));
                } catch (Exception ignored) {}
            }
            bookingList = bookings;
            table.setItems(bookingList);
        } catch (Exception e) {
            ScreenUtil.showAlert(Alert.AlertType.ERROR, "Error", "Failed to load bookings: " + e.getMessage());
        }
    }

    private void showBookingDetails(Stage owner, Booking booking) {
        Stage dialog = new Stage();
        dialog.initModality(Modality.APPLICATION_MODAL);
        if (owner != null) dialog.initOwner(owner);
        dialog.setTitle("Booking Details");

        VBox dialogContent = new VBox();
        dialogContent.setSpacing(10);
        dialogContent.setPadding(new Insets(24));
        dialogContent.getStyleClass().add("card");
        dialogContent.setMinWidth(420);

        Label title = new Label("Booking Details");
        title.getStyleClass().add("page-title");

        VBox details = new VBox();
        details.setSpacing(8);

        addDetailRow(details, "Booking Reference:", booking.getBookingReference());
        addDetailRow(details, "Passenger Name:", booking.getPassengerName());
        addDetailRow(details, "Passenger Age:", String.valueOf(booking.getPassengerAge()));
        addDetailRow(details, "Passenger Gender:", booking.getPassengerGender());
        addDetailRow(details, "Status:", booking.getStatus().getValue());

        if (booking.getBookingDate() != null) {
            addDetailRow(details, "Booking Date:", booking.getBookingDate().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm")));
        }

        if (booking.getTotalAmount() != null) {
            addDetailRow(details, "Total Amount:", "\u20B9" + booking.getTotalAmount());
        }

        Schedule sched = booking.getSchedule();
        if (sched != null) {
            if (sched.getBus() != null) {
                addDetailRow(details, "Bus:", sched.getBus().getBusNumber() + " (" + sched.getBus().getBusName() + ")");
            }
            if (sched.getRoute() != null) {
                addDetailRow(details, "Route:", sched.getRoute().getSource() + " → " + sched.getRoute().getDestination());
            }
            if (sched.getTravelDate() != null) {
                addDetailRow(details, "Travel Date:", sched.getTravelDate().toString());
            }
            if (sched.getDepartureTime() != null) {
                addDetailRow(details, "Departure:", sched.getDepartureTime().format(DateTimeFormatter.ofPattern("HH:mm")));
            }
            if (sched.getArrivalTime() != null) {
                addDetailRow(details, "Arrival:", sched.getArrivalTime().format(DateTimeFormatter.ofPattern("HH:mm")));
            }
        }

        if (booking.getUser() != null) {
            addDetailRow(details, "User:", booking.getUser().getFullName() + " (" + booking.getUser().getEmail() + ")");
        }

        Button closeBtn = new Button("Close");
        closeBtn.getStyleClass().add("secondary-button");
        closeBtn.setOnAction(e -> dialog.close());

        dialogContent.getChildren().addAll(title, details, closeBtn);

        Scene scene = new Scene(dialogContent);
        scene.getStylesheets().add(getClass().getResource("/css/main.css").toExternalForm());
        dialog.setScene(scene);
        dialog.showAndWait();
    }

    private void addDetailRow(VBox parent, String labelText, String value) {
        HBox row = new HBox(8);
        row.setAlignment(Pos.CENTER_LEFT);
        Label label = new Label(labelText);
        label.setStyle("-fx-font-weight: bold; -fx-font-size: 13px;");
        Label valueLabel = new Label(value != null ? value : "-");
        valueLabel.setStyle("-fx-font-size: 13px;");
        row.getChildren().addAll(label, valueLabel);
        parent.getChildren().add(row);
    }

    private void handleCancel(Stage owner, Booking booking) {
        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION);
        confirm.setTitle("Delete Booking");
        confirm.setHeaderText(null);
        confirm.setContentText("Are you sure you want to delete booking \"" + booking.getBookingReference() + "\"? This will also delete associated payment and ticket.");
        confirm.showAndWait().ifPresent(response -> {
            if (response == ButtonType.OK) {
                try {
                    bookingService.deleteBooking(booking.getId());
                    loadBookingData();
                } catch (Exception e) {
                    ScreenUtil.showAlert(Alert.AlertType.ERROR, "Error", "Failed to delete: " + e.getMessage());
                }
            }
        });
    }
}
