# Class Design

## 1. Introduction

This document defines the Java class structure for the **Bus Reservation System**.

The class design follows the layered architecture defined in `07_System_Architecture.md` and is intended to provide clear separation between:

* Models
* Controllers
* Services
* DAOs
* Utilities
* Exceptions
* Enumerations

Java is the primary programming language, and the application UI will be developed using JavaFX.

The class design is intentionally kept practical and focused on the MVP because the project is being developed by a solo developer within a **20-hour development constraint**.

---

# 2. Package Structure

The proposed Java package structure is:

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
│   ├── Payment.java
│   └── Ticket.java
│
├── enums
│   ├── UserRole.java
│   ├── UserStatus.java
│   ├── BusType.java
│   ├── BusStatus.java
│   ├── RouteStatus.java
│   ├── ScheduleStatus.java
│   ├── SeatType.java
│   ├── BookingStatus.java
│   ├── PaymentMethod.java
│   ├── PaymentStatus.java
│   └── TicketStatus.java
│
├── controller
│   ├── LoginController.java
│   ├── RegisterController.java
│   ├── PassengerDashboardController.java
│   ├── SearchBusController.java
│   ├── SeatSelectionController.java
│   ├── PassengerDetailsController.java
│   ├── PaymentController.java
│   ├── BookingController.java
│   ├── TicketController.java
│   ├── BookingHistoryController.java
│   ├── ProfileController.java
│   │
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

---

# 3. Design Principles

The class design follows these principles:

1. Classes should have a single clear responsibility.
2. UI controllers should not directly execute SQL queries.
3. Services should contain business logic.
4. DAOs should handle database operations.
5. Models should represent application data.
6. Enums should represent fixed status/type values.
7. Utility classes should provide reusable functionality.
8. Custom exceptions should represent important application errors.
9. Classes should use encapsulation through private fields and public methods where appropriate.
10. The design should avoid unnecessary complexity.

---

# 4. Main Application Class

## `Main.java`

### Responsibility

The `Main` class is the entry point of the JavaFX application.

### Main Responsibilities

* Start the JavaFX application.
* Load the initial screen.
* Configure the primary stage.
* Set the application title.
* Initialize the application interface.

### Main Method

```text
main(String[] args)
```

### JavaFX Method

```text
start(Stage stage)
```

---

# 5. Model Classes

Model classes represent the primary entities stored and manipulated by the application.

---

# 6. `User.java`

### Responsibility

Represents a registered system user.

### Fields

```text
Long id
String fullName
String email
String phone
String passwordHash
UserRole role
UserStatus status
LocalDateTime createdAt
LocalDateTime updatedAt
```

### Methods

```text
getId()
setId()

getFullName()
setFullName()

getEmail()
setEmail()

getPhone()
setPhone()

getPasswordHash()
setPasswordHash()

getRole()
setRole()

getStatus()
setStatus()

getCreatedAt()
setCreatedAt()

getUpdatedAt()
setUpdatedAt()
```

---

# 7. `Bus.java`

### Responsibility

Represents a physical bus.

### Fields

```text
Long id
String busNumber
String busName
BusType busType
int totalSeats
BusStatus status
LocalDateTime createdAt
LocalDateTime updatedAt
```

### Methods

Standard getters and setters.

```text
getId()
setId()

getBusNumber()
setBusNumber()

getBusName()
setBusName()

getBusType()
setBusType()

getTotalSeats()
setTotalSeats()

getStatus()
setStatus()

getCreatedAt()
setCreatedAt()

getUpdatedAt()
setUpdatedAt()
```

---

# 8. `Route.java`

### Responsibility

Represents a bus route.

### Fields

```text
Long id
String source
String destination
BigDecimal distanceKm
int estimatedDurationMinutes
RouteStatus status
LocalDateTime createdAt
LocalDateTime updatedAt
```

### Methods

Standard getters and setters.

---

# 9. `Schedule.java`

### Responsibility

Represents a specific scheduled journey.

### Fields

```text
Long id
Long busId
Long routeId
LocalDate travelDate
LocalTime departureTime
LocalTime arrivalTime
BigDecimal fare
ScheduleStatus status
LocalDateTime createdAt
LocalDateTime updatedAt
```

Optional object references may be used when useful:

```text
Bus bus
Route route
```

### Methods

Standard getters and setters.

---

# 10. `Seat.java`

### Responsibility

Represents a physical seat belonging to a bus.

### Fields

```text
Long id
Long busId
String seatNumber
SeatType seatType
LocalDateTime createdAt
```

Optional reference:

```text
Bus bus
```

### Methods

Standard getters and setters.

---

# 11. `Booking.java`

### Responsibility

Represents a passenger reservation.

### Fields

```text
Long id
String bookingReference
Long userId
Long scheduleId
Long seatId
String passengerName
int passengerAge
String passengerGender
LocalDateTime bookingDate
BigDecimal totalAmount
BookingStatus status
LocalDateTime createdAt
LocalDateTime updatedAt
```

Optional object references:

```text
User user
Schedule schedule
Seat seat
```

### Methods

Standard getters and setters.

---

# 12. `Payment.java`

### Responsibility

Represents a simulated payment associated with a booking.

### Fields

```text
Long id
Long bookingId
String paymentReference
PaymentMethod paymentMethod
BigDecimal amount
PaymentStatus status
LocalDateTime paymentDate
LocalDateTime createdAt
```

### Methods

Standard getters and setters.

---

# 13. `Ticket.java`

### Responsibility

Represents a ticket generated for a confirmed booking.

### Fields

```text
Long id
Long bookingId
String ticketNumber
LocalDateTime issuedAt
TicketStatus status
```

Optional reference:

```text
Booking booking
```

### Methods

Standard getters and setters.

---

# 14. Enumeration Classes

Enums will be used for values that have a predefined and limited set of valid options.

---

## 14.1 `UserRole.java`

```text
PASSENGER
ADMIN
```

---

## 14.2 `UserStatus.java`

```text
ACTIVE
INACTIVE
```

---

## 14.3 `BusType.java`

```text
AC
NON_AC
SLEEPER
SEMI_SLEEPER
```

---

## 14.4 `BusStatus.java`

```text
ACTIVE
INACTIVE
MAINTENANCE
```

---

## 14.5 `RouteStatus.java`

```text
ACTIVE
INACTIVE
```

---

## 14.6 `ScheduleStatus.java`

```text
SCHEDULED
CANCELLED
COMPLETED
```

---

## 14.7 `SeatType.java`

```text
WINDOW
AISLE
MIDDLE
LOWER
UPPER
```

---

## 14.8 `BookingStatus.java`

```text
PENDING
CONFIRMED
CANCELLED
```

---

## 14.9 `PaymentMethod.java`

```text
UPI
CARD
NET_BANKING
CASH
```

---

## 14.10 `PaymentStatus.java`

```text
PENDING
SUCCESS
FAILED
REFUNDED
```

---

## 14.11 `TicketStatus.java`

```text
VALID
CANCELLED
```

---

# 15. DAO Classes

DAO classes are responsible for database operations.

Each DAO should use JDBC and `PreparedStatement` for SQL operations.

---

# 16. `UserDAO.java`

### Responsibility

Handles database operations for users.

### Methods

```text
createUser(User user)
getUserById(Long id)
getUserByEmail(String email)
getAllUsers()
updateUser(User user)
updateUserStatus(Long id, UserStatus status)
existsByEmail(String email)
```

---

# 17. `BusDAO.java`

### Responsibility

Handles database operations for buses.

### Methods

```text
createBus(Bus bus)
getBusById(Long id)
getAllBuses()
getActiveBuses()
updateBus(Bus bus)
updateBusStatus(Long id, BusStatus status)
existsByBusNumber(String busNumber)
```

---

# 18. `RouteDAO.java`

### Responsibility

Handles database operations for routes.

### Methods

```text
createRoute(Route route)
getRouteById(Long id)
getAllRoutes()
getActiveRoutes()
updateRoute(Route route)
updateRouteStatus(Long id, RouteStatus status)
```

---

# 19. `ScheduleDAO.java`

### Responsibility

Handles database operations for schedules.

### Methods

```text
createSchedule(Schedule schedule)
getScheduleById(Long id)
getAllSchedules()
getAvailableSchedules(
    String source,
    String destination,
    LocalDate travelDate
)
updateSchedule(Schedule schedule)
updateScheduleStatus(Long id, ScheduleStatus status)
```

