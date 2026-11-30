# Database Design

## 1. Introduction

The **Bus Reservation System** uses **MySQL** as its relational database management system.

The database is responsible for storing and managing information related to:

* Users
* Buses
* Routes
* Schedules
* Seats
* Bookings
* Payments
* Tickets

The database design is intended to provide data integrity, proper relationships between entities, prevention of duplicate seat reservations, and efficient retrieval of reservation information.

The design is intentionally kept simple and practical because the project is being developed by a solo developer within a **20-hour development constraint**.

---

# 2. Database Name

The proposed database name is:

```text
bus_reservation_db
```

---

# 3. Database Tables

The system will use the following core tables:

| # | Table       | Purpose                                     |
| - | ----------- | ------------------------------------------- |
| 1 | `users`     | Stores passenger and administrator accounts |
| 2 | `buses`     | Stores bus information                      |
| 3 | `routes`    | Stores source and destination routes        |
| 4 | `schedules` | Stores scheduled bus journeys               |
| 5 | `seats`     | Stores physical seats belonging to buses    |
| 6 | `bookings`  | Stores passenger reservations               |
| 7 | `payments`  | Stores simulated payment records            |
| 8 | `tickets`   | Stores generated ticket information         |

---

# 4. Entity Relationship Overview

The major relationships are:

```text
                         ┌──────────────┐
                         │    USERS     │
                         └──────┬───────┘
                                │
                                │ 1
                                │
                                │ N
                         ┌──────▼───────┐
                         │   BOOKINGS   │
                         └──┬───────┬───┘
                            │       │
                  1         │       │         1
                            │       │
                            ▼       ▼
                     ┌──────────┐ ┌──────────┐
                     │ PAYMENTS │ │ TICKETS  │
                     └──────────┘ └──────────┘
                           

┌──────────────┐
│    BUSES     │
└──────┬───────┘
       │
       │ 1
       │
       ├────────────── N ──────────────┐
       │                               │
       ▼                               ▼
┌──────────────┐                ┌──────────────┐
│    SEATS     │                │  SCHEDULES   │
└──────────────┘                └──────┬───────┘
                                       │
                                       │ N
                                       │
                                       │ 1
                                ┌──────▼───────┐
                                │    ROUTES    │
                                └──────────────┘

SCHEDULES ─────────── N : 1 ─────────── BUSES

BOOKINGS ──────────── N : 1 ─────────── SCHEDULES

BOOKINGS ──────────── N : 1 ─────────── SEATS
```

---

# 5. Table: `users`

## Purpose

The `users` table stores all registered users of the system, including passengers and administrators.

Administrators are not stored in a separate admin table. They are stored in the same `users` table and identified using the `role` column.

## Columns

| Column          | Type           | Constraints        | Description              |
| --------------- | -------------- | ------------------ | ------------------------ |
| `id`            | `BIGINT`       | PK, AUTO_INCREMENT | Unique user ID           |
| `full_name`     | `VARCHAR(100)` | NOT NULL           | User's full name         |
| `email`         | `VARCHAR(150)` | NOT NULL, UNIQUE   | User's email address     |
| `phone`         | `VARCHAR(20)`  | NOT NULL           | User's phone number      |
| `password_hash` | VARCHAR(255)   | NOT NULL           | Securely hashed password |
| `role`          | VARCHAR(20)    | NOT NULL           | User role                |
| `status`        | VARCHAR(20)    | NOT NULL           | Account status           |
| `created_at`    | DATETIME       | NOT NULL           | Account creation time    |
| `updated_at`    | DATETIME       | NULL               | Last update time         |

### Supported Roles

```text
PASSENGER
ADMIN
```

### Supported Statuses

```text
ACTIVE
INACTIVE
```

### Important Constraints

```text
email UNIQUE
password_hash NOT NULL
role NOT NULL
status NOT NULL
```

---

# 6. Table: `buses`

## Purpose

