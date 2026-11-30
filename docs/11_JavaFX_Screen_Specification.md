# JavaFX Screen Specification

## 1. Introduction

This document defines the detailed screen-level specification for the **Bus Reservation System**.

The application is a **JavaFX desktop application** with Java as the primary programming language and MySQL as the database.

This document translates the UI/UX requirements into implementable JavaFX screens, including:

* Screen names
* Screen IDs
* User roles
* Navigation
* UI components
* Input fields
* Actions
* Validation
* Data requirements
* Service dependencies
* Screen states
* Navigation rules

The specification is designed for the project's **20-hour development constraint** and should be treated as the implementation reference for the JavaFX user interface.

---

# 2. UI Technology

```text
Primary Language: Java
UI Framework: JavaFX
Styling: JavaFX CSS
Database: MySQL
Database Connectivity: JDBC
Architecture: Layered Architecture
```

FXML may be used if it improves development speed and maintainability.

Programmatic JavaFX UI may also be used where it is faster to implement.

The final implementation should choose **one consistent approach** rather than unnecessarily mixing multiple UI construction patterns.

---

# 3. Screen Naming Convention

Screens should follow a consistent naming convention.

### FXML

```text
login.fxml
register.fxml
passenger-dashboard.fxml
search-bus.fxml
search-results.fxml
seat-selection.fxml
passenger-details.fxml
payment.fxml
booking-confirmation.fxml
ticket.fxml
my-bookings.fxml
profile.fxml

admin-dashboard.fxml
manage-buses.fxml
manage-routes.fxml
manage-schedules.fxml
manage-bookings.fxml
manage-users.fxml
```

### Controller Classes

```text
LoginController
RegisterController
PassengerDashboardController
SearchBusController
SearchResultsController
SeatSelectionController
PassengerDetailsController
PaymentController
BookingConfirmationController
TicketController
BookingHistoryController
ProfileController

AdminDashboardController
BusManagementController
RouteManagementController
ScheduleManagementController
BookingManagementController
UserManagementController
```

---

# 4. Global Screen Structure

Authenticated screens should use a consistent layout.

```text
┌─────────────────────────────────────────────────────────────┐
│ Application Name                         User | Logout      │
├────────────────┬────────────────────────────────────────────┤
│                │                                            │
│    SIDEBAR     │              MAIN CONTENT                  │
│                │                                            │
│ Dashboard      │                                            │
│ Search Bus     │                                            │
│ My Bookings    │                                            │
│ My Tickets     │                                            │
│ Profile        │                                            │
│                │                                            │
│ Logout         │                                            │
└────────────────┴────────────────────────────────────────────┘
```

The sidebar differs between passenger and administrator screens.

---

# 5. Screen Categories

## Authentication Screens

```text
SCR-001 Login
SCR-002 Register
```

## Passenger Screens

```text
SCR-003 Passenger Dashboard
SCR-004 Search Bus
SCR-005 Search Results
SCR-006 Seat Selection
SCR-007 Passenger Details
SCR-008 Payment
SCR-009 Booking Confirmation
SCR-010 Ticket
SCR-011 My Bookings
SCR-012 Profile
```

## Administrator Screens

```text
SCR-013 Admin Dashboard
SCR-014 Manage Buses
SCR-015 Manage Routes
SCR-016 Manage Schedules
SCR-017 Manage Bookings
SCR-018 Manage Users
```

---

# 6. SCR-001 — Login Screen

## Purpose

Allows a passenger or administrator to authenticate.

## Accessible By

```text
Unauthenticated User
```

## Controller

```text
LoginController
```

## Services

```text
AuthService
```

## UI Components

```text
Label
TextField
PasswordField
Button
Hyperlink
Label for errors
```

## Fields

| Field    | JavaFX Component | Required |
| -------- | ---------------- | -------- |
| Email    | TextField        | Yes      |
| Password | PasswordField    | Yes      |

## Buttons

```text
Login
Register
```

## Actions

### Login

