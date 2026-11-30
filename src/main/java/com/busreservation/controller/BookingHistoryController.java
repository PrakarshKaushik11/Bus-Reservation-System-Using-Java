package com.busreservation.controller;

import com.busreservation.enums.BookingStatus;
import com.busreservation.model.Booking;
import com.busreservation.model.Schedule;
import com.busreservation.model.Ticket;
import com.busreservation.service.BookingService;
import com.busreservation.service.TicketService;
import com.busreservation.util.SessionManager;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.time.format.DateTimeFormatter;
import java.util.List;

public class BookingHistoryController {

    public static Parent createScreen(Stage stage) {
        VBox content = new VBox();
        content.getStyleClass().add("content-area");
        content.setSpacing(16);

        Label pageTitle = new Label("My Bookings");
        pageTitle.getStyleClass().add("page-title");

        ScrollPane scrollPane = new ScrollPane();
        scrollPane.setFitToWidth(true);
        scrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.ALWAYS);

        VBox bookingsList = new VBox();
        bookingsList.setSpacing(12);

        try {
            BookingService bookingService = new BookingService();
            var user = SessionManager.getInstance().getCurrentUser();
            if (user == null) {
                Label errorLabel = new Label("Please log in to view your bookings.");
                errorLabel.getStyleClass().add("error-label");
                bookingsList.getChildren().add(errorLabel);
            } else {
                List<Booking> bookings = bookingService.getUserBookings(user.getId());

                if (bookings.isEmpty()) {
                    VBox emptyState = new VBox();
                    emptyState.setAlignment(Pos.CENTER);
                    emptyState.setPadding(new Insets(40));
                    emptyState.setSpacing(12);

                    Label emptyIcon = new Label("📋");
                    emptyIcon.setStyle("-fx-font-size: 48px;");

                    Label emptyTitle = new Label("No bookings found");
                    emptyTitle.getStyleClass().add("section-title");

                    Label emptyMsg = new Label("You haven't made any bookings yet. Search for buses to get started.");
                    emptyMsg.getStyleClass().add("stat-label");

                    Button searchBtn = new Button("Search Buses");
                    searchBtn.getStyleClass().add("primary-button");
                    searchBtn.setOnAction(e -> ScreenUtil.navigateTo("passenger-dashboard", stage));

                    emptyState.getChildren().addAll(emptyIcon, emptyTitle, emptyMsg, searchBtn);
                    bookingsList.getChildren().add(emptyState);
                } else {
                    for (Booking booking : bookings) {
                        bookingsList.getChildren().add(createBookingCard(stage, booking));
                    }
                }
            }
        } catch (Exception e) {
            Label errorLabel = new Label("Unable to load bookings: " + e.getMessage());
            errorLabel.getStyleClass().add("error-label");
            bookingsList.getChildren().add(errorLabel);
        }

        scrollPane.setContent(bookingsList);

        HBox bottomButtons = new HBox();
        bottomButtons.setSpacing(12);

        Button backBtn = new Button("← Back to Dashboard");
        backBtn.getStyleClass().add("secondary-button");
        backBtn.setOnAction(e -> ScreenUtil.navigateTo("passenger-dashboard", stage));

        bottomButtons.getChildren().add(backBtn);

        content.getChildren().addAll(pageTitle, scrollPane, bottomButtons);

        return content;
    }

    private static VBox createBookingCard(Stage stage, Booking booking) {
        VBox card = new VBox();
        card.getStyleClass().add("booking-card");
        card.setSpacing(10);

        Label refLabel = new Label("Ref: " + booking.getBookingReference());
        refLabel.getStyleClass().add("card-title");

        String busName = booking.getSchedule() != null && booking.getSchedule().getBus() != null
                ? booking.getSchedule().getBus().getBusName() : "Bus";
        Label busLabel = new Label(busName);
        busLabel.getStyleClass().add("section-title");

        String source = booking.getSchedule() != null && booking.getSchedule().getRoute() != null
                ? booking.getSchedule().getRoute().getSource() : "Source";
        String dest = booking.getSchedule() != null && booking.getSchedule().getRoute() != null
                ? booking.getSchedule().getRoute().getDestination() : "Destination";
        Label routeLabel = new Label(source + " → " + dest);
        routeLabel.getStyleClass().add("stat-label");

        if (booking.getSchedule() != null) {
            String dateStr = booking.getSchedule().getTravelDate().format(DateTimeFormatter.ofPattern("dd MMM yyyy"));
            Label dateLabel = new Label("Date: " + dateStr);
            dateLabel.getStyleClass().add("stat-label");
            card.getChildren().add(dateLabel);
        }

        Label seatLabel = new Label("Seat: " + (booking.getSeat() != null ? booking.getSeat().getSeatNumber() : "N/A"));
        seatLabel.getStyleClass().add("stat-label");

        Label amountLabel = new Label("₹" + booking.getTotalAmount());
        amountLabel.getStyleClass().add("text-primary");
        amountLabel.setStyle("-fx-font-size: 16px; -fx-font-weight: bold;");

        Label statusLabel = new Label(booking.getStatus().getValue());
        statusLabel.getStyleClass().addAll("status-badge", "status-" + booking.getStatus().getValue().toLowerCase());

        HBox bottomRow = new HBox();
        bottomRow.setSpacing(12);
        bottomRow.setAlignment(Pos.CENTER_LEFT);

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        bottomRow.getChildren().addAll(amountLabel, statusLabel, spacer);

        if (booking.getStatus() == BookingStatus.CONFIRMED) {
            Button viewTicketBtn = new Button("View Ticket");
            viewTicketBtn.getStyleClass().add("secondary-button");
            viewTicketBtn.setOnAction(e -> {
                try {
                    TicketService ticketService = new TicketService();
                    Ticket ticket = ticketService.getTicketByBooking(booking.getId());
                    ScreenUtil.navigateTo(stage, TicketController.createScreen(stage, List.of(booking), List.of(ticket)));
                } catch (Exception ex) {
                    Alert alert = new Alert(Alert.AlertType.ERROR, "Unable to load ticket: " + ex.getMessage(), ButtonType.OK);
                    alert.showAndWait();
                }
            });

            Button cancelBtn = new Button("Cancel");
            cancelBtn.getStyleClass().add("danger-button");
            cancelBtn.setOnAction(e -> {
                Alert confirm = new Alert(Alert.AlertType.CONFIRMATION,
                        "Are you sure you want to cancel this booking?", ButtonType.YES, ButtonType.NO);
                confirm.showAndWait().ifPresent(response -> {
                    if (response == ButtonType.YES) {
                        try {
                            BookingService bookingService = new BookingService();
                            var user = SessionManager.getInstance().getCurrentUser();
                            if (user != null) {
                                bookingService.cancelBooking(booking.getId(), user.getId());
                                ScreenUtil.navigateTo("my-bookings", stage);
                            }
                        } catch (Exception ex) {
                            Alert error = new Alert(Alert.AlertType.ERROR, "Failed to cancel: " + ex.getMessage(), ButtonType.OK);
                            error.showAndWait();
                        }
                    }
                });
            });

            bottomRow.getChildren().addAll(viewTicketBtn, cancelBtn);
        }

        card.getChildren().addAll(refLabel, busLabel, routeLabel, seatLabel, bottomRow);
        return card;
    }
}
