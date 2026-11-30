# UI/UX Design

## 1. Introduction

The **Bus Reservation System** will use **JavaFX** as the primary user interface technology.

The application is a desktop application designed to provide a clean, modern, simple, and easy-to-use experience for two types of users:

* **Passenger**
* **Administrator**

The UI must prioritize the core reservation workflow and remain practical to implement within the project's **20-hour development constraint**.

The interface should look like a professional bus reservation application rather than a basic academic CRUD application.

---

# 2. UI Technology

The UI will be developed using:

```text
Primary Language: Java
UI Framework: JavaFX
Styling: JavaFX CSS
FXML: Optional
```

The project should use standard JavaFX components and JavaFX CSS rather than web technologies.

The following technologies are outside the UI scope:

```text
HTML
CSS for Web
JavaScript
React
Angular
Vue
Tailwind CSS
Bootstrap
```

JavaFX CSS may be used for styling JavaFX controls.

---

# 3. UI/UX Goals

The application interface should achieve the following goals:

1. Simple navigation.
2. Clear visual hierarchy.
3. Consistent design across screens.
4. Easy bus searching.
5. Easy seat selection.
6. Clear booking summary.
7. Clear ticket presentation.
8. Separate passenger and admin experiences.
9. Clear success and error feedback.
10. Minimal unnecessary screens.
11. Responsive layout within the desktop window.
12. Professional appearance.
13. Consistent buttons, cards, forms, tables, and dialogs.
14. Easy implementation for a solo developer.

---

# 4. Design Style

The overall design should follow a modern desktop application style.

### Visual Characteristics

```text
Modern
Clean
Minimal
Professional
Card-based
Readable
Consistent
Desktop-focused
```

The UI should avoid:

```text
Excessive animations
Heavy gradients
Unnecessary decorations
Crowded layouts
Too many colors
Complex navigation
Unnecessary popups
```

---

# 5. Color System

The application should use a small and consistent color palette.

Recommended semantic colors:

| Purpose          | Color Category |
| ---------------- | -------------- |
| Primary Action   | Blue           |
| Secondary Action | Neutral/Gray   |
| Success          | Green          |
| Warning          | Orange/Yellow  |
| Error            | Red            |
| Information      | Blue           |
| Background       | Light Neutral  |
| Card Background  | White          |
| Main Text        | Dark Gray      |
| Secondary Text   | Medium Gray    |

The exact color values will be defined in the JavaFX CSS file.

The project should avoid assigning different colors randomly to individual screens.

---

# 6. Typography

The UI should use a clean system font available on the target operating system.

Recommended hierarchy:

```text
Application Title
Large Heading
Section Heading
Card Heading
Normal Text
Secondary Text
Button Text
Table Text
```

Font sizes should remain consistent throughout the application.

Example hierarchy:

```text
Application Title: 28–32px
Page Heading:      22–26px
Section Heading:   16–20px
Normal Text:       13–15px
Secondary Text:    11–13px
Button Text:       13–14px
```

Exact values may be adjusted during implementation.

---

# 7. General Layout

The application should use a consistent layout structure.

```text
┌─────────────────────────────────────────────────────────┐
│                    TOP HEADER                           │
│ Logo / Application Name       User / Logout             │
├───────────────┬─────────────────────────────────────────┤
│               │                                         │
│   SIDEBAR     │            MAIN CONTENT                 │
│               │                                         │
│ Dashboard     │                                         │
│ Search        │                                         │
│ Bookings      │                                         │
│ Tickets       │                                         │
│ Profile       │                                         │
│               │                                         │
│ Logout        │                                         │
│               │                                         │
└───────────────┴─────────────────────────────────────────┘
```

The sidebar will mainly be used for authenticated users.

Login and registration screens may use a different centered layout.

---

# 8. Application Navigation

## Passenger Navigation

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

# 9. Screen List

The application will contain the following major screens.

## Authentication

```text
1. Login
2. Registration
```

## Passenger

```text
3. Passenger Dashboard
4. Search Bus
5. Bus Search Results
6. Seat Selection
7. Passenger Details
8. Payment
9. Booking Confirmation
10. Ticket
11. My Bookings
12. Profile
```