```text
Validate Input
    ↓
AuthService.login()
    ↓
Authentication
    ↓
Check Role
    ├── PASSENGER → Passenger Dashboard
    └── ADMIN → Admin Dashboard
```

### Register

Navigate to:

```text
SCR-002 Register
```

## Validation

* Email cannot be empty.
* Password cannot be empty.
* Email must have valid format.

## Error States

```text
Invalid email or password.
Account is inactive.
Unable to connect to the system.
```

## Success

Navigate according to user role.

---

# 7. SCR-002 — Register Screen

## Purpose

Allows a new passenger to create an account.

## Accessible By

```text
Unauthenticated User
```

## Controller

```text
RegisterController
```

## Services

```text
AuthService
ValidationUtil
```

## Fields

| Field            | JavaFX Component | Required |
| ---------------- | ---------------- | -------- |
| Full Name        | TextField        | Yes      |
| Email            | TextField        | Yes      |
| Phone            | TextField        | Yes      |
| Password         | PasswordField    | Yes      |
| Confirm Password | PasswordField    | Yes      |

## Buttons

```text
Create Account
Back to Login
```

## Validation

* Full name required.
* Email required.
* Email format valid.
* Phone format valid.
* Password required.
* Password must meet minimum requirements.
* Password and confirmation must match.
* Email must not already exist.

## Success Flow

```text
Create Account
      ↓
Show Success Message
      ↓
Navigate to Login
```

---

# 8. SCR-003 — Passenger Dashboard

## Purpose

Provides an overview and quick actions for the passenger.

## Accessible By

```text
PASSENGER
```

## Controller

```text
PassengerDashboardController
```

## Services

```text
BookingService
ScheduleService
```

## UI Components

```text
Sidebar
Header
Statistic Cards
Search Form
Recent Bookings Table/List
Buttons
```

## Information

```text
Welcome Message
Upcoming Booking Count
Total Booking Count
Recent Bookings
```

## Quick Search

Fields:

```text
Source
Destination
Travel Date
```

Button:

```text
Search Buses
```

## Navigation

```text
Search Bus
My Bookings
My Tickets
Profile
Logout
```

---

# 9. SCR-004 — Search Bus Screen

## Purpose

Allows passengers to search for available buses.

## Accessible By

```text
PASSENGER
```

## Controller

```text
SearchBusController
```

## Service

```text
ScheduleService
```

## UI Components

```text
Label
ComboBox
DatePicker
Button
Validation Labels
```

## Fields

| Field       | Component  | Required |
| ----------- | ---------- | -------- |
| Source      | ComboBox   | Yes      |
| Destination | ComboBox   | Yes      |
| Travel Date | DatePicker | Yes      |

## Button

```text
Search Buses
```

## Validation

* Source required.
* Destination required.
* Source and destination cannot be the same.
* Travel date required.
* Travel date must be valid.

## Search Flow

```text
Search Criteria
      ↓
ScheduleService.searchSchedules()
      ↓
Available Schedules
      ↓
SCR-005 Search Results
```

---

# 10. SCR-005 — Search Results Screen

## Purpose

Displays buses matching the passenger's search.

## Accessible By

```text
PASSENGER
```

## Controller

```text
SearchResultsController
```

## Service

```text
ScheduleService
```

## UI Structure

Each result should display:

```text
Bus Name
Bus Number
Bus Type
Source
Destination
Departure Time
Arrival Time
Fare
Available Seats
Select Button
```

## Example

```text
┌──────────────────────────────────────────────┐
│ Express Travels                              │
│ UP32AB1234 | AC                              │
│                                              │
│ Delhi 08:00 AM  →  Lucknow 02:00 PM         │
│                                              │
│ ₹650                18 Seats Available       │
│                                              │
│                       [ SELECT ]             │
└──────────────────────────────────────────────┘
```

## Empty State

```text
No buses found for the selected route and date.
```

## Select Action

```text
Selected Schedule
      ↓
SCR-006 Seat Selection
```

