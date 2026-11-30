# System Architecture

## 1. Introduction

The **Bus Reservation System** is a Java-based desktop application designed using a layered architecture. The system uses **JavaFX** for the graphical user interface, **Java** for application and business logic, **JDBC** for database connectivity, and **MySQL** for persistent data storage.

The architecture is designed to provide clear separation between the user interface, application logic, data access operations, and database.

The architecture is intentionally kept simple because the project is being developed by a solo developer within a **20-hour development limit**.

---

# 2. Architecture Overview

The application follows a layered architecture:

```text
┌─────────────────────────────────────────────────────┐
│                  PRESENTATION LAYER                 │
│                       JavaFX                        │
│                                                     │
│  Login │ Dashboard │ Search │ Seats │ Booking       │
│  Ticket │ Profile │ Admin Management Screens       │
└──────────────────────────┬──────────────────────────┘
                           │
                           ▼
┌─────────────────────────────────────────────────────┐
│                  CONTROLLER LAYER                   │
│                                                     │
│  Handles UI events, navigation, and communication   │
│  between JavaFX views and service classes.          │
└──────────────────────────┬──────────────────────────┘
                           │
                           ▼
┌─────────────────────────────────────────────────────┐
│                    SERVICE LAYER                    │
│                                                     │
│  Contains business rules and application logic.     │
│                                                     │
│  Authentication │ Booking │ Bus │ Route │ Schedule │
│  Seat │ Payment │ Ticket │ User                   │
└──────────────────────────┬──────────────────────────┘
                           │
                           ▼
┌─────────────────────────────────────────────────────┐
│                      DAO LAYER                      │
│              Data Access Objects                    │
│                                                     │
│  UserDAO │ BusDAO │ RouteDAO │ ScheduleDAO         │
│  SeatDAO │ BookingDAO │ TicketDAO │ PaymentDAO     │
└──────────────────────────┬──────────────────────────┘
                           │
                           ▼
┌─────────────────────────────────────────────────────┐
│                  DATABASE LAYER                     │
│                         JDBC                        │
│                                                     │
│              MySQL Database                         │
└─────────────────────────────────────────────────────┘
```

---

# 3. Architecture Layers

## 3.1 Presentation Layer

The Presentation Layer is responsible for the graphical user interface.

### Technology

**JavaFX**

### Responsibilities

* Display application screens.
* Collect user input.
* Display database information.
* Display validation messages.
* Display success and error messages.
* Provide navigation between screens.
* Display bus and schedule information.
* Display seat layouts.
* Display booking information.
* Display tickets.
* Provide separate passenger and administrator interfaces.

### Example Screens

```text
Login
Register
Passenger Dashboard
Search Bus
Available Buses
Seat Selection
Passenger Details
Payment
Booking Confirmation
Ticket
My Bookings
Profile

Admin Dashboard
Manage Buses
Manage Routes
Manage Schedules
Manage Bookings
Manage Users
```

The Presentation Layer should not contain direct SQL queries or complex database operations.

---

# 4. Controller Layer

The Controller Layer handles interaction between the JavaFX interface and the Service Layer.

### Responsibilities

* Handle button clicks and UI events.
* Collect input from JavaFX controls.
* Perform basic input validation.
* Call appropriate service methods.
* Handle service responses.
* Display results and errors.
* Control navigation between screens.

### Example Controllers

```text
LoginController
RegisterController
PassengerDashboardController
SearchBusController
SeatSelectionController
PassengerDetailsController
PaymentController
BookingController
TicketController
ProfileController

AdminDashboardController
BusManagementController
RouteManagementController
ScheduleManagementController
BookingManagementController
UserManagementController
```

Controllers should not directly execute SQL queries.

---

# 5. Service Layer

The Service Layer contains the main business logic of the application.

This layer is responsible for enforcing project rules before data is stored or modified.

### Responsibilities

* Implement business rules.
* Coordinate multiple DAO operations.
* Validate important business conditions.
* Manage booking workflows.
* Manage seat availability.
* Process simulated payments.
* Generate booking references.
* Generate ticket numbers.
* Handle cancellation logic.
* Coordinate transactions where required.

### Example Services

```text
AuthService
UserService
BusService
RouteService
ScheduleService
SeatService
BookingService
PaymentService
TicketService
```

---

# 6. DAO Layer

DAO stands for **Data Access Object**.

The DAO Layer is responsible for communication with the MySQL database through JDBC.

### Responsibilities

