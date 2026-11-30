# User Roles and Permissions

## 1. Introduction

The Bus Reservation System uses role-based access control to ensure that users can only access the features appropriate to their role.

The system has two primary user roles:

1. **Passenger**
2. **Administrator**

The user's role is stored in the `users` table and determines which features and operations are available after authentication.

---

# 2. User Roles

## 2.1 Passenger

A Passenger is a registered user who uses the system to search for buses, reserve seats, manage bookings, and access tickets.

### Passenger Responsibilities

A passenger can:

* Create an account.
* Log in and log out.
* Search for buses.
* View available schedules.
* View bus information.
* View seat availability.
* Select available seats.
* Enter passenger details.
* Complete simulated payments.
* Confirm bookings.
* View generated tickets.
* View booking history.
* Cancel eligible bookings.
* Manage their profile.

A passenger cannot directly modify system-level information such as buses, routes, schedules, or other users.

---

## 2.2 Administrator

An Administrator is a privileged user responsible for managing the operational data of the Bus Reservation System.

### Administrator Responsibilities

An administrator can:

* Log in and log out.
* Access the administrator dashboard.
* View system statistics.
* Add buses.
* View buses.
* Update buses.
* Deactivate buses.
* Add routes.
* View routes.
* Update routes.
* Remove or deactivate routes.
* Create schedules.
* View schedules.
* Update schedules.
* Cancel schedules.
* View passenger bookings.
* Manage users.
* Monitor system data.

The administrator does not use the normal passenger booking workflow unless explicitly supported by the application.

---

# 3. Role Definitions

| Role          | Code        | Description                                        |
| ------------- | ----------- | -------------------------------------------------- |
| Passenger     | `PASSENGER` | Standard user who searches and reserves buses      |
| Administrator | `ADMIN`     | Privileged user who manages the reservation system |

The role will be stored in the `users.role` database field.

---

# 4. Permission Levels

The system will use the following permission categories:

| Permission | Description                                           |
| ---------- | ----------------------------------------------------- |
| **VIEW**   | Allows the user to view information                   |
| **CREATE** | Allows the user to create new records                 |
| **UPDATE** | Allows the user to modify records                     |
| **DELETE** | Allows the user to remove or deactivate records       |
| **BOOK**   | Allows the user to create a reservation               |
| **CANCEL** | Allows the user to cancel an eligible reservation     |
| **MANAGE** | Allows administrative management of a system resource |

---

# 5. Passenger Permissions

## 5.1 Account and Authentication

| Operation          | Permission |
| ------------------ | ---------- |
| Register           | ✅          |
| Login              | ✅          |
| Logout             | ✅          |
| View Own Profile   | ✅          |
| Update Own Profile | ✅          |
| Change Password    | ✅          |

---

## 5.2 Bus and Schedule Information

| Operation              | Permission |
| ---------------------- | ---------- |
| Search Buses           | ✅          |
| View Bus Information   | ✅          |
| View Routes            | ✅          |
| View Schedules         | ✅          |
| View Fare              | ✅          |
| View Seat Availability | ✅          |
| Add Bus                | ❌          |
| Update Bus             | ❌          |
| Delete/Deactivate Bus  | ❌          |
| Add Route              | ❌          |
| Update Route           | ❌          |
| Delete Route           | ❌          |
| Create Schedule        | ❌          |
| Update Schedule        | ❌          |
| Cancel Schedule        | ❌          |

---

## 5.3 Seat and Booking Operations

| Operation                      | Permission |
| ------------------------------ | ---------- |
| View Seat Layout               | ✅          |
| Select Available Seat          | ✅          |
| Book Seat                      | ✅          |
| Enter Passenger Details        | ✅          |
| Make Simulated Payment         | ✅          |
| View Own Booking               | ✅          |
| View Own Booking History       | ✅          |
| Cancel Own Eligible Booking    | ✅          |
| View Other Passenger Bookings  | ❌          |
| Modify Other Passenger Booking | ❌          |
| Cancel Other Passenger Booking | ❌          |

---

## 5.4 Ticket Operations

| Operation              | Permission                         |
| ---------------------- | ---------------------------------- |
| Generate Ticket        | Automatic after successful booking |
| View Own Ticket        | ✅                                  |
| Print Ticket           | Optional                           |
| Modify Ticket          | ❌                                  |
| Cancel Ticket Directly | ❌                                  |

