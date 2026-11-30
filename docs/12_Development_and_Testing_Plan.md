# Development and Testing Plan

## 1. Introduction

This document defines the development methodology, implementation sequence, testing strategy, debugging process, and delivery plan for the **Bus Reservation System**.

The project is being developed by a **solo developer** with a strict **20-hour development constraint**.

The primary implementation language is **Java**, with:

```text
JavaFX → User Interface
Java → Application Logic
JDBC → Database Connectivity
MySQL → Database
JavaFX CSS → UI Styling
```

The development process must prioritize the **Minimum Viable Product (MVP)** and avoid unnecessary features that could delay completion.

---

# 2. Development Objectives

The development process must produce a working system capable of:

1. User registration.
2. User login.
3. Passenger and administrator role separation.
4. Bus management.
5. Route management.
6. Schedule management.
7. Bus search.
8. Seat selection.
9. Passenger information collection.
10. Simulated payment.
11. Booking creation.
12. Ticket generation.
13. Booking history.
14. Booking cancellation.
15. Basic user management.
16. Proper database persistence.
17. Basic validation and error handling.

---

# 3. Development Methodology

The project will follow a **small iterative development approach**.

Instead of developing every screen first and connecting it later, functionality will be developed in complete vertical slices.

Example:

```text
Database
   ↓
Model
   ↓
DAO
   ↓
Service
   ↓
Controller
   ↓
JavaFX UI
   ↓
Test
```

This approach reduces the risk of discovering integration problems near the end of the project.

---

# 4. Development Principles

The following principles must be followed:

1. Implement the simplest working solution first.
2. Complete core functionality before optional features.
3. Test each major module immediately after implementation.
4. Avoid premature optimization.
5. Avoid unnecessary abstractions.
6. Keep classes focused on a single responsibility.
7. Keep SQL inside DAO classes.
8. Keep business logic inside service classes.
9. Keep JavaFX event handling inside controllers.
10. Keep UI styling centralized.
11. Use `PreparedStatement` for database queries.
12. Never store plain-text passwords.
13. Never hard-code sensitive database credentials in source code.
14. Commit working code frequently if version control is used.
15. Do not add new features without checking the 20-hour time limit.

---

# 5. Development Phases

The project will be developed in the following phases:

```text
Phase 1  → Project Setup
Phase 2  → Database Setup
Phase 3  → Models and Enums
Phase 4  → DAO Layer
Phase 5  → Service Layer
Phase 6  → Authentication
Phase 7  → Passenger Booking Flow
Phase 8  → Admin Module
Phase 9  → UI Refinement
Phase 10 → Testing
Phase 11 → Bug Fixing
Phase 12 → Final Validation
```

---

# 6. Phase 1 — Project Setup

## Objectives

Create the basic Java project structure.

## Tasks

```text
Create Java project
Configure JDK
Configure JavaFX
Configure MySQL JDBC driver
Create package structure
Create resources structure
Configure application entry point
Configure CSS
Configure database configuration
```

## Expected Structure

```text
src/
├── main/
│   ├── java/
│   │   └── com/busreservation/
│   └── resources/
│       ├── css/
│       └── fxml/
│
└── test/
    └── java/
```

## Completion Criteria

The application should successfully launch a basic JavaFX window.

---

# 7. Phase 2 — Database Setup

## Objectives

Create the MySQL database and tables.

## Tasks

```text
Create database
Create users table
Create buses table
Create routes table
Create schedules table
Create seats table
Create bookings table
Create payments table
Create tickets table
Create foreign keys
Create indexes
Create constraints
Insert test/admin data
```

## Required Database Script

The project should contain:

```text
database/
├── schema.sql
├── seed.sql
└── README.md
```

## Completion Criteria

The database must:

* Start successfully.
* Create all required tables.
* Maintain foreign key relationships.
* Accept test data.
* Allow JDBC connectivity.

---

# 8. Phase 3 — Models and Enums

## Objectives

Implement Java classes representing database entities.

## Models

```text
User
Bus
Route
Schedule
Seat
Booking
Payment
Ticket
```

## Enums

```text
UserRole
UserStatus
BusType
BusStatus
RouteStatus
ScheduleStatus
SeatType
BookingStatus
PaymentMethod
PaymentStatus
TicketStatus
```

## Completion Criteria

All models should:

* Compile successfully.
* Contain appropriate fields.
* Have constructors where needed.
* Have getters and setters.
* Use appropriate Java data types.

Recommended types:

```text
ID        → Long
Money     → BigDecimal
Date      → LocalDate
Time      → LocalTime
Timestamp → LocalDateTime
```

---

# 9. Phase 4 — DAO Layer

## Objectives

Implement database access functionality.

## DAOs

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

## Tasks

Each DAO should implement required CRUD and query operations.

Example:

```text
create()
findById()
findAll()
update()
```

Additional queries should be added where required.

## Testing

Each DAO should be tested against the real development database.

Example:

```text
Create User
 ↓
Retrieve User
 ↓
Update User
 ↓
Retrieve Updated User
```

## Completion Criteria

All critical database operations should work independently of the UI.

---

# 10. Phase 5 — Service Layer

## Objectives

Implement business logic.

## Services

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

## Responsibilities

Services must:

* Validate business rules.
* Coordinate DAOs.
* Manage transactions where necessary.
* Handle business exceptions.
* Enforce authorization.
* Prevent invalid operations.

---

# 11. Authentication Development

Authentication should be implemented before the main reservation workflow.

## Flow

```text
Register
   ↓
Validate
   ↓
Hash Password
   ↓
Save User
```

Login:

```text
Email + Password
       ↓
Find User
       ↓
Verify Password
       ↓
Check Status
       ↓
Create Session
       ↓
Navigate Based on Role
```

## Tests

```text
Valid registration
Duplicate email
Invalid email
Weak password
Password mismatch
Valid login
Invalid password
Unknown email
Inactive account
Passenger login
Admin login
Logout
```

---

# 12. Phase 6 — Passenger Booking Flow

This is the highest-priority feature of the project.

## Development Order

```text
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
Booking
   ↓
Ticket
```

Each stage must be connected before moving to the next stage.

---

# 13. Bus Search Development

## Requirements

The passenger must be able to search using:

```text
Source
Destination
Travel Date
```

## Tests

```text
Valid search
No matching buses
Invalid source
Invalid destination
Source = destination
Past travel date
Empty fields
```

---

# 14. Seat Selection Development

## Requirements

The system must:

1. Display seats belonging to the selected bus.
2. Display booked seats.
3. Allow selection of available seats.
4. Prevent selection of booked seats.
5. Display the selected seat.
6. Display the fare.
7. Recheck seat availability before booking.

## Critical Test

Simulate:

```text
Passenger A selects Seat A1
        ↓
Passenger B selects Seat A1
        ↓
Passenger A confirms booking
        ↓
Passenger B attempts confirmation
```

Expected:

```text
Passenger A → SUCCESS
Passenger B → SEAT UNAVAILABLE
```

The application must never create two confirmed bookings for the same schedule and seat.

---

# 15. Passenger Details Development

Required information:

```text
Passenger Name
Age
Gender
```

## Tests

```text
Valid passenger data
Empty name
Invalid age
Negative age
Missing gender
Very long name
```

---

# 16. Payment Development

The project uses simulated payments.

## Supported Methods

```text
UPI
CARD
NET_BANKING
CASH
```

## Flow

```text
Select Method
     ↓
Process Simulated Payment
     ↓
SUCCESS / FAILED
```

## Important Rule

A failed payment must not produce:

```text
CONFIRMED Booking
VALID Ticket
```

## Tests

```text
Successful payment
Failed payment
Invalid payment method
Invalid amount
Retry payment
```

---

# 17. Booking Development

## Booking Flow

```text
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
Process Payment
      ↓
Create Booking
      ↓
Generate Ticket
```

## Tests

```text
Valid booking
Duplicate seat booking
Cancelled schedule
Completed schedule
Inactive bus
Invalid passenger
Payment failure
Database failure
```

---

# 18. Ticket Development

## Requirements

A ticket should only be generated after a successful booking.

## Ticket Contains

```text
Ticket Number
Booking Reference
Passenger
Bus
Route
Date
Departure
Arrival
Seat
Fare
Status
```

## Tests

```text
Ticket for confirmed booking
Ticket for cancelled booking
Duplicate ticket generation
Invalid booking ID
Ticket lookup
```

---

# 19. Booking Cancellation Development

## Passenger Cancellation

A passenger should only be able to cancel their own eligible booking.

## Flow

