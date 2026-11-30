# Use Case Specification

## 1. Introduction

This document defines the major use cases of the **Bus Reservation System**.

A use case describes an interaction between a system user and the application to achieve a specific goal. The use cases defined here will be used as a reference during system design, Java class development, JavaFX screen development, implementation, and testing.

The system has two primary actors:

* **Passenger**
* **Administrator**

---

# 2. Actors

## 2.1 Passenger

The Passenger is a registered user who uses the system to search for buses, select seats, make reservations, make simulated payments, view tickets, and manage eligible bookings.

---

## 2.2 Administrator

The Administrator is a privileged user responsible for managing buses, routes, schedules, users, and bookings.

---

# 3. Use Case Identification

| ID     | Use Case                | Actor              | Priority |
| ------ | ----------------------- | ------------------ | -------- |
| UC-001 | Register Account        | Passenger          | MUST     |
| UC-002 | Login                   | Passenger / Admin  | MUST     |
| UC-003 | Logout                  | Passenger / Admin  | MUST     |
| UC-004 | Manage Profile          | Passenger / Admin  | SHOULD   |
| UC-005 | Search Bus              | Passenger          | MUST     |
| UC-006 | View Bus Schedule       | Passenger          | MUST     |
| UC-007 | View Seat Availability  | Passenger          | MUST     |
| UC-008 | Select Seat             | Passenger          | MUST     |
| UC-009 | Enter Passenger Details | Passenger          | MUST     |
| UC-010 | Make Simulated Payment  | Passenger          | MUST     |
| UC-011 | Create Booking          | Passenger          | MUST     |
| UC-012 | Generate Ticket         | System / Passenger | MUST     |
| UC-013 | View Booking History    | Passenger          | MUST     |
| UC-014 | View Ticket             | Passenger          | MUST     |
| UC-015 | Cancel Booking          | Passenger          | MUST     |
| UC-016 | View Admin Dashboard    | Admin              | MUST     |
| UC-017 | Manage Buses            | Admin              | MUST     |
| UC-018 | Manage Routes           | Admin              | MUST     |
| UC-019 | Manage Schedules        | Admin              | MUST     |
| UC-020 | View All Bookings       | Admin              | MUST     |
| UC-021 | Manage Users            | Admin              | MUST     |
| UC-022 | Cancel Schedule         | Admin              | MUST     |

---

# 4. Passenger Use Cases

## UC-001 — Register Account

**Actor:** Passenger
**Priority:** MUST

### Description

Allows a new passenger to create an account in the Bus Reservation System.

### Preconditions

* The passenger does not already have an account.
* The application is running.
* The registration screen is accessible.

### Main Flow

1. Passenger opens the registration screen.
2. Passenger enters full name.
3. Passenger enters email.
4. Passenger enters phone number.
5. Passenger enters password.
6. Passenger confirms password.
7. System validates the entered information.
8. System checks whether the email already exists.
9. System securely hashes the password.
10. System creates the user account.
11. System displays a successful registration message.
12. Passenger is redirected to the login screen.

### Alternative Flow

If the email already exists:

1. System detects the existing email.
2. Registration is rejected.
3. System displays an appropriate error message.
4. Passenger can enter a different email.

### Postconditions

A new passenger account is stored in the database.

---

# 5. UC-002 — Login

**Actor:** Passenger / Admin
**Priority:** MUST

### Description

Allows an existing user to authenticate and access the appropriate application interface.

### Preconditions

* User account exists.
* User has valid login credentials.

### Main Flow

1. User opens the login screen.
2. User enters email.
3. User enters password.
4. System validates the input.
5. System retrieves the user account.
6. System verifies the password.
7. System identifies the user's role.
8. System opens the appropriate dashboard.

### Alternative Flow

If credentials are invalid:

1. System rejects the login attempt.
2. System displays an error message.
3. User remains on the login screen.

### Postconditions

The user is authenticated and has access to role-specific functionality.

---

