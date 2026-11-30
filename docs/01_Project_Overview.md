# Project Overview

## 1. Project Information

| Field                      | Details                |
| -------------------------- | ---------------------- |
| **Project Name**           | Bus Reservation System |
| **Project Type**           | Desktop Application    |
| **Primary Language**       | Java                   |
| **UI Framework**           | JavaFX                 |
| **Database**               | MySQL                  |
| **Database Connectivity**  | JDBC                   |
| **Build Tool**             | Maven                  |
| **Testing Framework**      | JUnit                  |
| **Version Control**        | Git / GitHub           |
| **Development Model**      | Solo Developer         |
| **Development Time Limit** | 20 Hours               |
| **Target Platform**        | Windows Desktop        |

---

## 2. Project Description

The **Bus Reservation System** is a Java-based desktop application developed using **JavaFX** for the graphical user interface and **MySQL** for persistent data storage.

The system is designed to simplify and manage the complete bus reservation process. It allows passengers to search for available buses based on their source, destination, and travel date, view available seats, select seats, enter passenger information, make a simulated payment, and receive a digital ticket.

The system also provides an administrative interface through which administrators can manage buses, routes, schedules, users, and bookings.

The application follows a layered architecture consisting of the **JavaFX presentation layer, controller layer, service/business logic layer, data access layer, and MySQL database**. JDBC is used to establish communication between the Java application and the MySQL database.

The project focuses on demonstrating practical Java programming, object-oriented programming, database connectivity, CRUD operations, exception handling, validation, business logic, and desktop GUI development.

---

## 3. Project Purpose

The primary purpose of the project is to develop a functional and user-friendly bus reservation application that replaces manual reservation processes with a centralized computerized system.

The system aims to:

* Maintain bus information digitally.
* Manage bus routes and schedules.
* Display available buses for a selected journey.
* Display schedule-specific seat availability.
* Allow passengers to select seats.
* Prevent duplicate reservation of the same seat for the same schedule.
* Store passenger and booking information.
* Simulate the payment process.
* Generate and display digital tickets.
* Allow passengers to view their booking history.
* Allow passengers to cancel eligible bookings.
* Provide administrators with tools to manage the reservation system.

---

## 4. Target Users

### 4.1 Passenger

Passengers are users who want to search for buses and reserve seats.

Passengers can:

* Create an account.
* Log in to the system.
* Search for buses.
* View available schedules.
* View seat availability.
* Select seats.
* Enter passenger details.
* Complete simulated payment.
* Confirm reservations.
* View generated tickets.
* View booking history.
* Cancel eligible bookings.
* Manage their profile.

### 4.2 Administrator

Administrators are responsible for managing the operational data of the system.

Administrators can:

* Log in to the administrator interface.
* Add, update, and remove buses.
* Manage bus routes.
* Manage bus schedules.
* View passenger bookings.
* Manage users.
* View basic system statistics.
* Manage the operational status of buses and schedules.

---

## 5. Project Goals

The major goals of the Bus Reservation System are:

1. Develop a functional desktop-based bus reservation application using Java.
2. Build the graphical user interface using JavaFX.
3. Implement a structured and maintainable Java application architecture.
4. Connect the Java application to MySQL using JDBC.
5. Implement secure user authentication and role-based access.
6. Provide reliable bus, route, and schedule management.
7. Implement schedule-specific seat availability.
8. Prevent duplicate seat reservations.
9. Implement a complete booking workflow.
10. Generate digital tickets after successful booking.
11. Provide booking cancellation functionality.
12. Demonstrate practical application of Java and object-oriented programming concepts.

---

## 6. Core System Modules

### 6.1 Authentication Module

Responsible for:

* User registration.
* User login.
* Logout.
* Password handling.
* Role identification.
* Access control.

### 6.2 Bus Management Module

Responsible for:

* Adding buses.
* Updating bus information.
* Viewing buses.
* Deactivating or removing buses.
* Managing bus capacity and type.

### 6.3 Route Management Module

Responsible for:

* Creating routes.
* Updating routes.
* Viewing routes.
* Removing routes.
* Maintaining source, destination, distance, and estimated duration.

### 6.4 Schedule Management Module

Responsible for:

* Assigning buses to routes.
* Creating travel schedules.
* Setting travel dates.
* Setting departure and arrival times.
* Setting ticket fares.
* Managing schedule status.

### 6.5 Seat Management Module

Responsible for:

* Maintaining physical bus seats.
* Displaying seat layouts.
* Displaying seat availability for a particular schedule.
* Allowing passengers to select available seats.
* Preventing duplicate seat reservations.

### 6.6 Booking Module

Responsible for:

* Creating reservations.
* Storing passenger details.
* Associating passengers with schedules and seats.
* Calculating booking amounts.
* Confirming bookings.
* Cancelling eligible bookings.

### 6.7 Payment Module

Responsible for:

* Recording payment information.
* Supporting simulated payment methods.
* Recording payment status.
* Associating payments with bookings.

No real financial transaction or external payment gateway will be implemented in the MVP.

### 6.8 Ticket Module

Responsible for:

* Generating ticket information.
* Assigning unique ticket numbers.
* Displaying booking details.
* Displaying passenger and journey information.
* Displaying ticket status.

### 6.9 User and Profile Module

Responsible for:

* Viewing user information.
* Updating profile information.
* Managing passenger account information.
* Allowing administrators to view and manage users.

---

## 7. Technology Stack

### Application Language

**Java**