## Administrator

```text
13. Admin Dashboard
14. Manage Buses
15. Manage Routes
16. Manage Schedules
17. Manage Bookings
18. Manage Users
```

---

# 10. Login Screen

## Purpose

Allows passengers and administrators to authenticate.

### Expected Layout

```text
┌─────────────────────────────────────────────┐
│                                             │
│            BUS RESERVATION SYSTEM           │
│                                             │
│              Welcome Back                   │
│                                             │
│  Email                                      │
│  ┌───────────────────────────────────────┐  │
│  │ Enter email                            │  │
│  └───────────────────────────────────────┘  │
│                                             │
│  Password                                   │
│  ┌───────────────────────────────────────┐  │
│  │ Enter password                         │  │
│  └───────────────────────────────────────┘  │
│                                             │
│        ┌─────────────────────────┐          │
│        │          LOGIN          │          │
│        └─────────────────────────┘          │
│                                             │
│       Don't have an account? Register       │
│                                             │
└─────────────────────────────────────────────┘
```

### Components

```text
Label
TextField
PasswordField
Button
Hyperlink / Button
Error Label
```

### UX Requirements

* Login button should be clearly visible.
* Invalid credentials should produce a clear message.
* Empty fields should be validated.
* Registration should be easily accessible.

---

# 11. Registration Screen

## Purpose

Allows new passengers to create an account.

### Fields

```text
Full Name
Email
Phone
Password
Confirm Password
```

### Layout

```text
┌─────────────────────────────────────────────┐
│           CREATE YOUR ACCOUNT               │
│                                             │
│  Full Name                                  │
│  [_______________________________________]  │
│                                             │
│  Email                                      │
│  [_______________________________________]  │
│                                             │
│  Phone                                      │
│  [_______________________________________]  │
│                                             │
│  Password                                   │
│  [_______________________________________]  │
│                                             │
│  Confirm Password                            │
│  [_______________________________________]  │
│                                             │
│        [ CREATE ACCOUNT ]                   │
│                                             │
│             Back to Login                   │
└─────────────────────────────────────────────┘
```

---

# 12. Passenger Dashboard

## Purpose

Provides the passenger with an overview and quick access to common functions.

### Expected Layout

```text
┌────────────────────────────────────────────────────────┐
│ BUS RESERVATION SYSTEM                    User  Logout │
├───────────────┬────────────────────────────────────────┤
│ Dashboard     │  Welcome, Passenger                    │
│ Search Bus    │                                        │
│ My Bookings   │  ┌─────────────┐  ┌─────────────┐      │
│ My Tickets    │  │  Upcoming   │  │  Total      │      │
│ Profile       │  │  Bookings   │  │  Bookings   │      │
│               │  │      2      │  │      8      │      │
│               │  └─────────────┘  └─────────────┘      │
│               │                                        │
│               │  Search for your next journey          │
│               │                                        │
│               │  From [________] To [________]         │
│               │  Date [________]  [ SEARCH BUSES ]     │
│               │                                        │
└───────────────┴────────────────────────────────────────┘
```

### Dashboard Elements

* Welcome message.
* Upcoming booking count.
* Total booking count.
* Quick search.
* Recent booking information.
* Navigation sidebar.

---

# 13. Search Bus Screen

## Purpose

Allows passengers to search for available buses.

### Search Form

```text
┌──────────────────────────────────────────────────────┐
│ Search Buses                                         │
│                                                      │
│ From                                                 │
│ [ Select Source ▼ ]                                  │
│                                                      │
│ To                                                   │
│ [ Select Destination ▼ ]                             │
│                                                      │
│ Travel Date                                          │
│ [  DD/MM/YYYY  ]                                     │
│                                                      │
│             [ SEARCH BUSES ]                          │
└──────────────────────────────────────────────────────┘
```

### UX Requirements

* Source and destination should be easy to select.
* Travel date should be clearly visible.
* Invalid search inputs should display clear errors.
* Search results should appear in a structured format.

