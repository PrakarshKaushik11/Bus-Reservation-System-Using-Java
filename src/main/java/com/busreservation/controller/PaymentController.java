package com.busreservation.controller;

import com.busreservation.enums.PaymentMethod;
import com.busreservation.enums.PaymentStatus;
import com.busreservation.model.*;
import com.busreservation.service.BookingService;
import com.busreservation.service.PaymentService;
import com.busreservation.service.TicketService;
import com.busreservation.util.IdGenerator;
import com.busreservation.util.SessionManager;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.ToggleGroup;
import javafx.scene.layout.*;
import javafx.stage.Stage;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class PaymentController {

    private static ToggleGroup paymentToggleGroup;
    private static Label errorLabel;

    public static Parent createScreen(Stage stage) {
        Schedule schedule = BookingContext.getSchedule();
        List<Seat> seats = BookingContext.getSelectedSeats();

        if (schedule == null || seats.isEmpty()) {
            ScreenUtil.navigateTo("search-bus", stage);
            return new VBox();
        }

        Bus bus = schedule.getBus();
        Route route = schedule.getRoute();

        BorderPane root = new BorderPane();
        root.getStyleClass().add("root");

        root.setTop(ScreenUtil.createHeader("Payment", stage));
        root.setLeft(ScreenUtil.createSidebar(stage, "search-bus", false));

        VBox content = new VBox();
        content.getStyleClass().add("content-area");
        content.setSpacing(20);
        content.setPadding(new Insets(20));

        Label pageTitle = new Label("Payment");
        pageTitle.getStyleClass().add("page-title");

        HBox mainLayout = new HBox();
        mainLayout.setSpacing(24);
        mainLayout.setAlignment(Pos.CENTER_LEFT);
        HBox.setHgrow(mainLayout, Priority.ALWAYS);

        VBox summarySection = createSummarySection(schedule, seats, bus, route);
        VBox paymentSection = createPaymentSection(stage);

        Region formSpacer = new Region();
        HBox.setHgrow(formSpacer, Priority.ALWAYS);

        mainLayout.getChildren().addAll(summarySection, formSpacer, paymentSection);

        HBox bottomButtons = new HBox();
        bottomButtons.setSpacing(12);
        bottomButtons.setAlignment(Pos.CENTER_RIGHT);

        Button backBtn = new Button("\u2190 Back");
        backBtn.getStyleClass().add("secondary-button");
        backBtn.setOnAction(e -> ScreenUtil.navigateTo(stage, PassengerDetailsController.createScreen(stage)));

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        Button payBtn = new Button("PAY NOW");
        payBtn.getStyleClass().add("primary-button");
        payBtn.setOnAction(e -> handlePayment(stage, schedule, seats));

        bottomButtons.getChildren().addAll(backBtn, spacer, payBtn);

        content.getChildren().addAll(pageTitle, mainLayout, bottomButtons);
        root.setCenter(content);

        return root;
    }

    private static void handlePayment(Stage stage, Schedule schedule, List<Seat> seats) {
        if (paymentToggleGroup.getSelectedToggle() == null) {
            errorLabel.setText("Please select a payment method");
            errorLabel.setVisible(true);
            return;
        }

        errorLabel.setVisible(false);

        RadioButton selectedRadio = (RadioButton) paymentToggleGroup.getSelectedToggle();
        String methodStr = selectedRadio.getUserData().toString();
        PaymentMethod method = PaymentMethod.valueOf(methodStr);
        boolean isCash = "CASH".equals(methodStr);

        try {
            PaymentService paymentService = new PaymentService();
            BookingService bookingService = new BookingService();
            TicketService ticketService = new TicketService();

            User user = SessionManager.getInstance().getCurrentUser();
            if (user == null) {
                errorLabel.setText("Please log in to continue");
                errorLabel.setVisible(true);
                return;
            }

            List<Booking> bookings = new ArrayList<>();
            List<Ticket> tickets = new ArrayList<>();

            List<BookingContext.PassengerDetail> passengers = BookingContext.getPassengers();

            for (int i = 0; i < seats.size(); i++) {
                Seat seat = seats.get(i);

                BookingContext.PassengerDetail detail = (i < passengers.size())
                        ? passengers.get(i)
                        : new BookingContext.PassengerDetail(
                                BookingContext.getPassengerName(),
                                BookingContext.getPassengerAge(),
                                BookingContext.getPassengerGender());

                Booking booking = new Booking();
                booking.setUserId(user.getId());
                booking.setScheduleId(schedule.getId());
                booking.setSeatId(seat.getId());
                booking.setPassengerName(detail.getName());
                booking.setPassengerAge(detail.getAge());
                booking.setPassengerGender(detail.getGender());
                booking.setTotalAmount(schedule.getFare());

                booking = bookingService.createBooking(booking);

                Payment payment = new Payment();
                payment.setBookingId(booking.getId());
                payment.setPaymentMethod(method);
                payment.setAmount(schedule.getFare());
                payment.setStatus(PaymentStatus.SUCCESS);
                payment.setPaymentDate(LocalDateTime.now());
                payment.setPaymentReference(IdGenerator.generatePaymentReference());
                payment = paymentService.processPayment(payment);

                Ticket ticket = ticketService.generateTicket(booking.getId());

                // Reload full booking with schedule/bus/route/seat joins
                Booking fullBooking = bookingService.getBooking(booking.getId());
                bookings.add(fullBooking);
                tickets.add(ticket);
            }

            BookingContext.setCurrentBookings(bookings);
            BookingContext.setCurrentTickets(tickets);
            if (!bookings.isEmpty()) {
                BookingContext.setLastBooking(bookings.get(bookings.size() - 1));
            }
            if (!tickets.isEmpty()) {
                BookingContext.setLastTicket(tickets.get(tickets.size() - 1));
            }

            ScreenUtil.navigateTo(stage, BookingConfirmationController.createScreen(stage, bookings, tickets));

        } catch (Exception ex) {
            String msg = ex.getMessage();
            if (msg != null && msg.length() > 120) {
                msg = msg.substring(0, 120) + "...";
            }
            errorLabel.setText("Payment failed: " + msg);
            errorLabel.setVisible(true);
        }
    }

    private static VBox createSummarySection(Schedule schedule, List<Seat> seats, Bus bus, Route route) {
        VBox summary = new VBox();
        summary.getStyleClass().add("card");
        summary.setSpacing(12);
        summary.setMinWidth(300);
        summary.setMaxWidth(400);
        summary.setPadding(new Insets(20));

        Label summaryTitle = new Label("Booking Summary");
        summaryTitle.getStyleClass().add("section-title");

        Label separator = new Label("");
        separator.getStyleClass().add("separator");
        separator.setPrefHeight(1);
        separator.setMaxWidth(Double.MAX_VALUE);

        Label busLabel = new Label("Bus: " + (bus != null ? bus.getBusName() : "Bus"));
        busLabel.getStyleClass().add("card-title");

        Label fromLabel = new Label("From: " + (route != null ? route.getSource() : "Source"));
        fromLabel.getStyleClass().add("stat-label");

        Label toLabel = new Label("To: " + (route != null ? route.getDestination() : "Destination"));
        toLabel.getStyleClass().add("stat-label");

        String dateStr = schedule.getTravelDate().format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
        Label dateLabel = new Label("Date: " + dateStr);
        dateLabel.getStyleClass().add("stat-label");

        String depTime = schedule.getDepartureTime().format(DateTimeFormatter.ofPattern("HH:mm"));
        String arrTime = schedule.getArrivalTime().format(DateTimeFormatter.ofPattern("HH:mm"));
        Label timeLabel = new Label("Time: " + depTime + " - " + arrTime);
        timeLabel.getStyleClass().add("stat-label");

        String seatNumbers = seats.stream().map(Seat::getSeatNumber).collect(Collectors.joining(", "));
        Label seatLabel = new Label("Seat(s): " + seatNumbers + " (" + seats.size() + ")");
        seatLabel.getStyleClass().add("stat-label");

        Label separator2 = new Label("");
        separator2.getStyleClass().add("separator");
        separator2.setPrefHeight(1);
        separator2.setMaxWidth(Double.MAX_VALUE);

        BigDecimal totalAmount = schedule.getFare().multiply(BigDecimal.valueOf(seats.size()));
        Label fareLabel = new Label("Total Amount: \u20B9 " + totalAmount);
        fareLabel.getStyleClass().add("text-primary");
        fareLabel.setStyle("-fx-font-size: 20px; -fx-font-weight: bold;");

        summary.getChildren().addAll(summaryTitle, separator, busLabel, fromLabel, toLabel,
                dateLabel, timeLabel, seatLabel, separator2, fareLabel);

        return summary;
    }

    private static VBox createPaymentSection(Stage stage) {
        VBox paymentBox = new VBox();
        paymentBox.getStyleClass().add("card");
        paymentBox.setSpacing(16);
        paymentBox.setMinWidth(300);
        paymentBox.setMaxWidth(400);
        paymentBox.setPadding(new Insets(20));

        Label paymentTitle = new Label("Payment Method");
        paymentTitle.getStyleClass().add("section-title");

        paymentToggleGroup = new ToggleGroup();

        RadioButton upiBtn = new RadioButton("UPI");
        upiBtn.setToggleGroup(paymentToggleGroup);
        upiBtn.setUserData("UPI");
        upiBtn.getStyleClass().add("radio-button");

        RadioButton cardBtn = new RadioButton("Card");
        cardBtn.setToggleGroup(paymentToggleGroup);
        cardBtn.setUserData("CARD");
        cardBtn.getStyleClass().add("radio-button");

        RadioButton netBankingBtn = new RadioButton("Net Banking");
        netBankingBtn.setToggleGroup(paymentToggleGroup);
        netBankingBtn.setUserData("NET_BANKING");
        netBankingBtn.getStyleClass().add("radio-button");

        RadioButton cashBtn = new RadioButton("Cash");
        cashBtn.setToggleGroup(paymentToggleGroup);
        cashBtn.setUserData("CASH");
        cashBtn.getStyleClass().add("radio-button");

        errorLabel = new Label("");
        errorLabel.getStyleClass().add("error-label");
        errorLabel.setVisible(false);

        paymentBox.getChildren().addAll(paymentTitle, upiBtn, cardBtn, netBankingBtn, cashBtn, errorLabel);

        return paymentBox;
    }
}
