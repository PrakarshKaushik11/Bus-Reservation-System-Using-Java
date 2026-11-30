-- ============================================================
-- Bus Reservation System - MySQL Database Schema
-- ============================================================

DROP DATABASE IF EXISTS bus_reservation_db;
CREATE DATABASE bus_reservation_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE bus_reservation_db;

-- ============================================================
-- Table: users
-- ============================================================
CREATE TABLE users (
    id            BIGINT       NOT NULL AUTO_INCREMENT,
    full_name     VARCHAR(100) NOT NULL,
    email         VARCHAR(150) NOT NULL,
    phone         VARCHAR(20)  NOT NULL,
    password_hash VARCHAR(255) NOT NULL,
    role          VARCHAR(20)  NOT NULL DEFAULT 'PASSENGER',
    status        VARCHAR(20)  NOT NULL DEFAULT 'ACTIVE',
    created_at    DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at    DATETIME     NULL,
    PRIMARY KEY (id),
    UNIQUE KEY uk_users_email (email),
    INDEX idx_users_role (role),
    INDEX idx_users_status (status),
    INDEX idx_users_phone (phone)
) ENGINE=InnoDB;

-- ============================================================
-- Table: buses
-- ============================================================
CREATE TABLE buses (
    id            BIGINT       NOT NULL AUTO_INCREMENT,
    bus_number    VARCHAR(30)  NOT NULL,
    bus_name      VARCHAR(100) NOT NULL,
    bus_type      VARCHAR(30)  NOT NULL,
    total_seats   INT          NOT NULL,
    status        VARCHAR(20)  NOT NULL DEFAULT 'ACTIVE',
    created_at    DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at    DATETIME     NULL,
    PRIMARY KEY (id),
    UNIQUE KEY uk_buses_bus_number (bus_number),
    INDEX idx_buses_status (status),
    INDEX idx_buses_type (bus_type)
) ENGINE=InnoDB;

-- ============================================================
-- Table: routes
-- ============================================================
CREATE TABLE routes (
    id                       BIGINT       NOT NULL AUTO_INCREMENT,
    source                   VARCHAR(100) NOT NULL,
    destination              VARCHAR(100) NOT NULL,
    distance_km              DECIMAL(8,2) NOT NULL,
    estimated_duration_minutes INT        NOT NULL,
    status                   VARCHAR(20)  NOT NULL DEFAULT 'ACTIVE',
    created_at               DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at               DATETIME     NULL,
    PRIMARY KEY (id),
    INDEX idx_routes_source (source),
    INDEX idx_routes_destination (destination),
    INDEX idx_routes_status (status),
    INDEX idx_routes_source_dest (source, destination)
) ENGINE=InnoDB;

-- ============================================================
-- Table: schedules
-- ============================================================
CREATE TABLE schedules (
    id              BIGINT       NOT NULL AUTO_INCREMENT,
    bus_id          BIGINT       NOT NULL,
    route_id        BIGINT       NOT NULL,
    travel_date     DATE         NOT NULL,
    departure_time  TIME         NOT NULL,
    arrival_time    TIME         NOT NULL,
    fare            DECIMAL(10,2) NOT NULL,
    status          VARCHAR(20)  NOT NULL DEFAULT 'SCHEDULED',
    created_at      DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at      DATETIME     NULL,
    PRIMARY KEY (id),
    CONSTRAINT fk_schedules_bus   FOREIGN KEY (bus_id)   REFERENCES buses (id),
    CONSTRAINT fk_schedules_route FOREIGN KEY (route_id) REFERENCES routes (id),
    INDEX idx_schedules_date (travel_date),
    INDEX idx_schedules_status (status),
    INDEX idx_schedules_bus_date (bus_id, travel_date),
    INDEX idx_schedules_route_date (route_id, travel_date)
) ENGINE=InnoDB;