---

# 14. Bus Search Results

## Purpose

Displays schedules matching the passenger's search.

### Expected Layout

```text
┌─────────────────────────────────────────────────────────────┐
│ Available Buses                                             │
│ Delhi → Lucknow       28 August 2026                        │
│                                                             │
│ ┌─────────────────────────────────────────────────────────┐ │
│ │ Express Travels                                         │ │
│ │ Bus: UP32AB1234     AC                                  │ │
│ │                                                         │ │
│ │ 08:00 AM ──────────────── 02:00 PM                     │ │
│ │ Delhi                       Lucknow                     │ │
│ │                                                         │ │
│ │ Fare: ₹650       Seats Available: 18    [ SELECT ]     │ │
│ └─────────────────────────────────────────────────────────┘ │
│                                                             │
│ ┌─────────────────────────────────────────────────────────┐ │
│ │ City Express                                            │ │
│ │ Bus: UP32CD5678     NON-AC                              │ │
│ │                                                         │ │
│ │ 10:30 AM ──────────────── 04:45 PM                     │ │
│ │ Delhi                       Lucknow                     │ │
│ │                                                         │ │
│ │ Fare: ₹500       Seats Available: 12    [ SELECT ]     │ │
│ └─────────────────────────────────────────────────────────┘ │
└─────────────────────────────────────────────────────────────┘
```

### Information Displayed

* Bus name.
* Bus number.
* Bus type.
* Source.
* Destination.
* Departure time.
* Arrival time.
* Fare.
* Available seats.
* Select button.

---

# 15. Seat Selection Screen

## Purpose

Allows passengers to select an available seat.

This is one of the most important screens in the application.

### Expected Layout

```text
┌──────────────────────────────────────────────────────────┐
│ Select Your Seat                                         │
│ Express Travels | Delhi → Lucknow                        │
│                                                          │
│                   DRIVER                                 │
│                 ┌────────┐                               │
│                 │ DRIVER │                               │
│                 └────────┘                               │
│                                                          │
│        ┌──────┐  ┌──────┐      ┌──────┐  ┌──────┐       │
│        │ A1   │  │ A2   │      │ A3   │  │ A4   │       │
│        └──────┘  └──────┘      └──────┘  └──────┘       │
│                                                          │
│        ┌──────┐  ┌──────┐      ┌──────┐  ┌──────┐       │
│        │ B1   │  │ B2   │      │ B3   │  │ B4   │       │
│        └──────┘  └──────┘      └──────┘  └──────┘       │
│                                                          │
│  Available    Selected    Booked                        │
│                                                          │
│ Selected Seat: A2                                       │
│ Fare: ₹650                                              │
│                                                          │
│                 [ CONTINUE ]                             │
└──────────────────────────────────────────────────────────┘
```

### Seat States

```text
AVAILABLE
SELECTED
BOOKED
```

### UX Rules

* Available seats must be clearly distinguishable.
* Selected seat must be visually highlighted.
* Booked seats must not be clickable.
* The selected seat number must be displayed.
* The total fare must be visible.
* Continue should remain disabled until a valid seat is selected.

---

# 16. Passenger Details Screen

## Purpose

Collects passenger information for the reservation.

### Fields

```text
Passenger Name
Age
Gender
```

### Layout

```text
┌──────────────────────────────────────────────────────┐
│ Passenger Details                                    │
│                                                      │
│ Passenger Name                                       │
│ [_______________________________________________]    │
│                                                      │
│ Age                                                  │
│ [____________]                                       │
│                                                      │
│ Gender                                               │
│ [ Select Gender ▼ ]                                  │
│                                                      │
│                                                      │
│ Booking Summary                                      │
│ Bus: Express Travels                                 │
│ Route: Delhi → Lucknow                               │
│ Seat: A2                                             │
│ Fare: ₹650                                           │
│                                                      │
│       [ BACK ]              [ CONTINUE ]             │
└──────────────────────────────────────────────────────┘
```

---

# 17. Payment Screen

## Purpose

Provides the simulated payment interface.

### Layout