---

# 20. `SeatDAO.java`

### Responsibility

Handles database operations for physical bus seats.

### Methods

```text
createSeat(Seat seat)
getSeatById(Long id)
getSeatsByBusId(Long busId)
getAvailableSeats(Long scheduleId)
getBookedSeats(Long scheduleId)
isSeatAvailable(Long scheduleId, Long seatId)
```

---

# 21. `BookingDAO.java`

### Responsibility

Handles database operations for passenger bookings.

### Methods

```text
createBooking(Booking booking)
getBookingById(Long id)
getBookingByReference(String bookingReference)
getBookingsByUserId(Long userId)
getBookingsByScheduleId(Long scheduleId)
getAllBookings()
updateBookingStatus(Long id, BookingStatus status)
isSeatBooked(Long scheduleId, Long seatId)
```

---

# 22. `PaymentDAO.java`

### Responsibility

Handles payment records.

### Methods

```text
createPayment(Payment payment)
getPaymentById(Long id)
getPaymentByBookingId(Long bookingId)
updatePaymentStatus(Long id, PaymentStatus status)
```

---

# 23. `TicketDAO.java`

### Responsibility

Handles ticket records.

### Methods

```text
createTicket(Ticket ticket)
getTicketById(Long id)
getTicketByBookingId(Long bookingId)
getTicketByNumber(String ticketNumber)
updateTicketStatus(Long id, TicketStatus status)
```

---

# 24. Service Classes

Service classes contain the application's business logic.

---

# 25. `AuthService.java`

### Responsibility

Handles authentication and account registration.

### Methods

```text
registerUser(User user)
login(String email, String password)
logout()
```

### Responsibilities

* Validate registration data.
* Check duplicate email.
* Hash passwords.
* Verify passwords.
* Identify user role.
* Create user session.
* Clear user session during logout.

---

# 26. `UserService.java`

### Responsibility

Handles user-related business operations.

### Methods

```text
getUserById(Long id)
getUserByEmail(String email)
getAllUsers()
updateProfile(User user)
updateUserStatus(Long id, UserStatus status)
```

---

# 27. `BusService.java`

### Responsibility

Handles bus management.

### Methods

```text
addBus(Bus bus)
getBus(Long id)
getAllBuses()
getActiveBuses()
updateBus(Bus bus)
deactivateBus(Long id)
```

### Business Rules

* Bus number must be unique.
* Bus capacity must be greater than zero.
* Only appropriate bus statuses can be used.
* Buses with existing historical data should generally be deactivated rather than deleted.

---

# 28. `RouteService.java`

### Responsibility

Handles route management.

### Methods

```text
addRoute(Route route)
getRoute(Long id)
getAllRoutes()
getActiveRoutes()
updateRoute(Route route)
deactivateRoute(Long id)
```

### Business Rules

* Source and destination must be valid.
* Source and destination should not be identical.
* Distance must be greater than zero.
* Duration must be greater than zero.

---

# 29. `ScheduleService.java`

### Responsibility

Handles bus schedule management and schedule search.

### Methods

```text
createSchedule(Schedule schedule)
getSchedule(Long id)
getAllSchedules()
searchSchedules(
    String source,
    String destination,
    LocalDate travelDate
)
updateSchedule(Schedule schedule)
cancelSchedule(Long id)
```

### Business Rules

* Bus must exist.
* Route must exist.
* Bus must be operational.
* Route must be active.
* Fare must be greater than zero.
* Travel date must be valid.
* Cancelled schedules cannot receive new bookings.

---

# 30. `SeatService.java`

### Responsibility

Handles seat availability and selection logic.

### Methods

```text
getSeatsByBus(Long busId)
getAvailableSeats(Long scheduleId)
getBookedSeats(Long scheduleId)
isSeatAvailable(Long scheduleId, Long seatId)
validateSeatForSchedule(Long scheduleId, Long seatId)
```

### Business Rules

* Seat must exist.
* Seat must belong to the schedule's bus.
* Seat must not already be booked for the selected schedule.

---

# 31. `BookingService.java`

### Responsibility

Handles the complete booking lifecycle.

### Methods