The selected `Schedule` object must be passed to the next screen.

---

# 11. SCR-006 — Seat Selection Screen

## Purpose

Allows the passenger to select an available seat.

## Accessible By

```text
PASSENGER
```

## Controller

```text
SeatSelectionController
```

## Services

```text
SeatService
ScheduleService
```

## Required Data

```text
Schedule
Bus
Seat List
Booked Seats
Available Seats
Fare
```

## UI Components

```text
Seat Buttons
Legend
Schedule Information
Selected Seat Label
Fare Label
Continue Button
Back Button
```

## Seat States

```text
AVAILABLE
SELECTED
BOOKED
```

## Seat Button Behavior

### Available

```text
Clickable
```

### Selected

```text
Highlighted
Clickable to deselect
```

### Booked

```text
Disabled
Not selectable
```

## Continue Button

Initially:

```text
Disabled
```

After selecting a seat:

```text
Enabled
```

## Important Rule

Before continuing, the system should verify that the seat is still available.

```text
SeatService.isSeatAvailable()
```

If unavailable:

```text
Display:
"The selected seat is no longer available."
```

Then refresh the seat layout.

## Next Screen

```text
SCR-007 Passenger Details
```

Data passed forward:

```text
Schedule
Seat
Fare
Current User
```

---

# 12. SCR-007 — Passenger Details Screen

## Purpose

Collects passenger information required for the booking.

## Accessible By

```text
PASSENGER
```

## Controller

```text
PassengerDetailsController
```

## Service

```text
BookingService
```

## Fields

| Field          | Component | Required |
| -------------- | --------- | -------- |
| Passenger Name | TextField | Yes      |
| Age            | TextField | Yes      |
| Gender         | ComboBox  | Yes      |

## Booking Summary

Display:

```text
Bus
Route
Travel Date
Departure Time
Seat
Fare
```

## Buttons

```text
Back
Continue
```

## Validation

* Passenger name required.
* Age required.
* Age must be valid.
* Gender required.

## Next Screen

```text
SCR-008 Payment
```

---

# 13. SCR-008 — Payment Screen

## Purpose

Processes the simulated payment.

## Accessible By

```text
PASSENGER
```

## Controller

```text
PaymentController
```

## Service

```text
PaymentService
```

## UI Components

```text
Booking Summary Card
Amount Label
RadioButtons
Button
Status Message
```

## Payment Methods

```text
UPI
CARD
NET_BANKING
CASH
```

## Display

```text
Total Amount: ₹650
```

## Button

```text
Pay ₹650
```

## Payment Flow

```text
Select Payment Method
      ↓
Click Pay
      ↓
PaymentService.processPayment()
      ↓
SUCCESS
      ↓
Booking Confirmation
```

## Failure

```text
Payment failed.
Please try again.
```

The system must not confirm the booking when payment fails.

---

# 14. SCR-009 — Booking Confirmation Screen

## Purpose

Confirms that the reservation was successfully created.

## Accessible By

```text
PASSENGER
```

## Controller

```text
BookingConfirmationController
```

## Services

```text
BookingService
TicketService
```

## Display

```text
Booking Confirmed
Booking Reference
Passenger
Bus
Route
Travel Date
Departure Time
Seat
Amount
```

## Buttons

```text
View Ticket
My Bookings
Back to Dashboard
```

## Flow

```text
Successful Payment
      ↓
BookingService.createBooking()
      ↓
TicketService.generateTicket()
      ↓
SCR-009 Confirmation
```

---

# 15. SCR-010 — Ticket Screen

## Purpose

Displays the passenger's digital ticket.

## Accessible By

```text
PASSENGER
```

## Controller

```text
TicketController
```

## Service

```text
TicketService
```

## Ticket Information

```text
Ticket Number
Booking Reference
Passenger Name
Bus Name
Bus Number
Source
Destination
Travel Date
Departure Time
Arrival Time
Seat Number
Fare
Ticket Status
```

## Buttons

```text
Print Ticket
Back to My Bookings
Dashboard
```