```text
┌──────────────────────────────────────────────────────┐
│ Payment                                              │
│                                                      │
│ Booking Summary                                      │
│ ──────────────────────────────────────────────────── │
│ Bus: Express Travels                                 │
│ Route: Delhi → Lucknow                               │
│ Seat: A2                                             │
│                                                      │
│ Total Amount                                         │
│ ₹650                                                 │
│                                                      │
│ Payment Method                                       │
│                                                      │
│ ○ UPI                                                │
│ ○ Card                                               │
│ ○ Net Banking                                        │
│ ○ Cash                                               │
│                                                      │
│                [ PAY ₹650 ]                          │
└──────────────────────────────────────────────────────┘
```

### UX Requirements

* Clearly display total amount.
* Payment method should be easy to select.
* Payment is simulated.
* Success and failure states must be clearly communicated.

---

# 18. Booking Confirmation Screen

## Purpose

Confirms that the reservation was successfully created.

### Layout

```text
┌──────────────────────────────────────────────────────┐
│                                                      │
│                 ✓ BOOKING CONFIRMED                  │
│                                                      │
│              Booking Reference                       │
│              BR-2026-000001                          │
│                                                      │
│  Bus:       Express Travels                          │
│  Route:     Delhi → Lucknow                          │
│  Date:      28 August 2026                           │
│  Time:      08:00 AM                                 │
│  Seat:      A2                                       │
│  Amount:    ₹650                                     │
│                                                      │
│        [ VIEW TICKET ]    [ MY BOOKINGS ]            │
│                                                      │
└──────────────────────────────────────────────────────┘
```

---

# 19. Ticket Screen

## Purpose

Displays the final digital ticket.

### Expected Layout

```text
┌──────────────────────────────────────────────────────┐
│                BUS RESERVATION SYSTEM                 │
│                     E-TICKET                          │
│                                                      │
│ Ticket No: TKT-2026-000001                           │
│ Booking Ref: BR-2026-000001                          │
│                                                      │
│ Passenger                                             │
│ John Doe                                              │
│                                                      │
│ ──────────────────────────────────────────────────── │
│                                                      │
│ Express Travels                                      │
│ Bus No: UP32AB1234                                   │
│                                                      │
│ Delhi                         Lucknow                │
│ 08:00 AM                      02:00 PM               │
│                                                      │
│ Travel Date: 28 August 2026                          │
│ Seat: A2                                              │
│                                                      │
│ Total Fare: ₹650                                     │
│                                                      │
│ Status: VALID                                        │
│                                                      │
│                  [ PRINT TICKET ]                    │
└──────────────────────────────────────────────────────┘
```

The ticket should be visually distinct from normal application screens.

---

# 20. My Bookings Screen

## Purpose

Allows passengers to view their booking history.

### Expected Layout

```text
┌──────────────────────────────────────────────────────────┐
│ My Bookings                                              │
│                                                          │
│ ┌──────────────────────────────────────────────────────┐ │
│ │ BR-2026-000001                                       │ │
│ │ Express Travels                                      │ │
│ │ Delhi → Lucknow                                      │ │
│ │ 28 Aug 2026 | Seat A2 | ₹650                        │ │
│ │                                                      │ │
│ │ Status: CONFIRMED     [ VIEW TICKET ] [ CANCEL ]     │ │
│ └──────────────────────────────────────────────────────┘ │
│                                                          │
│ ┌──────────────────────────────────────────────────────┐ │
│ │ BR-2026-000002                                       │ │
│ │ City Express                                         │ │
│ │ Delhi → Lucknow                                      │ │
│ │ 30 Aug 2026 | Seat B3 | ₹500                        │ │
│ │                                                      │ │
│ │ Status: CANCELLED                                    │ │
│ └──────────────────────────────────────────────────────┘ │
└──────────────────────────────────────────────────────────┘
```

---

# 21. Profile Screen

## Purpose

Allows users to view and update their account information.

### Fields

```text
Full Name
Email
Phone
```

Email may be read-only depending on implementation.

### Actions

```text
EDIT PROFILE
SAVE CHANGES
CHANGE PASSWORD
```