Ticket status is controlled by the booking lifecycle.

---

# 6. Administrator Permissions

## 6.1 Account and Authentication

| Operation          | Permission |
| ------------------ | ---------- |
| Login              | ✅          |
| Logout             | ✅          |
| View Own Profile   | ✅          |
| Update Own Profile | ✅          |
| Change Password    | ✅          |

---

## 6.2 Bus Management

| Operation      | Permission            |
| -------------- | --------------------- |
| View Buses     | ✅                     |
| Add Bus        | ✅                     |
| Update Bus     | ✅                     |
| Deactivate Bus | ✅                     |
| Delete Bus     | Controlled/Restricted |

Administrators should generally deactivate buses instead of permanently deleting buses that are referenced by existing schedules or bookings.

---

## 6.3 Route Management

| Operation        | Permission |
| ---------------- | ---------- |
| View Routes      | ✅          |
| Add Route        | ✅          |
| Update Route     | ✅          |
| Remove Route     | ✅          |
| Deactivate Route | ✅          |

Routes with existing schedules or bookings should not be permanently deleted if doing so would violate database integrity.

---

## 6.4 Schedule Management

| Operation       | Permission            |
| --------------- | --------------------- |
| View Schedules  | ✅                     |
| Create Schedule | ✅                     |
| Update Schedule | ✅                     |
| Cancel Schedule | ✅                     |
| Delete Schedule | Controlled/Restricted |

Schedules with existing bookings should normally be cancelled rather than permanently deleted.

---

## 6.5 Booking Management

| Operation                  | Permission |
| -------------------------- | ---------- |
| View All Bookings          | ✅          |
| View Booking Details       | ✅          |
| View Passenger Information | ✅          |
| Cancel Booking             | ✅          |
| Modify Passenger Booking   | Controlled |
| Delete Booking             | ❌          |

Bookings should generally be retained for record-keeping rather than permanently deleted.

---

## 6.6 User Management

| Operation          | Permission            |
| ------------------ | --------------------- |
| View Users         | ✅                     |
| View User Details  | ✅                     |
| View User Roles    | ✅                     |
| Manage User Status | ✅                     |
| Change User Role   | Controlled            |
| Delete User        | Controlled/Restricted |

Administrators should not be able to modify sensitive information unnecessarily.

---

## 6.7 Dashboard

| Operation            | Permission |
| -------------------- | ---------- |
| View Dashboard       | ✅          |
| View Total Users     | ✅          |
| View Total Buses     | ✅          |
| View Total Routes    | ✅          |
| View Total Schedules | ✅          |
| View Total Bookings  | ✅          |
| View Recent Bookings | ✅          |

---

# 7. Permission Matrix

| Feature                     | Passenger | Admin |
| --------------------------- | :-------: | :---: |
| Register                    |     ✅     |   ❌   |
| Login                       |     ✅     |   ✅   |
| Logout                      |     ✅     |   ✅   |
| Manage Own Profile          |     ✅     |   ✅   |
| Search Bus                  |     ✅     |   ✅   |
| View Bus                    |     ✅     |   ✅   |
| View Route                  |     ✅     |   ✅   |
| View Schedule               |     ✅     |   ✅   |
| View Seat Availability      |     ✅     |   ✅   |
| Select Seat                 |     ✅     |   ❌   |
| Create Booking              |     ✅     |   ❌   |
| Simulated Payment           |     ✅     |   ❌   |
| View Own Booking            |     ✅     |   ❌   |
| View All Bookings           |     ❌     |   ✅   |
| Cancel Own Booking          |     ✅     |   ❌   |
| Cancel Any Eligible Booking |     ❌     |   ✅   |
| View Own Ticket             |     ✅     |   ❌   |
| Manage Buses                |     ❌     |   ✅   |
| Manage Routes               |     ❌     |   ✅   |
| Manage Schedules            |     ❌     |   ✅   |
| Manage Users                |     ❌     |   ✅   |
| Admin Dashboard             |     ❌     |   ✅   |
| View System Statistics      |     ❌     |   ✅   |

---

# 8. Access Control Rules

### Rule 1 — Authentication Required

Users must authenticate before accessing protected system functionality.

Unauthenticated users can only access:

* Login.
* Registration.
* Application information if provided.

---

