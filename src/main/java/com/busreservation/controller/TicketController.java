package com.busreservation.controller;

import com.busreservation.dao.PaymentDAO;
import com.busreservation.model.Booking;
import com.busreservation.model.Payment;
import com.busreservation.model.Schedule;
import com.busreservation.model.Seat;
import com.busreservation.model.Ticket;
import com.busreservation.util.PdfGenerator;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.print.PrinterJob;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.Separator;
import javafx.scene.layout.*;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

import java.io.File;
import java.io.IOException;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class TicketController {

    private static final DateTimeFormatter TIME_FMT = DateTimeFormatter.ofPattern("HH:mm");
    private static final DateTimeFormatter DATE_FMT = DateTimeFormatter.ofPattern("dd MMM yyyy");
    private static final DateTimeFormatter DATETIME_FMT = DateTimeFormatter.ofPattern("dd MMM yyyy, HH:mm");

    public static Parent createScreen(Stage stage, List<Booking> bookings, List<Ticket> tickets) {
        BorderPane root = new BorderPane();
        root.getStyleClass().add("root");

        root.setTop(ScreenUtil.createHeader("Your Ticket" + (bookings.size() > 1 ? "s" : ""), stage));
        root.setLeft(ScreenUtil.createSidebar(stage, "search-bus", false));

        ScrollPane scrollPane = new ScrollPane();
        scrollPane.setFitToWidth(true);
        scrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
        scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);

        VBox content = new VBox();
        content.getStyleClass().add("content-area");
        content.setAlignment(Pos.TOP_CENTER);
        content.setSpacing(24);
        content.setPadding(new Insets(24));

        Label pageTitle = new Label("Your Ticket" + (bookings.size() > 1 ? "s" : ""));
        pageTitle.getStyleClass().add("page-title");
        content.getChildren().add(pageTitle);

        List<VBox> ticketCards = new ArrayList<>();
        int count = Math.min(bookings.size(), tickets.size());
        for (int i = 0; i < count; i++) {
            VBox card = buildTicketCard(bookings.get(i), tickets.get(i));
            ticketCards.add(card);
            content.getChildren().add(card);
        }

        // --- Buttons ---
        HBox buttonRow = new HBox();
        buttonRow.setSpacing(16);
        buttonRow.setAlignment(Pos.CENTER);
        buttonRow.setPadding(new Insets(10, 0, 10, 0));

        Button homeBtn = new Button("HOME");
        homeBtn.getStyleClass().add("secondary-button");
        homeBtn.setOnAction(e -> {
            BookingContext.clear();
            ScreenUtil.navigateTo("passenger-dashboard", stage);
        });

        Button downloadBtn = new Button("DOWNLOAD");
        downloadBtn.getStyleClass().add("primary-button");
        downloadBtn.setOnAction(e -> handleDownloadPdf(stage, bookings, tickets));

        Button printBtn = new Button("PRINT");
        printBtn.getStyleClass().add("secondary-button");
        printBtn.setOnAction(e -> handlePrintAll(ticketCards));

        buttonRow.getChildren().addAll(homeBtn, downloadBtn, printBtn);

        content.getChildren().add(buttonRow);
        scrollPane.setContent(content);
        root.setCenter(scrollPane);

        return root;
    }

    private static VBox buildTicketCard(Booking booking, Ticket ticket) {
        VBox ticketCard = new VBox();
        ticketCard.getStyleClass().add("ticket-card");
        ticketCard.setAlignment(Pos.TOP_LEFT);
        ticketCard.setSpacing(0);
        ticketCard.setMaxWidth(560);
        ticketCard.setPadding(new Insets(0));

        VBox ticketContent = new VBox();
        ticketContent.setSpacing(14);
        ticketContent.setPadding(new Insets(24));

        Schedule schedule = booking.getSchedule();
        String busName = (schedule != null && schedule.getBus() != null) ? schedule.getBus().getBusName() : "";
        String busNumber = (schedule != null && schedule.getBus() != null) ? schedule.getBus().getBusNumber() : "";
        String busType = (schedule != null && schedule.getBus() != null && schedule.getBus().getBusType() != null)
                ? schedule.getBus().getBusType().getValue().replace("_", " ") : "";
        String source = (schedule != null && schedule.getRoute() != null) ? schedule.getRoute().getSource() : "";
        String destination = (schedule != null && schedule.getRoute() != null) ? schedule.getRoute().getDestination() : "";
        String depTime = (schedule != null && schedule.getDepartureTime() != null) ? schedule.getDepartureTime().format(TIME_FMT) : "";
        String arrTime = (schedule != null && schedule.getArrivalTime() != null) ? schedule.getArrivalTime().format(TIME_FMT) : "";
        String dateStr = (schedule != null && schedule.getTravelDate() != null) ? schedule.getTravelDate().format(DATE_FMT) : "";
        String seatNumber = (booking.getSeat() != null) ? booking.getSeat().getSeatNumber() : "";
        String fare = booking.getTotalAmount() != null ? "\u20B9" + booking.getTotalAmount() : "";
        String bookingDate = booking.getBookingDate() != null ? booking.getBookingDate().format(DATETIME_FMT) : "";
        String status = booking.getStatus() != null ? booking.getStatus().getValue() : "";
        String passenger = booking.getPassengerName() != null ? booking.getPassengerName() : "";

        // --- Header ---
        VBox header = new VBox();
        header.setSpacing(4);

        Label ticketNumber = new Label("Ticket No: " + (ticket != null && ticket.getTicketNumber() != null ? ticket.getTicketNumber() : ""));
        ticketNumber.getStyleClass().add("section-title");
        ticketNumber.setWrapText(true);

        Label bookingRef = new Label("Booking Ref: " + (booking.getBookingReference() != null ? booking.getBookingReference() : ""));
        bookingRef.getStyleClass().add("stat-label");
        bookingRef.setWrapText(true);

        header.getChildren().addAll(ticketNumber, bookingRef);

        Separator sep1 = new Separator();

        // --- Bus Name ---
        Label busLabel = new Label(busName);
        busLabel.setStyle("-fx-font-size: 20px; -fx-font-weight: bold; -fx-text-fill: #1a2332;");
        busLabel.setWrapText(true);

        // --- Route row ---
        HBox routeRow = new HBox();
        routeRow.setSpacing(12);
        routeRow.setAlignment(Pos.CENTER);

        VBox sourceCol = new VBox();
        sourceCol.setAlignment(Pos.CENTER);
        Label sourceLabel = new Label(source);
        sourceLabel.setStyle("-fx-font-size: 18px; -fx-font-weight: bold; -fx-text-fill: #1a2332;");
        sourceLabel.setWrapText(true);
        Label timeFrom = new Label(depTime);
        timeFrom.setStyle("-fx-font-size: 12px; -fx-text-fill: #6b7280;");
        sourceCol.getChildren().addAll(sourceLabel, timeFrom);

        VBox arrowCol = new VBox();
        arrowCol.setAlignment(Pos.CENTER);
        Label arrow = new Label("\u2192");
        arrow.setStyle("-fx-font-size: 22px; -fx-text-fill: #3b82f6;");
        Label dateLabel = new Label(dateStr);
        dateLabel.setStyle("-fx-font-size: 11px; -fx-text-fill: #9ca3af;");
        arrowCol.getChildren().addAll(arrow, dateLabel);

        VBox destCol = new VBox();
        destCol.setAlignment(Pos.CENTER);
        Label destLabel = new Label(destination);
        destLabel.setStyle("-fx-font-size: 18px; -fx-font-weight: bold; -fx-text-fill: #1a2332;");
        destLabel.setWrapText(true);
        Label timeTo = new Label(arrTime);
        timeTo.setStyle("-fx-font-size: 12px; -fx-text-fill: #6b7280;");
        destCol.getChildren().addAll(destLabel, timeTo);

        routeRow.getChildren().addAll(sourceCol, arrowCol, destCol);

        Separator sep2 = new Separator();

        // --- Details grid ---
        GridPane detailsGrid = new GridPane();
        detailsGrid.setHgap(16);
        detailsGrid.setVgap(10);

        detailsGrid.add(createDetailCell("Bus Number", busNumber), 0, 0);
        detailsGrid.add(createDetailCell("Bus Type", busType), 1, 0);
        detailsGrid.add(createDetailCell("Seat Number", seatNumber), 0, 1);
        detailsGrid.add(createDetailCell("Passenger", passenger), 1, 1);
        detailsGrid.add(createDetailCell("Age", String.valueOf(booking.getPassengerAge())), 0, 2);
        detailsGrid.add(createDetailCell("Gender", booking.getPassengerGender() != null ? booking.getPassengerGender() : ""), 1, 2);
        detailsGrid.add(createDetailCell("Fare per Seat", fare), 0, 3);
        detailsGrid.add(createDetailCell("Total Amount", fare), 1, 3);
        detailsGrid.add(createDetailCell("Booking Date", bookingDate), 0, 4);
        detailsGrid.add(createDetailCell("Status", status), 1, 4);

        ColumnConstraints col0 = new ColumnConstraints();
        col0.setPercentWidth(50);
        ColumnConstraints col1 = new ColumnConstraints();
        col1.setPercentWidth(50);
        detailsGrid.getColumnConstraints().addAll(col0, col1);

        Separator sep3 = new Separator();

        // --- Payment info ---
        Label paymentTitle = new Label("Payment Information");
        paymentTitle.setStyle("-fx-font-size: 14px; -fx-font-weight: bold; -fx-text-fill: #374151;");

        String paymentMethod = "Unknown";
        String paymentAmount = fare;
        try {
            PaymentDAO paymentDAO = new PaymentDAO();
            Payment payment = paymentDAO.getPaymentByBookingId(booking.getId());
            if (payment != null && payment.getPaymentMethod() != null) {
                paymentMethod = payment.getPaymentMethod().getValue().replace("_", " ");
                if (payment.getAmount() != null) {
                    paymentAmount = "\u20B9" + payment.getAmount();
                }
            }
        } catch (Exception ignored) {
        }

        Label paymentInfo = new Label("Payment Method: " + paymentMethod + "\nAmount: " + paymentAmount);
        paymentInfo.setStyle("-fx-font-size: 13px; -fx-text-fill: #6b7280;");
        paymentInfo.setWrapText(true);

        Separator sep4 = new Separator();

        // --- Boarding ---
        Label boardingTitle = new Label("Boarding Point");
        boardingTitle.setStyle("-fx-font-size: 14px; -fx-font-weight: bold; -fx-text-fill: #374151;");
        Label boardingInfo = new Label(source + "  |  Reporting Time: " + depTime);
        boardingInfo.setStyle("-fx-font-size: 13px; -fx-text-fill: #6b7280;");
        boardingInfo.setWrapText(true);

        ticketContent.getChildren().addAll(
                header, sep1, busLabel, routeRow, sep2,
                detailsGrid, sep3, paymentTitle, paymentInfo,
                sep4, boardingTitle, boardingInfo
        );

        ticketCard.getChildren().add(ticketContent);
        return ticketCard;
    }

    private static VBox createDetailCell(String label, String value) {
        VBox box = new VBox();
        box.setSpacing(2);

        Label cellLabel = new Label(label);
        cellLabel.setStyle("-fx-font-size: 11px; -fx-text-fill: #9ca3af; -fx-font-weight: bold;");
        cellLabel.setWrapText(true);

        Label cellValue = new Label(value != null && !value.isEmpty() ? value : "N/A");
        cellValue.setStyle("-fx-font-size: 14px; -fx-font-weight: bold; -fx-text-fill: #1f2937;");
        cellValue.setWrapText(true);

        box.getChildren().addAll(cellLabel, cellValue);
        return box;
    }

    private static void handleDownloadPdf(Stage stage, List<Booking> bookings, List<Ticket> tickets) {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Save Ticket" + (tickets.size() > 1 ? "s" : ""));

        StringBuilder base = new StringBuilder();
        for (Ticket t : tickets) {
            if (base.length() > 0) base.append("_");
            base.append(t.getTicketNumber() != null ? t.getTicketNumber() : "ticket");
        }
        String name = base.length() > 50 ? base.substring(0, 50) : base.toString();
        fileChooser.setInitialFileName("Ticket_" + name + ".pdf");
        fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("PDF Files", "*.pdf"));

        File file = fileChooser.showSaveDialog(stage);
        if (file == null) return;

        try {
            List<PdfGenerator.Page> pages = new ArrayList<>();
            for (int i = 0; i < bookings.size() && i < tickets.size(); i++) {
                pages.add(buildTicketPdfPage(bookings.get(i), tickets.get(i)));
            }

            PdfGenerator.writePages(file, pages);

            ScreenUtil.showAlert(javafx.scene.control.Alert.AlertType.INFORMATION, "Saved",
                    "Ticket" + (pages.size() > 1 ? "s" : "") + " saved to:\n" + file.getAbsolutePath());
        } catch (IOException ex) {
            ScreenUtil.showAlert(javafx.scene.control.Alert.AlertType.ERROR, "Error",
                    "Failed to save ticket: " + ex.getMessage());
        }
    }

    // Theme colors (match main.css dark navy theme)
    private static final float NAVY_R = 0.10f, NAVY_G = 0.14f, NAVY_B = 0.20f;    // #1a2332
    private static final float LIGHT_R = 0.96f, LIGHT_G = 0.97f, LIGHT_B = 0.98f;  // #f5f7fa
    private static final float BORDER_R = 0.90f, BORDER_G = 0.91f, BORDER_B = 0.93f; // #e5e7eb
    private static final float BLUE_R = 0.23f, BLUE_G = 0.51f, BLUE_B = 0.96f;     // #3b82f6

    private static PdfGenerator.Page buildTicketPdfPage(Booking booking, Ticket ticket) {
        PdfGenerator.Page page = new PdfGenerator.Page();

        Schedule schedule = booking.getSchedule();
        String busName = (schedule != null && schedule.getBus() != null) ? schedule.getBus().getBusName() : "";
        String busNumber = (schedule != null && schedule.getBus() != null) ? schedule.getBus().getBusNumber() : "";
        String busType = (schedule != null && schedule.getBus() != null && schedule.getBus().getBusType() != null)
                ? schedule.getBus().getBusType().getValue().replace("_", " ") : "";
        String source = (schedule != null && schedule.getRoute() != null) ? schedule.getRoute().getSource() : "";
        String destination = (schedule != null && schedule.getRoute() != null) ? schedule.getRoute().getDestination() : "";
        String depTime = (schedule != null && schedule.getDepartureTime() != null) ? schedule.getDepartureTime().format(TIME_FMT) : "";
        String arrTime = (schedule != null && schedule.getArrivalTime() != null) ? schedule.getArrivalTime().format(TIME_FMT) : "";
        String dateStr = (schedule != null && schedule.getTravelDate() != null) ? schedule.getTravelDate().format(DATE_FMT) : "";
        String seatNumber = (booking.getSeat() != null) ? booking.getSeat().getSeatNumber() : "";
        String fare = booking.getTotalAmount() != null ? booking.getTotalAmount().toString() : "";
        String bookingDate = booking.getBookingDate() != null ? booking.getBookingDate().format(DATETIME_FMT) : "";
        String status = booking.getStatus() != null ? booking.getStatus().getValue() : "";
        String passenger = booking.getPassengerName() != null ? booking.getPassengerName() : "";
        int age = booking.getPassengerAge();
        String gender = booking.getPassengerGender() != null ? booking.getPassengerGender() : "";
        String ticketNo = ticket != null && ticket.getTicketNumber() != null ? ticket.getTicketNumber() : "";
        String bookingRef = booking.getBookingReference() != null ? booking.getBookingReference() : "";

        String paymentMethod = "Unknown";
        String paymentAmount = "Rs. " + fare;
        try {
            PaymentDAO paymentDAO = new PaymentDAO();
            Payment payment = paymentDAO.getPaymentByBookingId(booking.getId());
            if (payment != null && payment.getPaymentMethod() != null) {
                paymentMethod = payment.getPaymentMethod().getValue().replace("_", " ");
                if (payment.getAmount() != null) {
                    paymentAmount = "Rs. " + payment.getAmount();
                }
            }
        } catch (Exception ignored) {
        }

        float cardX = 40;
        float cardTop = 790;
        float cardW = 515;
        float cardH = 650;
        float cardBottom = cardTop - cardH;
        float pad = 24;

        // Card background (white) with rounded corners
        page.rects.add(new PdfGenerator.Rect(cardX, cardBottom, cardW, cardH, 1f, 1f, 1f, 10));

        // Header band (navy)
        float headerH = 80;
        float headerY = cardTop - headerH;
        page.rects.add(new PdfGenerator.Rect(cardX, headerY, cardW, headerH, NAVY_R, NAVY_G, NAVY_B, 10));
        page.rects.add(new PdfGenerator.Rect(cardX, headerY, cardW, 12, NAVY_R, NAVY_G, NAVY_B, 0));

        float tx = cardX + pad;
        float bodyRight = cardX + cardW - pad;

        // --- Header: brand block (left) ---
        float brandTop = cardTop - 26;
        page.texts.add(new PdfGenerator.TextLine("BUS RESERVATION SYSTEM", tx, brandTop, 16, true, 1f, 1f, 1f));
        page.texts.add(new PdfGenerator.TextLine("E-Ticket", tx, brandTop - 22, 11, false, 0.62f, 0.76f, 0.88f));

        // --- Header: refs block (right-aligned, wrapped to fit) ---
        float rightX = bodyRight;

        // Ticket No label (right edge)
        addRightText(page, "Ticket No", rightX, brandTop, 9, false, 0.62f, 0.76f, 0.88f);
        // Ticket No value (right-aligned, wrap to fit within ~250pt)
        float y = brandTop - 15;
        for (String seg : wrapText(ticketNo, rightX - 250, 10)) {
            page.texts.add(new PdfGenerator.TextLine(seg, rightX - textWidth(seg, 10), y, 10, true, 1f, 1f, 1f));
            y -= 12;
        }
        // Booking Ref label
        addRightText(page, "Booking Ref", rightX, y - 6, 9, false, 0.62f, 0.76f, 0.88f);
        // Booking Ref value (right-aligned, wrap)
        y -= 18;
        for (String seg : wrapText(bookingRef, rightX - 250, 9)) {
            page.texts.add(new PdfGenerator.TextLine(seg, rightX - textWidth(seg, 9), y, 9, false, 0.62f, 0.76f, 0.88f));
            y -= 11;
        }

        // Divider below header
        page.lines.add(new PdfGenerator.Line(cardX + 16, headerY, cardX + cardW - 16, headerY, 1f, BORDER_R, BORDER_G, BORDER_B, false));

        // --- Bus name + number ---
        float bodyTop = headerY - 22;
        page.texts.add(new PdfGenerator.TextLine(busName, tx, bodyTop, 18, true, NAVY_R, NAVY_G, NAVY_B));
        page.texts.add(new PdfGenerator.TextLine(busNumber + "  \u00B7  " + busType, tx, bodyTop - 17, 10, false, 0.42f, 0.45f, 0.51f));

        // --- Route row: three symmetric columns ---
        float routeY = bodyTop - 50;
        float centerX = cardX + cardW / 2f;

        // Source (left column, left-aligned)
        page.texts.add(new PdfGenerator.TextLine(source, tx, routeY, 17, true, NAVY_R, NAVY_G, NAVY_B));
        page.texts.add(new PdfGenerator.TextLine(depTime, tx, routeY - 17, 10, false, 0.42f, 0.45f, 0.51f));

        // Center: arrow + date (centered)
        float arrowW = 7.0f; // approximate width of "->" at font size 16
        page.texts.add(new PdfGenerator.TextLine("->", centerX - arrowW / 2f, routeY - 3, 16, false, BLUE_R, BLUE_G, BLUE_B));
        float dateW = dateStr.length() * 4.6f; // approximate width at size 9
        page.texts.add(new PdfGenerator.TextLine(dateStr, centerX - dateW / 2f, routeY - 20, 9, false, 0.60f, 0.63f, 0.67f));

        // Destination (right column, right-aligned)
        float destW = destination.length() * 8.5f; // approximate width at size 17
        page.texts.add(new PdfGenerator.TextLine(destination, bodyRight - destW, routeY, 17, true, NAVY_R, NAVY_G, NAVY_B));
        float arrW = arrTime.length() * 5.0f; // approximate width at size 10
        page.texts.add(new PdfGenerator.TextLine(arrTime, bodyRight - arrW, routeY - 17, 10, false, 0.42f, 0.45f, 0.51f));

        // Divider
        float div1Y = routeY - 40;
        page.lines.add(new PdfGenerator.Line(cardX + 16, div1Y, cardX + cardW - 16, div1Y, 1f, BORDER_R, BORDER_G, BORDER_B, false));

        // --- Details grid (2 even columns) ---
        float gridTop = div1Y - 22;
        float col2X = cardX + cardW / 2f + 6;
        float rowH = 30;

        int row = 0;
        addPdfDetail(page, tx, gridTop - row * rowH, "Bus Number", busNumber);
        addPdfDetail(page, col2X, gridTop - row * rowH, "Bus Type", busType);
        row++;
        addPdfDetail(page, tx, gridTop - row * rowH, "Seat Number", seatNumber);
        addPdfDetail(page, col2X, gridTop - row * rowH, "Passenger", passenger);
        row++;
        addPdfDetail(page, tx, gridTop - row * rowH, "Age", String.valueOf(age));
        addPdfDetail(page, col2X, gridTop - row * rowH, "Gender", gender);
        row++;
        addPdfDetail(page, tx, gridTop - row * rowH, "Fare per Seat", "Rs. " + fare);
        addPdfDetail(page, col2X, gridTop - row * rowH, "Total Amount", "Rs. " + fare);
        row++;
        addPdfDetail(page, tx, gridTop - row * rowH, "Booking Date", bookingDate);
        addPdfDetail(page, col2X, gridTop - row * rowH, "Status", status);

        // Divider
        float div2Y = gridTop - row * rowH - 16;
        page.lines.add(new PdfGenerator.Line(cardX + 16, div2Y, cardX + cardW - 16, div2Y, 1f, BORDER_R, BORDER_G, BORDER_B, false));

        // --- Payment section ---
        float payTop = div2Y - 18;
        page.texts.add(new PdfGenerator.TextLine("Payment Information", tx, payTop, 12, true, 0.22f, 0.27f, 0.33f));
        page.texts.add(new PdfGenerator.TextLine("Payment Method: " + paymentMethod, tx, payTop - 17, 10, false, 0.42f, 0.45f, 0.51f));
        page.texts.add(new PdfGenerator.TextLine("Amount: " + paymentAmount, tx, payTop - 33, 10, false, 0.42f, 0.45f, 0.51f));

        // Divider
        float div3Y = payTop - 48;
        page.lines.add(new PdfGenerator.Line(cardX + 16, div3Y, cardX + cardW - 16, div3Y, 1f, BORDER_R, BORDER_G, BORDER_B, false));

        // --- Boarding section ---
        float boardTop = div3Y - 18;
        page.texts.add(new PdfGenerator.TextLine("Boarding Point", tx, boardTop, 12, true, 0.22f, 0.27f, 0.33f));
        page.texts.add(new PdfGenerator.TextLine(source + "  |  Reporting Time: " + depTime, tx, boardTop - 17, 10, false, 0.42f, 0.45f, 0.51f));

        // --- Footer band ---
        float footerH = 38;
        float footerY = cardBottom;
        page.rects.add(new PdfGenerator.Rect(cardX, footerY, cardW, footerH, LIGHT_R, LIGHT_G, LIGHT_B, 10));
        page.rects.add(new PdfGenerator.Rect(cardX, footerY + footerH - 10, cardW, 10, LIGHT_R, LIGHT_G, LIGHT_B, 0));

        page.texts.add(new PdfGenerator.TextLine("Thank you for booking with us!", centerX - 90, footerY + 21, 11, true, NAVY_R, NAVY_G, NAVY_B));

        return page;
    }

    private static void addPdfDetail(PdfGenerator.Page page, float x, float y, String label, String value) {
        page.texts.add(new PdfGenerator.TextLine(label, x, y, 9, true, 0.60f, 0.63f, 0.67f));
        page.texts.add(new PdfGenerator.TextLine(value != null && !value.isEmpty() ? value : "N/A", x, y - 14, 11, false, NAVY_R, NAVY_G, NAVY_B));
    }

    private static void addRightText(PdfGenerator.Page page, String text, float rightX, float y,
                                     float size, boolean bold, float r, float g, float b) {
        float w = textWidth(text, size);
        page.texts.add(new PdfGenerator.TextLine(text, rightX - w, y, size, bold, r, g, b));
    }

    /** Approximate rendered width of a string using Helvetica at the given font size. */
    private static float textWidth(String text, float size) {
        if (text == null || text.isEmpty()) return 0;
        float total = 0;
        for (char c : text.toCharArray()) {
            total += charWidth(c);
        }
        return total * size;
    }

    /** Rough average glyph width per character for Helvetica (up to size scale). */
    private static float charWidth(char c) {
        if (c == 'i' || c == 'l' || c == 'I' || c == 'j' || c == '\'' || c == '.') return 0.28f;
        if (c == 'm' || c == 'w' || c == 'M' || c == 'W') return 0.85f;
        if (c == ' ') return 0.33f;
        if (c == '-' || c == ':') return 0.35f;
        if (Character.isUpperCase(c)) return 0.62f;
        if (Character.isDigit(c)) return 0.55f;
        return 0.52f;
    }

    /** Wrap a long string into lines no wider than maxWidth (in points). */
    private static List<String> wrapText(String text, float maxWidth, float size) {
        List<String> lines = new java.util.ArrayList<>();
        if (text == null || text.isEmpty()) {
            lines.add("");
            return lines;
        }
        StringBuilder current = new StringBuilder();
        for (char c : text.toCharArray()) {
            if (textWidth(current.toString() + c, size) > maxWidth && current.length() > 0) {
                lines.add(current.toString());
                current.setLength(0);
            }
            current.append(c);
        }
        if (current.length() > 0) {
            lines.add(current.toString());
        }
        if (lines.isEmpty()) {
            lines.add("");
        }
        return lines;
    }

    private static void handlePrintAll(List<VBox> cards) {
        PrinterJob printerJob = PrinterJob.createPrinterJob();
        if (printerJob != null) {
            boolean allDone = true;
            for (VBox card : cards) {
                if (!printerJob.printPage(card)) {
                    allDone = false;
                    break;
                }
            }
            if (allDone) {
                printerJob.endJob();
                ScreenUtil.showAlert(javafx.scene.control.Alert.AlertType.INFORMATION, "Printed",
                        "All tickets sent to printer.");
            } else {
                ScreenUtil.showAlert(javafx.scene.control.Alert.AlertType.WARNING, "Print",
                        "Some pages may not have been printed.");
            }
        } else {
            ScreenUtil.showAlert(javafx.scene.control.Alert.AlertType.WARNING, "Print",
                    "No printer found. Please install a printer.");
        }
    }
}