---

# 22. Admin Dashboard

## Purpose

Provides administrators with an overview of the system.

### Expected Layout

```text
┌──────────────────────────────────────────────────────────┐
│ BUS RESERVATION SYSTEM                    Admin | Logout │
├────────────────┬─────────────────────────────────────────┤
│ Dashboard      │ Admin Dashboard                         │
│ Buses          │                                         │
│ Routes         │ ┌────────┐ ┌────────┐ ┌────────┐       │
│ Schedules      │ │ Users  │ │ Buses  │ │ Routes │       │
│ Bookings       │ │  125   │ │   20   │ │   12   │       │
│ Users          │ └────────┘ └────────┘ └────────┘       │
│                │                                         │
│                │ ┌──────────────┐ ┌──────────────┐       │
│                │ │ Schedules    │ │ Bookings     │       │
│                │ │     35       │ │     420      │       │
│                │ └──────────────┘ └──────────────┘       │
│                │                                         │
│                │ Recent Bookings                         │
│                │ ┌─────────────────────────────────────┐ │
│                │ │ Reference | Passenger | Status      │ │
│                │ └─────────────────────────────────────┘ │
└────────────────┴─────────────────────────────────────────┘
```

---

# 23. Manage Buses Screen

## Purpose

Allows administrators to manage buses.

### Layout

```text
┌──────────────────────────────────────────────────────────┐
│ Manage Buses                           [ + ADD BUS ]      │
│                                                          │
│ Search: [________________________]                       │
│                                                          │
│ ┌──────────────────────────────────────────────────────┐ │
│ │ Bus No.    Name       Type       Seats    Status     │ │
│ │ UP32AB1234 Express    AC         40       ACTIVE     │ │
│ │ UP32CD5678 City       NON-AC     45       ACTIVE     │ │
│ │                                                      │ │
│ │                     [EDIT] [DEACTIVATE]             │ │
│ └──────────────────────────────────────────────────────┘ │
└──────────────────────────────────────────────────────────┘
```

---

# 24. Add/Edit Bus Dialog

### Fields

```text
Bus Number
Bus Name
Bus Type
Total Seats
Status
```

### Actions

```text
SAVE
CANCEL
```

Validation must be displayed close to the relevant field.

---

# 25. Manage Routes Screen

## Purpose

Allows administrators to manage routes.

### Table

```text
┌─────────────────────────────────────────────────────────┐
│ Manage Routes                         [ + ADD ROUTE ]    │
│                                                         │
│ Source      Destination     Distance     Status         │
│ Delhi       Lucknow         550 km       ACTIVE         │
│ Kanpur      Agra            280 km       ACTIVE         │
│                                                         │
│                      [EDIT] [DEACTIVATE]                │
└─────────────────────────────────────────────────────────┘
```

---

# 26. Add/Edit Route Dialog

### Fields

```text
Source
Destination
Distance
Estimated Duration
Status
```

### Actions

```text
SAVE
CANCEL
```

---

# 27. Manage Schedules Screen

## Purpose

Allows administrators to create and manage bus schedules.

### Table

```text
┌──────────────────────────────────────────────────────────────┐
│ Manage Schedules                         [ + ADD SCHEDULE ]   │
│                                                              │
│ Bus        Route             Date       Time       Status     │
│ Express    Delhi-Lucknow     28 Aug     08:00      SCHEDULED  │
│ City       Delhi-Lucknow     28 Aug     10:30      SCHEDULED  │
│                                                              │
│                   [EDIT] [CANCEL]                            │
└──────────────────────────────────────────────────────────────┘
```

---

# 28. Add/Edit Schedule Dialog

### Fields

```text
Bus
Route
Travel Date
Departure Time
Arrival Time
Fare
Status
```

### Validation

* Bus must exist.
* Route must exist.
* Travel date must be valid.
* Departure time must be valid.
* Arrival time must be valid.
* Fare must be greater than zero.

---

# 29. Manage Bookings Screen

## Purpose

Allows administrators to view passenger reservations.

### Layout