`Print Ticket` is optional for the MVP.

---

# 16. SCR-011 — My Bookings Screen

## Purpose

Displays the passenger's booking history.

## Accessible By

```text
PASSENGER
```

## Controller

```text
BookingHistoryController
```

## Service

```text
BookingService
```

## UI Component

```text
TableView
```

## Columns

```text
Booking Reference
Bus
Route
Travel Date
Seat
Amount
Status
Actions
```

## Actions

```text
View Ticket
Cancel Booking
```

## Cancellation

The Cancel button should only be enabled when:

```text
Booking Status = CONFIRMED
AND
Booking is eligible for cancellation
```

## Empty State

```text
You don't have any bookings yet.
Search for a bus to get started.
```

---

# 17. SCR-012 — Profile Screen

## Purpose

Allows the user to view and update their profile.

## Accessible By

```text
PASSENGER
ADMIN
```

## Controller

```text
ProfileController
```

## Service

```text
UserService
```

## Fields

```text
Full Name
Email
Phone
```

## Buttons

```text
Edit
Save Changes
Change Password
```

## Validation

* Name required.
* Phone valid.
* Email must remain valid.

Email may be read-only depending on implementation.

---

# 18. SCR-013 — Admin Dashboard

## Purpose

Provides an overview of system data to the administrator.

## Accessible By

```text
ADMIN
```

## Controller

```text
AdminDashboardController
```

## Services

```text
UserService
BusService
RouteService
ScheduleService
BookingService
```

## Dashboard Cards

```text
Total Users
Total Buses
Total Routes
Total Schedules
Total Bookings
```

## Recent Bookings

Display:

```text
Booking Reference
Passenger
Bus
Travel Date
Status
```

## Sidebar

```text
Dashboard
Manage Buses
Manage Routes
Manage Schedules
Manage Bookings
Manage Users
Logout
```

---

# 19. SCR-014 — Manage Buses

## Purpose

Allows administrators to manage buses.

## Accessible By

```text
ADMIN
```

## Controller

```text
BusManagementController
```

## Service

```text
BusService
```

## UI Components

```text
TableView
Search TextField
Add Button
Edit Button
Deactivate Button
```

## Table Columns

```text
Bus Number
Bus Name
Bus Type
Total Seats
Status
Actions
```

## Add Bus

Fields:

```text
Bus Number
Bus Name
Bus Type
Total Seats
Status
```

## Edit Bus

The same fields may be reused.

## Deactivate

Display confirmation:

```text
Are you sure you want to deactivate this bus?
```

## Validation

* Bus number required.
* Bus number unique.
* Bus name required.
* Bus type required.
* Total seats greater than zero.

---

# 20. SCR-015 — Manage Routes

## Purpose

Allows administrators to manage routes.

## Accessible By

```text
ADMIN
```

## Controller

```text
RouteManagementController
```

## Service

```text
RouteService
```

## Table Columns

```text
Source
Destination
Distance
Duration
Status
Actions
```

## Add/Edit Fields

```text
Source
Destination
Distance
Estimated Duration
Status
```

## Validation

* Source required.
* Destination required.
* Source != Destination.
* Distance > 0.
* Duration > 0.

---

# 21. SCR-016 — Manage Schedules

## Purpose

Allows administrators to manage scheduled journeys.

## Accessible By

```text
ADMIN
```

## Controller

```text
ScheduleManagementController
```

## Service

```text
ScheduleService
```

## Table Columns

```text
Bus
Route
Travel Date
Departure
Arrival
Fare
Status
Actions
```

## Add/Edit Fields

```text
Bus
Route
Travel Date
Departure Time
Arrival Time
Fare
Status
```

## Validation

* Bus required.
* Route required.
* Travel date required.
* Departure time required.
* Arrival time required.
* Fare > 0.
* Bus must be active.
* Route must be active.

## Cancel Schedule

Requires confirmation.

After cancellation:

```text
Status = CANCELLED
```