The `buses` table stores information about buses managed by the administrator.

## Columns

| Column        | Type           | Constraints        | Description                    |
| ------------- | -------------- | ------------------ | ------------------------------ |
| `id`          | `BIGINT`       | PK, AUTO_INCREMENT | Unique bus ID                  |
| `bus_number`  | `VARCHAR(30)`  | NOT NULL, UNIQUE   | Unique bus registration/number |
| `bus_name`    | `VARCHAR(100)` | NOT NULL           | Display name of the bus        |
| `bus_type`    | `VARCHAR(30)`  | NOT NULL           | Type of bus                    |
| `total_seats` | `INT`          | NOT NULL           | Total number of seats          |
| `status`      | `VARCHAR(20)`  | NOT NULL           | Operational status             |
| `created_at`  | `DATETIME`     | NOT NULL           | Record creation time           |
| `updated_at`  | `DATETIME`     | NULL               | Last update time               |

### Supported Bus Types

```text
AC
NON_AC
SLEEPER
SEMI_SLEEPER
```

### Supported Bus Statuses

```text
ACTIVE
INACTIVE
MAINTENANCE
```

### Important Constraints

```text
bus_number UNIQUE
total_seats > 0
status NOT NULL
```

---

# 7. Table: `routes`

## Purpose

The `routes` table stores the source and destination information for bus journeys.

## Columns

| Column                       | Type           | Constraints        | Description                |
| ---------------------------- | -------------- | ------------------ | -------------------------- |
| `id`                         | `BIGINT`       | PK, AUTO_INCREMENT | Unique route ID            |
| `source`                     | `VARCHAR(100)` | NOT NULL           | Starting location          |
| `destination`                | `VARCHAR(100)` | NOT NULL           | Ending location            |
| `distance_km`                | `DECIMAL(8,2)` | NOT NULL           | Distance in kilometers     |
| `estimated_duration_minutes` | `INT`          | NOT NULL           | Estimated journey duration |
| `status`                     | `VARCHAR(20)`  | NOT NULL           | Route status               |
| `created_at`                 | `DATETIME`     | NOT NULL           | Record creation time       |
| `updated_at`                 | `DATETIME`     | NULL               | Last update time           |

### Supported Route Statuses

```text
ACTIVE
INACTIVE
```

### Important Constraints

```text
source NOT NULL
destination NOT NULL
distance_km > 0
estimated_duration_minutes > 0
```

A route should not have the same source and destination.

---

# 8. Table: `schedules`

## Purpose

The `schedules` table represents a specific bus journey on a particular date and time.

A schedule connects a bus with a route.

## Columns

| Column           | Type            | Constraints        | Description          |
| ---------------- | --------------- | ------------------ | -------------------- |
| `id`             | `BIGINT`        | PK, AUTO_INCREMENT | Unique schedule ID   |
| `bus_id`         | `BIGINT`        | FK, NOT NULL       | Associated bus       |
| `route_id`       | `BIGINT`        | FK, NOT NULL       | Associated route     |
| `travel_date`    | `DATE`          | NOT NULL           | Date of journey      |
| `departure_time` | `TIME`          | NOT NULL           | Departure time       |
| `arrival_time`   | `TIME`          | NOT NULL           | Arrival time         |
| `fare`           | `DECIMAL(10,2)` | NOT NULL           | Ticket fare          |
| `status`         | `VARCHAR(20)`   | NOT NULL           | Schedule status      |
| `created_at`     | `DATETIME`      | NOT NULL           | Record creation time |
| `updated_at`     | `DATETIME`      | NULL               | Last update time     |

### Foreign Keys

```text
bus_id → buses.id
route_id → routes.id
```

### Supported Schedule Statuses

```text
SCHEDULED
CANCELLED
COMPLETED
```

### Important Constraints

```text
fare > 0
travel_date NOT NULL
departure_time NOT NULL
arrival_time NOT NULL
bus_id NOT NULL
route_id NOT NULL
```