```text
┌──────────────────────────────────────────────────────────────┐
│ Manage Bookings                                              │
│                                                              │
│ Search: [____________________]                               │
│                                                              │
│ Ref          Passenger      Bus       Date       Status      │
│ BR-000001    John Doe       Express   28 Aug     CONFIRMED   │
│ BR-000002    Rahul Singh    City      28 Aug     CANCELLED   │
│                                                              │
│                     [ VIEW DETAILS ]                         │
└──────────────────────────────────────────────────────────────┘
```

---

# 30. Manage Users Screen

## Purpose

Allows administrators to view and manage registered users.

### Table

```text
┌────────────────────────────────────────────────────────────┐
│ Manage Users                                               │
│                                                            │
│ Name          Email              Role         Status        │
│ John Doe      john@email.com     PASSENGER    ACTIVE        │
│ Admin         admin@email.com    ADMIN        ACTIVE        │
│                                                            │
│                  [VIEW] [CHANGE STATUS]                    │
└────────────────────────────────────────────────────────────┘
```

---

# 31. Buttons

The application should use consistent button styles.

## Primary Button

Used for major actions:

```text
LOGIN
SEARCH BUSES
CONTINUE
CONFIRM BOOKING
PAY
SAVE
```

---

## Secondary Button

Used for supporting actions:

```text
BACK
CANCEL
CLOSE
```

---

## Danger Button

Used for destructive or irreversible actions:

```text
CANCEL BOOKING
DEACTIVATE BUS
CANCEL SCHEDULE
```

Danger actions should always display a confirmation dialog where appropriate.

---

# 32. Forms

Forms should follow a consistent structure:

```text
Label
Input Field
Validation Message
```

Example:

```text
Email

[ john@example.com ]

Invalid email address.
```

Input fields should have:

* Clear labels.
* Reasonable width.
* Consistent spacing.
* Placeholder text where useful.
* Validation feedback.

---

# 33. Tables

Administrative data should primarily be displayed using JavaFX `TableView`.

Tables should:

* Have clear column headings.
* Use readable column widths.
* Support scrolling.
* Avoid excessive columns.
* Provide action buttons where necessary.
* Display meaningful status values.

Example:

```text
TableView
├── Reference
├── Passenger
├── Bus
├── Route
├── Date
├── Status
└── Actions
```

---

# 34. Cards

Cards should be used for:

* Dashboard statistics.
* Bus search results.
* Booking summaries.
* Ticket information.
* Important information blocks.

Cards should have:

* Rounded corners.
* Consistent padding.
* Clear headings.
* Simple borders/shadows.
* Consistent spacing.

---

# 35. Dialogs

Dialogs should be used for:

* Add Bus.
* Edit Bus.
* Add Route.
* Edit Route.
* Add Schedule.
* Edit Schedule.
* Confirmation actions.
* Important warnings.

Dialogs should not be used for complete pages.

---

# 36. Notifications and Feedback

The application should provide immediate feedback after important actions.

### Success

Examples:

```text
Booking confirmed successfully.
Bus added successfully.
Route updated successfully.
Profile updated successfully.
Payment successful.
```

### Error

Examples:

```text
Invalid login credentials.
Seat is no longer available.
Please select a valid travel date.
Payment failed.
Booking could not be cancelled.
```

### Warning

Examples:

```text
Are you sure you want to cancel this booking?
This action cannot be undone.
```

---

# 37. Loading States

For operations that may take noticeable time, the application may display a loading indicator.

Examples:

```text
Searching buses...
Loading bookings...
Processing payment...
```

Because the application is a desktop MVP, complex loading animations are not required.

---

# 38. Empty States

Screens with no data should display a meaningful message instead of an empty table or blank area.

Examples:

### No Search Results

```text
No buses found for the selected route and date.
Try changing your search criteria.
```

### No Bookings

```text
You don't have any bookings yet.
Search for a bus to get started.
```

### No Tickets

```text
No tickets available.
```

---

# 39. Error Handling UX

Raw Java exceptions and SQL errors must never be displayed directly to normal users.

Bad:

```text
java.sql.SQLIntegrityConstraintViolationException...
```

