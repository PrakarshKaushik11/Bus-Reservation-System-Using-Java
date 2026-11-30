package com.busreservation.controller;

import com.busreservation.model.Bus;
import com.busreservation.model.Route;
import com.busreservation.model.Schedule;
import com.busreservation.model.Seat;
import com.busreservation.util.ValidationUtil;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class PassengerDetailsController {

    private static class PassengerForm {
        TextField nameField;
        TextField ageField;
        ComboBox<String> genderBox;
        String seatNumber;
    }

    private static List<PassengerForm> passengerForms = new ArrayList<>();
    private static TextField phoneFieldRef;
    private static TextField emailFieldRef;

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

        root.setTop(ScreenUtil.createHeader("Passenger Details", stage));
        root.setLeft(ScreenUtil.createSidebar(stage, "search-bus", false));

        ScrollPane mainScroll = new ScrollPane();
        mainScroll.setFitToWidth(true);
        mainScroll.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
        mainScroll.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);

        VBox centerContent = new VBox();
        centerContent.getStyleClass().add("content-area");
        centerContent.setSpacing(20);
        centerContent.setPadding(new Insets(24));

        Label pageTitle = new Label("Passenger Details");
        pageTitle.getStyleClass().add("page-title");

        HBox mainLayout = new HBox();
        mainLayout.setSpacing(24);
        HBox.setHgrow(mainLayout, Priority.ALWAYS);
        mainLayout.setAlignment(Pos.TOP_LEFT);

        VBox formsColumn = new VBox();
        formsColumn.setSpacing(20);
        formsColumn.setMinWidth(400);
        formsColumn.setMaxWidth(440);

        passengerForms = new ArrayList<>();

        for (int i = 0; i < seats.size(); i++) {
            Seat seat = seats.get(i);
            VBox passengerCard = createPassengerCard(i + 1, seat.getSeatNumber());
            formsColumn.getChildren().add(passengerCard);
        }

        VBox summarySection = createSummarySection(schedule, seats, bus, route);

        Region formSpacer = new Region();
        HBox.setHgrow(formSpacer, Priority.ALWAYS);

        mainLayout.getChildren().addAll(formsColumn, formSpacer, summarySection);

        HBox bottomButtons = new HBox();
        bottomButtons.setSpacing(12);
        bottomButtons.setAlignment(Pos.CENTER_LEFT);

        Button backBtn = new Button("BACK");
        backBtn.getStyleClass().add("secondary-button");
        backBtn.setOnAction(e -> ScreenUtil.navigateTo(stage, SeatSelectionController.createScreen(stage)));

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        Button continueBtn = new Button("CONTINUE");
        continueBtn.getStyleClass().add("primary-button");

        Label errorLabel = new Label("");
        errorLabel.getStyleClass().add("error-label");
        errorLabel.setVisible(false);

        continueBtn.setOnAction(e -> {
            List<BookingContext.PassengerDetail> details = new ArrayList<>();

            for (int i = 0; i < passengerForms.size(); i++) {
                PassengerForm form = passengerForms.get(i);

                String name = form.nameField != null ? form.nameField.getText().trim() : "";
                String ageText = form.ageField != null ? form.ageField.getText().trim() : "";
                String gender = form.genderBox != null ? form.genderBox.getValue() : null;

                if (name.isEmpty()) {
                    errorLabel.setText("Passenger " + (i + 1) + " (" + form.seatNumber + "): Name is required");
                    errorLabel.setVisible(true);
                    return;
                }

                if (name.length() < 2) {
                    errorLabel.setText("Passenger " + (i + 1) + " (" + form.seatNumber + "): Name must be at least 2 characters");
                    errorLabel.setVisible(true);
                    return;
                }

                if (ageText.isEmpty()) {
                    errorLabel.setText("Passenger " + (i + 1) + " (" + form.seatNumber + "): Age is required");
                    errorLabel.setVisible(true);
                    return;
                }

                int age;
                try {
                    age = Integer.parseInt(ageText);
                    if (age <= 0 || age > 150) {
                        errorLabel.setText("Passenger " + (i + 1) + " (" + form.seatNumber + "): Age must be between 1 and 150");
                        errorLabel.setVisible(true);
                        return;
                    }
                } catch (NumberFormatException ex) {
                    errorLabel.setText("Passenger " + (i + 1) + " (" + form.seatNumber + "): Age must be a valid number");
                    errorLabel.setVisible(true);
                    return;
                }

                if (gender == null || gender.isEmpty()) {
                    errorLabel.setText("Passenger " + (i + 1) + " (" + form.seatNumber + "): Please select a gender");
                    errorLabel.setVisible(true);
                    return;
                }

                details.add(new BookingContext.PassengerDetail(name, age, gender));
            }

            String phone = phoneFieldRef != null ? phoneFieldRef.getText().trim() : "";
            String email = emailFieldRef != null ? emailFieldRef.getText().trim() : "";

            if (!phone.isEmpty() && !ValidationUtil.isValidPhone(phone)) {
                errorLabel.setText("Phone must be exactly 10 digits");
                errorLabel.setVisible(true);
                return;
            }

            if (!email.isEmpty() && !ValidationUtil.isValidEmail(email)) {
                errorLabel.setText("Please enter a valid email address");
                errorLabel.setVisible(true);
                return;
            }

            errorLabel.setVisible(false);
            BookingContext.setPassengers(details);

            if (!details.isEmpty()) {
                BookingContext.PassengerDetail first = details.get(0);
                BookingContext.setPassengerName(first.getName());
                BookingContext.setPassengerAge(first.getAge());
                BookingContext.setPassengerGender(first.getGender());
            }

            ScreenUtil.navigateTo(stage, PaymentController.createScreen(stage));
        });

        bottomButtons.getChildren().addAll(backBtn, spacer, errorLabel, continueBtn);

        centerContent.getChildren().addAll(pageTitle, mainLayout, bottomButtons);
        mainScroll.setContent(centerContent);
        root.setCenter(mainScroll);

        return root;
    }

    private static VBox createPassengerCard(int index, String seatNumber) {
        VBox card = new VBox();
        card.getStyleClass().add("card");
        card.setSpacing(16);
        card.setMaxWidth(Double.MAX_VALUE);
        card.setPadding(new Insets(20));

        Label cardTitle = new Label("Passenger " + index + "  \u2022  Seat " + seatNumber);
        cardTitle.getStyleClass().add("section-title");

        VBox nameRow = new VBox();
        nameRow.getStyleClass().add("form-row");
        Label nameLabel = new Label("Full Name");
        nameLabel.getStyleClass().add("form-label");
        TextField nameField = new TextField();
        nameField.setPromptText("Enter full name");
        nameField.getStyleClass().add("form-field");
        nameField.setMaxWidth(Double.MAX_VALUE);
        nameRow.getChildren().addAll(nameLabel, nameField);

        VBox ageRow = new VBox();
        ageRow.getStyleClass().add("form-row");
        Label ageLabel = new Label("Age");
        ageLabel.getStyleClass().add("form-label");
        TextField ageField = new TextField();
        ageField.setPromptText("Enter age");
        ageField.getStyleClass().add("form-field");
        ageField.setMaxWidth(Double.MAX_VALUE);
        ageRow.getChildren().addAll(ageLabel, ageField);

        VBox genderRow = new VBox();
        genderRow.getStyleClass().add("form-row");
        Label genderLabel = new Label("Gender");
        genderLabel.getStyleClass().add("form-label");
        ObservableList<String> genders = FXCollections.observableArrayList("Male", "Female", "Other");
        ComboBox<String> genderBox = new ComboBox<>(genders);
        genderBox.setPromptText("Select gender");
        genderBox.getStyleClass().add("combo-box");
        genderBox.setMaxWidth(Double.MAX_VALUE);
        genderBox.getSelectionModel().selectFirst();
        genderRow.getChildren().addAll(genderLabel, genderBox);

        card.getChildren().addAll(cardTitle, nameRow, ageRow, genderRow);

        PassengerForm form = new PassengerForm();
        form.nameField = nameField;
        form.ageField = ageField;
        form.genderBox = genderBox;
        form.seatNumber = seatNumber;
        passengerForms.add(form);

        if (index == 1) {
            Label contactTitle = new Label("Contact Details");
            contactTitle.getStyleClass().add("section-title");
            contactTitle.setPadding(new Insets(8, 0, 0, 0));

            VBox phoneRow = new VBox();
            phoneRow.getStyleClass().add("form-row");
            Label phoneLabel = new Label("Phone");
            phoneLabel.getStyleClass().add("form-label");
            TextField phoneField = new TextField();
            phoneField.setPromptText("Enter phone number");
            phoneField.getStyleClass().add("form-field");
            phoneField.setMaxWidth(Double.MAX_VALUE);
            phoneFieldRef = phoneField;
            phoneRow.getChildren().addAll(phoneLabel, phoneField);

            VBox emailRow = new VBox();
            emailRow.getStyleClass().add("form-row");
            Label emailLabel = new Label("Email");
            emailLabel.getStyleClass().add("form-label");
            TextField emailField = new TextField();
            emailField.setPromptText("Enter email address");
            emailField.getStyleClass().add("form-field");
            emailField.setMaxWidth(Double.MAX_VALUE);
            emailFieldRef = emailField;
            emailRow.getChildren().addAll(emailLabel, emailField);

            card.getChildren().addAll(contactTitle, phoneRow, emailRow);
        }

        return card;
    }

    private static VBox createSummarySection(Schedule schedule, List<Seat> seats, Bus bus, Route route) {
        VBox summary = new VBox();
        summary.getStyleClass().add("card");
        summary.setSpacing(12);
        summary.setMinWidth(300);
        summary.setMaxWidth(380);
        summary.setPadding(new Insets(20));

        Label summaryTitle = new Label("Booking Summary");
        summaryTitle.getStyleClass().add("section-title");

        String busName = bus != null ? bus.getBusName() : "Bus";
        String busNumber = bus != null ? bus.getBusNumber() : "";
        Label busInfo = new Label(busName + " (" + busNumber + ")");
        busInfo.getStyleClass().add("section-title");
        busInfo.setWrapText(true);

        String sourceText = route != null ? route.getSource() : "Source";
        String destText = route != null ? route.getDestination() : "Destination";
        Label routeLabel = new Label(sourceText + " \u2192 " + destText);
        routeLabel.getStyleClass().add("stat-label");

        String dateStr = schedule.getTravelDate().format(DateTimeFormatter.ofPattern("dd MMM yyyy"));
        Label dateLabel = new Label("Date: " + dateStr);
        dateLabel.getStyleClass().add("stat-label");

        String depTime = schedule.getDepartureTime().format(DateTimeFormatter.ofPattern("hh:mm a"));
        String arrTime = schedule.getArrivalTime().format(DateTimeFormatter.ofPattern("hh:mm a"));
        Label timeLabel = new Label("Time: " + depTime + " \u2192 " + arrTime);
        timeLabel.getStyleClass().add("stat-label");

        Label separator1 = new Label("");
        separator1.setStyle("-fx-background-color: #e5e7eb; -fx-pref-height: 1; -fx-max-width: Infinity;");

        String seatNumbers = seats.stream().map(Seat::getSeatNumber).collect(Collectors.joining(", "));
        Label seatLabel = new Label("Seat(s): " + seatNumbers);
        seatLabel.getStyleClass().add("section-title");
        seatLabel.setWrapText(true);

        Label separator2 = new Label("");
        separator2.setStyle("-fx-background-color: #e5e7eb; -fx-pref-height: 1; -fx-max-width: Infinity;");

        java.math.BigDecimal totalFare = schedule.getFare().multiply(java.math.BigDecimal.valueOf(seats.size()));
        Label fareLabel = new Label("Fare: \u20B9 " + schedule.getFare() + " x " + seats.size() + " = \u20B9 " + totalFare);
        fareLabel.setStyle("-fx-font-size: 16px; -fx-font-weight: bold; -fx-text-fill: #1a2332;");
        fareLabel.setWrapText(true);

        summary.getChildren().addAll(summaryTitle, busInfo, routeLabel, dateLabel, timeLabel,
                separator1, seatLabel, separator2, fareLabel);

        return summary;
    }
}