---

# 9. Table: `seats`

## Purpose

The `seats` table stores the physical seats belonging to each bus.

Seats are associated with a bus rather than a schedule.

This allows the same physical seat to be used for different schedules of the same bus.

## Columns

| Column        | Type          | Constraints        | Description                   |
| ------------- | ------------- | ------------------ | ----------------------------- |
| `id`          | `BIGINT`      | PK, AUTO_INCREMENT | Unique seat ID                |
| `bus_id`      | `BIGINT`      | FK, NOT NULL       | Bus to which the seat belongs |
| `seat_number` | `VARCHAR(10)` | NOT NULL           | Seat number                   |
| `seat_type`   | `VARCHAR(20)` | NOT NULL           | Seat type                     |
| `created_at`  | `DATETIME`    | NOT NULL           | Record creation time          |

### Foreign Key

```text
bus_id → buses.id
```

### Supported Seat Types

```text
WINDOW
AISLE
MIDDLE
LOWER
UPPER
```

The exact seat types used by a particular bus layout may depend on the bus configuration.

### Important Constraint

A bus cannot contain duplicate seat numbers.

Therefore:

```text
UNIQUE(bus_id, seat_number)
```

must be enforced.

---

# 10. Table: `bookings`

## Purpose

The `bookings` table stores passenger reservations.

For the MVP, **one booking record represents one reserved seat for one passenger on one schedule**.

This simplifies seat management and ensures that each seat reservation can be uniquely tracked.

## Columns

| Column              | Type            | Constraints        | Description                    |
| ------------------- | --------------- | ------------------ | ------------------------------ |
| `id`                | `BIGINT`        | PK, AUTO_INCREMENT | Unique booking ID              |
| `booking_reference` | `VARCHAR(30)`   | NOT NULL, UNIQUE   | Unique booking reference       |
| `user_id`           | `BIGINT`        | FK, NOT NULL       | Passenger who made the booking |
| `schedule_id`       | `BIGINT`        | FK, NOT NULL       | Selected schedule              |
| `seat_id`           | `BIGINT`        | FK, NOT NULL       | Selected seat                  |
| `passenger_name`    | `VARCHAR(100)`  | NOT NULL           | Passenger name                 |
| `passenger_age`     | `INT`           | NOT NULL           | Passenger age                  |
| `passenger_gender`  | `VARCHAR(20)`   | NOT NULL           | Passenger gender               |
| `booking_date`      | `DATETIME`      | NOT NULL           | Booking creation time          |
| `total_amount`      | `DECIMAL(10,2)` | NOT NULL           | Total booking amount           |
| `status`            | `VARCHAR(20)`   | NOT NULL           | Booking status                 |
| `created_at`        | `DATETIME`      | NOT NULL           | Record creation time           |
| `updated_at`        | `DATETIME`      | NULL               | Last update time               |

### Foreign Keys

```text
user_id → users.id
schedule_id → schedules.id
seat_id → seats.id
```

### Supported Booking Statuses

```text
PENDING
CONFIRMED
CANCELLED
```

### Important Constraints

```text
booking_reference UNIQUE
user_id NOT NULL
schedule_id NOT NULL
seat_id NOT NULL
passenger_age > 0
total_amount >= 0
status NOT NULL
```

---

# 11. Preventing Duplicate Seat Reservations

The most important database rule in the reservation system is:

> The same seat must not have more than one active reservation for the same schedule.

The logical uniqueness condition is:

```text
(schedule_id, seat_id)
```

However, cancelled bookings must allow the seat to become available again.

Therefore, the application and database design must treat only active bookings as occupying a seat.

The preferred implementation for the MVP is to maintain an application-level availability check together with a database constraint/strategy that prevents conflicting active bookings.

The booking service must always perform a final seat availability check immediately before creating a confirmed booking.

The exact MySQL implementation will be finalized in `schema.sql`.