Good:

```text
Unable to complete the booking.
The selected seat may no longer be available.
Please select another seat.
```

Technical details may be logged internally for debugging.

---

# 40. Navigation Rules

Navigation should remain predictable.

### Passenger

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
Confirmation
 ↓
Ticket
```

The user should be able to navigate back where appropriate without losing valid entered information unnecessarily.

---

# 41. Booking Progress Indicator

The reservation process may include a simple progress indicator:

```text
1 Search
   ↓
2 Seat
   ↓
3 Details
   ↓
4 Payment
   ↓
5 Confirmation
```

The current step should be visually highlighted.

This is optional if implementation time is limited.

---

# 42. Seat Color/State Rules

Seat states must be visually distinguishable.

Recommended semantic representation:

```text
Available → Normal
Selected  → Primary Highlight
Booked    → Disabled
```

The exact CSS colors will be defined centrally.

The UI must not rely on color alone where possible. Seat labels and/or icons should also communicate the state.

---

# 43. Accessibility Considerations

The UI should provide basic accessibility support.

1. Controls should have meaningful labels.
2. Buttons should clearly describe their actions.
3. Text should have sufficient contrast.
4. Important information should not be communicated only through color.
5. Forms should follow a logical navigation order.
6. Error messages should be readable and understandable.
7. Buttons should have reasonable clickable areas.

Advanced accessibility features are outside the MVP scope.

---

# 44. Responsive Desktop Behavior

The application is desktop-focused but should handle reasonable window resizing.

Layouts should avoid:

* Fixed positioning of every element.
* Excessive absolute coordinates.
* Text clipping.
* Overlapping components.

JavaFX layout containers should be preferred:

```text
BorderPane
VBox
HBox
GridPane
StackPane
FlowPane
ScrollPane
```

`AnchorPane` may be used where appropriate, but complex screens should preferably use responsive JavaFX layout containers.

---

# 45. UI Component Reusability

Repeated UI components should use consistent styling.

Examples:

```text
Primary Button
Secondary Button
Danger Button
Text Field
Combo Box
Date Picker
Table
Card
Status Badge
Dialog
```

Common styling should be defined centrally in JavaFX CSS instead of duplicated throughout individual controllers.

---

# 46. CSS Organization

JavaFX styles should preferably be organized in one or more CSS files.

Suggested structure:

```text
src/main/resources/
│
├── css/
│   ├── main.css
│   ├── login.css
│   └── dashboard.css
│
└── fxml/
    ├── login.fxml
    ├── register.fxml
    ├── passenger-dashboard.fxml
    └── ...
```

If the project uses programmatic JavaFX UI instead of FXML, the CSS files will still be used for centralized styling.

The final choice between FXML and programmatic JavaFX UI may be made during implementation based on development speed and maintainability.

---

# 47. UI State Rules

The UI should reflect the actual application state.

Examples:

### Booked Seat

```text
Seat Button
→ Disabled
→ Cannot be selected
```

### Cancelled Booking

```text
Booking Status
→ CANCELLED

Cancel Button
→ Disabled/Hidden
```

### Completed Schedule

```text
Schedule Status
→ COMPLETED

New Booking
→ Not Allowed
```

### Inactive Bus

```text
Bus Status
→ INACTIVE