```text
Select Booking
      ↓
Check Ownership
      ↓
Check Cancellation Eligibility
      ↓
Confirm Cancellation
      ↓
Update Booking Status
      ↓
Update Ticket Status
      ↓
Release Seat Logically
```

## Tests

```text
Cancel valid booking
Cancel another user's booking
Cancel already cancelled booking
Cancel completed journey
Cancel invalid booking
```

---

# 20. Phase 7 — Admin Module

The administrator module will be implemented after the core passenger booking flow works.

## Admin Features

```text
Dashboard
Bus Management
Route Management
Schedule Management
Booking Management
User Management
```

---

# 21. Bus Management Testing

Test:

```text
Add bus
Edit bus
Deactivate bus
Duplicate bus number
Invalid seat count
Invalid bus type
Inactive bus assignment
```

Expected behavior must match the database and business rules.

---

# 22. Route Management Testing

Test:

```text
Create route
Edit route
Deactivate route
Duplicate route
Same source/destination
Invalid distance
Invalid duration
```

---

# 23. Schedule Management Testing

Test:

```text
Create schedule
Edit schedule
Cancel schedule
Invalid bus
Invalid route
Inactive bus
Inactive route
Invalid fare
Invalid date
Invalid time
```

---

# 24. Booking Management Testing

Administrator must be able to:

```text
View bookings
Search bookings
View booking details
Perform permitted cancellation operations
```

Test that administrator access does not expose unauthorized functionality to passengers.

---

# 25. User Management Testing

Test:

```text
View users
View user details
Change user status
Prevent invalid status changes
```

Administrative role changes are optional for the MVP.

---

# 26. Phase 8 — UI Refinement

After the core functionality is operational, improve:

```text
Spacing
Typography
Button styling
Cards
Tables
Seat layout
Error messages
Success messages
Empty states
Dialogs
Navigation
CSS consistency
```

UI refinement must not take priority over fixing functional defects.

---

# 27. Testing Strategy

Testing will be performed at multiple levels:

```text
Unit Testing
Integration Testing
Database Testing
UI Testing
Workflow Testing
Validation Testing
Security Testing
Regression Testing
Final Acceptance Testing
```

---

# 28. Unit Testing

Unit tests should focus on business logic that can be tested independently.

High-priority unit tests:

```text
ValidationUtil
PasswordUtil
IdGenerator
BookingService
SeatService
PaymentService
```

Example:

```text
isValidEmail()
isValidPhone()
isValidAge()
isSeatAvailable()
```

---

# 29. DAO Integration Testing

DAO tests should verify real database interaction.

Example:

```text
UserDAO.createUser()
UserDAO.getUserByEmail()
BusDAO.createBus()
RouteDAO.createRoute()
ScheduleDAO.createSchedule()
SeatDAO.getAvailableSeats()
BookingDAO.createBooking()
PaymentDAO.createPayment()
TicketDAO.createTicket()
```

---

# 30. Database Testing

Database tests must verify:

### Primary Keys

Every record receives a unique ID.

### Foreign Keys

Invalid references are rejected.

### Unique Constraints

Examples:

```text
users.email
buses.bus_number
bookings.booking_reference
payments.payment_reference
tickets.ticket_number
```

must remain unique.

---

# 31. Business Rule Testing

The following business rules are critical.

## Rule 1 — Duplicate Email

```text
Two users cannot use the same email.
```

## Rule 2 — Duplicate Bus Number

```text
Two buses cannot use the same bus number.
```

## Rule 3 — Seat Ownership

```text
A seat must belong to the schedule's bus.
```

## Rule 4 — Duplicate Seat Booking

```text
A seat cannot be confirmed twice for the same schedule.
```

## Rule 5 — Cancelled Schedule

```text
Cancelled schedules cannot receive new bookings.
```

## Rule 6 — Completed Schedule

```text
Completed schedules cannot receive new bookings.
```

## Rule 7 — Ticket Generation

```text
Only confirmed bookings can generate valid tickets.
```

## Rule 8 — Passenger Ownership

```text
Passengers can only view/cancel their own bookings.
```

## Rule 9 — Admin Authorization

```text
Only administrators can access administrative operations.
```

---

# 32. UI Testing

Each major screen should be manually tested.

## Authentication

```text
Login
Register
Logout
```

## Passenger

```text
Dashboard
Search
Search Results
Seat Selection
Passenger Details
Payment
Confirmation
Ticket
Bookings
Profile
```

