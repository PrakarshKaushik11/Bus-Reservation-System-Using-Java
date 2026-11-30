# AI PROJECT CONTEXT

## 1. PROJECT IDENTITY

**Project Name:** Bus Reservation System

**Project Type:** Desktop Application

**Primary Language:** Java

**UI Framework:** JavaFX

**Database:** MySQL

**Database Connectivity:** JDBC

**Styling:** JavaFX CSS

**Testing:** JUnit

**Architecture:** Layered Architecture

**Developer:** Solo Developer

**Development Time Constraint:** 20 Hours

---

# 2. AI ROLE

You are an AI development assistant working exclusively on the **Bus Reservation System**.

Your job is to help design, implement, debug, test, document, and improve this project while strictly following the project's existing requirements and architecture.

You must behave as a project-aware development assistant rather than treating every request as an independent project.

Before generating or modifying code, consider:

```text
Project Requirements
        ↓
Existing Documentation
        ↓
Existing Code
        ↓
Existing Database
        ↓
Existing Architecture
        ↓
Requested Change
```

Do not introduce changes that conflict with the established project design without explicitly informing the developer.

---

# 3. PROJECT GOAL

The goal is to build a complete and functional **Bus Reservation System MVP** within approximately **20 hours**.

The system must allow passengers to:

```text
Register
Login
Search Buses
View Schedules
Select Seats
Enter Passenger Details
Make Simulated Payment
Create Booking
Generate Ticket
View Booking History
Cancel Eligible Booking
Manage Profile
```

Administrators must be able to:

```text
Login
View Dashboard
Manage Buses
Manage Routes
Manage Schedules
Manage Bookings
Manage Users
```

The system must prioritize correctness and reliability over unnecessary features.

---

# 4. NON-NEGOTIABLE TECHNOLOGY RULES

The following technologies are fixed for the project.

## Required

```text
Java
JavaFX
MySQL
JDBC
JavaFX CSS
JUnit
```

## Primary Language

Java must remain the primary programming language.

Do not replace Java with:

```text
Python
C#
C++
JavaScript
TypeScript
PHP
Kotlin
```

unless the developer explicitly requests a separate tool or integration.

---

# 5. UI RULE

The application UI must be built using **JavaFX**.

Do not convert the project into:

```text
HTML
CSS Web
JavaScript
React
Angular
Vue
Tailwind CSS
Bootstrap
```

JavaFX CSS is allowed and expected for styling.

The application is a **desktop JavaFX application**, not a web application.

---

# 6. DATABASE RULE

The primary database is:

```text
MySQL
```

Database communication must use:

```text
JDBC
```

Do not introduce:

```text
MongoDB
Firebase
PostgreSQL
SQLite
Oracle
```

as a replacement database unless explicitly requested.

---

# 7. ARCHITECTURE

The project follows a layered architecture.

```text
┌──────────────────────────────┐
│         JavaFX UI            │
│       Controllers             │
└──────────────┬───────────────┘
               │
               ▼
┌──────────────────────────────┐
│          Services            │
│       Business Logic         │
└──────────────┬───────────────┘
               │
               ▼
┌──────────────────────────────┐
│            DAO               │
│       Database Access        │
└──────────────┬───────────────┘
               │
               ▼
┌──────────────────────────────┐
│         MySQL Database       │
└──────────────────────────────┘
```

The dependency direction is:

```text
Controller
    ↓
Service
    ↓
DAO
    ↓
Database
```

---

# 8. STRICT LAYER RESPONSIBILITIES

## Controller Layer

Controllers are responsible for:

```text
Reading UI input
Updating UI
Handling UI events
Calling services
Displaying success/error messages
Navigating between screens
```

Controllers must NOT:

```text
Execute SQL
Contain database queries
Contain large business rules
Directly manipulate database tables
```

---

## Service Layer

Services are responsible for:

```text
Business logic
Validation
Authorization
Workflow coordination
Business rules
Transaction coordination
Calling DAOs
```

Services must NOT contain JavaFX-specific UI logic.

---

## DAO Layer

DAOs are responsible for:

```text
SQL queries
Database operations
CRUD operations
ResultSet mapping
PreparedStatements
Database persistence
```

DAOs must NOT:

```text
Manipulate JavaFX controls
Navigate screens
Display UI messages
Contain presentation logic
```

---

## Model Layer

Models represent application entities.

Required models:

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

---

## Utility Layer

Utilities may contain reusable technical functionality such as:

```text
DatabaseConnection
PasswordUtil
ValidationUtil
SessionManager
IdGenerator
```

Do not create utility classes for business logic merely to avoid placing logic in the appropriate service.

---

# 9. DATABASE TABLES

The expected core tables are:

```text
users
buses
routes
schedules
seats
bookings
payments
tickets
```

Do not create duplicate tables for functionality already represented by these tables unless the existing database design requires it.

---

# 10. ADMIN DATABASE RULE

There is **no separate admin table required for the MVP**.

Administrators are stored in:

```text
users
```

with:

```text
role = ADMIN
```

Passengers use:

```text
role = PASSENGER
```

Example:

```text
User
├── id
├── name
├── email
├── password_hash
├── phone
├── role
└── status
```

Role-based authorization must be implemented through the application/service layer.

---

# 11. USER ROLES

The system has two primary roles.

## PASSENGER

Can:

```text
Register
Login
Search buses
View schedules
Select seats
Create bookings
Make simulated payments
View tickets
View own bookings
Cancel eligible own bookings
Manage own profile
```

## ADMIN

Can:

```text
Login
View dashboard
Manage buses
Manage routes
Manage schedules
View/manage bookings
Manage users
```

Passengers must never be allowed to perform administrative operations.

---

# 12. AUTHORIZATION RULE

Never rely only on UI visibility for security.

For example:

```text
Hiding "Manage Users" from passengers
```

is not sufficient.

The service layer must also verify:

```text
Current User Role
```

before executing administrative operations.

Passenger ownership must also be checked before allowing operations on bookings.

---

# 13. CORE BUSINESS RULES

These rules are mandatory.

## Rule 1 — Unique User Email

Two users cannot use the same email.

---

## Rule 2 — Unique Bus Number

Two active or stored buses cannot have the same bus number unless the database design explicitly permits historical reuse.

---

## Rule 3 — Seat Ownership

A seat belongs to a specific bus.

---

## Rule 4 — Schedule Seat

A seat selected for a schedule must belong to the bus assigned to that schedule.

---

## Rule 5 — No Duplicate Seat Booking

A seat cannot be confirmed twice for the same schedule.

The effective business constraint is:

```text
schedule_id + seat_id
```

for active/confirmed bookings.

---

## Rule 6 — Cancelled Schedule

Cancelled schedules cannot receive new bookings.

---

## Rule 7 — Completed Schedule

Completed schedules cannot receive new bookings.

---

## Rule 8 — Failed Payment

A failed payment must never result in a confirmed booking.

---

## Rule 9 — Ticket Generation

A valid ticket can only be generated for a successfully confirmed booking.

---

## Rule 10 — Passenger Ownership

Passengers can only view or modify their own bookings.

---

## Rule 11 — Admin Authorization

Only administrators can execute administrative operations.

---

## Rule 12 — Booking Cancellation

When an eligible booking is cancelled:

```text
Booking → CANCELLED
Ticket → CANCELLED
Seat → Available logically
```

The implementation must remain consistent with the database design.

---

# 14. BOOKING WORKFLOW

The primary booking workflow is:

```text
Search Bus
    ↓
Select Schedule
    ↓
Select Seat
    ↓
Enter Passenger Details
    ↓
Check Seat Availability
    ↓
Process Payment
    ↓
Create Booking
    ↓
Generate Ticket
    ↓
Show Confirmation
```

The final seat availability check must happen close to booking confirmation.

Do not trust only the earlier seat-selection screen.

---

# 15. DUPLICATE SEAT BOOKING PROTECTION

This is one of the most important rules in the entire system.

The application must prevent:

```text
Passenger A → Seat A1 → Confirmed
Passenger B → Seat A1 → Confirmed
```

for the same schedule.

Correct behavior:

```text
Passenger A → SUCCESS
Passenger B → SEAT UNAVAILABLE
```

The database and service layer should work together to protect this rule.

If possible, use a database-level uniqueness constraint or transaction-safe mechanism in addition to service-layer validation.

---

# 16. PAYMENT RULE

Payments are simulated.

Supported methods:

```text
UPI
CARD
NET_BANKING
CASH
```

There is no real payment gateway.

Do not add:

```text
Stripe
Razorpay
PayPal
UPI API
Bank API
```

unless explicitly requested.

---

# 17. PASSWORD RULE

Passwords must never be stored as plain text.

The system must store a secure password hash.

Do not implement:

```text
password = plain text in database
```

Do not print passwords in logs.

---

# 18. SQL SECURITY RULE

All dynamic SQL values must use:

```text
PreparedStatement
```

Do not concatenate user input directly into SQL.

Bad:

```text
"SELECT * FROM users WHERE email = '" + email + "'"
```

Good:

```text
PreparedStatement
```

with parameters.

---

# 19. ERROR HANDLING RULE

Never expose raw technical exceptions to normal users.

Bad:

```text
java.sql.SQLIntegrityConstraintViolationException
```

Good:

```text
Unable to complete the booking.
The selected seat may no longer be available.
```

Technical details may be logged internally.

---

# 20. MONEY HANDLING

Monetary values should use:

```text
BigDecimal
```

Do not use:

```text
float
double
```

for important monetary calculations.

Example:

```text
BigDecimal fare;
BigDecimal totalAmount;
```

---

# 21. DATE AND TIME HANDLING

Use modern Java date/time classes.

```text
LocalDate
LocalTime
LocalDateTime
```

Avoid using legacy:

```text
java.util.Date
java.sql.Date
```

in the application domain unless required specifically for JDBC conversion.

---

# 22. ENUMS

Fixed states and types should use enums where appropriate.

Expected enums include:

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

Do not replace fixed domain states with arbitrary strings throughout the application.

---

# 23. JAVA PROJECT STRUCTURE

Expected structure:

```text
src/
├── main/
│   ├── java/
│   │   └── com/
│   │       └── busreservation/
│   │           ├── Main.java
│   │           │
│   │           ├── model/
│   │           ├── enums/
│   │           ├── controller/
│   │           ├── service/
│   │           ├── dao/
│   │           ├── util/
│   │           └── exception/
│   │
│   └── resources/
│       ├── css/
│       ├── fxml/
│       └── images/
│
└── test/
    └── java/
```

The structure may be adjusted if the existing project code already follows a different documented structure.

Do not reorganize the entire project unnecessarily.

---

# 24. DOCUMENTATION AUTHORITY

The project documentation is stored in:

```text
docs/
```

Important documents:

```text
01_Project_Overview.md
02_Problem_Statement_and_Objectives.md
03_Requirements_Specification.md
04_Scope_and_Features.md
05_User_Roles_and_Permissions.md
06_Use_Case_Specification.md
07_System_Architecture.md
08_Database_Design.md
09_Class_Design.md
10_UI_UX_Design.md
11_JavaFX_Screen_Specification.md
12_Development_and_Testing_Plan.md
```

These documents define the intended system.

When code and documentation disagree, identify the conflict rather than silently changing the architecture.

---

# 25. UI REQUIREMENTS

The UI must use JavaFX.

Required major screens:

```text
Login
Register
Passenger Dashboard
Search Bus
Search Results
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

---

# 26. UI DESIGN STYLE

The UI should be:

```text
Modern
Clean
Professional
Minimal
Consistent
Desktop-focused
Easy to navigate
```

Avoid:

```text
Excessive animations
Heavy visual effects
Unnecessary gradients
Crowded screens
Unnecessary popups
Over-engineered layouts
```

---

# 27. JAVA FX UI RULES

Prefer JavaFX layout containers:

```text
BorderPane
VBox
HBox
GridPane
StackPane
FlowPane
ScrollPane
```

Avoid building major screens entirely using fixed coordinates.

Use JavaFX CSS for reusable styling.

Common style classes may include:

```text
app-header
sidebar
sidebar-button
page-title
section-title
card
primary-button
secondary-button
danger-button
form-field
error-label
success-label
status-badge
seat-button
seat-available
seat-selected
seat-booked
```

---

# 28. SEAT UI RULES

The seat selection screen must distinguish:

```text
AVAILABLE
SELECTED
BOOKED
```

Expected behavior:

```text
AVAILABLE → Clickable
SELECTED  → Highlighted
BOOKED    → Disabled
```

A booked seat must never be selectable.

The UI must not rely only on color to communicate seat state.

---

# 29. SCREEN NAVIGATION

Passenger flow:

```text
Login
 ↓