---

# 12. Table: `payments`

## Purpose

The `payments` table stores simulated payment information associated with bookings.

No real financial transaction will be performed.

## Columns

| Column              | Type            | Constraints          | Description              |
| ------------------- | --------------- | -------------------- | ------------------------ |
| `id`                | `BIGINT`        | PK, AUTO_INCREMENT   | Unique payment ID        |
| `booking_id`        | `BIGINT`        | FK, NOT NULL, UNIQUE | Associated booking       |
| `payment_reference` | `VARCHAR(50)`   | NOT NULL, UNIQUE     | Unique payment reference |
| `payment_method`    | `VARCHAR(30)`   | NOT NULL             | Payment method           |
| `amount`            | `DECIMAL(10,2)` | NOT NULL             | Payment amount           |
| `status`            | `VARCHAR(20)`   | NOT NULL             | Payment status           |
| `payment_date`      | `DATETIME`      | NOT NULL             | Payment date and time    |
| `created_at`        | `DATETIME`      | NOT NULL             | Record creation time     |

### Foreign Key

```text
booking_id → bookings.id
```

### Supported Payment Methods

```text
UPI
CARD
NET_BANKING
CASH
```

### Supported Payment Statuses

```text
PENDING
SUCCESS
FAILED
REFUNDED
```

### Important Constraints

```text
payment_reference UNIQUE
booking_id UNIQUE
amount >= 0
```

For the MVP, one booking will have one primary payment record.

---

# 13. Table: `tickets`

## Purpose

The `tickets` table stores the ticket generated after a successful booking.

## Columns

| Column          | Type          | Constraints          | Description                |
| --------------- | ------------- | -------------------- | -------------------------- |
| `id`            | `BIGINT`      | PK, AUTO_INCREMENT   | Unique ticket ID           |
| `booking_id`    | `BIGINT`      | FK, NOT NULL, UNIQUE | Associated booking         |
| `ticket_number` | `VARCHAR(50)` | NOT NULL, UNIQUE     | Unique ticket number       |
| `issued_at`     | `DATETIME`    | NOT NULL             | Ticket issue date and time |
| `status`        | `VARCHAR(20)` | NOT NULL             | Ticket status              |

### Foreign Key

```text
booking_id → bookings.id
```

### Supported Ticket Statuses

```text
VALID
CANCELLED
```

### Important Constraints

```text
booking_id UNIQUE
ticket_number UNIQUE
```

A booking can have only one ticket in the MVP.

---

# 14. Relationship Definitions

## 14.1 Users → Bookings

**Relationship:** One-to-Many

```text
One User
   │
   └───────< Many Bookings
```

A passenger can create multiple bookings.

A booking belongs to one passenger.

```text
users.id → bookings.user_id
```

---

## 14.2 Buses → Seats

**Relationship:** One-to-Many

```text
One Bus
   │
   └───────< Many Seats
```

A bus contains multiple physical seats.

Each seat belongs to exactly one bus.

```text
buses.id → seats.bus_id
```

---

## 14.3 Buses → Schedules

**Relationship:** One-to-Many

```text
One Bus
   │
   └───────< Many Schedules
```

A bus can be assigned to multiple schedules on different dates/times.

Each schedule uses one bus.

```text
buses.id → schedules.bus_id
```

---

## 14.4 Routes → Schedules

**Relationship:** One-to-Many

```text
One Route
   │
   └───────< Many Schedules
```

A route can have multiple schedules.

Each schedule belongs to one route.

```text
routes.id → schedules.route_id
```

---

## 14.5 Schedules → Bookings

**Relationship:** One-to-Many

```text
One Schedule
   │
   └───────< Many Bookings
```

A schedule can have multiple passenger bookings.

Each booking belongs to one schedule.

```text
schedules.id → bookings.schedule_id
```

---

## 14.6 Seats → Bookings

**Relationship:** One-to-Many