```text
createBooking(Booking booking)
getBooking(Long id)
getBookingByReference(String reference)
getUserBookings(Long userId)
getAllBookings()
cancelBooking(Long bookingId, Long userId)
cancelBookingByAdmin(Long bookingId)
```

### Business Rules

* User must exist.
* Schedule must exist.
* Schedule must be available.
* Seat must exist.
* Seat must belong to the selected bus.
* Seat must be available.
* Passenger details must be valid.
* Required payment must succeed.
* Booking reference must be unique.
* Duplicate seat reservation must be prevented.

---

# 32. `PaymentService.java`

### Responsibility

Handles simulated payment processing.

### Methods

```text
processPayment(Payment payment)
getPaymentByBooking(Long bookingId)
updatePaymentStatus(Long paymentId, PaymentStatus status)
refundPayment(Long bookingId)
```

### Business Rules

* Payment amount must be valid.
* Payment method must be supported.
* Payment status must be updated correctly.
* No real financial transaction is performed.

---

# 33. `TicketService.java`

### Responsibility

Handles ticket generation and ticket management.

### Methods

```text
generateTicket(Long bookingId)
getTicketByBooking(Long bookingId)
getTicketByNumber(String ticketNumber)
cancelTicket(Long bookingId)
```

### Business Rules

* Ticket can only be generated for a confirmed booking.
* Ticket number must be unique.
* Cancelled bookings must have cancelled tickets.

---

# 34. Controller Classes

Controllers connect JavaFX screens with service classes.

---

## 34.1 Authentication Controllers

### `LoginController.java`

Responsibilities:

* Read login credentials.
* Validate input.
* Call `AuthService`.
* Display errors.
* Navigate to the appropriate dashboard.

---

### `RegisterController.java`

Responsibilities:

* Read registration information.
* Validate fields.
* Call `AuthService`.
* Display registration results.
* Navigate to login.

---

# 35. Passenger Controllers

## `PassengerDashboardController.java`

Responsibilities:

* Display passenger dashboard.
* Display user information.
* Navigate to passenger features.

---

## `SearchBusController.java`

Responsibilities:

* Collect source.
* Collect destination.
* Collect travel date.
* Call `ScheduleService`.
* Display search results.

---

## `SeatSelectionController.java`

Responsibilities:

* Load seats.
* Display visual seat layout.
* Show available seats.
* Show booked seats.
* Handle seat selection.
* Prevent invalid selections.

---

## `PassengerDetailsController.java`

Responsibilities:

* Collect passenger details.
* Validate passenger information.
* Pass information to the booking flow.

---

## `PaymentController.java`

Responsibilities:

* Display booking amount.
* Allow payment method selection.
* Call `PaymentService`.
* Display payment result.

---

## `BookingController.java`

Responsibilities:

* Review booking information.
* Call `BookingService`.
* Confirm reservation.
* Navigate to ticket generation.

---

## `TicketController.java`

Responsibilities:

* Display generated ticket.
* Display booking and passenger information.
* Provide optional print functionality if implemented.

---

## `BookingHistoryController.java`

Responsibilities:

* Retrieve current user's bookings.
* Display booking history.
* Open booking details.
* Start cancellation flow.

---

## `ProfileController.java`

Responsibilities:

* Display user profile.
* Allow profile editing.
* Validate profile updates.

---

# 36. Administrator Controllers

## `AdminDashboardController.java`

Responsibilities:

* Display administrator dashboard.
* Retrieve basic statistics.
* Provide navigation to management modules.

---

## `BusManagementController.java`

Responsibilities:

* Display buses.
* Add buses.
* Update buses.
* Deactivate buses.
* Validate bus information.

---

## `RouteManagementController.java`

Responsibilities:

* Display routes.
* Add routes.
* Update routes.
* Deactivate routes.
* Validate route information.

---

## `ScheduleManagementController.java`

Responsibilities:

* Display schedules.
* Create schedules.
* Update schedules.
* Cancel schedules.
* Validate schedule information.

---

## `BookingManagementController.java`

Responsibilities:

* Display all bookings.
* View booking details.
* Perform permitted administrative booking operations.

---

## `UserManagementController.java`

Responsibilities:

* Display users.
* View user details.
* Manage permitted user status operations.

---

# 37. Utility Classes

## `DatabaseConnection.java`

### Responsibility