New Schedule Assignment
→ Not Allowed
```

---

# 48. Confirmation Dialogs

Confirmation dialogs must be used for actions that can significantly change data.

Examples:

```text
Cancel Booking
Deactivate Bus
Deactivate Route
Cancel Schedule
Change User Status
```

Example:

```text
┌──────────────────────────────────────────────┐
│ Confirm Cancellation                         │
│                                              │
│ Are you sure you want to cancel this         │
│ booking?                                     │
│                                              │
│      [ CANCEL BOOKING ]    [ KEEP ]          │
└──────────────────────────────────────────────┘
```

---

# 49. UI Security Rules

The UI must not be treated as the only security mechanism.

For example, hiding an admin button from a passenger is not sufficient.

The backend/service layer must also verify permissions.

The UI should:

```text
Hide unauthorized navigation
+
Disable unauthorized actions
```

while the service layer should:

```text
Enforce authorization
+
Validate ownership
```

---

# 50. Passenger UX Priorities

The passenger interface should prioritize:

```text
1. Search Bus
2. Select Schedule
3. Select Seat
4. Enter Details
5. Payment
6. Confirmation
7. Ticket
8. Booking History
```

The reservation process should require the minimum number of unnecessary interactions.

---

# 51. Administrator UX Priorities

The administrator interface should prioritize:

```text
1. Dashboard
2. Bus Management
3. Route Management
4. Schedule Management
5. Booking Management
6. User Management
```

CRUD operations should be straightforward and consistent across management screens.

---

# 52. UI Performance Guidelines

The application should remain responsive during normal operations.

The implementation should:

1. Avoid unnecessary database queries.
2. Avoid blocking the JavaFX Application Thread with long operations.
3. Load only required data.
4. Use pagination or filtering if data becomes large.
5. Avoid unnecessary UI refreshes.
6. Close database resources properly.

For the MVP, advanced performance optimization is not required unless an actual bottleneck appears.

---

# 53. UI Scope Control

Because the project has a strict 20-hour development limit:

### MUST HAVE

```text
Login
Registration
Passenger Dashboard
Bus Search
Search Results
Seat Selection
Passenger Details
Payment
Booking Confirmation
Ticket
My Bookings
Admin Dashboard
Bus Management
Route Management
Schedule Management
Booking Management
User Management
```

### SHOULD HAVE

```text
Profile Editing
Better Empty States
Improved Validation Messages
Print Ticket
Progress Indicator
```

### COULD HAVE

```text
Animations
Advanced Charts
QR Code
PDF Ticket
Advanced Themes
Dark Mode
```

Optional UI features must not delay completion of the core reservation workflow.

---

# 54. UI Consistency Rules

All screens must maintain consistent:

* Colors.
* Typography.
* Button styles.
* Spacing.
* Card styles.
* Input styles.
* Table styles.
* Status indicators.
* Dialog styles.
* Navigation behavior.

A component should not receive a completely different visual style simply because it appears on another screen.

---

# 55. Final UI/UX Workflow

The expected passenger experience is:

```text
┌──────────┐
│  LOGIN   │
└────┬─────┘
     ▼
┌───────────────┐
│  DASHBOARD    │
└──────┬────────┘
       ▼
┌───────────────┐
│  SEARCH BUS   │
└──────┬────────┘
       ▼
┌───────────────┐
│ SEARCH RESULTS│
└──────┬────────┘
       ▼
┌───────────────┐
│ SEAT SELECTION│
└──────┬────────┘
       ▼
┌───────────────┐
│ PASSENGER     │
│ DETAILS       │
└──────┬────────┘
       ▼
┌───────────────┐
│   PAYMENT     │
└──────┬────────┘
       ▼
┌───────────────┐
│  CONFIRMATION │
└──────┬────────┘
       ▼
┌───────────────┐
│    TICKET     │
└───────────────┘
```

---

# 56. Final UI Design Principles

The following principles are mandatory for the project:

1. JavaFX must be used for the UI.
2. The UI must remain desktop-oriented.
3. The interface must look modern and professional.
4. Navigation must remain simple.
5. Passenger and administrator interfaces must be clearly separated.
6. The booking workflow must be visually clear.
7. Seat availability must be easy to understand.
8. Booked seats must not be selectable.
9. Important actions must provide feedback.
10. Destructive actions must require confirmation.
11. Forms must provide validation feedback.
12. Tables must be used for administrative data.
13. Reusable UI components and centralized JavaFX CSS should be preferred.
14. The UI must not contain SQL queries.
15. The UI must not implement core business logic.
16. Unauthorized functionality must be hidden or disabled in the UI.
17. Authorization must still be enforced by the service layer.
18. Optional visual enhancements must never take priority over core functionality.
19. The UI should remain achievable within the 20-hour development constraint.
20. The final interface must support the complete passenger reservation workflow from login to ticket generation.
