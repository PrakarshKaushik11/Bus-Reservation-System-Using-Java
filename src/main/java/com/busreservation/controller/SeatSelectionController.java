package com.busreservation.controller;

import com.busreservation.enums.BusType;
import com.busreservation.enums.SeatType;
import com.busreservation.model.Bus;
import com.busreservation.model.Schedule;
import com.busreservation.model.Seat;
import com.busreservation.service.SeatService;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.math.BigDecimal;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class SeatSelectionController {

    private static Label selectedSeatLabel;
    private static Button proceedBtn;

    public static Parent createScreen(Stage stage) {
        BookingContext.clearSeats();

        Schedule schedule = BookingContext.getSchedule();
        if (schedule == null) {
            ScreenUtil.navigateTo("search-bus", stage);
            return new VBox();
        }

        Bus bus = schedule.getBus();

        BorderPane root = new BorderPane();
        root.getStyleClass().add("root");

        root.setTop(ScreenUtil.createHeader("Seat Selection", stage));
        root.setLeft(ScreenUtil.createSidebar(stage, "search-bus", false));

        VBox centerContent = new VBox();
        centerContent.getStyleClass().add("content-area");
        centerContent.setSpacing(16);
        centerContent.setPadding(new Insets(24));

        Label pageTitle = new Label("Seat Selection");
        pageTitle.getStyleClass().add("page-title");

        String busName = bus != null ? bus.getBusName() : "Bus";
        String dateStr = schedule.getTravelDate().format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
        String depTime = schedule.getDepartureTime().format(DateTimeFormatter.ofPattern("HH:mm"));
        String arrTime = schedule.getArrivalTime().format(DateTimeFormatter.ofPattern("HH:mm"));
        String fare = schedule.getFare() != null ? schedule.getFare().toString() : "0";

        HBox infoBar = new HBox();
        infoBar.getStyleClass().add("card");
        infoBar.setSpacing(8);
        infoBar.setAlignment(Pos.CENTER_LEFT);
        infoBar.setPadding(new Insets(12, 16, 12, 16));
        Label infoLabel = new Label("Bus: " + busName + "  |  " + dateStr + "  |  " + depTime + " - " + arrTime + "  |  Fare: \u20B9 " + fare);
        infoLabel.getStyleClass().add("section-title");
        infoBar.getChildren().add(infoLabel);

        HBox legend = createLegend();

        VBox seatContainer = new VBox();
        seatContainer.setSpacing(8);
        seatContainer.setAlignment(Pos.CENTER);
        seatContainer.setPadding(new Insets(16));
        seatContainer.getStyleClass().add("card");

        Label driverLabel = new Label("DRIVER");
        driverLabel.setStyle("-fx-background-color: #6b7280; -fx-text-fill: white; -fx-padding: 6 24; -fx-background-radius: 6; -fx-font-size: 12px; -fx-font-weight: bold;");
        driverLabel.setAlignment(Pos.CENTER);

        boolean isDoubleDecker = bus != null && (bus.getBusType() == BusType.DOUBLE_DECKER || bus.getBusType() == BusType.DOUBLE_DECKER_AC);

        if (isDoubleDecker) {
            HBox deckPanels = new HBox(18);
            deckPanels.setAlignment(Pos.TOP_CENTER);
            deckPanels.getChildren().addAll(
                    buildDeckPanel(stage, schedule, "LOWER", "Lower deck"),
                    buildDeckPanel(stage, schedule, "UPPER", "Upper deck")
            );
            seatContainer.getChildren().addAll(driverLabel, deckPanels);
        } else {
            GridPane seatGrid = buildNormalBusGrid(stage, schedule);
            seatContainer.getChildren().addAll(driverLabel, seatGrid);
        }

        selectedSeatLabel = new Label("Selected Seat(s): None");
        selectedSeatLabel.getStyleClass().add("section-title");
        selectedSeatLabel.setPadding(new Insets(8, 0, 0, 0));

        proceedBtn = new Button("PROCEED");
        proceedBtn.getStyleClass().add("primary-button");
        proceedBtn.setDisable(true);
        proceedBtn.setOnAction(e -> {
            List<Seat> seats = BookingContext.getSelectedSeats();
            if (!seats.isEmpty()) {
                BookingContext.setTotalAmount(schedule.getFare().multiply(BigDecimal.valueOf(seats.size())));
                ScreenUtil.navigateTo(stage, PassengerDetailsController.createScreen(stage));
            }
        });

        centerContent.getChildren().addAll(pageTitle, infoBar, legend, seatContainer, selectedSeatLabel, proceedBtn);

        ScrollPane scrollPane = new ScrollPane();
        scrollPane.setContent(centerContent);
        scrollPane.setFitToWidth(true);
        scrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
        scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        scrollPane.getStyleClass().add("scroll-pane");

        root.setCenter(scrollPane);

        return root;
    }

    private static GridPane buildNormalBusGrid(Stage stage, Schedule schedule) {
        GridPane grid = new GridPane();
        grid.getStyleClass().add("seat-grid");
        grid.setHgap(6);
        grid.setVgap(6);
        grid.setAlignment(Pos.CENTER);

        javafx.scene.layout.ColumnConstraints c0 = new javafx.scene.layout.ColumnConstraints(65);
        javafx.scene.layout.ColumnConstraints c1 = new javafx.scene.layout.ColumnConstraints(65);
        javafx.scene.layout.ColumnConstraints c2 = new javafx.scene.layout.ColumnConstraints(40);
        javafx.scene.layout.ColumnConstraints c3 = new javafx.scene.layout.ColumnConstraints(65);
        javafx.scene.layout.ColumnConstraints c4 = new javafx.scene.layout.ColumnConstraints(65);
        javafx.scene.layout.ColumnConstraints c5 = new javafx.scene.layout.ColumnConstraints(65);
        grid.getColumnConstraints().addAll(c0, c1, c2, c3, c4, c5);

        List<Seat> allSeats = new ArrayList<>();
        List<Seat> bookedSeats = new ArrayList<>();

        try {
            SeatService seatService = new SeatService();
            if (schedule.getBusId() != null) {
                allSeats = seatService.getSeatsByBus(schedule.getBusId());
            }
            if (schedule.getId() != null) {
                bookedSeats = seatService.getBookedSeats(schedule.getId());
            }
        } catch (Exception e) {
            Label errorLabel = new Label("Unable to load seats. Please try again.");
            errorLabel.getStyleClass().add("error-label");
            grid.add(errorLabel, 0, 0);
            return grid;
        }

        Set<Long> bookedSeatIds = bookedSeats.stream()
                .map(Seat::getId)
                .collect(Collectors.toSet());

        Label hdr1 = createColumnHeader("Window");
        Label hdr2 = createColumnHeader("Aisle");
        Label hdr3 = createColumnHeader("Middle");
        Label hdr4 = createColumnHeader("Aisle");
        Label hdr5 = createColumnHeader("Window");

        grid.add(hdr1, 0, 0);
        grid.add(hdr2, 1, 0);
        grid.add(hdr3, 3, 0);
        grid.add(hdr4, 4, 0);
        grid.add(hdr5, 5, 0);

        int rowIndex = 1;
        int seatIndex = 0;
        int totalSeats = allSeats.size();

        while (seatIndex < totalSeats) {
            for (int c = 0; c < 2 && seatIndex < totalSeats; c++) {
                Seat seat = allSeats.get(seatIndex);
                boolean isBooked = bookedSeatIds.contains(seat.getId());
                Button seatBtn = createSeatButton(seat, isBooked, stage, grid);
                grid.add(seatBtn, c, rowIndex);
                seatIndex++;
            }

            Label aisle = new Label("");
            aisle.setPrefWidth(40);
            grid.add(aisle, 2, rowIndex);

            for (int c = 0; c < 3 && seatIndex < totalSeats; c++) {
                Seat seat = allSeats.get(seatIndex);
                boolean isBooked = bookedSeatIds.contains(seat.getId());
                Button seatBtn = createSeatButton(seat, isBooked, stage, grid);
                grid.add(seatBtn, 3 + c, rowIndex);
                seatIndex++;
            }

            rowIndex++;
        }

        if (allSeats.isEmpty()) {
            Label noSeats = new Label("No seats available for this bus.");
            noSeats.getStyleClass().add("stat-label");
            grid.add(noSeats, 0, 1, 6, 1);
        }

        return grid;
    }

    private static VBox buildDeckPanel(Stage stage, Schedule schedule, String deck, String title) {
        VBox panel = new VBox(12);
        panel.setAlignment(Pos.TOP_CENTER);
        panel.setPadding(new Insets(16, 12, 16, 12));
        panel.setStyle("-fx-background-color: #ffffff; -fx-background-radius: 14; "
                + "-fx-border-color: #e5e7eb; -fx-border-radius: 14;");
        panel.setMinWidth(250);
        panel.setMaxWidth(300);

        Label deckTitle = new Label(title);
        deckTitle.setStyle("-fx-font-size: 15px; -fx-font-weight: bold; -fx-text-fill: #1a2332;");
        panel.getChildren().addAll(deckTitle, buildDeckGrid(stage, schedule, deck));
        return panel;
    }

    private static GridPane buildDeckGrid(Stage stage, Schedule schedule, String deck) {
        GridPane grid = new GridPane();
        grid.getStyleClass().add("seat-grid");
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setAlignment(Pos.CENTER);

        List<Seat> deckSeats = new ArrayList<>();
        List<Seat> bookedSeats = new ArrayList<>();

        try {
            SeatService seatService = new SeatService();
            if (schedule.getBusId() != null) {
                deckSeats = seatService.getSeatsByBusAndDeck(schedule.getBusId(), deck);
            }
            if (schedule.getId() != null) {
                bookedSeats = seatService.getBookedSeats(schedule.getId());
            }
        } catch (Exception e) {
            Label errorLabel = new Label("Unable to load seats. Please try again.");
            errorLabel.getStyleClass().add("error-label");
            grid.add(errorLabel, 0, 0);
            return grid;
        }

        if (deckSeats.isEmpty()) {
            Label noSeats = new Label("No seats available on this deck.");
            noSeats.getStyleClass().add("stat-label");
            grid.add(noSeats, 0, 0);
            return grid;
        }

        Set<Long> bookedSeatIds = bookedSeats.stream()
                .map(Seat::getId)
                .collect(Collectors.toSet());
        deckSeats.sort(Comparator
                .comparing(SeatSelectionController::getSeatRow)
                .thenComparingInt(SeatSelectionController::getSeatPosition));

        final int columns = 3;
        BigDecimal fare = schedule.getFare() != null ? schedule.getFare() : BigDecimal.ZERO;
        for (int i = 0; i < deckSeats.size(); i++) {
            Seat seat = deckSeats.get(i);
            boolean isBooked = bookedSeatIds.contains(seat.getId());

            VBox seatTile = new VBox(3);
            seatTile.setAlignment(Pos.CENTER);
            Button seatButton = createSeatButton(seat, isBooked, stage, grid);
            Label seatPrice = new Label(isBooked ? "Sold" : "\u20B9" + fare.toPlainString());
            seatPrice.setStyle(isBooked
                    ? "-fx-font-size: 10px; -fx-text-fill: #9ca3af;"
                    : "-fx-font-size: 10px; -fx-text-fill: #6b7280;");
            seatTile.getChildren().addAll(seatButton, seatPrice);
            grid.add(seatTile, i % columns, i / columns);
        }

        return grid;
    }

    private static int getSeatPosition(Seat seat) {
        String digits = seat.getSeatNumber().replaceAll("\\D+", "");
        return digits.isEmpty() ? Integer.MAX_VALUE : Integer.parseInt(digits);
    }

    private static String getSeatRow(Seat seat) {
        return seat.getSeatNumber().replaceAll("\\d+", "");
    }

    private static Button createSeatButton(Seat seat, boolean isBooked, Stage stage, GridPane grid) {
        Button seatBtn = new Button(seat.getSeatNumber());
        seatBtn.getStyleClass().add("seat-button");
        if (seat.getSeatType() != null) {
            seatBtn.getStyleClass().add("seat-" + seat.getSeatType().name().toLowerCase());
        }

        if (isBooked) {
            seatBtn.getStyleClass().add("seat-booked");
            seatBtn.setDisable(true);
        } else {
            seatBtn.getStyleClass().add("seat-available");
            seatBtn.setOnAction(e -> handleSeatClick(seat, seatBtn, grid));
        }

        return seatBtn;
    }

    private static void handleSeatClick(Seat seat, Button clickedBtn, GridPane grid) {
        if (BookingContext.isSeatSelected(seat)) {
            BookingContext.removeSeat(seat);
            clickedBtn.getStyleClass().remove("seat-selected");
            clickedBtn.getStyleClass().add("seat-available");
        } else {
            BookingContext.addSeat(seat);
            clickedBtn.getStyleClass().remove("seat-available");
            clickedBtn.getStyleClass().add("seat-selected");
        }
        updateSelectedSeatLabel();
    }

    private static void updateSelectedSeatLabel() {
        List<Seat> seats = BookingContext.getSelectedSeats();
        if (seats.isEmpty()) {
            selectedSeatLabel.setText("Selected Seat(s): None");
            proceedBtn.setDisable(true);
        } else {
            String seatNumbers = seats.stream()
                    .map(Seat::getSeatNumber)
                    .collect(Collectors.joining(", "));
            selectedSeatLabel.setText("Selected Seat(s): " + seatNumbers + " (" + seats.size() + ")");
            proceedBtn.setDisable(false);
        }
    }

    private static Label createColumnHeader(String text) {
        Label label = new Label(text);
        label.setStyle("-fx-font-size: 12px; -fx-font-weight: bold; -fx-text-fill: #374151; -fx-padding: 0 4; -fx-wrap-text: false;");
        label.setMinWidth(40);
        return label;
    }

    private static HBox createLegend() {
        HBox legend = new HBox();
        legend.getStyleClass().add("seat-legend");
        legend.setSpacing(24);

        HBox availableItem = createLegendItem("#e5e7eb", "#374151", "Available");
        HBox selectedItem = createLegendItem("#1a2332", "white", "Selected");
        HBox bookedItem = createLegendItem("#9ca3af", "#6b7280", "Booked");

        legend.getChildren().addAll(availableItem, selectedItem, bookedItem);
        return legend;
    }

    private static HBox createLegendItem(String bgColor, String textColor, String text) {
        HBox item = new HBox();
        item.setSpacing(6);
        item.setAlignment(Pos.CENTER);

        Label swatch = new Label();
        swatch.setMinSize(18, 18);
        swatch.setMaxSize(18, 18);
        swatch.setStyle("-fx-background-color: " + bgColor + "; -fx-background-radius: 4;");

        Label label = new Label(text);
        label.setStyle("-fx-font-size: 13px; -fx-text-fill: #374151;");

        item.getChildren().addAll(swatch, label);
        return item;
    }
}