# 6. UC-003 — Logout

**Actor:** Passenger / Admin
**Priority:** MUST

### Description

Allows an authenticated user to end their current application session.

### Preconditions

* User is logged in.

### Main Flow

1. User selects Logout.
2. System clears the current user session.
3. System returns the user to the login screen.

### Postconditions

The user is logged out and protected screens are no longer accessible through the current session.

---

# 7. UC-004 — Manage Profile

**Actor:** Passenger / Admin
**Priority:** SHOULD

### Description

Allows a user to view and update their profile information.

### Preconditions

* User is authenticated.

### Main Flow

1. User opens the Profile screen.
2. System displays current profile information.
3. User selects Edit Profile.
4. User updates permitted information.
5. System validates the information.
6. System saves the changes.
7. System displays a success message.

### Alternative Flow

If the entered information is invalid:

1. System rejects the update.
2. System displays validation errors.
3. User corrects the information.

### Postconditions

The user's updated profile information is stored in the database.

---

# 8. UC-005 — Search Bus

**Actor:** Passenger
**Priority:** MUST

### Description

Allows a passenger to search for available buses based on travel requirements.

### Preconditions

* Passenger is logged in.
* Search screen is accessible.

### Main Flow

1. Passenger opens the Search Bus screen.
2. Passenger selects source.
3. Passenger selects destination.
4. Passenger selects travel date.
5. Passenger selects Search.
6. System validates the search criteria.
7. System searches available schedules.
8. System displays matching buses.

### Alternative Flow

If no buses match the search:

1. System returns no results.
2. System displays an appropriate message.
3. Passenger may modify the search criteria.

### Postconditions

Matching schedules are displayed to the passenger.

---

# 9. UC-006 — View Bus Schedule

**Actor:** Passenger
**Priority:** MUST

### Description

Allows a passenger to view detailed information about a selected bus schedule.

### Preconditions

* A valid schedule exists.
* Passenger has performed a bus search.

### Main Flow

1. Passenger selects a bus from the search results.
2. System retrieves schedule information.
3. System displays:

   * Bus name
   * Bus number
   * Bus type
   * Source
   * Destination
   * Travel date
   * Departure time
   * Arrival time
   * Fare
   * Available seats

### Postconditions

Passenger can review the schedule and proceed to seat selection.

---

# 10. UC-007 — View Seat Availability

**Actor:** Passenger
**Priority:** MUST

### Description

Displays the seat layout and current availability for a selected schedule.

### Preconditions

* Passenger has selected a valid schedule.
* The bus has defined seats.

### Main Flow

1. Passenger opens the seat selection screen.
2. System identifies the bus associated with the schedule.
3. System retrieves the bus's physical seats.
4. System checks bookings associated with the selected schedule.
5. System identifies available and booked seats.
6. System displays the seat layout.

### Postconditions

The passenger can clearly identify available, selected, and booked seats.

---

# 11. UC-008 — Select Seat

**Actor:** Passenger
**Priority:** MUST

### Description

Allows a passenger to select an available seat for a selected schedule.

### Preconditions

* Passenger has selected a valid schedule.
* Seat layout is displayed.
* The selected seat is available.

### Main Flow

1. Passenger selects an available seat.
2. System verifies current availability.
3. System marks the seat as selected.
4. System updates the booking summary.
5. System displays the selected seat and fare.

### Alternative Flow

If the seat has already been booked:

1. System detects that the seat is unavailable.
2. System prevents selection.
3. System displays an appropriate message.
4. Passenger selects another seat.

### Postconditions

The selected seat is temporarily selected for the current booking process.

Final reservation occurs only after successful booking confirmation.

---

# 12. UC-009 — Enter Passenger Details

**Actor:** Passenger
**Priority:** MUST

### Description

Allows the passenger to provide information required for the reservation.

### Preconditions

* A valid bus schedule has been selected.
* At least one seat has been selected.

### Main Flow