-- ============================================================
-- Table: seats
-- ============================================================
CREATE TABLE seats (
    id          BIGINT      NOT NULL AUTO_INCREMENT,
    bus_id      BIGINT      NOT NULL,
    seat_number VARCHAR(10) NOT NULL,
    seat_type   VARCHAR(20) NOT NULL DEFAULT 'WINDOW',
    deck        VARCHAR(10) NOT NULL DEFAULT 'MAIN',
    created_at  DATETIME    NOT NULL DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (id),
    CONSTRAINT fk_seats_bus FOREIGN KEY (bus_id) REFERENCES buses (id),
    UNIQUE KEY uk_seats_bus_number (bus_id, seat_number),
    INDEX idx_seats_type (seat_type),
    INDEX idx_seats_deck (deck)
) ENGINE=InnoDB;

-- ============================================================
-- Table: bookings
-- ============================================================
CREATE TABLE bookings (
    id                 BIGINT        NOT NULL AUTO_INCREMENT,
    booking_reference  VARCHAR(30)   NOT NULL,
    user_id            BIGINT        NOT NULL,
    schedule_id        BIGINT        NOT NULL,
    seat_id            BIGINT        NOT NULL,
    passenger_name     VARCHAR(100)  NOT NULL,
    passenger_age      INT           NOT NULL,
    passenger_gender   VARCHAR(20)   NOT NULL,
    booking_date       DATETIME      NOT NULL DEFAULT CURRENT_TIMESTAMP,
    total_amount       DECIMAL(10,2) NOT NULL,
    status             VARCHAR(20)   NOT NULL DEFAULT 'PENDING',
    active_seat        VARCHAR(20)   GENERATED ALWAYS AS
                        (CASE WHEN status IN ('CONFIRMED','PENDING') THEN CONCAT(schedule_id, '-', seat_id) ELSE NULL END)
                        STORED,
    created_at         DATETIME      NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at         DATETIME      NULL,
    PRIMARY KEY (id),
    CONSTRAINT fk_bookings_user     FOREIGN KEY (user_id)     REFERENCES users (id),
    CONSTRAINT fk_bookings_schedule FOREIGN KEY (schedule_id) REFERENCES schedules (id),
    CONSTRAINT fk_bookings_seat     FOREIGN KEY (seat_id)     REFERENCES seats (id),
    UNIQUE KEY uk_bookings_reference (booking_reference),
    UNIQUE KEY uk_bookings_active_seat (active_seat),
    INDEX idx_bookings_user (user_id),
    INDEX idx_bookings_schedule (schedule_id),
    INDEX idx_bookings_status (status),
    INDEX idx_bookings_date (booking_date)
) ENGINE=InnoDB;

-- ============================================================
-- Table: payments
-- ============================================================
CREATE TABLE payments (
    id                 BIGINT        NOT NULL AUTO_INCREMENT,
    booking_id         BIGINT        NOT NULL,
    payment_reference  VARCHAR(50)   NOT NULL,
    payment_method     VARCHAR(30)   NOT NULL,
    amount             DECIMAL(10,2) NOT NULL,
    status             VARCHAR(20)   NOT NULL DEFAULT 'PENDING',
    payment_date       DATETIME      NOT NULL,
    created_at         DATETIME      NOT NULL DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (id),
    CONSTRAINT fk_payments_booking FOREIGN KEY (booking_id) REFERENCES bookings (id),
    UNIQUE KEY uk_payments_booking (booking_id),
    UNIQUE KEY uk_payments_reference (payment_reference),
    INDEX idx_payments_status (status),
    INDEX idx_payments_date (payment_date)
) ENGINE=InnoDB;

-- ============================================================
-- Table: tickets
-- ============================================================
CREATE TABLE tickets (
    id            BIGINT      NOT NULL AUTO_INCREMENT,
    booking_id    BIGINT      NOT NULL,
    ticket_number VARCHAR(50) NOT NULL,
    issued_at     DATETIME    NOT NULL DEFAULT CURRENT_TIMESTAMP,
    status        VARCHAR(20) NOT NULL DEFAULT 'VALID',
    PRIMARY KEY (id),
    CONSTRAINT fk_tickets_booking FOREIGN KEY (booking_id) REFERENCES bookings (id),
    UNIQUE KEY uk_tickets_booking (booking_id),
    UNIQUE KEY uk_tickets_number (ticket_number),
    INDEX idx_tickets_status (status)
) ENGINE=InnoDB;