Provides database connections to MySQL.

### Methods

```text
getConnection()
closeConnection()
```

The class may use a centralized configuration for:

```text
Database URL
Username
Password
```

Database credentials must not be hard-coded into controller classes.

---

# 38. `PasswordUtil.java`

### Responsibility

Provides password hashing and verification.

### Methods

```text
hashPassword(String password)
verifyPassword(String password, String hash)
```

Passwords must never be stored as plain text.

---

# 39. `ValidationUtil.java`

### Responsibility

Provides reusable validation functions.

### Methods

```text
isValidEmail(String email)
isValidPhone(String phone)
isValidPassword(String password)
isValidName(String name)
isPositiveNumber(...)
isValidAge(int age)
isRequired(String value)
```

---

# 40. `SessionManager.java`

### Responsibility

Maintains the currently authenticated user during application runtime.

### Methods

```text
setCurrentUser(User user)
getCurrentUser()
isLoggedIn()
isAdmin()
isPassenger()
clearSession()
```

The session manager will provide a simple in-memory session for the desktop application.

---

# 41. `IdGenerator.java`

### Responsibility

Generates user-facing unique references.

### Methods

```text
generateBookingReference()
generatePaymentReference()
generateTicketNumber()
```

Example formats:

```text
BR-2026-000001
PAY-2026-000001
TKT-2026-000001
```

---

# 42. Exception Classes

Custom exceptions will be used for important business and application errors.

---

## `AuthenticationException`

Used when authentication fails.

Examples:

* Invalid email.
* Invalid password.
* Inactive account.

---

## `UserNotFoundException`

Used when a requested user cannot be found.

---

## `BusNotFoundException`

Used when a requested bus cannot be found.

---

## `RouteNotFoundException`

Used when a requested route cannot be found.

---

## `ScheduleNotFoundException`

Used when a requested schedule cannot be found.

---

## `SeatNotFoundException`

Used when a requested seat cannot be found.

---

## `SeatAlreadyBookedException`

Used when a passenger attempts to select or book a seat that is already reserved for the selected schedule.

---

## `BookingNotFoundException`

Used when a requested booking cannot be found.

---

## `InvalidBookingException`

Used when booking business rules are violated.

---

## `PaymentException`

Used when payment processing fails.

---

## `TicketNotFoundException`

Used when a ticket cannot be found.

---

## `DatabaseException`

Used to represent database-related application errors.

---

# 43. Class Relationships

## User and Booking

```text id="0oqx5j"
User
  │
  │ 1
  │
  │ *
  ▼
Booking
```

A user can have multiple bookings.

---

## Bus and Seat

```text id="h2s9e1"
Bus
 │
 │ 1
 │
 │ *
 ▼
Seat
```

A bus contains multiple physical seats.

---

## Bus and Schedule

```text id="g2ubc7"
Bus
 │
 │ 1
 │
 │ *
 ▼
Schedule
```

A bus can be assigned to multiple schedules.

---

## Route and Schedule

```text id="z6t3kv"
Route
 │
 │ 1
 │
 │ *
 ▼
Schedule
```

A route can have multiple schedules.

---

## Schedule and Booking

```text id="m1a7lz"
Schedule
 │
 │ 1
 │
 │ *
 ▼
Booking
```

A schedule can have multiple bookings.

---

## Seat and Booking

```text id="r0t5qu"
Seat
 │
 │ 1
 │
 │ *
 ▼
Booking
```

A physical seat can appear in bookings across different schedules.

---

## Booking and Payment

```text id="i7s4m8"
Booking
 │
 │ 1
 │
 │ 1
 ▼
Payment
```

A booking has one primary payment record in the MVP.

---

## Booking and Ticket

```text id="z7gj50"
Booking
 │
 │ 1
 │
 │ 1
 ▼
Ticket
```

A confirmed booking generates one ticket.

---

# 44. Service-to-DAO Relationships

```text id="1qgrnq"
AuthService
     ↓
UserDAO

UserService
     ↓
UserDAO

BusService
     ↓
BusDAO

RouteService
     ↓
RouteDAO

ScheduleService
     ↓
ScheduleDAO
     ↓
BusDAO
     ↓
RouteDAO

SeatService
     ↓
SeatDAO
     ↓
BookingDAO

BookingService
     ↓
BookingDAO
     ↓
SeatDAO
     ↓
ScheduleDAO
     ↓
PaymentDAO
     ↓
TicketDAO

PaymentService
     ↓
PaymentDAO

TicketService
     ↓
TicketDAO
     ↓
BookingDAO
```

