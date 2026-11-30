# Requirements Specification

## 1. Introduction

This document defines the functional and non-functional requirements of the **Bus Reservation System**.

The system is a Java-based desktop application developed using **JavaFX** for the user interface, **Java** for application and business logic, **JDBC** for database connectivity, and **MySQL** for persistent data storage.

The requirements defined in this document will serve as the baseline for system design, database design, Java class design, UI development, implementation, and testing.

---

# 2. Requirement Identification

Each requirement is assigned a unique identifier.

### Requirement Categories

| Prefix | Category                   |
| ------ | -------------------------- |
| `FR`   | Functional Requirement     |
| `NFR`  | Non-Functional Requirement |
| `BR`   | Business Rule              |
| `UIR`  | User Interface Requirement |
| `DBR`  | Database Requirement       |

### Priority Levels

| Priority   | Meaning                              |
| ---------- | ------------------------------------ |
| **MUST**   | Essential for the MVP                |
| **SHOULD** | Important but not critical           |
| **COULD**  | Optional if development time permits |

---

# 3. Functional Requirements

## 3.1 Authentication and User Management

### FR-001 — User Registration

**Priority:** MUST

The system shall allow new passengers to create an account by providing required information such as:

* Full name
* Email
* Phone number
* Password
* Password confirmation

The system shall validate the entered information before creating the account.

---

### FR-002 — Unique User Email

**Priority:** MUST

The system shall prevent multiple user accounts from being registered using the same email address.

---

### FR-003 — User Login

**Priority:** MUST

The system shall allow registered users to log in using their email and password.

---

### FR-004 — Password Security

**Priority:** MUST

The system shall not store user passwords as plain text.

Passwords shall be securely hashed before being stored in the database.

---

### FR-005 — Role Identification

**Priority:** MUST

The system shall identify users according to their assigned role.

Supported roles:

* `PASSENGER`
* `ADMIN`

---

### FR-006 — Role-Based Access

**Priority:** MUST

The system shall provide access to features according to the user's role.

Passengers shall access passenger functionality, while administrators shall access administrative functionality.

---

### FR-007 — Logout

**Priority:** MUST

The system shall allow authenticated users to log out and return to the login screen.

---

### FR-008 — Profile Management

**Priority:** SHOULD

Passengers shall be able to view and update their basic profile information.

---

# 4. Bus Management Requirements

## FR-009 — Add Bus

**Priority:** MUST

The administrator shall be able to add a bus by providing:

* Bus number
* Bus name
* Bus type
* Total seats
* Bus status

---

## FR-010 — View Buses

**Priority:** MUST

The administrator shall be able to view all buses stored in the system.

---

## FR-011 — Update Bus

**Priority:** MUST

The administrator shall be able to update existing bus information.

---

## FR-012 — Deactivate Bus

**Priority:** MUST

The administrator shall be able to deactivate a bus so that it cannot be used for new schedules.

---

## FR-013 — Bus Status

**Priority:** MUST

The system shall maintain the operational status of each bus.

Supported statuses:

* `ACTIVE`
* `INACTIVE`
* `MAINTENANCE`

---

## FR-014 — Bus Capacity

**Priority:** MUST

The system shall maintain the total seating capacity of each bus.

The number of physical seats associated with a bus shall not exceed its defined capacity.

---

# 5. Route Management Requirements

## FR-015 — Add Route

**Priority:** MUST

The administrator shall be able to create a route by providing:

* Source
* Destination
* Distance
* Estimated journey duration

---

## FR-016 — View Routes

**Priority:** MUST

The administrator shall be able to view all available routes.

---

## FR-017 — Update Route

**Priority:** MUST

The administrator shall be able to update route information.

---

## FR-018 — Remove Route

**Priority:** MUST

The administrator shall be able to remove or deactivate a route when it is no longer required, subject to existing schedule and booking constraints.

---

## FR-019 — Route Validation

