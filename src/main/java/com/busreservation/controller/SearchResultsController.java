package com.busreservation.controller;

import com.busreservation.model.Bus;
import com.busreservation.model.Schedule;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.List;

public class SearchResultsController {

    public static Parent createScreen(Stage stage, List<Schedule> schedules, String source,
                                       String destination, LocalDate travelDate) {
        BorderPane root = new BorderPane();
        root.getStyleClass().add("root");

        HBox header = ScreenUtil.createHeader("Search Buses", stage);
        VBox sidebar = ScreenUtil.createSidebar(stage, "search-bus", false);

        root.setTop(header);
        root.setLeft(sidebar);
        root.setCenter(createContent(stage, schedules, source, destination, travelDate));

        return root;
    }

    private static VBox createContent(Stage stage, List<Schedule> schedules, String source,
                                       String destination, LocalDate travelDate) {
        VBox content = new VBox();
        content.getStyleClass().add("content-area");
        content.setSpacing(16);
        content.setPadding(new Insets(20));

        Label pageTitle = new Label("Available Buses");
        pageTitle.getStyleClass().add("page-title");

        String dateStr = travelDate != null ? travelDate.format(DateTimeFormatter.ofPattern("dd/MM/yyyy")) : "";
        String subtitleText = (source != null && !source.isEmpty() ? source : "All") + " to " +
                (destination != null && !destination.isEmpty() ? destination : "All");
        if (!dateStr.isEmpty()) {
            subtitleText += " | " + dateStr;
        }
        subtitleText += " | " + (schedules != null ? schedules.size() : 0) + " Bus" + (schedules != null && schedules.size() != 1 ? "es" : "");

        Label subtitle = new Label(subtitleText);
        subtitle.getStyleClass().add("section-title");
        subtitle.setStyle("-fx-text-fill: #6b7280;");

        if (schedules == null || schedules.isEmpty()) {
            content.getChildren().addAll(pageTitle, subtitle, createEmptyState(stage));
        } else {
            content.getChildren().addAll(pageTitle, subtitle, createResultsTable(stage, schedules));
        }

        Button backBtn = new Button("\u2190 Back to Search");
        backBtn.getStyleClass().add("secondary-button");
        backBtn.setOnAction(e -> ScreenUtil.navigateTo("search-bus", stage));

        content.getChildren().add(backBtn);

        return content;
    }

    private static TableView<Schedule> createResultsTable(Stage stage, List<Schedule> schedules) {
        TableView<Schedule> table = new TableView<>();
        table.getStyleClass().add("data-table");
        table.setPrefHeight(500);
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);

        TableColumn<Schedule, String> busCol = new TableColumn<>("Bus");
        busCol.setCellValueFactory(data -> {
            Bus bus = data.getValue().getBus();
            String name = bus != null ? bus.getBusName() : "Bus";
            String number = bus != null ? bus.getBusNumber() : "";
            String type = bus != null && bus.getBusType() != null ? bus.getBusType().getValue() : "";
            return new SimpleStringProperty(name + " (" + number + ") - " + type);
        });

        TableColumn<Schedule, String> departureCol = new TableColumn<>("Departure");
        departureCol.setCellValueFactory(data -> {
            LocalTime time = data.getValue().getDepartureTime();
            return new SimpleStringProperty(time != null ? time.format(DateTimeFormatter.ofPattern("hh:mm a")) : "");
        });

        TableColumn<Schedule, String> arrivalCol = new TableColumn<>("Arrival");
        arrivalCol.setCellValueFactory(data -> {
            LocalTime time = data.getValue().getArrivalTime();
            return new SimpleStringProperty(time != null ? time.format(DateTimeFormatter.ofPattern("hh:mm a")) : "");
        });

        TableColumn<Schedule, String> durationCol = new TableColumn<>("Duration");
        durationCol.setCellValueFactory(data -> {
            LocalTime dep = data.getValue().getDepartureTime();
            LocalTime arr = data.getValue().getArrivalTime();
            if (dep != null && arr != null) {
                long minutes = ChronoUnit.MINUTES.between(dep, arr);
                if (minutes < 0) minutes += 24 * 60;
                long hours = minutes / 60;
                long mins = minutes % 60;
                return new SimpleStringProperty(hours + "h " + mins + "m");
            }
            return new SimpleStringProperty("");
        });

        TableColumn<Schedule, String> fareCol = new TableColumn<>("Fare");
        fareCol.setCellValueFactory(data -> {
            return new SimpleStringProperty("\u20B9" + (data.getValue().getFare() != null ? data.getValue().getFare() : "0"));
        });

        TableColumn<Schedule, String> seatsCol = new TableColumn<>("Seats");
        seatsCol.setCellValueFactory(data -> {
            Bus bus = data.getValue().getBus();
            return new SimpleStringProperty(bus != null ? String.valueOf(bus.getTotalSeats()) : "-");
        });

        TableColumn<Schedule, Void> actionCol = new TableColumn<>("Action");
        actionCol.setPrefWidth(100);
        actionCol.setCellValueFactory(data -> null);
        actionCol.setCellFactory(col -> new javafx.scene.control.TableCell<Schedule, Void>() {
            private final Button selectBtn = new Button("SELECT");
            {
                selectBtn.getStyleClass().add("primary-button");
                selectBtn.setStyle("-fx-font-size: 11px; -fx-padding: 4 12;");
                selectBtn.setOnAction(e -> {
                    Schedule schedule = getTableView().getItems().get(getIndex());
                    BookingContext.setSchedule(schedule);
                    ScreenUtil.navigateTo(stage, SeatSelectionController.createScreen(stage));
                });
            }

            @Override
            protected void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);
                setGraphic(empty ? null : selectBtn);
            }
        });

        table.getColumns().addAll(busCol, departureCol, arrivalCol, durationCol, fareCol, seatsCol, actionCol);

        ObservableList<Schedule> data = FXCollections.observableArrayList(schedules);
        table.setItems(data);

        return table;
    }

    private static VBox createEmptyState(Stage stage) {
        VBox emptyState = new VBox();
        emptyState.setAlignment(Pos.CENTER);
        emptyState.setPadding(new Insets(40));
        emptyState.setSpacing(12);

        Label emptyIcon = new Label("\uD83D\uDD0D");
        emptyIcon.setStyle("-fx-font-size: 48px;");

        Label emptyTitle = new Label("No buses found");
        emptyTitle.getStyleClass().add("section-title");

        Label emptyMsg = new Label("Try adjusting your search criteria or choose a different date.");
        emptyMsg.getStyleClass().add("stat-label");

        Button searchAgainBtn = new Button("Search Again");
        searchAgainBtn.getStyleClass().add("primary-button");
        searchAgainBtn.setOnAction(e -> ScreenUtil.navigateTo("search-bus", stage));

        emptyState.getChildren().addAll(emptyIcon, emptyTitle, emptyMsg, searchAgainBtn);
        return emptyState;
    }
}