---

# 45. Controller-to-Service Relationships

```text
LoginController
      ↓
AuthService

RegisterController
      ↓
AuthService

SearchBusController
      ↓
ScheduleService

SeatSelectionController
      ↓
SeatService

PassengerDetailsController
      ↓
BookingService

PaymentController
      ↓
PaymentService

BookingController
      ↓
BookingService

TicketController
      ↓
TicketService

BookingHistoryController
      ↓
BookingService

ProfileController
      ↓
UserService
```

Administrative controllers follow:

```text
BusManagementController
      ↓
BusService

RouteManagementController
      ↓
RouteService

ScheduleManagementController
      ↓
ScheduleService

BookingManagementController
      ↓
BookingService

UserManagementController
      ↓
UserService
```

---

# 46. Dependency Direction

The class dependencies must follow:

```text id="n7rxg6"
Controller
    ↓
Service
    ↓
DAO
    ↓
DatabaseConnection
    ↓
MySQL
```

Models are shared as data objects between appropriate layers.

The following architecture should be avoided:

```text id="9x6thp"
Controller ──────X──────► DAO
Controller ──────X──────► MySQL
Model ───────────X──────► MySQL
JavaFX View ─────X──────► MySQL
```

Controllers should communicate with services rather than directly performing database operations.

---

# 47. Class Responsibility Summary

| Layer      | Main Responsibility                 |
| ---------- | ----------------------------------- |
| Model      | Represent application data          |
| Enum       | Represent predefined values         |
| Controller | Handle JavaFX events and navigation |
| Service    | Implement business logic            |
| DAO        | Perform database operations         |
| Utility    | Provide reusable functionality      |
| Exception  | Represent application errors        |
| Main       | Start the JavaFX application        |

---

# 48. MVP Class Priority

Because of the 20-hour development constraint, classes will be implemented according to priority.

## Priority 1 — Core

```text
Main
User
Bus
Route
Schedule
Seat
Booking
Payment
Ticket

UserRole
BookingStatus
PaymentStatus
TicketStatus
BusType
BusStatus
ScheduleStatus
```

---

## Priority 2 — Essential Services

```text
AuthService
BusService
RouteService
ScheduleService
SeatService
BookingService
PaymentService
TicketService
```

---

## Priority 3 — Essential DAOs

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

---

## Priority 4 — Essential Utilities

```text
DatabaseConnection
PasswordUtil
ValidationUtil
SessionManager
IdGenerator
```

---

## Priority 5 — Controllers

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
BookingHistoryController

AdminDashboardController
BusManagementController
RouteManagementController
ScheduleManagementController
BookingManagementController
UserManagementController
```

---

# 49. Object Creation and Booking Flow

The main Java object flow for a booking is:

```text id="evz0x9"
User
 │
 ▼
Search Schedule
 │
 ▼
Schedule
 │
 ▼
Bus
 │
 ▼
Seat
 │
 ▼
Passenger Details
 │
 ▼
Payment
 │
 ▼
Booking
 │
 ▼
Ticket
```

The `BookingService` coordinates the major operations.

---

# 50. Final Class Design Rules

The following rules are considered part of the approved class design:

1. Java is the primary implementation language.
2. JavaFX controllers will handle UI events only.
3. Business rules will be implemented in service classes.
4. Database operations will be implemented in DAO classes.
5. SQL queries will not be placed inside controllers.
6. Models will represent core application entities.
7. Enums will represent fixed status/type values.
8. Passwords will be stored only as secure hashes.
9. Booking operations must verify seat availability.
10. Booking cancellation must release the seat logically.
11. Tickets can only be generated for confirmed bookings.
12. Passenger ownership must be verified before accessing personal bookings.
13. Administrative operations require administrator authorization.
14. JDBC will be used for database communication.
15. The class structure should remain simple enough to implement and test within the 20-hour development constraint.
16. New classes should only be introduced when they provide a clear responsibility or are required by the implementation.