* Execute SQL queries.
* Insert records.
* Retrieve records.
* Update records.
* Delete or deactivate records.
* Map database records to Java objects.
* Handle database-related operations.

### Example DAOs

```text
UserDAO
BusDAO
RouteDAO
ScheduleDAO
SeatDAO
BookingDAO
PaymentDAO
TicketDAO
```

The DAO Layer should not contain user-interface logic.

---

# 7. Database Layer

The database layer consists of MySQL and stores persistent application data.

### Core Tables

```text
users
buses
routes
schedules
seats
bookings
tickets
payments
```

### Database Responsibilities

* Store application data.
* Maintain relationships.
* Enforce primary keys.
* Enforce foreign keys.
* Enforce unique constraints.
* Prevent duplicate reservation records.
* Maintain data integrity.
* Provide persistent storage.

---

# 8. Model Layer

Although the application uses a layered architecture, Java model/entity classes will represent the main business objects.

### Core Models

```text
User
Bus
Route
Schedule
Seat
Booking
Ticket
Payment
```

### Example

A `Bus` object represents a physical bus and may contain:

```text
id
busNumber
busName
busType
totalSeats
status
```

A `Booking` object may contain:

```text
id
bookingReference
user
schedule
seat
passengerName
passengerAge
passengerGender
bookingDate
totalAmount
status
```

Model classes should primarily represent application data and relationships.

---

# 9. Utility Layer

The Utility Layer contains reusable functionality required throughout the application.

Possible utility classes include:

```text
DatabaseConnection
PasswordUtil
ValidationUtil
SessionManager
IdGenerator
```

### Responsibilities

#### `DatabaseConnection`

* Establish MySQL connections.
* Manage database connection configuration.

#### `PasswordUtil`

* Hash passwords.
* Verify passwords.

#### `ValidationUtil`

* Validate email.
* Validate phone numbers.
* Validate required fields.
* Validate numeric values.

#### `SessionManager`

* Store current authenticated user.
* Provide current user information.
* Clear session during logout.

#### `IdGenerator`

* Generate unique booking references where required.
* Generate unique ticket numbers where required.

---

# 10. Exception Layer

The application will use custom exceptions for important application and business errors.

Possible exceptions include:

```text
AuthenticationException
UserNotFoundException
BusNotFoundException
RouteNotFoundException
ScheduleNotFoundException
SeatNotFoundException
SeatAlreadyBookedException
BookingNotFoundException
InvalidBookingException
PaymentException
TicketNotFoundException
DatabaseException
```

Exceptions should be handled at appropriate layers and converted into meaningful messages for the user interface.

---

# 11. Data Flow

## 11.1 Passenger Search Flow

```text
Passenger
    ↓
JavaFX Search Screen
    ↓
SearchBusController
    ↓
ScheduleService
    ↓
ScheduleDAO
    ↓
JDBC
    ↓
MySQL
    ↓
ScheduleDAO
    ↓
ScheduleService
    ↓
SearchBusController
    ↓
JavaFX Search Results
```

---

# 12. Booking Data Flow

The booking workflow is the most important business process in the application.

```text
Passenger
    ↓
Select Bus
    ↓
Select Seat
    ↓
Enter Passenger Details
    ↓
Payment
    ↓
BookingController
    ↓
BookingService
    │
    ├── Validate User
    ├── Validate Schedule
    ├── Validate Seat
    ├── Check Seat Availability
    ├── Validate Passenger Details
    ├── Validate Payment
    │
    ▼
BookingDAO
    ↓
MySQL
    ↓
Booking Created
    ↓
TicketService
    ↓
TicketDAO
    ↓
MySQL
    ↓
Ticket Generated
    ↓
JavaFX Ticket Screen
```

---

# 13. Seat Availability Architecture

Seat availability is schedule-specific.

The physical seat belongs to a bus:

```text
Bus
 │
 ├── Seat A1
 ├── Seat A2
 ├── Seat A3
 └── Seat A4
```

A schedule uses that bus:

```text
Schedule
 │
 └── Bus
```

Bookings associate the schedule with the selected seat:

```text
Booking
 ├── schedule_id
 └── seat_id
```

Therefore, seat availability is determined by checking whether a booking exists for:

```text
(schedule_id, seat_id)
```

This prevents the same seat from being booked twice for the same trip while allowing that physical seat to be booked on another schedule.

---

# 14. Booking Transaction Flow

The booking operation must perform a final availability check before creating the reservation.

The logical flow is:

```text
Start Booking
      ↓
Validate User
      ↓
Validate Schedule
      ↓
Validate Seat
      ↓
Check Seat Availability
      ↓
Validate Passenger Details
      ↓
Process Simulated Payment
      ↓
Create Booking
      ↓
Generate Booking Reference
      ↓
Create Ticket
      ↓
Commit Successful Operation
      ↓
Display Confirmation
```

If a critical operation fails, the application should avoid leaving inconsistent booking data.

---

# 15. Cancellation Flow

The booking cancellation process follows:

```text
Passenger
    ↓
Select Booking
    ↓
BookingController
    ↓
BookingService
    ↓
Validate Booking Ownership
    ↓
Check Cancellation Eligibility
    ↓
Update Booking → CANCELLED
    ↓
Update Ticket → CANCELLED
    ↓
Update Payment → REFUNDED (if applicable)
    ↓
Seat Becomes Available
    ↓
Display Cancellation Confirmation
```

The seat does not need to be physically deleted or modified in the `seats` table.

Its availability is determined from the current bookings for the schedule.

---

# 16. Authentication Flow

```text
User
 ↓
Login Screen
 ↓
LoginController
 ↓
AuthService
 ↓
UserDAO
 ↓
MySQL
 ↓
Retrieve User
 ↓
Verify Password
 ↓
Check Role
 ├───────────────┐
 ▼               ▼
PASSENGER       ADMIN
 ▼               ▼
Passenger       Admin
Dashboard       Dashboard
```

---

# 17. Role-Based Architecture

The system will use two primary roles:

```text
User
 │
 ├── PASSENGER
 │
 └── ADMIN
```

After authentication, the user's role determines the available interface and operations.

### Passenger

```text
Passenger Dashboard
├── Search Bus
├── My Bookings
├── My Tickets
├── Profile
└── Logout
```

### Administrator

```text
Admin Dashboard
├── Dashboard
├── Manage Buses
├── Manage Routes
├── Manage Schedules
├── Manage Bookings
├── Manage Users
└── Logout
```

---

# 18. Package Structure

The Java project will follow a structured package organization.

```text
com.busreservation
│
├── Main.java
│
├── model
│   ├── User.java
│   ├── Bus.java
│   ├── Route.java
│   ├── Schedule.java
│   ├── Seat.java
│   ├── Booking.java
│   ├── Ticket.java
│   └── Payment.java
│
├── controller
│   ├── LoginController.java
│   ├── RegisterController.java
│   ├── PassengerDashboardController.java
│   ├── SearchBusController.java
│   ├── SeatSelectionController.java
│   ├── BookingController.java
│   ├── TicketController.java
│   ├── AdminDashboardController.java
│   ├── BusManagementController.java
│   ├── RouteManagementController.java
│   ├── ScheduleManagementController.java
│   ├── BookingManagementController.java
│   └── UserManagementController.java
│
├── service
│   ├── AuthService.java
│   ├── UserService.java
│   ├── BusService.java
│   ├── RouteService.java
│   ├── ScheduleService.java
│   ├── SeatService.java
│   ├── BookingService.java
│   ├── PaymentService.java
│   └── TicketService.java
│
├── dao
│   ├── UserDAO.java
│   ├── BusDAO.java
│   ├── RouteDAO.java
│   ├── ScheduleDAO.java
│   ├── SeatDAO.java
│   ├── BookingDAO.java
│   ├── PaymentDAO.java
│   └── TicketDAO.java
│
├── util
│   ├── DatabaseConnection.java
│   ├── PasswordUtil.java
│   ├── ValidationUtil.java
│   ├── SessionManager.java
│   └── IdGenerator.java
│
└── exception
    ├── AuthenticationException.java
    ├── UserNotFoundException.java
    ├── BusNotFoundException.java
    ├── RouteNotFoundException.java
    ├── ScheduleNotFoundException.java
    ├── SeatNotFoundException.java
    ├── SeatAlreadyBookedException.java
    ├── BookingNotFoundException.java
    ├── InvalidBookingException.java
    ├── PaymentException.java
    ├── TicketNotFoundException.java
    └── DatabaseException.java
```

The exact package and class structure may be refined during implementation if necessary, but major architectural changes require explicit review.

---

# 19. Dependency Direction

The application should follow the following dependency direction:

```text
JavaFX UI
    ↓
Controller
    ↓
Service
    ↓
DAO
    ↓
JDBC
    ↓
MySQL
```

The following direct dependencies should be avoided:

```text
JavaFX UI ───────X──────► MySQL
Controller ─────X───────► MySQL
Service ────────X───────► JavaFX UI
DAO ────────────X───────► JavaFX UI
```

This separation ensures that business logic and database operations are not tightly coupled to the user interface.

---

# 20. Database Connection Architecture

The application will use a centralized database connection utility.

```text
Application
     ↓
DatabaseConnection
     ↓
JDBC Driver
     ↓
MySQL
```

Database configuration should be kept separate from UI and business logic.

Database credentials should not be hard-coded into JavaFX controller classes.

---

# 21. Transaction Management

Transactions are particularly important for booking operations.

The system should treat critical booking operations as a logical transaction where appropriate.

For example:

```text
Payment
   ↓
Booking
   ↓
Ticket
```

If a critical database operation fails, the system should avoid creating incomplete or inconsistent booking records.

The exact JDBC transaction implementation will be finalized during development.

---

# 22. Error Handling Architecture

Errors will be handled at different levels.

```text
Database Error
      ↓
DAO
      ↓
Service
      ↓
Controller
      ↓
JavaFX Alert / Message
```

Examples of user-facing errors:

* Invalid login credentials.
* Email already registered.
* Bus not found.
* Route not found.
* Schedule unavailable.
* Seat already booked.
* Invalid passenger details.
* Payment failed.
* Booking not found.
* Booking cannot be cancelled.

The application should display clear messages instead of exposing raw SQL or Java stack traces to normal users.

---

# 23. Validation Architecture

Validation will be performed at appropriate levels.

### UI-Level Validation

Used for immediate feedback:

* Empty fields.
* Invalid email format.
* Invalid phone format.
* Invalid numeric input.

### Service-Level Validation

Used for business rules:

* Seat availability.
* Schedule availability.
* Booking ownership.
* Bus status.
* Cancellation eligibility.
* Payment status.

### Database-Level Validation

Used for data integrity:

* Primary keys.
* Foreign keys.
* Unique constraints.
* NOT NULL constraints.
* Appropriate data types.

The three levels work together to maintain reliable data.

---

# 24. Security Architecture

The system will implement basic security appropriate for the MVP.

### Password Security

Passwords will be hashed before storage.

```text
Plain Password
      ↓
Password Hashing
      ↓
MySQL
```

### Authentication

```text
Email + Password
       ↓
Verify Credentials
       ↓
Authenticated User
       ↓
Determine Role
       ↓
Open Appropriate Dashboard
```

### Authorization

Protected operations will verify that the current user has the required role and ownership permissions.

---

# 25. Architectural Constraints

The following architectural decisions are fixed for the MVP:

1. Java will remain the primary programming language.
2. JavaFX will be used for the graphical user interface.
3. MySQL will be used as the database.
4. JDBC will be used for database connectivity.
5. The application will use a layered architecture.
6. SQL queries will be contained within DAO/data access classes.
7. Business rules will be implemented in service classes.
8. UI classes will not directly access the database.
9. The application will remain a single desktop application.
10. Microservices will not be introduced.
11. A separate web backend will not be introduced.
12. The architecture will remain simple enough to complete within the 20-hour development constraint.

---

# 26. Architecture Goals

The architecture is designed to achieve:

* Clear separation of concerns.
* Maintainable Java code.
* Reusable business logic.
* Easier testing.
* Controlled database access.
* Reliable booking operations.
* Secure handling of user credentials.
* Simple JavaFX integration.
* Easy debugging.
* Future extensibility without unnecessary complexity.

---

# 27. Final Architecture Summary

The final system architecture is:

```text
                    BUS RESERVATION SYSTEM
                             │
                             ▼
                  ┌─────────────────────┐
                  │      JavaFX UI      │
                  │  Presentation Layer │
                  └──────────┬──────────┘
                             │
                             ▼
                  ┌─────────────────────┐
                  │     Controllers     │
                  │   UI Event Handling │
                  └──────────┬──────────┘
                             │
                             ▼
                  ┌─────────────────────┐
                  │      Services       │
                  │   Business Logic    │
                  └──────────┬──────────┘
                             │
                             ▼
                  ┌─────────────────────┐
                  │        DAO          │
                  │   Data Access       │
                  └──────────┬──────────┘
                             │
                             ▼
                  ┌─────────────────────┐
                  │        JDBC         │
                  │ Database Connectivity│
                  └──────────┬──────────┘
                             │
                             ▼
                  ┌─────────────────────┐
                  │       MySQL         │
                  │      Database       │
                  └─────────────────────┘
```