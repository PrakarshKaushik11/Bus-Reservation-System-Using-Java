# Problem Statement and Objectives

## 1. Problem Statement

Traditional bus reservation processes often rely on manual operations or disconnected systems for managing buses, routes, schedules, passenger information, seat availability, and ticket records. These approaches can make it difficult to maintain accurate booking information and efficiently manage reservations.

Manual or poorly integrated reservation processes can lead to problems such as:

* Difficulty maintaining bus and route information.
* Time-consuming schedule management.
* Difficulty checking real-time seat availability.
* Risk of assigning the same seat to multiple passengers.
* Manual maintenance of passenger and booking records.
* Increased possibility of data entry errors.
* Difficulty managing cancellations.
* Manual preparation and maintenance of ticket information.
* Lack of centralized access to reservation records.
* Difficulty for administrators in managing buses, routes, schedules, and users.

Passengers may also have difficulty finding suitable buses, checking available seats, completing reservations, and accessing their booking information through a manual reservation process.

Therefore, there is a need for a centralized computerized system that can manage the complete bus reservation workflow efficiently while maintaining accurate and consistent data.

The **Bus Reservation System** is proposed as a Java-based desktop application that provides a centralized platform for managing buses, routes, schedules, seat availability, passenger reservations, simulated payments, and ticket information.

---

## 2. Proposed Solution

The proposed system will provide a centralized desktop application developed using **Java and JavaFX**, with **MySQL** used for persistent data storage.

The application will allow passengers to search for buses, view schedules, check seat availability, select seats, provide passenger information, complete a simulated payment, and receive a digital ticket.

Administrators will have a separate administrative interface for managing buses, routes, schedules, users, and bookings.

The system will use business rules and database constraints to maintain data integrity and prevent issues such as duplicate seat reservations for the same schedule.

---

## 3. General Objective

The main objective of the project is to **design and develop a functional Java-based Bus Reservation System that simplifies bus scheduling and reservation operations while providing passengers and administrators with an organized, reliable, and user-friendly desktop application.**

---

## 4. Specific Objectives

The project aims to achieve the following objectives:

### 4.1 User Authentication

* Provide user registration functionality.
* Provide secure user login functionality.
* Support passenger and administrator roles.
* Restrict system functionality based on user roles.
* Provide logout functionality.
* Store passwords securely using password hashing.

### 4.2 Bus Management

* Allow administrators to add new buses.
* Allow administrators to update bus information.
* Allow administrators to view available buses.
* Allow administrators to deactivate or remove buses.
* Store bus number, name, type, capacity, and operational status.

### 4.3 Route Management

* Allow administrators to create bus routes.
* Store source and destination locations.
* Store route distance.
* Store estimated journey duration.
* Allow administrators to update and remove routes.

### 4.4 Schedule Management

* Allow administrators to create schedules.
* Associate buses with routes.
* Store travel dates.
* Store departure and arrival times.
* Store ticket fares.
* Allow administrators to update or cancel schedules.
* Maintain the operational status of schedules.

### 4.5 Seat Management

* Maintain the physical seats available on each bus.
* Display a visual seat layout using JavaFX.
* Show available and booked seats for a selected schedule.
* Allow passengers to select available seats.
* Prevent passengers from selecting already-booked seats.
* Ensure that the same seat can be booked on different schedules when available.

### 4.6 Bus Search

* Allow passengers to search for buses based on source.
* Allow passengers to specify destination.
* Allow passengers to select a travel date.
* Display matching schedules.
* Display relevant bus, timing, fare, and seat availability information.

### 4.7 Reservation Management

* Allow passengers to create reservations.
* Store passenger information.
* Associate each reservation with a user, schedule, and seat.
* Calculate and store the reservation amount.
* Generate a unique booking reference.
* Prevent duplicate reservations for the same seat and schedule.
* Maintain booking status.

### 4.8 Payment Management

* Provide a simulated payment process.
* Support predefined payment methods such as UPI, card, net banking, and cash.
* Store payment information.
* Maintain payment status.
* Associate each payment with the corresponding booking.

No real financial transactions or external payment gateways will be implemented in the MVP.

### 4.9 Ticket Management

* Generate a unique ticket number for confirmed bookings.
* Display passenger information.
* Display bus and route information.
* Display travel date and time.
* Display seat information.
* Display fare and booking information.
* Maintain ticket status.

### 4.10 Booking Cancellation

* Allow passengers to cancel eligible bookings.
* Update the booking status after cancellation.
* Update the associated ticket status.
* Release the reserved seat for the selected schedule.
* Update the associated payment status where applicable.

### 4.11 Booking History

* Allow passengers to view their previous and current bookings.
* Display booking reference numbers.
* Display journey details.
* Display selected seats.
* Display booking amounts.
* Display booking status.
* Allow users to access their ticket information.

### 4.12 Administrative Management

* Provide an administrator dashboard.
* Allow administrators to manage buses.
* Allow administrators to manage routes.
* Allow administrators to manage schedules.
* Allow administrators to view bookings.
* Allow administrators to manage users.
* Provide basic system statistics where practical.

### 4.13 Database Management

* Store application data in MySQL.
* Maintain relationships between database entities.
* Use primary and foreign keys to maintain referential integrity.
* Use unique constraints where required.
* Prevent duplicate seat reservations for the same schedule.
* Maintain consistent booking, ticket, and payment records.

### 4.14 Java and Object-Oriented Programming

The project will demonstrate practical Java programming concepts, including:

* Classes and objects.
* Encapsulation.
* Abstraction.
* Inheritance where appropriate.
* Polymorphism where appropriate.
* Interfaces.
* Enumerations.
* Collections.
* Exception handling.
* File and configuration handling where required.
* Java Date and Time API.
* JDBC database connectivity.

### 4.15 User Interface

The JavaFX interface should:

* Provide a clean and professional desktop experience.
* Maintain consistent navigation.
* Provide clear forms and validation messages.
* Display booking information clearly.
* Provide a visual seat selection interface.
* Provide separate passenger and administrator dashboards.
* Provide clear success, warning, and error messages.

---

## 5. Expected Outcome

At the completion of the project, the system is expected to provide a working desktop application through which:

### Passenger

```text
Register
    ↓
Login
    ↓
Search Bus
    ↓
View Schedule
    ↓
View Seat Availability
    ↓
Select Seat
    ↓
Enter Passenger Details
    ↓
Make Simulated Payment
    ↓
Confirm Booking
    ↓
Generate Ticket
    ↓
View Booking History
    ↓
Cancel Eligible Booking
```

### Administrator

```text
Login
    ↓
Admin Dashboard
    ├── Manage Buses
    ├── Manage Routes
    ├── Manage Schedules
    ├── View Bookings
    └── Manage Users
```

The final system should demonstrate that a complete bus reservation workflow can be implemented using Java, JavaFX, JDBC, and MySQL within the defined project scope and development constraints.

---

## 6. Project Success Indicators

The objectives will be considered successfully achieved when:

1. Users can register and authenticate successfully.
2. Role-based access works correctly for passengers and administrators.
3. Administrators can manage buses, routes, and schedules.
4. Passengers can search for available buses.
5. Passengers can view schedule-specific seat availability.
6. The system prevents duplicate seat reservations.
7. Passengers can successfully create reservations.
8. Simulated payments can be recorded.
9. Confirmed bookings generate tickets.
10. Passengers can view their booking history.
11. Eligible bookings can be cancelled.
12. Cancelled bookings release the associated seat.
13. All important information is stored correctly in MySQL.
14. The JavaFX interface provides a consistent and usable experience.
15. Critical business logic and workflows are tested successfully.