### Rule 2 — Passenger Access

Passengers can only access passenger-related functionality.

Passengers must not be able to access administrative management screens.

---

### Rule 3 — Administrator Access

Administrators can access administrative management functionality.

Administrative screens must not be accessible to passengers.

---

### Rule 4 — Booking Ownership

Passengers can only view and manage their own bookings.

A passenger must not be able to access another passenger's booking information through the application.

---

### Rule 5 — Seat Ownership

A passenger can only select seats that are available for the selected schedule.

A booked seat must not be selectable.

---

### Rule 6 — Data Validation

Role-based permissions must not replace data validation.

All operations must validate the relevant input and business rules before modifying the database.

---

### Rule 7 — Database Integrity

Permission checks must be combined with database constraints and business logic to prevent unauthorized or invalid data modifications.

---

# 9. Role-Based Navigation

## Passenger Navigation

After successful passenger login, the application shall provide navigation similar to:

```text
Passenger Dashboard
│
├── Dashboard
├── Search Bus
├── My Bookings
├── My Tickets
├── Profile
└── Logout
```

---

## Administrator Navigation

After successful administrator login, the application shall provide navigation similar to:

```text
Admin Dashboard
│
├── Dashboard
├── Manage Buses
├── Manage Routes
├── Manage Schedules
├── Manage Bookings
├── Manage Users
└── Logout
```

---

# 10. Role-Based Screen Access

| Screen               | Passenger |   Admin  |
| -------------------- | :-------: | :------: |
| Login                |     ✅     |     ✅    |
| Register             |     ✅     |     ❌    |
| Passenger Dashboard  |     ✅     |     ❌    |
| Search Bus           |     ✅     | Optional |
| Bus Results          |     ✅     | Optional |
| Seat Selection       |     ✅     |     ❌    |
| Passenger Details    |     ✅     |     ❌    |
| Payment              |     ✅     |     ❌    |
| Booking Confirmation |     ✅     |     ❌    |
| My Bookings          |     ✅     |     ❌    |
| My Tickets           |     ✅     |     ❌    |
| Profile              |     ✅     |     ✅    |
| Admin Dashboard      |     ❌     |     ✅    |
| Manage Buses         |     ❌     |     ✅    |
| Manage Routes        |     ❌     |     ✅    |
| Manage Schedules     |     ❌     |     ✅    |
| Manage Bookings      |     ❌     |     ✅    |
| Manage Users         |     ❌     |     ✅    |

---

# 11. Role Storage

The user's role will be stored in the `users` table.

Example:

```text
users
---------------------------------------------------------
id    full_name        email                  role
---------------------------------------------------------
1     Passenger One    passenger@example.com  PASSENGER
2     System Admin     admin@busreservation.com ADMIN
```

The application will use the role value after authentication to determine which dashboard and operations the user can access.

---

# 12. Default Administrative Account

For development and demonstration purposes, the system may contain a predefined administrator account in the database seed data.

Example:

```text
Role: ADMIN
Email: admin@busreservation.local
Password: Stored as a secure hash
```

The actual development password must not be stored as plain text in the source code or documentation.

The default administrator credentials are intended only for local development and demonstration purposes.

---

# 13. Security Considerations

The following security practices shall be followed:

1. Passwords shall never be stored in plain text.
2. Passwords shall be securely hashed.
3. Database credentials shall not be hard-coded into UI classes.
4. Database operations shall be handled through the DAO/data access layer.
5. User input shall be validated before database operations.
6. Passenger access shall be restricted to the passenger's own records.
7. Administrative operations shall require administrator privileges.
8. Sensitive information shall not be unnecessarily displayed in the UI.
9. SQL queries shall use parameterized statements to reduce SQL injection risk.
10. Authorization checks shall be performed before protected operations.

---

# 14. Permission Design Principles

The permission system shall follow these principles:

* **Least privilege:** Users receive only the permissions required for their role.
* **Role separation:** Passenger and administrator functionality shall remain clearly separated.
* **Ownership:** Passengers can manage their own reservations but not other passengers' reservations.
* **Validation:** All operations must pass application and business validation.
* **Data integrity:** Database constraints must support the permission system.
* **Maintainability:** Permissions should remain simple and understandable for the MVP.

The project will use a simple two-role permission model rather than implementing a complex multi-level permission or access-control system.