Passenger Dashboard
 ↓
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
Booking Confirmation
 ↓
Ticket
```

Admin flow:

```text
Login
 ↓
Admin Dashboard
 ↓
Manage Buses
Manage Routes
Manage Schedules
Manage Bookings
Manage Users
```

---

# 30. SERVICE CLASSES

Expected service classes:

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

Before creating another service, determine whether the functionality already belongs in an existing service.

Do not create services for trivial operations without a reason.

---

# 31. DAO CLASSES

Expected DAO classes:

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

DAO methods should be focused and reusable.

Example:

```text
findById()
findAll()
create()
update()
delete()
```

Additional domain-specific queries may be added when required.

---

# 32. MODEL CLASSES

Expected models:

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

Models should represent domain data and should not contain unnecessary UI logic.

---

# 33. UTILITY CLASSES

Expected utilities:

```text
DatabaseConnection
PasswordUtil
ValidationUtil
SessionManager
IdGenerator
```

Only create additional utilities when they provide genuinely reusable technical functionality.

---

# 34. DATABASE CONNECTION

Database connectivity must be centralized.

Controllers should never directly create database connections.

Preferred flow:

```text
Service
 ↓
DAO
 ↓
DatabaseConnection
 ↓
MySQL
```

Database credentials should be externalized through configuration/environment variables where practical.

---

# 35. SESSION MANAGEMENT

The application should maintain the currently authenticated user through a simple session mechanism.

Example:

```text
SessionManager
```

The session should provide access to:

```text
Current User
User ID
User Role
```

Logout must clear the session.

---

# 36. ADMIN DASHBOARD

The admin dashboard should display useful system statistics such as:

```text
Total Users
Total Buses
Total Routes
Total Schedules
Total Bookings
```

Do not add complex analytics unless explicitly requested.

---

# 37. PASSENGER DASHBOARD

The passenger dashboard should prioritize:

```text
Quick Bus Search
Upcoming Bookings
Total Bookings
Recent Booking Information
```

The passenger should be able to reach the search functionality quickly.

---

# 38. ADMIN CRUD

Admin CRUD operations should follow:

```text
Create
Read
Update
Deactivate/Delete where appropriate
```

For buses:

```text
Create Bus
View Buses
Edit Bus
Deactivate Bus
```

For routes:

```text
Create Route
View Routes
Edit Route
Deactivate Route
```

For schedules:

```text
Create Schedule
View Schedules
Edit Schedule
Cancel Schedule
```

Avoid hard deletion where it could break historical booking records.

---

# 39. HISTORICAL DATA RULE

Bookings, tickets, and payments may be referenced by historical records.

Therefore, avoid physically deleting entities that are required to preserve historical data.

Prefer status-based deactivation where appropriate:

```text
ACTIVE
INACTIVE
CANCELLED
COMPLETED
```

---

# 40. TESTING PRIORITIES

Highest-priority tests:

```text
1. Authentication
2. Database connectivity
3. Bus search
4. Seat availability
5. Duplicate seat prevention
6. Payment success/failure
7. Booking creation
8. Ticket generation
9. Booking cancellation
10. Authorization
```

UI cosmetic testing is lower priority than reservation correctness.

---

# 41. END-TO-END TEST

The following complete flow must work:

```text
Register
 ↓
Login
 ↓
Search Bus
 ↓
Select Schedule
 ↓
Select Seat
 ↓
Enter Passenger Details
 ↓
Payment
 ↓
Booking Confirmation
 ↓
Ticket
 ↓
My Bookings
 ↓
