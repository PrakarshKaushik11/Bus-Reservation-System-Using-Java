# Scope and Features

## 1. Introduction

This document defines the scope, feature boundaries, priorities, and limitations of the **Bus Reservation System**.

The project is being developed as a **Java-based desktop application using JavaFX and MySQL** by a solo developer with a maximum development time of **20 hours**.

The primary purpose of this document is to clearly define what will and will not be implemented so that the project remains focused, achievable, and consistent with the approved requirements.

---

# 2. Project Scope

The Bus Reservation System will provide a centralized desktop application for managing bus transportation and reservation activities.

The system will cover the following major areas:

* User authentication and role management.
* Passenger account management.
* Bus management.
* Route management.
* Schedule management.
* Seat management.
* Bus search.
* Passenger reservation.
* Simulated payment processing.
* Ticket generation.
* Booking history.
* Booking cancellation.
* Administrative management.
* MySQL database management.

The application will be developed using Java and JavaFX, with JDBC used for database communication.

---

# 3. In-Scope Features

The following features are officially included in the project scope.

## 3.1 Authentication

* Passenger registration.
* Passenger login.
* Administrator login.
* Logout.
* Password hashing.
* Role-based access control.
* Basic profile management.

---

## 3.2 Passenger Features

Passengers will be able to:

* Register an account.
* Log in.
* View their dashboard.
* Search for buses.
* Select source and destination.
* Select travel date.
* View available schedules.
* View bus information.
* View seat availability.
* Select available seats.
* Enter passenger details.
* Complete simulated payment.
* Confirm reservations.
* Receive a digital ticket.
* View booking history.
* View booking details.
* View ticket details.
* Cancel eligible bookings.
* View and update their profile.

---

## 3.3 Bus Management

Administrators will be able to:

* Add buses.
* View buses.
* Update bus information.
* Deactivate buses.
* Manage bus status.
* Maintain bus capacity.
* Maintain bus type.

Supported bus types may include:

* AC
* Non-AC
* Sleeper
* Semi-Sleeper

Supported bus statuses:

* Active
* Inactive
* Maintenance

---

## 3.4 Route Management

Administrators will be able to:

* Add routes.
* View routes.
* Update routes.
* Remove or deactivate routes.
* Maintain source.
* Maintain destination.
* Maintain distance.
* Maintain estimated journey duration.

The MVP will use a simple source-to-destination route model.

Detailed intermediate route stops are outside the initial scope.

---

## 3.5 Schedule Management

Administrators will be able to:

* Create schedules.
* View schedules.
* Update schedules.
* Cancel schedules.
* Assign buses to routes.
* Set travel dates.
* Set departure times.
* Set arrival times.
* Set ticket fares.
* Manage schedule status.

Supported schedule statuses:

* Scheduled
* Cancelled
* Completed

---

## 3.6 Seat Management

The system will:

* Maintain physical seats for each bus.
* Assign unique seat numbers to each bus.
* Display the seat layout using JavaFX.
* Show available seats.
* Show selected seats.
* Show booked seats.
* Allow passengers to select available seats.
* Prevent selection of booked seats.
* Release seats after eligible booking cancellation.

Seat availability will be **schedule-specific**.

A physical seat can be booked on different schedules as long as it is available for each respective schedule.

---

## 3.7 Bus Search

Passengers will be able to search using:

* Source.
* Destination.
* Travel date.

Search results will display relevant information such as:

* Bus name.
* Bus number.
* Bus type.
* Departure time.
* Arrival time.
* Journey duration.
* Fare.
* Available seats.

---

## 3.8 Reservation

The reservation module will allow passengers to:

* Select a bus schedule.
* Select available seats.
* Enter passenger information.
* Review booking details.
* Confirm the reservation.
* Generate a unique booking reference.
* Store the booking in MySQL.

The system will prevent duplicate reservation of the same seat for the same schedule.

---

## 3.9 Payment

The project will include a **simulated payment system**.

Supported payment methods:

* UPI.
* Card.
* Net Banking.
* Cash.

Supported payment statuses:

* Pending.
* Success.
* Failed.
* Refunded.

No actual financial transaction will occur.

No external payment gateway will be integrated.

---

## 3.10 Ticket Generation

After a successful booking, the system will generate a digital ticket containing:

* Ticket number.
* Booking reference.
* Passenger name.
* Bus name.
* Bus number.
* Source.
* Destination.
* Travel date.
* Departure time.
* Arrival time.
* Seat number.
* Fare.
* Ticket status.

Ticket statuses:

* Valid.
* Cancelled.

---

## 3.11 Booking History

Passengers will be able to view:

* Current bookings.
* Previous bookings.
* Booking reference.
* Bus information.
* Route information.
* Travel date.
* Seat number.
* Amount.
* Booking status.

Passengers will also be able to open the associated ticket.

---

## 3.12 Booking Cancellation

Passengers will be able to cancel eligible bookings.

When a booking is cancelled:

* Booking status will become `CANCELLED`.
* Associated ticket status will become `CANCELLED`.
* The seat will become available for that schedule.
* Payment status may become `REFUNDED` where applicable.

No actual monetary refund will be processed.

---

## 3.13 Administrator Dashboard

The administrator dashboard will provide basic system information such as:

* Total users.
* Total buses.
* Total routes.
* Total schedules.
* Total bookings.

The dashboard will prioritize useful information rather than advanced analytics.

---

## 3.14 User Management

Administrators will be able to:

* View registered users.
* View basic user information.
* Identify user roles.
* Manage user status where required.

---

# 4. Feature Priority

Due to the 20-hour development constraint, features are divided into three priority levels.