1. Passenger opens the passenger details screen.
2. Passenger enters:

   * Passenger name
   * Age
   * Gender
   * Required contact information
3. System validates the information.
4. System displays the booking summary.
5. Passenger proceeds to payment.

### Alternative Flow

If information is incomplete or invalid:

1. System displays validation errors.
2. Passenger corrects the information.
3. System allows the passenger to continue after successful validation.

### Postconditions

Valid passenger information is available for booking creation.

---

# 13. UC-010 — Make Simulated Payment

**Actor:** Passenger
**Priority:** MUST

### Description

Allows a passenger to complete the simulated payment process for a reservation.

### Preconditions

* Passenger details are valid.
* A valid seat and schedule are selected.
* Booking amount has been calculated.

### Main Flow

1. Passenger opens the payment screen.
2. System displays the total amount.
3. Passenger selects a payment method.
4. Passenger confirms payment.
5. System performs the simulated payment process.
6. System records the payment.
7. System marks the payment as successful.
8. System allows booking confirmation.

### Supported Payment Methods

* UPI
* Card
* Net Banking
* Cash

### Alternative Flow

If simulated payment fails:

1. System marks the payment as failed.
2. Booking is not confirmed.
3. System displays an error message.
4. Passenger may retry.

### Postconditions

A successful payment record exists and the booking can proceed to confirmation.

---

# 14. UC-011 — Create Booking

**Actor:** Passenger
**Priority:** MUST

### Description

Creates a reservation for a selected seat and schedule.

### Preconditions

* Passenger is authenticated.
* Schedule exists and is available.
* Seat exists.
* Seat belongs to the selected bus.
* Seat is available for the selected schedule.
* Passenger information is valid.
* Required payment has succeeded.

### Main Flow

1. Passenger reviews booking details.
2. System performs final seat availability verification.
3. System creates the booking.
4. System generates a unique booking reference.
5. System stores the booking information.
6. System associates the booking with the selected user, schedule, and seat.
7. System confirms the booking.
8. System proceeds to ticket generation.

### Alternative Flow

If the seat has been booked by another transaction before final confirmation:

1. System detects the conflict.
2. Booking is rejected.
3. Payment/booking handling is performed according to the configured flow.
4. System informs the passenger.
5. Passenger may select another seat.

### Postconditions

A confirmed booking is stored in the database.

---

# 15. UC-012 — Generate Ticket

**Actor:** System / Passenger
**Priority:** MUST

### Description

Generates a digital ticket for a confirmed booking.

### Preconditions

* Booking exists.
* Booking status is `CONFIRMED`.

### Main Flow

1. System receives a confirmed booking.
2. System generates a unique ticket number.
3. System creates a ticket record.
4. System associates the ticket with the booking.
5. System displays the ticket.

### Ticket Information

The ticket shall contain:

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

### Postconditions

A valid ticket is associated with the confirmed booking.

---

# 16. UC-013 — View Booking History

**Actor:** Passenger
**Priority:** MUST

### Description

Allows a passenger to view their current and previous bookings.

### Preconditions

* Passenger is authenticated.

### Main Flow

1. Passenger opens My Bookings.
2. System retrieves bookings associated with the passenger.
3. System displays booking information.
4. Passenger can select a booking to view details.

### Postconditions

Passenger can view their booking history.

---

# 17. UC-014 — View Ticket

**Actor:** Passenger
**Priority:** MUST

### Description

Allows a passenger to view the ticket associated with a booking.

### Preconditions

* Passenger is authenticated.
* The booking belongs to the passenger.
* A ticket exists for the booking.

### Main Flow

1. Passenger opens My Bookings.
2. Passenger selects a confirmed booking.
3. Passenger selects View Ticket.
4. System retrieves the associated ticket.
5. System displays the ticket.

### Postconditions

The passenger can view their ticket information.

---

# 18. UC-015 — Cancel Booking

**Actor:** Passenger
**Priority:** MUST

### Description

Allows a passenger to cancel an eligible booking.

### Preconditions