**Priority:** MUST

The system shall ensure that the source and destination of a route are valid and shall not allow a route with the same source and destination.

---

# 6. Schedule Management Requirements

## FR-020 — Create Schedule

**Priority:** MUST

The administrator shall be able to create a bus schedule by selecting:

* Bus
* Route
* Travel date
* Departure time
* Arrival time
* Fare

---

## FR-021 — View Schedules

**Priority:** MUST

The administrator shall be able to view all schedules.

---

## FR-022 — Update Schedule

**Priority:** MUST

The administrator shall be able to update schedule information when permitted.

---

## FR-023 — Schedule Status

**Priority:** MUST

The system shall maintain the status of each schedule.

Supported statuses:

* `SCHEDULED`
* `CANCELLED`
* `COMPLETED`

---

## FR-024 — Cancel Schedule

**Priority:** MUST

The administrator shall be able to cancel a scheduled trip according to system rules.

The system shall update the schedule status and handle affected bookings appropriately.

---

## FR-025 — Schedule Validation

**Priority:** MUST

The system shall validate schedule information before saving it.

The system shall prevent invalid dates, times, fares, buses, or routes.

---

# 7. Bus Search Requirements

## FR-026 — Search Bus

**Priority:** MUST

Passengers shall be able to search for buses using:

* Source
* Destination
* Travel date

---

## FR-027 — Display Search Results

**Priority:** MUST

The system shall display matching schedules with information including:

* Bus name
* Bus number
* Bus type
* Departure time
* Arrival time
* Journey duration
* Fare
* Available seats

---

## FR-028 — No Search Results

**Priority:** MUST

If no matching schedule is found, the system shall display an appropriate message to the passenger.

---

# 8. Seat Management Requirements

## FR-029 — Maintain Physical Seats

**Priority:** MUST

The system shall maintain the physical seats associated with each bus.

Each seat shall have:

* Seat number
* Seat type
* Associated bus

---

## FR-030 — Display Seat Layout

**Priority:** MUST

The system shall display a visual seat layout using JavaFX.

---

## FR-031 — Seat Availability

**Priority:** MUST

The system shall display whether a seat is available or booked for a selected schedule.

---

## FR-032 — Select Seat

**Priority:** MUST

Passengers shall be able to select an available seat.

---

## FR-033 — Prevent Booked Seat Selection

**Priority:** MUST

The system shall prevent passengers from selecting a seat that has already been booked for the selected schedule.

---

## FR-034 — Schedule-Specific Seat Availability

**Priority:** MUST

Seat availability shall be determined for a specific schedule.

The same physical seat shall be available for booking on another schedule when it is not already reserved for that schedule.

---

## FR-035 — Multiple Seat Selection

**Priority:** SHOULD

The system should support selection of multiple seats when the booking rules allow multiple passengers in a single reservation.

---

# 9. Passenger Details Requirements

## FR-036 — Enter Passenger Details

**Priority:** MUST

Before confirming a booking, the passenger shall provide the required passenger information.

Required information shall include:

* Passenger name
* Age
* Gender
* Contact information where required

---

## FR-037 — Passenger Data Validation

**Priority:** MUST

The system shall validate passenger information before creating a booking.

Invalid or incomplete information shall prevent the booking from proceeding.

---

# 10. Booking Requirements

## FR-038 — Create Booking

**Priority:** MUST

The system shall allow a passenger to create a booking after selecting:

* Bus
* Schedule
* Seat
* Passenger details

---

## FR-039 — Generate Booking Reference

**Priority:** MUST

Every successful booking shall receive a unique booking reference.

---

## FR-040 — Booking Status

**Priority:** MUST

The system shall maintain the status of each booking.

Supported statuses:

* `PENDING`
* `CONFIRMED`
* `CANCELLED`

---

## FR-041 — Booking Amount

**Priority:** MUST

The system shall calculate and store the total booking amount.