New bookings must not be allowed.

---

# 22. SCR-017 — Manage Bookings

## Purpose

Allows administrators to view all passenger bookings.

## Accessible By

```text
ADMIN
```

## Controller

```text
BookingManagementController
```

## Service

```text
BookingService
```

## Table Columns

```text
Booking Reference
Passenger
Bus
Route
Travel Date
Seat
Amount
Status
Actions
```

## Actions

```text
View Details
Cancel Booking
```

Administrative cancellation must use appropriate business rules.

---

# 23. SCR-018 — Manage Users

## Purpose

Allows administrators to view and manage system users.

## Accessible By

```text
ADMIN
```

## Controller

```text
UserManagementController
```

## Service

```text
UserService
```

## Table Columns

```text
Name
Email
Phone
Role
Status
Created At
Actions
```

## Actions

```text
View
Change Status
```

Changing the role of users should be restricted and should not be required for the core MVP.

---

# 24. Common Header

All authenticated screens should use a consistent header.

### Passenger

```text
BUS RESERVATION SYSTEM                 User Name | Logout
```

### Admin

```text
BUS RESERVATION SYSTEM                 Admin | Logout
```

The header should not expose unnecessary technical information.

---

# 25. Passenger Sidebar

```text
┌─────────────────────┐
│ Dashboard           │
│ Search Bus          │
│ My Bookings         │
│ My Tickets          │
│ Profile             │
│                     │
│ Logout              │
└─────────────────────┘
```

---

# 26. Admin Sidebar

```text
┌─────────────────────┐
│ Dashboard           │
│ Manage Buses        │
│ Manage Routes       │
│ Manage Schedules    │
│ Manage Bookings     │
│ Manage Users        │
│                     │
│ Logout              │
└─────────────────────┘
```

---

# 27. Navigation Map

```text
LOGIN
 │
 ├── REGISTER
 │
 └── Authenticate
       │
       ├── PASSENGER
       │      │
       │      ▼
       │  PASSENGER DASHBOARD
       │      │
       │      ├── SEARCH BUS
       │      │      │
       │      │      ▼
       │      │  SEARCH RESULTS
       │      │      │
       │      │      ▼
       │      │  SEAT SELECTION
       │      │      │
       │      │      ▼
       │      │  PASSENGER DETAILS
       │      │      │
       │      │      ▼
       │      │  PAYMENT
       │      │      │
       │      │      ▼
       │      │  BOOKING CONFIRMATION
       │      │      │
       │      │      ▼
       │      │     TICKET
       │      │
       │      ├── MY BOOKINGS
       │      │
       │      ├── MY TICKETS
       │      │
       │      └── PROFILE
       │
       └── ADMIN
              │
              ▼
         ADMIN DASHBOARD
              │
              ├── MANAGE BUSES
              ├── MANAGE ROUTES
              ├── MANAGE SCHEDULES
              ├── MANAGE BOOKINGS
              └── MANAGE USERS
```

---

# 28. Screen-to-Service Mapping

| Screen               | Primary Service                     |
| -------------------- | ----------------------------------- |
| Login                | `AuthService`                       |
| Register             | `AuthService`                       |
| Passenger Dashboard  | `BookingService`, `ScheduleService` |
| Search Bus           | `ScheduleService`                   |
| Search Results       | `ScheduleService`                   |
| Seat Selection       | `SeatService`                       |
| Passenger Details    | `BookingService`                    |
| Payment              | `PaymentService`                    |
| Booking Confirmation | `BookingService`, `TicketService`   |
| Ticket               | `TicketService`                     |
| My Bookings          | `BookingService`                    |
| Profile              | `UserService`                       |
| Admin Dashboard      | Multiple Services                   |
| Manage Buses         | `BusService`                        |
| Manage Routes        | `RouteService`                      |
| Manage Schedules     | `ScheduleService`                   |
| Manage Bookings      | `BookingService`                    |
| Manage Users         | `UserService`                       |

---

# 29. Screen-to-Model Mapping