## 4.1 MUST HAVE

These features are essential and must be completed for the MVP.

```text
Authentication
User Registration
User Login
Role-Based Access
Bus Management
Route Management
Schedule Management
Seat Management
Bus Search
Seat Selection
Passenger Details
Booking
Simulated Payment
Ticket Generation
Booking History
Booking Cancellation
Admin Dashboard
User Management
MySQL Database Integration
JavaFX User Interface
Input Validation
Exception Handling
```

---

# 5. SHOULD HAVE

These features should be implemented if the core MVP is completed early enough.

```text
Profile Editing
Change Password
Advanced Search Filters
Ticket Printing
Improved Dashboard Statistics
Better Error Messages
Enhanced UI Feedback
```

These features must not delay completion of the core reservation workflow.

---

# 6. COULD HAVE

These features may be implemented only if sufficient development time remains.

```text
QR Code on Ticket
PDF Ticket Generation
Advanced Reports
Booking Statistics
Additional Dashboard Charts
UI Animations
Advanced Seat Layouts
```

---

# 7. Out of Scope

The following features are explicitly outside the current project scope.

## 7.1 Real Payment Processing

The system will not integrate:

* Razorpay.
* Stripe.
* PayPal.
* Any other real payment gateway.

Payments will only be simulated.

---

## 7.2 Real-Time Bus Tracking

The system will not provide:

* GPS tracking.
* Live bus location.
* Driver tracking.
* Real-time map tracking.
* Estimated live arrival updates.

---

## 7.3 SMS and Email Services

The MVP will not include:

* SMS notifications.
* Email ticket delivery.
* OTP through SMS.
* Email verification services.

---

## 7.4 Mobile Application

No Android or iOS application will be developed as part of this project.

---

## 7.5 Web Application

The current project is a **desktop JavaFX application**.

A web frontend using:

* HTML
* CSS
* JavaScript
* React
* Angular
* Vue

is outside the current scope.

---

## 7.6 Microservices

The project will not use:

* Microservice architecture.
* Service discovery.
* API gateways.
* Distributed services.
* Message brokers.

The application will remain a single desktop application with a layered architecture.

---

## 7.7 Advanced Transportation Features

The MVP will not include:

* Dynamic pricing.
* Driver management.
* Conductor management.
* Fleet tracking.
* Fuel management.
* Vehicle maintenance management.
* Automated route optimization.
* AI-based recommendations.

---

## 7.8 Multi-Operator Marketplace

The application will not function as a marketplace connecting multiple independent bus companies.

The project will focus on managing a single bus reservation system.

---

# 8. Scope Boundaries

The project will follow these boundaries:

### Application Type

```text
Desktop Application
```

### Primary Language

```text
Java
```

### UI

```text
JavaFX
```

### Database

```text
MySQL
```

### Database Connectivity

```text
JDBC
```

### Users

```text
Passenger
Admin
```

### Core Database Entities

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

# 9. Functional Scope Flow

The primary passenger workflow within the project scope is:

```text
Register
   ↓
Login
   ↓
Passenger Dashboard
   ↓
Search Bus
   ↓
View Available Schedules
   ↓
Select Bus
   ↓
View Seat Layout
   ↓
Select Seat
   ↓
Enter Passenger Details
   ↓
Review Booking
   ↓
Simulated Payment
   ↓
Booking Confirmation
   ↓
Generate Ticket
   ↓
View Ticket
   ↓
View Booking History
   ↓
Cancel Booking if Eligible
```

The primary administrator workflow is:

```text
Admin Login
     ↓
Admin Dashboard
     ├── Manage Buses
     ├── Manage Routes
     ├── Manage Schedules
     ├── View Bookings
     └── Manage Users
```

---

# 10. Scope Control Rules

To maintain the 20-hour development limit, the following rules apply:

1. Core MVP features must be completed before optional features are started.
2. New features must not be added without evaluating their impact on the remaining development time.
3. New technologies must not be introduced unnecessarily.
4. Existing architecture should not be changed without a clear technical reason.
5. Database relationships should not be changed after finalization unless a critical issue is discovered.
6. Optional features may be removed if they threaten the completion of the MVP.
7. Visual improvements must not take priority over core functionality.
8. Complex third-party integrations should not be introduced unless explicitly approved.
9. The application must remain simple enough for a single developer to maintain.
10. Every feature must contribute directly to the Bus Reservation System.

---

# 11. MVP Completion Criteria

The project MVP will be considered complete when the following workflow works successfully:

```text
Passenger Registration
        ↓
Passenger Login
        ↓
Bus Search
        ↓
Schedule Selection
        ↓
Seat Selection
        ↓
Passenger Details
        ↓
Simulated Payment
        ↓
Booking Confirmation
        ↓
Ticket Generation
        ↓
Booking History
        ↓
Booking Cancellation
```

At the same time, administrators must be able to:

```text
Admin Login
      ↓
Admin Dashboard
      ↓
Bus Management
      ↓
Route Management
      ↓
Schedule Management
      ↓
Booking Management
      ↓
User Management
```

---

# 12. Future Scope

The following features may be considered in future versions but are not part of the current MVP:

* Real online payment integration.
* QR-based ticket verification.
* PDF ticket generation.
* Email notifications.
* SMS notifications.
* OTP authentication.
* Real-time GPS tracking.
* Mobile application.
* Web-based version.
* Dynamic pricing.
* Advanced reporting.
* Advanced analytics.
* Multiple bus operators.
* Driver and conductor management.
* AI-based travel recommendations.
* Cloud deployment.
* Multi-language support.

These features shall only be considered after the core Bus Reservation System has been successfully completed and tested.