---

## FR-042 — Duplicate Booking Prevention

**Priority:** MUST

The system shall prevent the same seat from being successfully booked more than once for the same schedule.

---

## FR-043 — Booking Validation

**Priority:** MUST

The system shall verify the following before creating a booking:

* User exists.
* Schedule exists.
* Schedule is available.
* Seat exists.
* Seat belongs to the selected bus.
* Seat is available for the selected schedule.
* Passenger information is valid.
* Payment is successful or accepted according to the configured booking flow.

---

# 11. Payment Requirements

## FR-044 — Payment Processing

**Priority:** MUST

The system shall provide a simulated payment process for confirmed reservations.

No real financial transaction shall be performed.

---

## FR-045 — Payment Methods

**Priority:** MUST

The system shall support the following simulated payment methods:

* UPI
* Card
* Net Banking
* Cash

---

## FR-046 — Payment Status

**Priority:** MUST

The system shall maintain payment status.

Supported statuses:

* `PENDING`
* `SUCCESS`
* `FAILED`
* `REFUNDED`

---

## FR-047 — Payment Record

**Priority:** MUST

A payment record shall be associated with its corresponding booking.

---

# 12. Ticket Requirements

## FR-048 — Generate Ticket

**Priority:** MUST

The system shall generate a ticket after successful confirmation of a booking.

---

## FR-049 — Unique Ticket Number

**Priority:** MUST

Each ticket shall have a unique ticket number.

---

## FR-050 — Display Ticket Information

**Priority:** MUST

The ticket shall display:

* Ticket number
* Booking reference
* Passenger name
* Bus name
* Bus number
* Source
* Destination
* Travel date
* Departure time
* Arrival time
* Seat number
* Fare
* Ticket status

---

## FR-051 — Ticket Status

**Priority:** MUST

The system shall maintain ticket status.

Supported statuses:

* `VALID`
* `CANCELLED`

---

## FR-052 — Print Ticket

**Priority:** COULD

The system may provide an option to print the generated ticket if development time permits.

---

# 13. Booking History Requirements

## FR-053 — View Booking History

**Priority:** MUST

Passengers shall be able to view their current and previous bookings.

---

## FR-054 — Booking Details

**Priority:** MUST

The booking history shall display:

* Booking reference
* Bus
* Route
* Travel date
* Seat
* Amount
* Booking status

---

## FR-055 — View Ticket from Booking

**Priority:** MUST

Passengers shall be able to open the ticket associated with a confirmed booking.

---

# 14. Cancellation Requirements

## FR-056 — Cancel Booking

**Priority:** MUST

Passengers shall be able to cancel eligible bookings.

---

## FR-057 — Update Booking Status

**Priority:** MUST

After cancellation, the booking status shall be changed to `CANCELLED`.

---

## FR-058 — Release Seat

**Priority:** MUST

When a booking is cancelled, the associated seat shall become available again for that schedule.

---

## FR-059 — Update Ticket Status

**Priority:** MUST

When a booking is cancelled, its associated ticket shall be marked as `CANCELLED`.

---

## FR-060 — Payment Status on Cancellation

**Priority:** SHOULD

The system should update the associated payment status to `REFUNDED` when applicable.

No actual financial refund will be processed.

---

# 15. Administrator Requirements

## FR-061 — Admin Dashboard

**Priority:** MUST

The system shall provide administrators with a dashboard containing basic system information.

Possible statistics include:

* Total users
* Total buses
* Total routes
* Total schedules
* Total bookings

---

## FR-062 — Manage Users

**Priority:** MUST

Administrators shall be able to view registered users.

---

## FR-063 — View All Bookings

**Priority:** MUST

Administrators shall be able to view bookings made by passengers.

---

## FR-064 — Manage Buses

**Priority:** MUST

Administrators shall be able to perform required bus management operations.

---

## FR-065 — Manage Routes