* Passenger is authenticated.
* Booking exists.
* Booking belongs to the passenger.
* Booking is eligible for cancellation.
* Booking is not already cancelled.

### Main Flow

1. Passenger opens My Bookings.
2. Passenger selects an eligible booking.
3. Passenger selects Cancel Booking.
4. System displays a confirmation dialog.
5. Passenger confirms cancellation.
6. System updates the booking status to `CANCELLED`.
7. System updates the associated ticket status to `CANCELLED`.
8. System releases the seat for the selected schedule.
9. System updates the payment status where applicable.
10. System displays a successful cancellation message.

### Alternative Flow

If the booking cannot be cancelled:

1. System prevents cancellation.
2. System displays the reason.
3. Booking remains unchanged.

### Postconditions

The booking is cancelled and the seat becomes available for that schedule.

---

# 19. UC-016 — View Admin Dashboard

**Actor:** Administrator
**Priority:** MUST

### Description

Provides administrators with an overview of system information.

### Preconditions

* Administrator is authenticated.

### Main Flow

1. Administrator logs in.
2. System identifies the administrator role.
3. System opens the Admin Dashboard.
4. System retrieves basic statistics.
5. System displays dashboard information.

### Dashboard Information

The dashboard may display:

* Total users.
* Total buses.
* Total routes.
* Total schedules.
* Total bookings.
* Recent bookings.

### Postconditions

Administrator can access administrative functions.

---

# 20. UC-017 — Manage Buses

**Actor:** Administrator
**Priority:** MUST

### Description

Allows the administrator to manage bus information.

### Preconditions

* Administrator is authenticated.
* Administrator has access to bus management.

### Main Flow

1. Administrator opens Manage Buses.
2. System displays existing buses.
3. Administrator can add a bus.
4. Administrator enters bus information.
5. System validates the information.
6. System stores the bus.
7. Administrator can update existing bus information.
8. Administrator can deactivate a bus.
9. System updates the database.

### Bus Information

* Bus number
* Bus name
* Bus type
* Total seats
* Status

### Postconditions

Bus information is updated in the database.

---

# 21. UC-018 — Manage Routes

**Actor:** Administrator
**Priority:** MUST

### Description

Allows the administrator to manage routes.

### Preconditions

* Administrator is authenticated.

### Main Flow

1. Administrator opens Manage Routes.
2. System displays existing routes.
3. Administrator can add a route.
4. Administrator enters source and destination.
5. Administrator enters distance and estimated duration.
6. System validates the information.
7. System stores the route.
8. Administrator can update or deactivate an existing route.

### Postconditions

Route information is stored or updated in the database.

---

# 22. UC-019 — Manage Schedules

**Actor:** Administrator
**Priority:** MUST

### Description

Allows the administrator to create and manage bus schedules.

### Preconditions

* Administrator is authenticated.
* At least one active bus exists.
* At least one valid route exists.

### Main Flow

1. Administrator opens Manage Schedules.
2. Administrator selects a bus.
3. Administrator selects a route.
4. Administrator selects a travel date.
5. Administrator enters departure time.
6. Administrator enters arrival time.
7. Administrator enters fare.
8. System validates the schedule.
9. System creates the schedule.
10. Administrator can update the schedule where permitted.
11. Administrator can cancel the schedule.

### Postconditions

The schedule is stored or updated in the database.

---

# 23. UC-020 — View All Bookings

**Actor:** Administrator
**Priority:** MUST

### Description

Allows administrators to view passenger bookings.

### Preconditions

* Administrator is authenticated.

### Main Flow

1. Administrator opens Manage Bookings.
2. System retrieves booking records.
3. System displays booking information.
4. Administrator can view booking details.
5. Administrator can cancel eligible bookings when required.

### Displayed Information

* Booking reference
* Passenger
* Bus
* Route
* Travel date
* Seat
* Amount
* Booking status

### Postconditions

Administrator can review reservation information.

---

# 24. UC-021 — Manage Users

