package com.busreservation.controller;

import com.busreservation.enums.UserRole;
import com.busreservation.model.Booking;
import com.busreservation.model.Schedule;
import com.busreservation.model.Ticket;
import com.busreservation.service.RouteService;
import com.busreservation.service.ScheduleService;
import com.busreservation.util.SessionManager;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.Parent;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class ScreenUtil {

    private ScreenUtil() {
    }

    public static HBox createHeader(String title, Stage stage) {
        HBox header = new HBox();
        header.getStyleClass().add("app-header");
        header.setAlignment(Pos.CENTER_LEFT);
        header.setSpacing(12);

        Label appName = new Label("Bus Reservation System");
        appName.getStyleClass().add("app-title");

        Label separator = new Label("|");
        separator.setStyle("-fx-text-fill: #d1d5db;");

        Label pageTitle = new Label(title);
        pageTitle.setStyle("-fx-font-size: 14px; -fx-text-fill: #6b7280;");

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        SessionManager session = SessionManager.getInstance();
        if (session.isLoggedIn()) {
            Label userLabel = new Label(session.getCurrentUser().getFullName());
            userLabel.setStyle("-fx-font-size: 13px; -fx-text-fill: #6b7280;");

            Button logoutBtn = new Button("Logout");
            logoutBtn.getStyleClass().add("danger-button");
            logoutBtn.setOnAction(e -> {
                session.clearSession();
                navigateTo("login", stage);
            });

            header.getChildren().addAll(appName, separator, pageTitle, spacer, userLabel, logoutBtn);
        } else {
            header.getChildren().addAll(appName, separator, pageTitle, spacer);
        }

        return header;
    }

    public static VBox createSidebar(Stage stage, String activeItem, boolean isAdmin) {
        VBox sidebar = new VBox();
        sidebar.getStyleClass().add("sidebar");

        if (isAdmin) {
            sidebar.getChildren().addAll(
                    createSidebarButton("Dashboard", "dashboard".equals(activeItem), () -> navigateTo("admin-dashboard", stage)),
                    createSidebarButton("Manage Buses", "manage-buses".equals(activeItem), () -> navigateTo("manage-buses", stage)),
                    createSidebarButton("Manage Routes", "manage-routes".equals(activeItem), () -> navigateTo("manage-routes", stage)),
                    createSidebarButton("Manage Schedules", "manage-schedules".equals(activeItem), () -> navigateTo("manage-schedules", stage)),
                    createSidebarButton("Manage Bookings", "manage-bookings".equals(activeItem), () -> navigateTo("manage-bookings", stage)),
                    createSidebarButton("Manage Users", "manage-users".equals(activeItem), () -> navigateTo("manage-users", stage))
            );
        } else {
            sidebar.getChildren().addAll(
                    createSidebarButton("Dashboard", "dashboard".equals(activeItem), () -> navigateTo("passenger-dashboard", stage)),
                    createSidebarButton("Search Bus", "search-bus".equals(activeItem), () -> navigateTo("search-bus", stage)),
                    createSidebarButton("My Bookings", "my-bookings".equals(activeItem), () -> navigateTo("my-bookings", stage)),
                    createSidebarButton("Profile", "profile".equals(activeItem), () -> navigateTo("profile", stage))
            );
        }

        return sidebar;
    }

    private static Button createSidebarButton(String text, boolean active, Runnable action) {
        Button button = new Button(text);
        button.getStyleClass().add("sidebar-button");
        if (active) {
            button.getStyleClass().add("active");
        }
        button.setMaxWidth(Double.MAX_VALUE);
        button.setAlignment(Pos.CENTER_LEFT);
        button.setOnAction(e -> action.run());
        return button;
    }

    private static Scene buildScene(Stage stage, Parent content) {
        boolean maximized = stage.isMaximized();
        boolean fullScreen = stage.isFullScreen();

        Scene scene = stage.getScene();
        String css = ScreenUtil.class.getResource("/css/main.css").toExternalForm();

        if (scene == null) {
            scene = new Scene(content, 1200, 800);
            scene.getStylesheets().add(css);
        } else {
            scene.setRoot(content);
            if (!scene.getStylesheets().contains(css)) {
                scene.getStylesheets().add(css);
            }
        }

        stage.setMaximized(maximized);
        stage.setFullScreen(fullScreen);
        return scene;
    }

    public static void showAlert(Alert.AlertType type, String title, String message) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    public static void navigateTo(Stage stage, Parent content) {
        buildScene(stage, content);
    }

    public static void navigateTo(String screen, Stage stage) {
        SessionManager session = SessionManager.getInstance();

        switch (screen) {
            case "login":
                LoginController loginController = new LoginController();
                Scene loginScene = buildScene(stage, loginController.createLoginScreen(stage));
                stage.setScene(loginScene);
                return;

            case "register":
                RegisterController registerController = new RegisterController();
                Scene registerScene = buildScene(stage, registerController.createRegisterScreen(stage));
                stage.setScene(registerScene);
                return;

            case "passenger-dashboard":
                BorderPane passengerRoot = new BorderPane();
                passengerRoot.getStyleClass().add("root");
                PassengerDashboardController passengerController = new PassengerDashboardController();
                passengerRoot.setTop(createHeader("Passenger Dashboard", stage));
                passengerRoot.setLeft(createSidebar(stage, "dashboard", false));
                passengerRoot.setCenter(passengerController.createDashboard(stage));
                stage.setScene(buildScene(stage, passengerRoot));
                return;

            case "admin-dashboard":
                AdminDashboardController adminController = new AdminDashboardController();
                BorderPane adminRoot = adminController.createScreen(stage);
                stage.setScene(buildScene(stage, adminRoot));
                return;

            case "manage-buses":
                BusManagementController busController = new BusManagementController();
                BorderPane busRoot = busController.createScreen(stage);
                stage.setScene(buildScene(stage, busRoot));
                return;

            case "manage-routes":
                RouteManagementController routeController = new RouteManagementController();
                BorderPane routeRoot = routeController.createScreen(stage);
                stage.setScene(buildScene(stage, routeRoot));
                return;

            case "manage-schedules":
                ScheduleManagementController scheduleController = new ScheduleManagementController();
                BorderPane scheduleRoot = scheduleController.createScreen(stage);
                stage.setScene(buildScene(stage, scheduleRoot));
                return;

            case "manage-bookings":
                BookingManagementController bookingController = new BookingManagementController();
                BorderPane bookingRoot = bookingController.createScreen(stage);
                stage.setScene(buildScene(stage, bookingRoot));
                return;

            case "manage-users":
                UserManagementController userController = new UserManagementController();
                BorderPane userRoot = userController.createScreen(stage);
                stage.setScene(buildScene(stage, userRoot));
                return;

            case "search-bus":
                BorderPane searchRoot = new BorderPane();
                searchRoot.getStyleClass().add("root");
                searchRoot.setTop(createHeader("Search Buses", stage));
                searchRoot.setLeft(createSidebar(stage, "search-bus", false));

                VBox searchContent = new VBox();
                searchContent.getStyleClass().add("content-area");
                searchContent.setSpacing(20);
                searchContent.setPadding(new Insets(20));

                Label searchTitle = new Label("Search Available Buses");
                searchTitle.getStyleClass().add("page-title");

                VBox searchCard = new VBox();
                searchCard.getStyleClass().add("card");
                searchCard.setSpacing(16);
                searchCard.setPadding(new Insets(20));

                Label searchCardTitle = new Label("Find Your Trip");
                searchCardTitle.getStyleClass().add("section-title");

                HBox searchFields = new HBox();
                searchFields.setSpacing(16);
                searchFields.setAlignment(Pos.CENTER_LEFT);

                VBox sourceBox = new VBox();
                sourceBox.setSpacing(4);
                Label sourceLabel = new Label("From");
                sourceLabel.getStyleClass().add("form-label");
                ComboBox<String> sourceCombo = new ComboBox<>();
                sourceCombo.setPromptText("Select source city");
                sourceCombo.getStyleClass().add("form-field");
                sourceCombo.setPrefWidth(200);
                sourceBox.getChildren().addAll(sourceLabel, sourceCombo);

                VBox destBox = new VBox();
                destBox.setSpacing(4);
                Label destLabel = new Label("To");
                destLabel.getStyleClass().add("form-label");
                ComboBox<String> destCombo = new ComboBox<>();
                destCombo.setPromptText("Select destination city");
                destCombo.getStyleClass().add("form-field");
                destCombo.setPrefWidth(200);
                destBox.getChildren().addAll(destLabel, destCombo);

                VBox dateBox = new VBox();
                dateBox.setSpacing(4);
                Label dateLabel = new Label("Travel Date");
                dateLabel.getStyleClass().add("form-label");
                DatePicker datePicker = new DatePicker();
                datePicker.setPromptText("Select date");
                datePicker.getStyleClass().add("form-field");
                dateBox.getChildren().addAll(dateLabel, datePicker);

                Region searchSpacer = new Region();
                HBox.setHgrow(searchSpacer, Priority.ALWAYS);

                Button doSearchBtn = new Button("Search Buses");
                doSearchBtn.getStyleClass().add("primary-button");
                doSearchBtn.setOnAction(e -> {
                    String source = sourceCombo.getValue();
                    String destination = destCombo.getValue();
                    LocalDate travelDate = datePicker.getValue();

                    if (source == null || source.isEmpty()) {
                        showAlert(Alert.AlertType.WARNING, "Validation", "Please select a source city");
                        return;
                    }
                    if (destination == null || destination.isEmpty()) {
                        showAlert(Alert.AlertType.WARNING, "Validation", "Please select a destination city");
                        return;
                    }
                    if (source.equals(destination)) {
                        showAlert(Alert.AlertType.WARNING, "Validation", "Source and destination cannot be the same");
                        return;
                    }
                    if (travelDate == null) {
                        showAlert(Alert.AlertType.WARNING, "Validation", "Please select a travel date");
                        return;
                    }

                    try {
                        ScheduleService scheduleService = new ScheduleService();
                        List<Schedule> schedules = scheduleService.searchSchedules(source, destination, travelDate);

                        if (schedules.isEmpty()) {
                            showAlert(Alert.AlertType.INFORMATION, "No Results", "No buses found for the selected route and date.");
                            return;
                        }

                        Parent resultsScreen = SearchResultsController.createScreen(stage, schedules, source, destination, travelDate);
                        navigateTo(stage, resultsScreen);
                    } catch (Exception ex) {
                        showAlert(Alert.AlertType.ERROR, "Error", "Failed to search: " + ex.getMessage());
                    }
                });

                searchFields.getChildren().addAll(sourceBox, destBox, dateBox, searchSpacer, doSearchBtn);
                searchCard.getChildren().addAll(searchCardTitle, searchFields);
                searchContent.getChildren().addAll(searchTitle, searchCard);
                searchRoot.setCenter(searchContent);

                stage.setScene(buildScene(stage, searchRoot));

                try {
                    RouteService routeService = new RouteService();
                    List<com.busreservation.model.Route> routes = routeService.getActiveRoutes();
                    Set<String> sources = new HashSet<>();
                    Set<String> destinations = new HashSet<>();
                    for (com.busreservation.model.Route route : routes) {
                        if (route.getSource() != null) sources.add(route.getSource());
                        if (route.getDestination() != null) destinations.add(route.getDestination());
                    }
                    sourceCombo.getItems().addAll(sources);
                    destCombo.getItems().addAll(destinations);
                } catch (Exception ex) {
                    // Silently fail - combo boxes will be empty
                }
                return;

            case "my-bookings":
                BorderPane myBookingsRoot = new BorderPane();
                myBookingsRoot.getStyleClass().add("root");
                myBookingsRoot.setTop(createHeader("My Bookings", stage));
                myBookingsRoot.setLeft(createSidebar(stage, "my-bookings", false));
                myBookingsRoot.setCenter(BookingHistoryController.createScreen(stage));
                stage.setScene(buildScene(stage, myBookingsRoot));
                return;

            case "profile":
                BorderPane profileRoot = new BorderPane();
                profileRoot.getStyleClass().add("root");
                profileRoot.setTop(createHeader("Profile", stage));
                profileRoot.setLeft(createSidebar(stage, "profile", false));
                profileRoot.setCenter(ProfileController.createContent(stage));
                stage.setScene(buildScene(stage, profileRoot));
                return;

            case "seat-selection":
                navigateTo(stage, SeatSelectionController.createScreen(stage));
                return;

            case "passenger-details":
                navigateTo(stage, PassengerDetailsController.createScreen(stage));
                return;

            case "payment":
                navigateTo(stage, PaymentController.createScreen(stage));
                return;

            case "booking-confirmation":
                List<Booking> bks = BookingContext.getCurrentBookings();
                List<Ticket> tks = BookingContext.getCurrentTickets();
                if (!bks.isEmpty() && !tks.isEmpty()) {
                    navigateTo(stage, BookingConfirmationController.createScreen(stage, bks, tks));
                } else {
                    Booking bk = BookingContext.getLastBooking();
                    Ticket tk = BookingContext.getLastTicket();
                    if (bk != null && tk != null) {
                        navigateTo(stage, BookingConfirmationController.createScreen(stage, List.of(bk), List.of(tk)));
                    } else {
                        showAlert(Alert.AlertType.WARNING, "Navigation", "No booking data found. Please complete a booking first.");
                    }
                }
                return;

            case "ticket":
                List<Booking> bks2 = BookingContext.getCurrentBookings();
                List<Ticket> tks2 = BookingContext.getCurrentTickets();
                if (!bks2.isEmpty() && !tks2.isEmpty()) {
                    navigateTo(stage, TicketController.createScreen(stage, bks2, tks2));
                } else {
                    Booking bk2 = BookingContext.getLastBooking();
                    Ticket tk2 = BookingContext.getLastTicket();
                    if (bk2 != null && tk2 != null) {
                        navigateTo(stage, TicketController.createScreen(stage, List.of(bk2), List.of(tk2)));
                    } else {
                        showAlert(Alert.AlertType.WARNING, "Navigation", "No ticket data found.");
                    }
                }
                return;

            default:
                showAlert(Alert.AlertType.WARNING, "Navigation", "Screen not implemented yet: " + screen);
                return;
        }
    }
}