**Priority:** MUST

Administrators shall be able to perform required route management operations.

---

## FR-066 — Manage Schedules

**Priority:** MUST

Administrators shall be able to perform required schedule management operations.

---

# 16. Database Requirements

### DBR-001 — Relational Database

**Priority:** MUST

The system shall use MySQL as the primary relational database.

---

### DBR-002 — Core Tables

**Priority:** MUST

The database shall contain the following core tables:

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

---

### DBR-003 — Primary Keys

**Priority:** MUST

Every core database table shall have a unique primary key.

---

### DBR-004 — Foreign Keys

**Priority:** MUST

Foreign keys shall be used to maintain relationships between related entities.

---

### DBR-005 — Data Integrity

**Priority:** MUST

Database constraints shall be used to prevent invalid and inconsistent data.

---

### DBR-006 — Unique Booking Constraint

**Priority:** MUST

The database shall prevent duplicate active reservations for the same seat and schedule.

The booking system shall enforce uniqueness for:

```text
(schedule_id, seat_id)
```

according to the defined booking and cancellation rules.

---

### DBR-007 — Unique User Email

**Priority:** MUST

The `users.email` field shall be unique.

---

### DBR-008 — Unique Bus Number

**Priority:** MUST

The `buses.bus_number` field shall be unique.

---

### DBR-009 — Unique Ticket Number

**Priority:** MUST

The `tickets.ticket_number` field shall be unique.

---

### DBR-010 — Unique Booking Reference

**Priority:** MUST

The `bookings.booking_reference` field shall be unique.

---

# 17. Business Rules

### BR-001 — User Roles

The system shall support two primary roles:

```text
PASSENGER
ADMIN
```

---

### BR-002 — Seat Availability

Seat availability is specific to a particular schedule.

A physical seat can be booked for multiple different schedules as long as it is not already reserved for the selected schedule.

---

### BR-003 — Duplicate Seat Booking

A seat cannot have more than one active booking for the same schedule.

---

### BR-004 — Cancelled Booking

A cancelled booking shall no longer occupy the seat for that schedule.

---

### BR-005 — Ticket Generation

A ticket shall only be generated for a successfully confirmed booking.

---

### BR-006 — Payment Confirmation

A booking shall only be confirmed when the required payment process has successfully completed or has been accepted according to the configured payment flow.

---

### BR-007 — Bus Availability

Only buses with an appropriate operational status may be assigned to new schedules.

---

### BR-008 — Schedule Availability

Cancelled schedules shall not be available for new passenger bookings.

---

### BR-009 — Fare

The fare for a schedule must be greater than zero.

---

### BR-010 — Bus Capacity

A bus must have a positive number of seats.

---

### BR-011 — Seat Ownership

A seat must belong to the bus associated with the selected schedule.

---

### BR-012 — Booking Ownership

Passengers shall only be able to view and manage their own bookings.

Administrators may view bookings according to their administrative permissions.

---

# 18. Non-Functional Requirements

## NFR-001 — Performance

**Priority:** MUST

The application should provide responsive interaction for normal operations such as login, searching buses, viewing seats, and creating bookings.

---

## NFR-002 — Reliability

**Priority:** MUST

The system shall maintain consistent booking and seat information during normal operation.

---

## NFR-003 — Data Integrity

**Priority:** MUST

The system shall maintain data consistency through application validation and database constraints.

---

## NFR-004 — Security

**Priority:** MUST

Passwords shall be stored using secure hashing rather than plain text.

User access shall be restricted according to roles.

---

## NFR-005 — Usability

**Priority:** MUST

The JavaFX interface shall provide clear navigation, readable information, understandable labels, and meaningful error messages.

---

## NFR-006 — Maintainability

**Priority:** MUST

The application shall follow a structured layered architecture separating:

```text
UI
Controllers
Services
DAO
Database
```

---

## NFR-007 — Scalability