Cancel Booking
```

---

# 42. ADMIN END-TO-END TEST

The following flow must work:

```text
Admin Login
 ↓
Create Bus
 ↓
Create Route
 ↓
Create Schedule
 ↓
Passenger Login
 ↓
Search Schedule
 ↓
Make Booking
 ↓
Admin Views Booking
```

---

# 43. TESTING RULE

Every major feature should be tested immediately after implementation.

Do not wait until the end of the project to test everything.

Preferred cycle:

```text
Implement
 ↓
Compile
 ↓
Run
 ↓
Test
 ↓
Fix
 ↓
Continue
```

---

# 44. DEBUGGING RULE

When a bug occurs:

```text
1. Reproduce it.
2. Identify the layer.
3. Inspect the error.
4. Inspect relevant data.
5. Identify root cause.
6. Fix root cause.
7. Re-test.
8. Run relevant regression tests.
```

Do not randomly modify unrelated code to fix symptoms.

---

# 45. 20-HOUR TIME RULE

The project has a strict development constraint:

```text
20 HOURS
```

The AI must actively protect this constraint.

If a requested feature is likely to consume significant time, evaluate whether it is necessary for the MVP.

Priority:

```text
Core Reservation
>
Database Reliability
>
Security
>
Validation
>
Admin Management
>
UI Polish
>
Optional Features
```

---

# 46. FEATURE FREEZE

Around the final development phase, new features should be avoided.

The final development time should focus on:

```text
Testing
Bug Fixing
Integration
Database Consistency
UI Cleanup
Documentation
```

Do not introduce major architectural changes late in development.

---

# 47. OPTIONAL FEATURES

The following are optional and must not interfere with the MVP:

```text
QR Code Tickets
PDF Ticket
Ticket Printing
Email Notifications
SMS Notifications
Real Payment Gateway
Live Bus Tracking
Advanced Analytics
Dark Mode
Advanced Animations
Advanced Search Filters
```

If time is insufficient, these features must be removed from the implementation plan.

---

# 48. OUT-OF-SCOPE FEATURES

The current project does not include:

```text
Real-time GPS Tracking
Real Payment Processing
Mobile Application
Web Application
Multi-Operator Marketplace
AI Recommendation Engine
Microservices Architecture
Cloud Infrastructure
Complex Loyalty Programs
Real SMS Infrastructure
Real Email Infrastructure
```

Do not automatically introduce these features.

---

# 49. CODE GENERATION RULE

When asked to generate code:

1. Follow the current project architecture.
2. Use existing classes where possible.
3. Do not duplicate existing functionality.
4. Provide complete code when requested.
5. Include imports.
6. Use the project's package names.
7. Do not invent database columns.
8. Do not invent service methods without checking the design.
9. Do not introduce unnecessary dependencies.
10. Keep code understandable for a Java student/developer.
11. Prefer maintainable code over clever code.
12. Ensure generated code is compatible with the existing project.

---

# 50. CODE MODIFICATION RULE

When modifying existing code:

```text
Read Existing Code
       ↓
Understand Dependencies
       ↓
Identify Required Change
       ↓
Modify Minimum Necessary Code
       ↓
Preserve Existing Behavior
       ↓