```text
One Seat
   │
   └───────< Many Bookings
```

A physical seat can appear in bookings for different schedules.

However, the same seat cannot have multiple active bookings for the same schedule.

```text
seats.id → bookings.seat_id
```

---

## 14.7 Bookings → Payments

**Relationship:** One-to-One

```text
One Booking
     │
     └────── Payment
```

Each booking has one primary payment record in the MVP.

```text
bookings.id → payments.booking_id
```

---

## 14.8 Bookings → Tickets

**Relationship:** One-to-One

```text
One Booking
     │
     └────── Ticket
```

Each confirmed booking generates one ticket.

```text
bookings.id → tickets.booking_id
```

---

# 15. Complete Relationship Structure

```text
                         ┌─────────────────┐
                         │      USERS      │
                         │─────────────────│
                         │ PK id           │
                         └────────┬────────┘
                                  │
                                  │ 1:N
                                  ▼
                         ┌─────────────────┐
                         │    BOOKINGS     │
                         │─────────────────│
                         │ PK id           │
                         │ FK user_id      │
                         │ FK schedule_id  │
                         │ FK seat_id      │
                         └───┬─────────┬───┘
                             │         │
                         1:1 │         │ 1:1
                             ▼         ▼
                    ┌────────────┐ ┌────────────┐
                    │  PAYMENTS  │ │  TICKETS   │
                    └────────────┘ └────────────┘


┌─────────────────┐
│      BUSES      │
│─────────────────│
│ PK id           │
└───────┬─────────┘
        │
        ├──────────── 1:N ────────────┐
        │                             │
        ▼                             ▼
┌─────────────────┐          ┌─────────────────┐
│      SEATS      │          │   SCHEDULES     │
│─────────────────│          │─────────────────│
│ PK id           │          │ PK id           │
│ FK bus_id       │          │ FK bus_id       │
└─────────────────┘          │ FK route_id     │
                             └────────┬────────┘
                                      │
                                      │ N:1
                                      ▼
                             ┌─────────────────┐
                             │     ROUTES      │
                             │─────────────────│
                             │ PK id           │
                             └─────────────────┘
```

---

# 16. Foreign Key Summary

| Child Table | Foreign Key   | Parent Table   |
| ----------- | ------------- | -------------- |
| `seats`     | `bus_id`      | `buses.id`     |
| `schedules` | `bus_id`      | `buses.id`     |
| `schedules` | `route_id`    | `routes.id`    |
| `bookings`  | `user_id`     | `users.id`     |
| `bookings`  | `schedule_id` | `schedules.id` |
| `bookings`  | `seat_id`     | `seats.id`     |
| `payments`  | `booking_id`  | `bookings.id`  |
| `tickets`   | `booking_id`  | `bookings.id`  |

---

# 17. Primary Key Strategy

All tables will use a numeric surrogate primary key:

```text
BIGINT AUTO_INCREMENT
```

Example:

```text
users.id
buses.id
routes.id
schedules.id
seats.id
bookings.id
payments.id
tickets.id
```

These IDs are internal database identifiers and should not normally be displayed to users.

User-facing identifiers will include:

```text
booking_reference
payment_reference
ticket_number
```

---

# 18. User-Facing Identifiers

## Booking Reference

Each booking must have a unique booking reference.

Example:

```text
BR-2026-000001
```

---

## Payment Reference

Each payment must have a unique payment reference.

Example:

```text
PAY-2026-000001
```

---

## Ticket Number

Each ticket must have a unique ticket number.

Example:

```text
TKT-2026-000001
```

The exact generation format may be adjusted during implementation.

---

# 19. Data Integrity Rules

The database must maintain the following integrity rules:

1. Every user must have a unique ID.
2. Every bus must have a unique ID.
3. Every bus number must be unique.
4. Every route must have a unique ID.
5. Every schedule must reference an existing bus.
6. Every schedule must reference an existing route.
7. Every seat must reference an existing bus.
8. Every seat number must be unique within a bus.
9. Every booking must reference an existing user.
10. Every booking must reference an existing schedule.
11. Every booking must reference an existing seat.
12. Every booking reference must be unique.
13. Every payment must reference an existing booking.
14. Every payment reference must be unique.
15. Every ticket must reference an existing booking.
16. Every ticket number must be unique.
17. A booking cannot reference a seat belonging to a different bus than the schedule's bus.
18. A cancelled booking must not continue to occupy the seat.
19. A cancelled schedule must not accept new bookings.
20. A confirmed booking must have the required successful payment according to the booking workflow.

---

# 20. Delete and Update Strategy

The application will avoid unnecessary permanent deletion of records that are referenced by other records.

## Buses

Instead of permanently deleting a bus that has historical schedules or bookings:

```text
status = INACTIVE
```

or:

```text
status = MAINTENANCE
```

---

## Routes

Routes with existing schedules should preferably be deactivated instead of permanently deleted.

```text
status = INACTIVE
```

---

## Schedules

Schedules with bookings should normally be cancelled rather than deleted.

```text
status = CANCELLED
```

---

## Bookings

Bookings should not normally be permanently deleted.

Instead:

```text
status = CANCELLED
```

This preserves reservation history.

---

## Tickets

Tickets should not normally be deleted.

Instead:

```text
status = CANCELLED
```

---

# 21. Booking and Seat Availability Logic

The database does not permanently change a seat's physical status when it is booked.

For example:

```text
Bus 101
│
├── A1
├── A2
├── A3
└── A4
```

If A1 is booked for Schedule 10:

```text
Schedule 10 + Seat A1 = BOOKED
```

The physical seat remains in the `seats` table.

If A1 is available on Schedule 11:

```text
Schedule 11 + Seat A1 = AVAILABLE
```

Therefore, seat availability is calculated using:

```text
Bus
+
Schedule
+
Seat
+
Booking Status
```

A seat is considered unavailable when an active booking exists for the same:

```text
schedule_id
+
seat_id
```

with a booking status that occupies the seat.

For the MVP, the primary active status is:

```text
CONFIRMED
```

The booking service will perform a final availability check before confirmation.

---

# 22. Database Indexing

Indexes should be created on frequently searched or joined columns.

Recommended indexes include:

```text
users.email
users.role
buses.bus_number
buses.status
routes.source
routes.destination
routes.status
schedules.bus_id
schedules.route_id
schedules.travel_date
schedules.status
seats.bus_id
bookings.user_id
bookings.schedule_id
bookings.seat_id
bookings.booking_reference
bookings.status
payments.booking_id
payments.payment_reference
tickets.booking_id
tickets.ticket_number
```

Composite indexes may also be used where they improve common search operations.

---

# 23. Common Database Queries

The application will commonly perform the following operations.

## Search Buses

Search schedules using:

```text
source
destination
travel_date
status
```

---

## Check Seat Availability

Check whether an active booking exists for:

```text
schedule_id
seat_id
```

---

## View Passenger Bookings

Retrieve bookings using:

```text
user_id
```

---

## View Schedule Bookings

Retrieve bookings using:

```text
schedule_id
```

---

## Generate Ticket

Retrieve ticket information using:

```text
booking_id
```

---

# 24. Database Security

The following practices will be followed:

1. User passwords will never be stored as plain text.
2. Passwords will be stored as secure hashes.
3. Database credentials will not be exposed in JavaFX controllers.
4. SQL queries will use `PreparedStatement`.
5. User input will be validated before database operations.
6. Foreign keys will maintain referential integrity.
7. Unique constraints will prevent duplicate identifiers.
8. Administrative operations will require administrator authorization.
9. Sensitive database information will not be displayed to normal users.

---

# 25. Database Transaction Requirements

The following operations require careful transaction handling:

### Booking Transaction