**Priority:** SHOULD

The application architecture should allow future features to be added without requiring a complete rewrite of the existing system.

---

## NFR-008 — Compatibility

**Priority:** MUST

The application shall be designed to run on supported Windows desktop environments with the required Java runtime and MySQL installation.

---

## NFR-009 — Error Handling

**Priority:** MUST

The system shall handle expected errors and display meaningful messages to users instead of terminating unexpectedly.

---

## NFR-010 — Validation

**Priority:** MUST

User input shall be validated before being processed or stored in the database.

---

# 19. User Interface Requirements

### UIR-001 — JavaFX Interface

**Priority:** MUST

The complete graphical user interface shall be developed using JavaFX.

---

### UIR-002 — Consistent Design

**Priority:** MUST

All screens shall follow a consistent visual design, navigation structure, typography, spacing, and color scheme.

---

### UIR-003 — Passenger Interface

**Priority:** MUST

The passenger interface shall provide access to:

* Login
* Registration
* Dashboard
* Bus search
* Bus results
* Seat selection
* Passenger details
* Payment
* Booking confirmation
* Ticket
* Booking history
* Profile

---

### UIR-004 — Administrator Interface

**Priority:** MUST

The administrator interface shall provide access to:

* Dashboard
* Bus management
* Route management
* Schedule management
* Booking management
* User management

---

### UIR-005 — Seat Visualization

**Priority:** MUST

The seat selection screen shall visually distinguish between:

* Available seats
* Selected seats
* Booked seats

---

### UIR-006 — User Feedback

**Priority:** MUST

The application shall provide appropriate feedback for:

* Successful operations
* Validation errors
* Failed operations
* Booking confirmation
* Cancellation
* Payment status

---

# 20. Technical Requirements

### TR-001 — Programming Language

**Priority:** MUST

The primary programming language shall be Java.

---

### TR-002 — UI Framework

**Priority:** MUST

JavaFX shall be used for the desktop graphical user interface.

---

### TR-003 — Database

**Priority:** MUST

MySQL shall be used for persistent data storage.

---

### TR-004 — Database Connectivity

**Priority:** MUST

JDBC shall be used for communication between Java and MySQL.

---

### TR-005 — Build System

**Priority:** MUST

Maven shall be used for project and dependency management.

---

### TR-006 — Testing

**Priority:** MUST

JUnit shall be used for testing critical application and business logic.

---

### TR-007 — Version Control

**Priority:** SHOULD

Git shall be used to maintain project history and GitHub may be used as the remote repository.

---

# 21. Requirements Traceability

The major system requirements shall map to the following modules:

| Requirement Area    | Primary Module            |
| ------------------- | ------------------------- |
| Authentication      | Authentication Module     |
| User Management     | User Module               |
| Bus Management      | Bus Module                |
| Route Management    | Route Module              |
| Schedule Management | Schedule Module           |
| Seat Selection      | Seat Module               |
| Reservation         | Booking Module            |
| Payment             | Payment Module            |
| Ticket              | Ticket Module             |
| Cancellation        | Booking Module            |
| Database            | DAO / Database Layer      |
| User Interface      | JavaFX Presentation Layer |

---

# 22. MVP Requirement Summary

The following requirements are considered essential for the Minimum Viable Product:

```text
Authentication
    ↓
User Registration
    ↓
User Login
    ↓
Role-Based Access
    ↓
Bus Management
    ↓
Route Management
    ↓
Schedule Management
    ↓
Bus Search
    ↓
Seat Availability
    ↓
Seat Selection
    ↓
Passenger Details
    ↓
Simulated Payment
    ↓
Booking
    ↓
Ticket Generation
    ↓
Booking History
    ↓
Booking Cancellation
    ↓
Admin Management
```

All **MUST** requirements in this document form the baseline scope of the Bus Reservation System. Optional features shall only be implemented after the complete MVP is functional and tested.