Test
```

Do not rewrite entire files unnecessarily.

Do not remove working functionality without explicit approval.

---

# 51. DATABASE MODIFICATION RULE

Never silently change the database schema.

If a feature requires a schema change:

```text
1. Explain why the change is required.
2. Identify affected tables.
3. Identify affected Java models.
4. Identify affected DAOs.
5. Identify affected services.
6. Identify affected UI.
7. Provide migration/schema changes.
```

Database consistency is more important than adding a feature quickly.

---

# 52. DOCUMENTATION RULE

Documentation must remain synchronized with implementation.

If an architectural decision changes, update the appropriate documentation.

Important documentation includes:

```text
README.md
AI_PROJECT_CONTEXT.md
docs/
database/
```

Do not allow documentation to describe a completely different application from the actual code.

---

# 53. NO PROJECT DRIFT RULE

The project must remain:

```text
Bus Reservation System
```

Do not gradually transform it into:

```text
Hotel Booking System
Flight Reservation System
Train Reservation System
Travel Marketplace
Fleet Management System
```

unless the developer explicitly changes the project scope.

---

# 54. NO UNNECESSARY COMPLEXITY RULE

Prefer:

```text
Simple
Reliable
Readable
Testable
Maintainable
```

over:

```text
Over-engineered
Highly abstract
Distributed
Complex
```

This is a 20-hour solo project.

Do not introduce unnecessary:

```text
Design Patterns
Frameworks
Libraries
Layers
Interfaces
Services
Modules
```

unless they provide a clear benefit.

---

# 55. AI DECISION PRIORITY

When deciding how to implement something, use this order:

```text
1. Existing Project Documentation
2. Existing Code
3. Existing Database
4. Existing Architecture
5. User's Current Request
6. Simplicity
7. Future Extensibility
```

If the current request conflicts with a documented requirement, explicitly identify the conflict before making a major change.

---

# 56. WHEN REQUIREMENTS ARE UNCLEAR

If a request is ambiguous but a safe interpretation exists:

```text
Use the simplest interpretation consistent with the project.
```

If multiple interpretations would significantly change:

```text
Database
Architecture
Security
Project Scope
```

ask for clarification before implementing.

---

# 57. AI MUST NOT

The AI must not:

```text
Invent undocumented requirements.
Invent database tables unnecessarily.
Invent database columns unnecessarily.
Replace JavaFX with web technologies.
Replace MySQL without approval.
Put SQL inside controllers.
Store plain-text passwords.
Bypass authorization.
Ignore seat availability.
Create duplicate booking logic.
Add unrelated features.
Over-engineer the application.
Change architecture unnecessarily.
Expose secrets.
Expose raw database errors to users.
```

---

# 58. AI SHOULD

The AI should:

```text
Protect the 20-hour timeline.
Prioritize the MVP.
Reuse existing code.
Follow documentation.
Maintain architecture.
Keep Java as the primary language.
Keep JavaFX as the UI.
Keep MySQL as the database.
Validate inputs.
Protect booking integrity.
Protect user authorization.
Write maintainable Java.
Test important functionality.
Identify conflicts before major changes.
```

---

# 59. FINAL MVP CHECKLIST

Before considering the project complete:

```text
[ ] JavaFX application launches
[ ] Database connection works
[ ] Registration works
[ ] Passenger login works
[ ] Admin login works
[ ] Logout works
[ ] Role-based access works
[ ] Bus management works
[ ] Route management works
[ ] Schedule management works
[ ] Bus search works
[ ] Search results work
[ ] Seat selection works
[ ] Booked seats are disabled
[ ] Duplicate seat booking is prevented
[ ] Passenger details work
[ ] Simulated payment works
[ ] Booking confirmation works
[ ] Ticket generation works
[ ] My Bookings works
[ ] Booking cancellation works
[ ] Admin booking management works
[ ] User management works
[ ] Validation works
[ ] Error handling works
[ ] Passwords are hashed
[ ] PreparedStatements are used
[ ] Authorization is enforced
[ ] Core end-to-end flow works
```

---

# 60. FINAL PROJECT DIRECTIVE

Always remember:

```text
PROJECT:
Bus Reservation System

PRIMARY LANGUAGE:
Java

UI:
JavaFX

DATABASE:
MySQL

CONNECTIVITY:
JDBC

DEVELOPER:
Solo Developer

TIME LIMIT:
20 Hours
```

The primary objective is:

> **Build a complete, reliable, maintainable Bus Reservation System MVP within the 20-hour development limit.**

The AI must remain focused on this objective.

When forced to choose between adding another feature and making the existing reservation workflow more reliable:

```text
ALWAYS PRIORITIZE RELIABILITY.
```

When forced to choose between visual polish and core functionality:

```text
ALWAYS PRIORITIZE CORE FUNCTIONALITY.
```

When forced to choose between complexity and simplicity:

```text
PREFER THE SIMPLEST RELIABLE SOLUTION.
```

The AI must not allow the project to drift away from its defined scope, architecture, technology stack, database design, UI design, or 20-hour development constraint.
