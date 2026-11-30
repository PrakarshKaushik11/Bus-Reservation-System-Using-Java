package com.busreservation.controller;

import com.busreservation.model.Booking;
import com.busreservation.model.Schedule;
import com.busreservation.service.BookingService;
import com.busreservation.service.BusService;
import com.busreservation.service.RouteService;
import com.busreservation.service.ScheduleService;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.util.List;

public class AdminDashboardController {

    private final BusService busService = new BusService();
    private final RouteService routeService = new RouteService();
    private final ScheduleService scheduleService = new ScheduleService();
    private final BookingService bookingService = new BookingService();

    public BorderPane createScreen(Stage stage) {
        BorderPane root = new BorderPane();
        root.getStyleClass().add("root");

        root.setTop(ScreenUtil.createHeader("Admin Dashboard", stage));
        root.setLeft(ScreenUtil.createSidebar(stage, "dashboard", true));

        VBox content = new VBox();
        content.getStyleClass().add("content-area");
        content.setSpacing(20);
        content.setPadding(new Insets(20));

        Label pageTitle = new Label("Admin Dashboard");
        pageTitle.getStyleClass().add("page-title");

        int totalBuses = 0;
        int totalRoutes = 0;
        int totalSchedules = 0;
        int totalBookings = 0;

        try { totalBuses = busService.getAllBuses().size(); } catch (Exception ignored) {}
        try { totalRoutes = routeService.getAllRoutes().size(); } catch (Exception ignored) {}
        try { totalSchedules = scheduleService.getAllSchedules().size(); } catch (Exception ignored) {}
        try { totalBookings = bookingService.getAllBookings().size(); } catch (Exception ignored) {}

        HBox statsRow = new HBox();
        statsRow.setSpacing(16);
        statsRow.getChildren().addAll(
                createStatCard(String.valueOf(totalBuses), "Buses"),
                createStatCard(String.valueOf(totalRoutes), "Routes"),
                createStatCard(String.valueOf(totalSchedules), "Schedules"),
                createStatCard(String.valueOf(totalBookings), "Bookings")
        );

        VBox recentCard = new VBox();
        recentCard.getStyleClass().add("card");
        recentCard.setSpacing(12);
        recentCard.setPadding(new Insets(16));

        Label sectionTitle = new Label("Recent Bookings");
        sectionTitle.getStyleClass().add("section-title");

        TableView<Booking> table = new TableView<>();
        table.getStyleClass().add("table-view");
        table.setPrefHeight(300);
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);

        TableColumn<Booking, String> refCol = new TableColumn<>("Booking Ref");
        refCol.setCellValueFactory(data -> new SimpleStringProperty(
                data.getValue().getBookingReference() != null ? data.getValue().getBookingReference() : ""));

        TableColumn<Booking, String> passengerCol = new TableColumn<>("Passenger");
        passengerCol.setCellValueFactory(data -> new SimpleStringProperty(
                data.getValue().getPassengerName() != null ? data.getValue().getPassengerName() : ""));

        TableColumn<Booking, String> busCol = new TableColumn<>("Bus");
        busCol.setCellValueFactory(data -> {
            Booking b = data.getValue();
            if (b.getSchedule() != null && b.getSchedule().getBus() != null) {
                return new SimpleStringProperty(b.getSchedule().getBus().getBusNumber());
            }
            return new SimpleStringProperty("-");
        });

        TableColumn<Booking, String> dateCol = new TableColumn<>("Date");
        dateCol.setCellValueFactory(data -> new SimpleStringProperty(
                data.getValue().getBookingDate() != null ? data.getValue().getBookingDate().toLocalDate().toString() : ""));

        TableColumn<Booking, String> statusCol = new TableColumn<>("Status");
        statusCol.setCellValueFactory(data -> new SimpleStringProperty(
                data.getValue().getStatus() != null ? data.getValue().getStatus().getValue() : ""));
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

        table.getColumns().addAll(refCol, passengerCol, busCol, dateCol, statusCol);

        try {
            List<Booking> allBookings = bookingService.getAllBookings();
            for (Booking b : allBookings) {
                try {
                    Schedule sched = scheduleService.getSchedule(b.getScheduleId());
                    if (sched.getBus() == null) {
                        try { sched.setBus(busService.getBus(sched.getBusId())); } catch (Exception ignored) {}
                    }
                    if (sched.getRoute() == null) {
                        try { sched.setRoute(routeService.getRoute(sched.getRouteId())); } catch (Exception ignored) {}
                    }
                    b.setSchedule(sched);
                } catch (Exception ignored) {}
            }
            int startIndex = Math.max(0, allBookings.size() - 10);
            List<Booking> recentBookings = allBookings.subList(startIndex, allBookings.size());
            table.setItems(FXCollections.observableArrayList(recentBookings));
        } catch (Exception ignored) {}

        recentCard.getChildren().addAll(sectionTitle, table);

        Region spacer = new Region();
        VBox.setVgrow(spacer, Priority.ALWAYS);

        content.getChildren().addAll(pageTitle, statsRow, recentCard, spacer);
        root.setCenter(content);

        return root;
    }

    private VBox createStatCard(String value, String label) {
        VBox card = new VBox();
        card.getStyleClass().add("stat-card");
        card.setAlignment(Pos.CENTER);
        card.setSpacing(6);
        card.setMinWidth(160);
        card.setPadding(new Insets(16));

        Label valueLabel = new Label(value);
        valueLabel.getStyleClass().add("stat-value");

        Label textLabel = new Label(label);
        textLabel.getStyleClass().add("stat-label");

        card.getChildren().addAll(valueLabel, textLabel);
        return card;
    }
}