## Admin

```text
Dashboard
Buses
Routes
Schedules
Bookings
Users
```

---

# 33. UI Validation Testing

Check:

```text
Empty fields
Invalid fields
Long text
Invalid dates
Invalid numbers
Invalid selections
Duplicate records
Unauthorized actions
```

The UI must display understandable messages.

---

# 34. Navigation Testing

Verify:

```text
Login → Dashboard
Dashboard → Search
Search → Results
Results → Seat Selection
Seat Selection → Passenger Details
Passenger Details → Payment
Payment → Confirmation
Confirmation → Ticket
```

Also verify:

```text
Back
Logout
Sidebar navigation
Dashboard navigation
```

---

# 35. Role-Based Access Testing

## Passenger Attempting Admin Access

Expected:

```text
Access Denied
```

or the administrative screen should not be available.

## Admin

Expected:

```text
Full administrative access
```

within the defined scope.

---

# 36. Security Testing

The MVP must test:

```text
Password hashing
Prepared statements
Unauthorized access
Session handling
Passenger booking ownership
Admin authorization
Input validation
```

The application must not expose:

```text
Database password
Plain-text passwords
SQL queries
Stack traces
Internal exception details
```

to normal users.

---

# 37. Error Handling Testing

Test failures such as:

```text
Database unavailable
Invalid login
Invalid booking
Seat already booked
Payment failure
Missing schedule
Missing bus
Missing route
Invalid user
```

Expected behavior:

```text
Catch error
Log technical details if appropriate
Show user-friendly message
Keep application stable
```

---

# 38. Transaction Testing

The booking workflow should be tested as a transaction.

## Successful Case

```text
Payment SUCCESS
      ↓
Booking CREATED
      ↓
Ticket CREATED
```

## Failure Case

```text
Payment FAILED
      ↓
Booking NOT CONFIRMED
      ↓
Ticket NOT CREATED
```

Database errors must not leave partially completed booking data.

---

# 39. Regression Testing

Whenever a major feature is changed, the core booking flow must be retested.

Minimum regression flow:

```text
Login
 ↓
Search
 ↓
Select Bus
 ↓
Select Seat
 ↓
Passenger Details
 ↓
Payment
 ↓
Booking
 ↓
Ticket
```

---

# 40. End-to-End Test Case

## Test ID

```text
E2E-001
```

## Description

Complete passenger reservation.

## Steps

```text
1. Login as passenger.
2. Search for a route.
3. Select a valid schedule.
4. Select an available seat.
5. Enter passenger information.
6. Select payment method.
7. Complete simulated payment.
8. Confirm booking.
9. Open generated ticket.
10. Open booking history.
```

## Expected Result

```text
Booking is CONFIRMED.
Payment is SUCCESS.
Ticket is generated.
Selected seat is no longer available for that schedule.
Booking appears in booking history.
```

---

# 41. Admin End-to-End Test Case

## Test ID

```text
E2E-002
```

## Description

Administrator creates the data required for a passenger reservation.

## Steps

```text
1. Login as administrator.
2. Create a bus.
3. Create seats for the bus.
4. Create a route.
5. Create a schedule.
6. Verify schedule.
7. Logout.
8. Login as passenger.
9. Search the route.
10. Verify the schedule appears.
```

## Expected Result

The passenger should be able to find the schedule created by the administrator.

---

# 42. Critical Reservation Test

## Test ID

```text
E2E-003
```

## Description

Prevent duplicate seat booking.

## Steps

```text
1. Passenger A selects Seat A1.
2. Passenger B selects Seat A1.
3. Passenger A completes booking.
4. Passenger B attempts to complete booking.
```

## Expected Result

```text
Passenger A → Booking Confirmed
Passenger B → Seat Unavailable
```

Only one confirmed booking must exist.

---

# 43. Cancellation Test

## Test ID

```text
E2E-004
```

## Steps

```text
1. Passenger creates a confirmed booking.
2. Open My Bookings.
3. Select the booking.
4. Click Cancel.
5. Confirm cancellation.
6. Check booking status.
7. Check ticket status.
8. Check seat availability.
```

## Expected Result

```text
Booking → CANCELLED
Ticket → CANCELLED
Seat → Available for the schedule
```

---

# 44. Test Data

Development should use predictable test data.

Example:

## Admin

