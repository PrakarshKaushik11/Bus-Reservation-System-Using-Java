package com.busreservation.controller;

import com.busreservation.model.Booking;
import com.busreservation.model.Schedule;
import com.busreservation.model.Seat;
import com.busreservation.model.Ticket;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.Separator;
import javafx.scene.layout.*;
import javafx.stage.Stage;

import java.math.BigDecimal;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.stream.Collectors;

public class BookingConfirmationController {

    private static List<Booking> savedBookings;
    private static List<Ticket> savedTickets;

    public static Parent createScreen(Stage stage, List<Booking> bookings, List<Ticket> tickets) {
        savedBookings = bookings;
        savedTickets = tickets;

        BorderPane root = new BorderPane();
        root.getStyleClass().add("root");

        root.setTop(ScreenUtil.createHeader("Booking Confirmation", stage));
        root.setLeft(ScreenUtil.createSidebar(stage, "search-bus", false));

        ScrollPane scrollPane = new ScrollPane();
        scrollPane.setFitToWidth(true);

        VBox content = new VBox();
        content.getStyleClass().add("content-area");
        content.setAlignment(Pos.TOP_CENTER);
        content.setSpacing(20);
        content.setPadding(new Insets(40));

        VBox card = new VBox();
        card.getStyleClass().add("card");
        card.setAlignment(Pos.TOP_CENTER);
        card.setSpacing(16);
        card.setMaxWidth(500);
        card.setMinWidth(400);
        card.setPadding(new Insets(32));

        Label checkmark = new Label("\u2705");
        checkmark.setStyle("-fx-font-size: 64px;");

        Label confirmedTitle = new Label("Booking Confirmed!");
        confirmedTitle.getStyleClass().add("page-title");
        confirmedTitle.setStyle("-fx-text-fill: #10b981;");

        String confirmText = bookings.size() == 1 
            ? "Your booking has been confirmed successfully."
            : "Your " + bookings.size() + " bookings have been confirmed successfully.";
        Label confirmedText = new Label(confirmText);
        confirmedText.getStyleClass().add("stat-label");

        Separator sep1 = new Separator();
        sep1.setMaxWidth(Double.MAX_VALUE);

        // Use first booking for common details
        Booking firstBooking = bookings.isEmpty() ? null : bookings.get(0);
        Schedule schedule = firstBooking != null ? firstBooking.getSchedule() : null;
        String busName = "";
        String busNumber = "";
        String source = "";
        String destination = "";
        String dateStr = "";
        String depTime = "";
        String arrTime = "";
        String seatNumbers = bookings.stream()
            .map(b -> b.getSeat() != null ? b.getSeat().getSeatNumber() : "")
            .filter(s -> !s.isEmpty())
            .collect(Collectors.joining(", "));

        BigDecimal totalAmount = bookings.stream()
            .map(Booking::getTotalAmount)
            .filter(a -> a != null)
            .reduce(BigDecimal.ZERO, BigDecimal::add);

        String bookingReferences = bookings.stream()
            .map(Booking::getBookingReference)
            .filter(r -> r != null)
            .collect(Collectors.joining(", "));

        if (schedule != null) {
            if (schedule.getBus() != null) {
                busName = schedule.getBus().getBusName();
                busNumber = schedule.getBus().getBusNumber();
            }
            if (schedule.getRoute() != null) {
                source = schedule.getRoute().getSource();
                destination = schedule.getRoute().getDestination();
            }
            dateStr = schedule.getTravelDate().format(DateTimeFormatter.ofPattern("dd MMM yyyy"));
            depTime = schedule.getDepartureTime().format(DateTimeFormatter.ofPattern("HH:mm"));
            arrTime = schedule.getArrivalTime().format(DateTimeFormatter.ofPattern("HH:mm"));
        }

        Label bookingRefLabel = new Label("Booking Reference" + (bookings.size() > 1 ? "s" : ""));
        bookingRefLabel.getStyleClass().add("stat-label");

        Label bookingRefValue = new Label(bookingReferences);
        bookingRefValue.setStyle("-fx-font-size: 22px; -fx-font-weight: bold; -fx-text-fill: #10b981;");

        Separator sep2 = new Separator();
        sep2.setMaxWidth(Double.MAX_VALUE);

        // Details grid
        GridPane detailsGrid = new GridPane();
        detailsGrid.setHgap(24);
        detailsGrid.setVgap(10);

        int row = 0;
        detailsGrid.add(createDetailCell("Bus", busName), 0, row);
        detailsGrid.add(createDetailCell("Bus No.", busNumber), 1, row);
        row++;
        detailsGrid.add(createDetailCell("Route", source + " -> " + destination), 0, row);
        detailsGrid.add(createDetailCell("Date", dateStr), 1, row);
        row++;
        detailsGrid.add(createDetailCell("Departure", depTime), 0, row);
        detailsGrid.add(createDetailCell("Arrival", arrTime), 1, row);
        row++;
        detailsGrid.add(createDetailCell("Seat" + (bookings.size() > 1 ? "s" : ""), seatNumbers), 0, row);
        detailsGrid.add(createDetailCell("Passenger", firstBooking != null ? firstBooking.getPassengerName() : ""), 1, row);
        row++;
        detailsGrid.add(createDetailCell("Total Amount", "\u20B9 " + totalAmount), 0, row);
        detailsGrid.add(createDetailCell("Status", firstBooking != null ? firstBooking.getStatus().getValue() : ""), 1, row);

        javafx.scene.layout.ColumnConstraints col0 = new javafx.scene.layout.ColumnConstraints();
        col0.setPercentWidth(50);
        javafx.scene.layout.ColumnConstraints col1 = new javafx.scene.layout.ColumnConstraints();
        col1.setPercentWidth(50);
        detailsGrid.getColumnConstraints().addAll(col0, col1);

        // --- Buttons ---
        HBox buttons = new HBox();
        buttons.setSpacing(16);
        buttons.setAlignment(Pos.CENTER);
        buttons.setPadding(new Insets(10, 0, 0, 0));

        Button viewTicketBtn = new Button("VIEW TICKET");
        viewTicketBtn.getStyleClass().add("primary-button");
        viewTicketBtn.setOnAction(e -> {
            if (!savedTickets.isEmpty()) {
                ScreenUtil.navigateTo(stage, TicketController.createScreen(stage, savedBookings, savedTickets));
            }
        });

        Button homeBtn = new Button("HOME");
        homeBtn.getStyleClass().add("secondary-button");
        homeBtn.setOnAction(e -> {
            BookingContext.clear();
            ScreenUtil.navigateTo("passenger-dashboard", stage);
        });

        buttons.getChildren().addAll(viewTicketBtn, homeBtn);

        card.getChildren().addAll(checkmark, confirmedTitle, confirmedText, sep1,
                bookingRefLabel, bookingRefValue, sep2, detailsGrid, buttons);
        content.getChildren().add(card);
        scrollPane.setContent(content);
        root.setCenter(scrollPane);

        return root;
    }

    private static VBox createDetailCell(String label, String value) {
        VBox box = new VBox();
        box.setSpacing(2);
        box.setPrefWidth(180);

        Label cellLabel = new Label(label);
        cellLabel.setStyle("-fx-font-size: 11px; -fx-text-fill: #9ca3af; -fx-font-weight: bold;");

        Label cellValue = new Label(value != null ? value : "N/A");
        cellValue.setStyle("-fx-font-size: 14px; -fx-font-weight: bold; -fx-text-fill: #1f2937;");
        cellValue.setWrapText(true);

        box.getChildren().addAll(cellLabel, cellValue);
        return box;
    }
}