**Actor:** Administrator
**Priority:** MUST

### Description

Allows administrators to view and manage registered users.

### Preconditions

* Administrator is authenticated.

### Main Flow

1. Administrator opens Manage Users.
2. System retrieves registered users.
3. System displays user information.
4. Administrator can view user details.
5. Administrator can manage user status where required.

### User Information

* User ID
* Name
* Email
* Phone
* Role
* Account creation date
* Status where applicable

### Postconditions

Administrator can manage permitted user information.

---

# 25. UC-022 — Cancel Schedule

**Actor:** Administrator
**Priority:** MUST

### Description

Allows an administrator to cancel a scheduled bus journey.

### Preconditions

* Administrator is authenticated.
* Schedule exists.
* Schedule has not already been completed or cancelled.

### Main Flow

1. Administrator opens Manage Schedules.
2. Administrator selects a schedule.
3. Administrator selects Cancel Schedule.
4. System displays a confirmation dialog.
5. Administrator confirms cancellation.
6. System changes the schedule status to `CANCELLED`.
7. System identifies affected bookings.
8. System handles affected bookings according to cancellation rules.
9. System displays a confirmation message.

### Alternative Flow

If the schedule cannot be cancelled:

1. System prevents the operation.
2. System displays an appropriate message.

### Postconditions

The schedule is marked as cancelled and cannot receive new bookings.

---

# 26. Main Passenger Use Case Flow

The complete passenger reservation workflow is:

```text id="by0x6d"
Passenger
    │
    ▼
Register Account
    │
    ▼
Login
    │
    ▼
Search Bus
    │
    ▼
View Schedule
    │
    ▼
View Seat Availability
    │
    ▼
Select Seat
    │
    ▼
Enter Passenger Details
    │
    ▼
Make Simulated Payment
    │
    ▼
Create Booking
    │
    ▼
Generate Ticket
    │
    ▼
View Ticket
    │
    ▼
View Booking History
    │
    ▼
Cancel Booking (if eligible)
```

---

# 27. Main Administrator Use Case Flow

The administrator workflow is:

```text id="ftv21v"
Administrator
      │
      ▼
    Login
      │
      ▼
Admin Dashboard
      │
      ├───────────────┐
      ▼               ▼
Manage Buses     Manage Routes
      │               │
      └───────┬───────┘
              ▼
       Manage Schedules
              │
              ▼
       View Bookings
              │
              ▼
        Manage Users
```

---

# 28. Use Case Dependencies

| Use Case                | Depends On                        |
| ----------------------- | --------------------------------- |
| Register Account        | User Database                     |
| Login                   | User Account                      |
| Search Bus              | Routes + Schedules                |
| View Schedule           | Schedule                          |
| View Seat Availability  | Bus + Seats + Schedule + Bookings |
| Select Seat             | Seat Availability                 |
| Enter Passenger Details | Selected Seat + Schedule          |
| Make Payment            | Booking Amount                    |
| Create Booking          | User + Schedule + Seat + Payment  |
| Generate Ticket         | Confirmed Booking                 |
| View Ticket             | Existing Ticket                   |
| View Booking History    | Authenticated Passenger           |
| Cancel Booking          | Existing Eligible Booking         |
| Manage Schedules        | Existing Bus + Route              |
| View All Bookings       | Existing Bookings                 |
| Manage Users            | User Database                     |

---

# 29. General Use Case Rules

The following rules apply to all use cases:

1. Users must be authenticated before accessing protected functionality.
2. Users must have the appropriate role for restricted operations.
3. All required input must be validated before processing.
4. Database operations must maintain referential integrity.
5. Business rules must be enforced before modifying reservation data.
6. Duplicate seat reservations must not be permitted for the same schedule.
7. Passengers must only access their own booking information.
8. Administrators may access system-level management functions.
9. Errors must be handled gracefully and communicated to the user.
10. Critical operations such as booking and cancellation must maintain consistent booking and seat data.