```text
Name: System Administrator
Email: admin@busreservation.local
Role: ADMIN
Status: ACTIVE
```

## Passenger

```text
Name: Test Passenger
Email: passenger@busreservation.local
Role: PASSENGER
Status: ACTIVE
```

Passwords must not be hard-coded into production code.

Development seed credentials should only be used for local testing.

---

# 45. Sample Bus Data

```text
Bus Number: UP32AB1234
Bus Name: Express Travels
Type: AC
Seats: 40
Status: ACTIVE
```

---

# 46. Sample Route Data

```text
Source: Delhi
Destination: Lucknow
Distance: 550 km
Duration: 360 minutes
Status: ACTIVE
```

---

# 47. Sample Schedule Data

```text
Bus: UP32AB1234
Route: Delhi → Lucknow
Travel Date: Test Future Date
Departure: 08:00
Arrival: 14:00
Fare: 650
Status: SCHEDULED
```

The actual test date should be generated or updated when seeding the local database so that the schedule remains usable during development.

---

# 48. Test Case Format

Each important test should follow this format:

```text
Test ID:
Test Name:
Module:
Preconditions:
Test Data:
Steps:
Expected Result:
Actual Result:
Status:
```

Example:

```text
Test ID: TC-AUTH-001
Test Name: Valid Passenger Login
Module: Authentication

Preconditions:
Passenger account exists and is active.

Test Data:
Email: passenger@busreservation.local

Steps:
1. Open login screen.
2. Enter valid email.
3. Enter valid password.
4. Click Login.

Expected Result:
Passenger dashboard opens.

Actual Result:
To be recorded during testing.

Status:
PASS / FAIL
```

---

# 49. Bug Classification

Bugs should be classified according to severity.

## Critical

Application cannot operate.

Examples:

```text
Application does not start.
Database cannot connect.
Booking creates duplicate confirmed seats.
```

## High

Major feature is unusable.

Examples:

```text
Login fails for valid users.
Booking cannot be completed.
Ticket cannot be generated.
```

## Medium

Feature works incorrectly but has a workaround.

Examples:

```text
Search filter issue.
Incorrect dashboard count.
```

## Low

Minor UI or cosmetic issue.

Examples:

```text
Spacing issue.
Font alignment.
Minor styling problem.
```

---

# 50. Bug Fixing Priority

The fixing order is:

```text
Critical
   ↓
High
   ↓
Medium
   ↓
Low
```

A cosmetic issue must not be prioritized over a booking or database defect.

---

# 51. Debugging Process

When a problem occurs:

```text
1. Reproduce the problem.
2. Identify the affected layer.
3. Check logs/error message.
4. Verify database state.
5. Check service logic.
6. Check DAO query.
7. Check controller interaction.
8. Fix the root cause.
9. Re-run the failing test.
10. Run regression tests.
```

---

# 52. Logging

The application should maintain useful technical logs during development.

Logs may include:

```text
Database connection errors
Authentication failures
Booking errors
Payment errors
Unexpected exceptions
```

Logs must not contain:

```text
Passwords
Database credentials
Sensitive personal information unnecessarily
```

---

# 53. Database Backup During Development

Before major database structure changes:

```text
Export database
Save schema
Save seed data
```

Recommended files:

```text
database/
├── schema.sql
├── seed.sql
└── backup/
```

Backups are optional for the final repository but recommended during development.

---

# 54. Git/Version Control Strategy

If Git is used, commits should be small and meaningful.

Recommended commit examples:

```text
Initial JavaFX project setup
Add database schema
Add model classes
Add DAO layer
Add authentication
Add bus search
Add seat selection
Add booking flow
Add ticket generation
Add admin module
Fix booking validation
Finalize UI
```

Avoid large commits containing unrelated changes.

---

# 55. Development Checkpoints

The project should use the following checkpoints.

## Checkpoint 1

```text
JavaFX application launches.
```

## Checkpoint 2

```text
Database connects successfully.
```

## Checkpoint 3

```text
Authentication works.
```

## Checkpoint 4

```text
Admin can create bus, route, and schedule.
```

## Checkpoint 5

```text
Passenger can search schedules.
```

## Checkpoint 6

```text
Passenger can select a seat.
```

## Checkpoint 7

```text
Passenger can complete simulated payment.
```

## Checkpoint 8

```text
Booking and ticket are created.
```

## Checkpoint 9