```text
Check Seat
    ↓
Process Payment
    ↓
Create Booking
    ↓
Generate Ticket
```

The application should ensure that critical operations do not leave incomplete booking data.

For example, a ticket should not be generated for a booking that was never successfully confirmed.

---

# 26. Normalization

The database will follow a relational design that minimizes unnecessary duplication of data.

Examples:

* Bus information is stored in `buses`.
* Route information is stored in `routes`.
* Schedule information is stored in `schedules`.
* Physical seat information is stored in `seats`.
* User information is stored in `users`.
* Booking information is stored in `bookings`.
* Payment information is stored in `payments`.
* Ticket information is stored in `tickets`.

The system will use foreign keys to reference related records instead of repeatedly storing the same information.

---

# 27. Database Design Decisions

The following decisions are fixed for the MVP:

1. MySQL will be used as the database.
2. The database name will be `bus_reservation_db`.
3. Administrators will use the `users` table with `role = ADMIN`.
4. Passengers will use the `users` table with `role = PASSENGER`.
5. A separate `admins` table will not be created.
6. Seats belong to buses, not schedules.
7. Seat availability is calculated per schedule.
8. A booking represents one seat reservation for one passenger in the MVP.
9. Payments are simulated.
10. Tickets are generated only for confirmed bookings.
11. Booking records are retained after cancellation.
12. Schedules are cancelled instead of deleted when appropriate.
13. Buses and routes are deactivated instead of unnecessarily deleted.
14. Foreign keys will be used for entity relationships.
15. Unique constraints will be used for important user-facing identifiers.
16. JDBC will be used for Java-to-MySQL communication.

---

# 28. Final Database Structure

```text
bus_reservation_db
│
├── users
│   ├── id
│   ├── full_name
│   ├── email
│   ├── phone
│   ├── password_hash
│   ├── role
│   ├── status
│   ├── created_at
│   └── updated_at
│
├── buses
│   ├── id
│   ├── bus_number
│   ├── bus_name
│   ├── bus_type
│   ├── total_seats
│   ├── status
│   ├── created_at
│   └── updated_at
│
├── routes
│   ├── id
│   ├── source
│   ├── destination
│   ├── distance_km
│   ├── estimated_duration_minutes
│   ├── status
│   ├── created_at
│   └── updated_at
│
├── schedules
│   ├── id
│   ├── bus_id
│   ├── route_id
│   ├── travel_date
│   ├── departure_time
│   ├── arrival_time
│   ├── fare
│   ├── status
│   ├── created_at
│   └── updated_at
│
├── seats
│   ├── id
│   ├── bus_id
│   ├── seat_number
│   ├── seat_type
│   └── created_at
│
├── bookings
│   ├── id
│   ├── booking_reference
│   ├── user_id
│   ├── schedule_id
│   ├── seat_id
│   ├── passenger_name
│   ├── passenger_age
│   ├── passenger_gender
│   ├── booking_date
│   ├── total_amount
│   ├── status
│   ├── created_at
│   └── updated_at
│
├── payments
│   ├── id
│   ├── booking_id
│   ├── payment_reference
│   ├── payment_method
│   ├── amount
│   ├── status
│   ├── payment_date
│   └── created_at
│
└── tickets
    ├── id
    ├── booking_id
    ├── ticket_number
    ├── issued_at
    └── status
```

---

# 29. Final Database Relationship Summary

```text
USERS
  │
  │ 1:N
  ▼
BOOKINGS
  │
  ├────────────── 1:1 ──────────────► PAYMENTS
  │
  └────────────── 1:1 ──────────────► TICKETS
  │
  │ N:1
  ▼
SCHEDULES
  │
  ├────────────── N:1 ──────────────► BUSES
  │
  └────────────── N:1 ──────────────► ROUTES
  │
  │
  └────────────── uses ─────────────► SEATS
                                      │
                                      │ N:1
                                      ▼
                                     BUSES
```