| Screen              | Main Models                                             |
| ------------------- | ------------------------------------------------------- |
| Login               | `User`                                                  |
| Register            | `User`                                                  |
| Passenger Dashboard | `User`, `Booking`                                       |
| Search Bus          | `Schedule`, `Route`                                     |
| Search Results      | `Schedule`, `Bus`, `Route`                              |
| Seat Selection      | `Schedule`, `Bus`, `Seat`, `Booking`                    |
| Passenger Details   | `Booking`, `User`                                       |
| Payment             | `Booking`, `Payment`                                    |
| Confirmation        | `Booking`, `Payment`, `Ticket`                          |
| Ticket              | `Ticket`, `Booking`, `Schedule`, `Bus`, `Route`, `Seat` |
| My Bookings         | `Booking`                                               |
| Profile             | `User`                                                  |
| Admin Dashboard     | `User`, `Bus`, `Route`, `Schedule`, `Booking`           |
| Manage Buses        | `Bus`                                                   |
| Manage Routes       | `Route`                                                 |
| Manage Schedules    | `Schedule`, `Bus`, `Route`                              |
| Manage Bookings     | `Booking`                                               |
| Manage Users        | `User`                                                  |

---

# 30. Screen State Management

Each screen must support appropriate states.

## Loading

```text
Loading...
```

## Success

```text
Operation completed successfully.
```

## Error

```text
Unable to complete the operation.
```

## Empty

```text
No records found.
```

## Disabled

Controls should be disabled when the associated action is not valid.

---

# 31. Seat Selection State

The seat selection screen has three major states.

### Available

```text
Seat Button
Enabled
Selectable
```

### Selected

```text
Seat Button
Highlighted
Selectable
```

### Booked

```text
Seat Button
Disabled
Not Selectable
```

The UI must update these states based on the current database state.

---

# 32. Booking State

The UI must reflect the booking status.

### Pending

```text
Booking in progress
```

### Confirmed

```text
Booking confirmed
View Ticket enabled
Cancel enabled if eligible
```

### Cancelled

```text
Booking cancelled
View Ticket may show cancelled ticket
Cancel disabled
```

---

# 33. Schedule State

### Scheduled

```text
Available for booking
```

### Cancelled

```text
Not available for new booking
```

### Completed

```text
Not available for new booking
```

---

# 34. Bus State

### Active

```text
Can be assigned to new schedules
```

### Maintenance

```text
Should not be assigned to new schedules
```

### Inactive

```text
Should not be assigned to new schedules
```

---

# 35. Validation Display Rules

Validation messages should appear close to the related input.

Example:

```text
Email

[ john@example ]

⚠ Invalid email address.
```

Do not rely only on a generic popup for form validation.

For critical operations, both inline validation and a clear overall message may be used.

---

# 36. Confirmation Dialog Specification

The application should use confirmation dialogs for:

```text
Cancel Booking
Cancel Schedule
Deactivate Bus
Deactivate Route
Change User Status
Logout with unsaved changes
```

Example:

```text
┌─────────────────────────────────────────────┐
│ Confirm Action                              │
│                                             │
│ Are you sure you want to continue?          │
│                                             │
│ [ CONFIRM ]                  [ CANCEL ]      │
└─────────────────────────────────────────────┘
```

---

# 37. Ticket Screen Print Support

If implemented, the ticket screen should provide:

```text
Print Ticket
```

The print operation is optional for the MVP.

The application must first complete ticket display before implementing printing.

---

# 38. Responsive Layout Requirements

JavaFX layout containers should be preferred.

Recommended:

```text
BorderPane
VBox
HBox
GridPane
StackPane
FlowPane
ScrollPane
```

Avoid building major screens entirely with fixed coordinates.

The UI should remain usable when the application window is resized.

---

# 39. Screen Styling

All screens should use a shared CSS style system.

Recommended style classes:

```text
.root
.app-header
.sidebar
.sidebar-button
.page-title
.section-title
.card
.primary-button
.secondary-button
.danger-button
.form-field
.error-label
.success-label
.status-badge
.table-view
.seat-button
.seat-available
.seat-selected
.seat-booked
```

The exact class names may be adjusted during implementation but should remain consistent.

---

# 40. Screen Security

Screens must enforce role restrictions.

### Passenger

Must not access:

```text
Manage Buses
Manage Routes
Manage Schedules
Manage Users
Admin Dashboard
```

### Admin

Must have access to:

```text
Admin Dashboard
Bus Management
Route Management
Schedule Management
Booking Management
User Management
```

Authorization must be enforced by the service layer as well as the UI.

---

# 41. Screen Transition Data

The reservation workflow requires specific data to move between screens.

```text
Search Results
      │
      ▼
Selected Schedule
      │
      ▼
Seat Selection
      │
      ├── Selected Schedule
      └── Selected Seat
              │
              ▼
Passenger Details
              │
              ├── Passenger Information
              ├── Schedule
              └── Seat
                      │
                      ▼
Payment
                      │
                      ├── Booking Data
                      └── Amount
                              │
                              ▼
Booking Confirmation
                              │
                              ▼
Ticket
```

The implementation should use a simple booking-flow/session object or controlled controller navigation rather than creating unnecessary global state.

---

# 42. Screen Implementation Priority

Because of the 20-hour project constraint:

## Priority 1 — Critical

```text
SCR-001 Login
SCR-002 Register
SCR-003 Passenger Dashboard
SCR-004 Search Bus
SCR-005 Search Results
SCR-006 Seat Selection
SCR-007 Passenger Details
SCR-008 Payment
SCR-009 Booking Confirmation
SCR-010 Ticket
SCR-011 My Bookings
SCR-013 Admin Dashboard
SCR-014 Manage Buses
SCR-015 Manage Routes
SCR-016 Manage Schedules
SCR-017 Manage Bookings
SCR-018 Manage Users
```

## Priority 2 — Important

```text
SCR-012 Profile
```

## Priority 3 — Optional Enhancements

```text
Ticket Printing
Advanced Dashboard Charts
Animations
Advanced Filtering
Dark Mode
QR Code
PDF Ticket
```

---

# 43. Minimum Complete Passenger Flow

The application must support the following screen flow:

```text
Login
 ↓
Passenger Dashboard
 ↓
Search Bus
 ↓
Search Results
 ↓
Seat Selection
 ↓
Passenger Details
 ↓
Payment
 ↓
Booking Confirmation
 ↓
Ticket
```

If this flow works successfully, the primary passenger functionality of the application is considered operational.

---

# 44. Minimum Complete Admin Flow

The application must support:

```text
Login
 ↓
Admin Dashboard
 ↓
Manage Buses
 ↓
Manage Routes
 ↓
Manage Schedules
 ↓
Manage Bookings
 ↓
Manage Users
```

The administrator must be able to create the data required for passengers to perform the reservation workflow.

---

# 45. Final JavaFX Screen Rules

The following rules are mandatory:

1. JavaFX is the only UI framework for the project.
2. Every major screen must have a dedicated controller where appropriate.
3. Controllers must not contain SQL queries.
4. Controllers should delegate business operations to services.
5. UI components must follow the shared design system.
6. Passenger and administrator navigation must remain separate.
7. Seat states must accurately reflect database availability.
8. Booked seats must not be selectable.
9. Important actions must display clear feedback.
10. Destructive actions must require confirmation.
11. Forms must validate user input.
12. Tables should be used for administrative data.
13. JavaFX CSS should be centralized and reusable.
14. Screen transitions must pass only the required data.
15. The complete passenger booking flow must work from login to ticket.
16. The complete administrator management flow must work from login to data management.
17. Unauthorized screens must not be accessible to passengers.
18. Service-layer authorization must remain independent of UI restrictions.
19. Optional UI features must not delay the MVP.
20. All JavaFX screens must remain consistent with the approved UI/UX design and overall project scope.