```text
Booking cancellation works.
```

## Checkpoint 10

```text
Complete end-to-end system works.
```

---

# 56. 20-Hour Development Schedule

The following is the recommended time allocation.

| Phase                         | Estimated Time |
| ----------------------------- | -------------: |
| Project Setup                 |         1 hour |
| Database Setup                |      1.5 hours |
| Models + Enums                |         1 hour |
| DAO Layer                     |      2.5 hours |
| Service Layer                 |      2.5 hours |
| Authentication                |         1 hour |
| Passenger Booking Flow        |        4 hours |
| Admin Module                  |        2 hours |
| UI Refinement                 |         1 hour |
| Testing                       |        2 hours |
| Bug Fixing + Final Validation |      1.5 hours |
| **Total**                     |   **20 hours** |

This schedule is a target rather than a rigid requirement.

If a phase takes longer than expected, optional features must be reduced before reducing the time allocated to core booking functionality.

---

# 57. Feature Freeze Rule

Once the project reaches approximately **16 hours of development**, new features should be frozen.

The remaining time should focus on:

```text
Testing
Bug fixing
Database validation
UI consistency
Booking reliability
Final cleanup
```

No major new feature should be introduced during the final development phase unless it is necessary for the core MVP.

---

# 58. MVP Definition

The MVP is considered complete when all of the following work:

```text
✓ JavaFX application launches
✓ Database connection works
✓ Passenger registration works
✓ Passenger login works
✓ Admin login works
✓ Role-based navigation works
✓ Admin can create buses
✓ Admin can create routes
✓ Admin can create schedules
✓ Passenger can search buses
✓ Passenger can view schedules
✓ Passenger can select seats
✓ Booked seats cannot be selected
✓ Passenger details can be entered
✓ Simulated payment works
✓ Booking is created
✓ Ticket is generated
✓ Booking history works
✓ Booking cancellation works
✓ Admin can view bookings
✓ Admin can manage users
✓ Core validation works
✓ Critical errors are handled
```

---

# 59. Final Acceptance Testing

Before declaring the project complete, perform a full manual test from a clean state.

## Passenger

```text
Register
Login
Search Bus
Select Schedule
Select Seat
Enter Passenger Details
Payment
Booking
Ticket
Booking History
Cancellation
Logout
```

## Administrator

```text
Login
Dashboard
Create Bus
Create Route
Create Schedule
View Bookings
Manage Users
Logout
```

## Database

Verify:

```text
Users
Buses
Routes
Schedules
Seats
Bookings
Payments
Tickets
```

contain consistent data.

---

# 60. Final Quality Checklist

## Functionality

```text
[ ] Application starts
[ ] Database connects
[ ] Registration works
[ ] Login works
[ ] Logout works
[ ] Passenger workflow works
[ ] Admin workflow works
[ ] Seat selection works
[ ] Duplicate booking is prevented
[ ] Payment works
[ ] Ticket generation works
[ ] Cancellation works
```

## Database

```text
[ ] Tables created
[ ] Primary keys work
[ ] Foreign keys work
[ ] Unique constraints work
[ ] Indexes exist where required
[ ] Data remains consistent
```

## Security

```text
[ ] Passwords are hashed
[ ] PreparedStatements are used
[ ] Admin access is protected
[ ] Passenger ownership is checked
[ ] Credentials are not exposed
```

## UI

```text
[ ] Screens are consistent
[ ] Buttons work
[ ] Forms validate input
[ ] Errors are understandable
[ ] Empty states exist
[ ] Confirmation dialogs work
[ ] Navigation works
[ ] Seat states are clear
```

## Code

```text
[ ] No SQL in controllers
[ ] Business logic is in services
[ ] Database logic is in DAOs
[ ] Classes have clear responsibilities
[ ] No unnecessary duplicate code
[ ] No unnecessary features
```

---

# 61. Final Development Rule

The project must follow this priority order:

```text
1. Core Functionality
       ↓
2. Database Reliability
       ↓
3. Booking Correctness
       ↓
4. Security and Validation
       ↓
5. UI Usability
       ↓
6. Visual Polish
       ↓
7. Optional Features
```

The primary goal is **not** to build the largest possible system.

The primary goal is to build a **complete, reliable, Java-based Bus Reservation System MVP within 20 hours**.

If time becomes limited, optional features must be removed before compromising the core reservation workflow.
