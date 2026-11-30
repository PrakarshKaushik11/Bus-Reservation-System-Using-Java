# Bus Reservation System

A JavaFX desktop application for managing bus schedules, seat reservations, simulated payments, and digital tickets. It includes separate passenger and administrator workflows and uses MySQL for persistent storage.

## Features

- Passenger registration, login, profile management, and booking history
- Search schedules, select seats, and make/cancel bookings
- Simulated payments and ticket generation
- Admin dashboards for managing buses, routes, schedules, bookings, and users
- JDBC persistence using a MySQL database

## Technology

- Java 17 or later
- JavaFX 17
- MySQL 8.0 or later
- Maven

## Getting Started

### 1. Install prerequisites

Install a JDK, Maven, and MySQL Server. Confirm `java`, `mvn`, and the MySQL server are available in your terminal.

### 2. Create the database

From the project root, apply the schema and sample data:

```bash
mysql -u root -p < database/schema.sql
mysql -u root -p < database/seed.sql
```

> **Warning:** `database/schema.sql` starts by dropping and recreating `bus_reservation_db`. Back up any existing database before running it.

The seed script creates sample users and bus data. It is intended for local development only.

### 3. Configure the database connection

Copy the example configuration to `src/main/resources/db.properties` and edit it with your local MySQL username and password:

```properties
db.url=jdbc:mysql://localhost:3306/bus_reservation_db
db.user=YOUR_DB_USERNAME
db.password=YOUR_DB_PASSWORD
db.driver=com.mysql.cj.jdbc.Driver
```

For example, on Windows PowerShell:

```powershell
Copy-Item src/main/resources/db.properties.example src/main/resources/db.properties
```

The real `db.properties` is ignored by Git. **Do not commit database credentials.** If credentials have ever been committed or shared publicly, rotate them.

### 4. Build and run

From the project root:

```bash
mvn clean javafx:run
```

The JavaFX Maven plugin and application entry point (`com.busreservation.Main`) are configured in `pom.xml`. Maven resolves the JavaFX and MySQL dependencies for your platform.

On Windows, you can also run `run.bat`. It uses Maven when available; if Maven is not installed, it can compile and launch using JavaFX and MySQL dependencies already cached in your local Maven repository. If those dependencies are not cached, install Maven and run the command above once to download them.

To compile without launching:

```bash
mvn clean compile
```

## Sample Login

After loading `database/seed.sql`, these development accounts are available:

| Role | Email | Password |
| --- | --- | --- |
| Administrator | `admin@busreservation.local` | `password` |
| Passenger | `passenger@busreservation.local` | `password` |

Change or remove these sample accounts before using the application outside a local test environment.

## Project Layout

```text
database/
  schema.sql                 MySQL schema
  seed.sql                   Local sample data
src/main/java/com/busreservation/
  controller/                JavaFX screens and UI controllers
  dao/                       Database access
  enums/                     Domain status and type enums
  exception/                 Application exceptions
  model/                     Domain models
  service/                   Business logic
  util/                      Database and shared utilities
src/main/resources/
  db.properties.example      Safe database configuration template
  css/                       Application styles
pom.xml                      Maven build configuration
```

## Notes

- Payments are simulated; no real financial transactions are made.
- `database/seed.sql` is for local/demo use and should not be treated as production data.
- Additional design and project documentation is available in `docs/`.