Java is the primary programming language and will be used for:

* Application logic.
* Business rules.
* Data models.
* Controllers.
* Services.
* DAO classes.
* Validation.
* Exception handling.
* Authentication.
* JavaFX UI.

### User Interface

**JavaFX**

JavaFX will be used to build the complete desktop graphical user interface.

The UI will contain:

* Forms.
* Tables.
* Buttons.
* Navigation.
* Dialogs.
* Dashboard cards.
* Seat selection interface.
* Booking screens.
* Ticket display.
* Administrative management screens.

### Database

**MySQL**

MySQL will be used as the relational database for persistent storage.

The core database tables will be:

* `users`
* `buses`
* `routes`
* `schedules`
* `seats`
* `bookings`
* `tickets`
* `payments`

### Database Connectivity

**JDBC**

Java Database Connectivity will be used to communicate between the Java application and MySQL.

### Build Tool

**Maven**

Maven will be used for dependency management, project building, testing, and project configuration.

### Testing

**JUnit**

JUnit will be used for unit testing important application and business logic.

### Version Control

**Git and GitHub**

Git will be used for source-code version control and maintaining project history.

---

## 8. High-Level Architecture

The application will follow a layered architecture:

```text
┌───────────────────────────────────────┐
│             JavaFX UI                 │
│         Presentation Layer            │
└──────────────────┬────────────────────┘
                   │
                   ▼
┌───────────────────────────────────────┐
│             Controllers               │
│       UI Event / Application Flow     │
└──────────────────┬────────────────────┘
                   │
                   ▼
┌───────────────────────────────────────┐
│              Services                 │
│          Business Logic Layer         │
└──────────────────┬────────────────────┘
                   │
                   ▼
┌───────────────────────────────────────┐
│                DAO                    │
│        Data Access Layer              │
└──────────────────┬────────────────────┘
                   │
                   ▼
┌───────────────────────────────────────┐
│                JDBC                   │
│       Database Connectivity           │
└──────────────────┬────────────────────┘
                   │
                   ▼
┌───────────────────────────────────────┐
│               MySQL                   │
│             Database                  │
└───────────────────────────────────────┘
```

This architecture separates the user interface, application logic, and database operations, making the system easier to understand, test, maintain, and extend.

---

## 9. Development Constraints

The project is being developed by a **single developer within a maximum development period of 20 hours**.

Because of this limitation, the project will prioritize:

1. Core functionality.
2. Correct database design.
3. Reliable booking logic.
4. Clear Java architecture.
5. Functional JavaFX interface.
6. Data integrity.
7. Basic security and validation.
8. Testing of critical functionality.

Complex or non-essential features will not be implemented unless the core MVP is completed first.

---

## 10. MVP Definition

The Minimum Viable Product (MVP) will be considered complete when a passenger can perform the following complete workflow:

```text
Register
   ↓
Login
   ↓
Search Bus
   ↓
View Available Buses
   ↓
Select Bus
   ↓
View Seat Layout
   ↓
Select Available Seat
   ↓
Enter Passenger Details
   ↓
Make Simulated Payment
   ↓
Confirm Booking
   ↓
Generate Ticket
   ↓
View Ticket
   ↓
View Booking History
   ↓
Cancel Eligible Booking
```

The administrator must also be able to:

```text
Login
   ↓
Open Admin Dashboard
   ↓
Manage Buses
   ↓
Manage Routes
   ↓
Manage Schedules
   ↓
View Bookings
   ↓
Manage Users
```

---

## 11. Important Design Principles

The following principles will guide the development of the project:

* **Java-first:** Java is the primary language throughout the application.
* **Simple architecture:** The architecture must remain understandable and achievable within the development time.
* **Separation of concerns:** UI, business logic, and database access should remain separated.
* **Data integrity:** The database must prevent invalid and duplicate reservation data.
* **User-friendly design:** The JavaFX interface should be clean and easy to navigate.
* **Validation:** User input must be validated before processing.
* **Exception handling:** Application errors should be handled gracefully.
* **Maintainability:** Code should be organized into logical packages and classes.
* **Incremental development:** Features should be implemented and tested progressively.
* **Scope control:** New features must not be added at the expense of core functionality.

---

## 12. Project Success Criteria

The project will be considered successful if:

* The application starts successfully.
* Users can register and log in.
* Passenger and administrator roles work correctly.
* Administrators can manage buses, routes, and schedules.
* Passengers can search for available buses.
* Passengers can view schedule-specific seat availability.
* The system prevents duplicate booking of the same seat for the same schedule.
* Passengers can successfully complete a reservation.
* Simulated payment information is recorded.
* A ticket is generated for a confirmed booking.
* Passengers can view their bookings and tickets.
* Eligible bookings can be cancelled.
* Data is correctly stored and retrieved from MySQL.
* The JavaFX interface is functional and consistent.
* Critical functionality has been tested.
* The complete MVP can be demonstrated within the project's 20-hour development constraint.

---

## 13. Future Expansion

The current project is intentionally limited to an achievable MVP. Potential future enhancements include:

* Real payment gateway integration.
* QR-code-based ticket verification.
* PDF ticket generation.
* Email ticket delivery.
* SMS notifications.
* Real-time bus tracking.
* GPS integration.
* Advanced reporting and analytics.
* Dynamic pricing.
* Multi-operator bus support.
* Mobile application.
* Online/web-based version.
* Advanced role and permission management.

These features are **not part of the current MVP** and should only be considered after the core system is complete.
