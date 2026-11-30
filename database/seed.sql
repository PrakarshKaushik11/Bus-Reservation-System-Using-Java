-- ============================================================
-- Bus Reservation System - Seed Data
-- ============================================================
-- Passwords are SHA-256 hashes. The application's PasswordUtil
-- uses SHA-256 (SHA2(..., 256)) for hashing and verification.
-- ============================================================

USE bus_reservation_db;

-- ============================================================
-- Users
-- ============================================================
INSERT INTO users (full_name, email, phone, password_hash, role, status) VALUES
('System Administrator', 'admin@busreservation.local', '9999999999',
 SHA2('password', 256), 'ADMIN', 'ACTIVE'),
('Test Passenger',       'passenger@busreservation.local', '8888888888',
 SHA2('password', 256), 'PASSENGER', 'ACTIVE');

-- ============================================================
-- Buses
-- ============================================================
INSERT INTO buses (bus_number, bus_name, bus_type, total_seats, status) VALUES
('UP32AB1234', 'Express Travels', 'AC', 40, 'ACTIVE'),
('UP32CD5678', 'City Express', 'NON_AC', 45, 'ACTIVE'),
('UP32EF9012', 'Royal Sleeper', 'SLEEPER', 36, 'ACTIVE'),
('UP32GH3456', 'Semi Sleeper Deluxe', 'SEMI_SLEEPER', 42, 'ACTIVE'),
('UP32IJ7890', 'Sky View Double Decker', 'DOUBLE_DECKER', 60, 'ACTIVE'),
('UP32KL1122', 'Premium Double Decker AC', 'DOUBLE_DECKER_AC', 56, 'ACTIVE');

-- ============================================================
-- Routes
-- ============================================================
INSERT INTO routes (source, destination, distance_km, estimated_duration_minutes, status) VALUES
('Delhi', 'Lucknow', 550.00, 360, 'ACTIVE'),
('Delhi', 'Jaipur', 280.00, 240, 'ACTIVE'),
('Lucknow', 'Kanpur', 80.00, 120, 'ACTIVE'),
('Jaipur', 'Udaipur', 400.00, 420, 'ACTIVE'),
('Delhi', 'Chandigarh', 250.00, 210, 'ACTIVE');

-- ============================================================
-- Schedules (future date)
-- ============================================================
INSERT INTO schedules (bus_id, route_id, travel_date, departure_time, arrival_time, fare, status) VALUES
(1, 1, DATE_ADD(CURDATE(), INTERVAL 7 DAY), '08:00:00', '14:00:00', 1200.00, 'SCHEDULED'),
(2, 2, DATE_ADD(CURDATE(), INTERVAL 7 DAY), '09:00:00', '13:00:00', 800.00, 'SCHEDULED'),
(3, 3, DATE_ADD(CURDATE(), INTERVAL 7 DAY), '10:00:00', '12:00:00', 1500.00, 'SCHEDULED'),
(4, 4, DATE_ADD(CURDATE(), INTERVAL 7 DAY), '11:00:00', '18:00:00', 1100.00, 'SCHEDULED'),
(5, 5, DATE_ADD(CURDATE(), INTERVAL 7 DAY), '07:00:00', '10:30:00', 950.00, 'SCHEDULED'),
(6, 1, DATE_ADD(CURDATE(), INTERVAL 8 DAY), '08:30:00', '14:30:00', 1400.00, 'SCHEDULED');

-- ============================================================
-- Seats for each bus
-- ============================================================
-- Bus 1: Express Travels (AC) - 40 seats
INSERT INTO seats (bus_id, seat_number, seat_type) VALUES
(1, 'A1',  'WINDOW'),  (1, 'A2',  'AISLE'),   (1, 'A3',  'WINDOW'),  (1, 'A4',  'AISLE'),
(1, 'A5',  'WINDOW'),  (1, 'A6',  'AISLE'),   (1, 'A7',  'WINDOW'),  (1, 'A8',  'AISLE'),
(1, 'A9',  'WINDOW'),  (1, 'A10', 'AISLE'),
(1, 'B1',  'WINDOW'),  (1, 'B2',  'AISLE'),   (1, 'B3',  'WINDOW'),  (1, 'B4',  'AISLE'),
(1, 'B5',  'WINDOW'),  (1, 'B6',  'AISLE'),   (1, 'B7',  'WINDOW'),  (1, 'B8',  'AISLE'),
(1, 'B9',  'WINDOW'),  (1, 'B10', 'AISLE'),
(1, 'C1',  'MIDDLE'),  (1, 'C2',  'MIDDLE'),  (1, 'C3',  'MIDDLE'),  (1, 'C4',  'MIDDLE'),
(1, 'C5',  'MIDDLE'),  (1, 'C6',  'MIDDLE'),  (1, 'C7',  'MIDDLE'),  (1, 'C8',  'MIDDLE'),
(1, 'C9',  'MIDDLE'),  (1, 'C10', 'MIDDLE'),
(1, 'D1',  'WINDOW'),  (1, 'D2',  'AISLE'),   (1, 'D3',  'WINDOW'),  (1, 'D4',  'AISLE'),
(1, 'D5',  'WINDOW'),  (1, 'D6',  'AISLE'),   (1, 'D7',  'WINDOW'),  (1, 'D8',  'AISLE'),
(1, 'D9',  'WINDOW'),  (1, 'D10', 'AISLE');

-- Bus 2: City Express (NON_AC) - 45 seats
INSERT INTO seats (bus_id, seat_number, seat_type) VALUES
(2, 'A1',  'WINDOW'),  (2, 'A2',  'AISLE'),   (2, 'A3',  'WINDOW'),  (2, 'A4',  'AISLE'),
(2, 'A5',  'WINDOW'),  (2, 'A6',  'AISLE'),   (2, 'A7',  'WINDOW'),  (2, 'A8',  'AISLE'),
(2, 'A9',  'WINDOW'),  (2, 'A10', 'AISLE'),
(2, 'B1',  'WINDOW'),  (2, 'B2',  'AISLE'),   (2, 'B3',  'WINDOW'),  (2, 'B4',  'AISLE'),
(2, 'B5',  'WINDOW'),  (2, 'B6',  'AISLE'),   (2, 'B7',  'WINDOW'),  (2, 'B8',  'AISLE'),
(2, 'B9',  'WINDOW'),  (2, 'B10', 'AISLE'),
(2, 'C1',  'MIDDLE'),  (2, 'C2',  'MIDDLE'),  (2, 'C3',  'MIDDLE'),  (2, 'C4',  'MIDDLE'),
(2, 'C5',  'MIDDLE'),  (2, 'C6',  'MIDDLE'),  (2, 'C7',  'MIDDLE'),  (2, 'C8',  'MIDDLE'),
(2, 'C9',  'MIDDLE'),  (2, 'C10', 'MIDDLE'),
(2, 'D1',  'WINDOW'),  (2, 'D2',  'AISLE'),   (2, 'D3',  'WINDOW'),  (2, 'D4',  'AISLE'),
(2, 'D5',  'WINDOW'),  (2, 'D6',  'AISLE'),   (2, 'D7',  'WINDOW'),  (2, 'D8',  'AISLE'),
(2, 'D9',  'WINDOW'),  (2, 'D10', 'AISLE'),
(2, 'E1',  'WINDOW'),  (2, 'E2',  'AISLE'),   (2, 'E3',  'WINDOW'),  (2, 'E4',  'AISLE'),
(2, 'E5',  'WINDOW');

-- Bus 3: Royal Sleeper (SLEEPER) - 36 seats
INSERT INTO seats (bus_id, seat_number, seat_type) VALUES
(3, 'S1',  'SLEEPER'), (3, 'S2',  'SLEEPER'), (3, 'S3',  'SLEEPER'), (3, 'S4',  'SLEEPER'),
(3, 'S5',  'SLEEPER'), (3, 'S6',  'SLEEPER'), (3, 'S7',  'SLEEPER'), (3, 'S8',  'SLEEPER'),
(3, 'S9',  'SLEEPER'), (3, 'S10', 'SLEEPER'), (3, 'S11', 'SLEEPER'), (3, 'S12', 'SLEEPER'),
(3, 'S13', 'SLEEPER'), (3, 'S14', 'SLEEPER'), (3, 'S15', 'SLEEPER'), (3, 'S16', 'SLEEPER'),
(3, 'S17', 'SLEEPER'), (3, 'S18', 'SLEEPER'), (3, 'S19', 'SLEEPER'), (3, 'S20', 'SLEEPER'),
(3, 'S21', 'SLEEPER'), (3, 'S22', 'SLEEPER'), (3, 'S23', 'SLEEPER'), (3, 'S24', 'SLEEPER'),
(3, 'S25', 'SLEEPER'), (3, 'S26', 'SLEEPER'), (3, 'S27', 'SLEEPER'), (3, 'S28', 'SLEEPER'),
(3, 'S29', 'SLEEPER'), (3, 'S30', 'SLEEPER'), (3, 'S31', 'SLEEPER'), (3, 'S32', 'SLEEPER'),
(3, 'S33', 'SLEEPER'), (3, 'S34', 'SLEEPER'), (3, 'S35', 'SLEEPER'), (3, 'S36', 'SLEEPER');

-- Bus 4: Semi Sleeper Deluxe (SEMI_SLEEPER) - 42 seats
INSERT INTO seats (bus_id, seat_number, seat_type) VALUES
(4, 'A1',  'SEMI_SLEEPER'), (4, 'A2',  'SEMI_SLEEPER'), (4, 'A3',  'SEMI_SLEEPER'), (4, 'A4',  'SEMI_SLEEPER'),
(4, 'A5',  'SEMI_SLEEPER'), (4, 'A6',  'SEMI_SLEEPER'), (4, 'A7',  'SEMI_SLEEPER'), (4, 'A8',  'SEMI_SLEEPER'),
(4, 'A9',  'SEMI_SLEEPER'), (4, 'A10', 'SEMI_SLEEPER'),
(4, 'B1',  'SEMI_SLEEPER'), (4, 'B2',  'SEMI_SLEEPER'), (4, 'B3',  'SEMI_SLEEPER'), (4, 'B4',  'SEMI_SLEEPER'),
(4, 'B5',  'SEMI_SLEEPER'), (4, 'B6',  'SEMI_SLEEPER'), (4, 'B7',  'SEMI_SLEEPER'), (4, 'B8',  'SEMI_SLEEPER'),
(4, 'B9',  'SEMI_SLEEPER'), (4, 'B10', 'SEMI_SLEEPER'),
(4, 'C1',  'SEMI_SLEEPER'), (4, 'C2',  'SEMI_SLEEPER'), (4, 'C3',  'SEMI_SLEEPER'), (4, 'C4',  'SEMI_SLEEPER'),
(4, 'C5',  'SEMI_SLEEPER'), (4, 'C6',  'SEMI_SLEEPER'), (4, 'C7',  'SEMI_SLEEPER'), (4, 'C8',  'SEMI_SLEEPER'),
(4, 'C9',  'SEMI_SLEEPER'), (4, 'C10', 'SEMI_SLEEPER'),
(4, 'D1',  'SEMI_SLEEPER'), (4, 'D2',  'SEMI_SLEEPER'), (4, 'D3',  'SEMI_SLEEPER'), (4, 'D4',  'SEMI_SLEEPER'),
(4, 'D5',  'SEMI_SLEEPER'), (4, 'D6',  'SEMI_SLEEPER'), (4, 'D7',  'SEMI_SLEEPER'), (4, 'D8',  'SEMI_SLEEPER'),
(4, 'D9',  'SEMI_SLEEPER'), (4, 'D10', 'SEMI_SLEEPER'),
(4, 'E1',  'SEMI_SLEEPER'), (4, 'E2',  'SEMI_SLEEPER');

-- Bus 5: Sky View Double Decker (DOUBLE_DECKER) - 60 seats
INSERT INTO seats (bus_id, seat_number, seat_type, deck) VALUES
-- Lower deck
(5, 'L-A1', 'WINDOW', 'LOWER'), (5, 'L-A2', 'AISLE', 'LOWER'), (5, 'L-A3', 'WINDOW', 'LOWER'), (5, 'L-A4', 'AISLE', 'LOWER'),
(5, 'L-A5', 'WINDOW', 'LOWER'), (5, 'L-A6', 'AISLE', 'LOWER'), (5, 'L-A7', 'WINDOW', 'LOWER'), (5, 'L-A8', 'AISLE', 'LOWER'),
(5, 'L-A9', 'WINDOW', 'LOWER'), (5, 'L-A10', 'AISLE', 'LOWER'),
(5, 'L-B1', 'WINDOW', 'LOWER'), (5, 'L-B2', 'AISLE', 'LOWER'), (5, 'L-B3', 'WINDOW', 'LOWER'), (5, 'L-B4', 'AISLE', 'LOWER'),
(5, 'L-B5', 'WINDOW', 'LOWER'), (5, 'L-B6', 'AISLE', 'LOWER'), (5, 'L-B7', 'WINDOW', 'LOWER'), (5, 'L-B8', 'AISLE', 'LOWER'),
(5, 'L-B9', 'WINDOW', 'LOWER'), (5, 'L-B10', 'AISLE', 'LOWER'),
(5, 'L-C1', 'MIDDLE', 'LOWER'), (5, 'L-C2', 'MIDDLE', 'LOWER'), (5, 'L-C3', 'MIDDLE', 'LOWER'), (5, 'L-C4', 'MIDDLE', 'LOWER'),
(5, 'L-C5', 'MIDDLE', 'LOWER'), (5, 'L-C6', 'MIDDLE', 'LOWER'), (5, 'L-C7', 'MIDDLE', 'LOWER'), (5, 'L-C8', 'MIDDLE', 'LOWER'),
(5, 'L-C9', 'MIDDLE', 'LOWER'), (5, 'L-C10', 'MIDDLE', 'LOWER'),
-- Upper deck
(5, 'U-A1', 'WINDOW', 'UPPER'), (5, 'U-A2', 'AISLE', 'UPPER'), (5, 'U-A3', 'WINDOW', 'UPPER'), (5, 'U-A4', 'AISLE', 'UPPER'),
(5, 'U-A5', 'WINDOW', 'UPPER'), (5, 'U-A6', 'AISLE', 'UPPER'), (5, 'U-A7', 'WINDOW', 'UPPER'), (5, 'U-A8', 'AISLE', 'UPPER'),
(5, 'U-A9', 'WINDOW', 'UPPER'), (5, 'U-A10', 'AISLE', 'UPPER'),
(5, 'U-B1', 'WINDOW', 'UPPER'), (5, 'U-B2', 'AISLE', 'UPPER'), (5, 'U-B3', 'WINDOW', 'UPPER'), (5, 'U-B4', 'AISLE', 'UPPER'),
(5, 'U-B5', 'WINDOW', 'UPPER'), (5, 'U-B6', 'AISLE', 'UPPER'), (5, 'U-B7', 'WINDOW', 'UPPER'), (5, 'U-B8', 'AISLE', 'UPPER'),
(5, 'U-B9', 'WINDOW', 'UPPER'), (5, 'U-B10', 'AISLE', 'UPPER'),
(5, 'U-C1', 'MIDDLE', 'UPPER'), (5, 'U-C2', 'MIDDLE', 'UPPER'), (5, 'U-C3', 'MIDDLE', 'UPPER'), (5, 'U-C4', 'MIDDLE', 'UPPER'),
(5, 'U-C5', 'MIDDLE', 'UPPER'), (5, 'U-C6', 'MIDDLE', 'UPPER'), (5, 'U-C7', 'MIDDLE', 'UPPER'), (5, 'U-C8', 'MIDDLE', 'UPPER'),
(5, 'U-C9', 'MIDDLE', 'UPPER'), (5, 'U-C10', 'MIDDLE', 'UPPER');

-- Bus 6: Premium Double Decker AC (DOUBLE_DECKER_AC) - 56 seats
INSERT INTO seats (bus_id, seat_number, seat_type, deck) VALUES
-- Lower deck
(6, 'L-A1', 'WINDOW', 'LOWER'), (6, 'L-A2', 'AISLE', 'LOWER'), (6, 'L-A3', 'WINDOW', 'LOWER'), (6, 'L-A4', 'AISLE', 'LOWER'),
(6, 'L-A5', 'WINDOW', 'LOWER'), (6, 'L-A6', 'AISLE', 'LOWER'), (6, 'L-A7', 'WINDOW', 'LOWER'), (6, 'L-A8', 'AISLE', 'LOWER'),
(6, 'L-A9', 'WINDOW', 'LOWER'), (6, 'L-A10', 'AISLE', 'LOWER'),
(6, 'L-B1', 'WINDOW', 'LOWER'), (6, 'L-B2', 'AISLE', 'LOWER'), (6, 'L-B3', 'WINDOW', 'LOWER'), (6, 'L-B4', 'AISLE', 'LOWER'),
(6, 'L-B5', 'WINDOW', 'LOWER'), (6, 'L-B6', 'AISLE', 'LOWER'), (6, 'L-B7', 'WINDOW', 'LOWER'), (6, 'L-B8', 'AISLE', 'LOWER'),
(6, 'L-B9', 'WINDOW', 'LOWER'), (6, 'L-B10', 'AISLE', 'LOWER'),
(6, 'L-C1', 'MIDDLE', 'LOWER'), (6, 'L-C2', 'MIDDLE', 'LOWER'), (6, 'L-C3', 'MIDDLE', 'LOWER'), (6, 'L-C4', 'MIDDLE', 'LOWER'),
(6, 'L-C5', 'MIDDLE', 'LOWER'), (6, 'L-C6', 'MIDDLE', 'LOWER'),
-- Upper deck
(6, 'U-A1', 'WINDOW', 'UPPER'), (6, 'U-A2', 'AISLE', 'UPPER'), (6, 'U-A3', 'WINDOW', 'UPPER'), (6, 'U-A4', 'AISLE', 'UPPER'),
(6, 'U-A5', 'WINDOW', 'UPPER'), (6, 'U-A6', 'AISLE', 'UPPER'), (6, 'U-A7', 'WINDOW', 'UPPER'), (6, 'U-A8', 'AISLE', 'UPPER'),
(6, 'U-A9', 'WINDOW', 'UPPER'), (6, 'U-A10', 'AISLE', 'UPPER'),
(6, 'U-B1', 'WINDOW', 'UPPER'), (6, 'U-B2', 'AISLE', 'UPPER'), (6, 'U-B3', 'WINDOW', 'UPPER'), (6, 'U-B4', 'AISLE', 'UPPER'),
(6, 'U-B5', 'WINDOW', 'UPPER'), (6, 'U-B6', 'AISLE', 'UPPER'), (6, 'U-B7', 'WINDOW', 'UPPER'), (6, 'U-B8', 'AISLE', 'UPPER'),
(6, 'U-B9', 'WINDOW', 'UPPER'), (6, 'U-B10', 'AISLE', 'UPPER'),
(6, 'U-C1', 'MIDDLE', 'UPPER'), (6, 'U-C2', 'MIDDLE', 'UPPER'), (6, 'U-C3', 'MIDDLE', 'UPPER'), (6, 'U-C4', 'MIDDLE', 'UPPER'),
(6, 'U-C5', 'MIDDLE', 'UPPER'), (6, 'U-C6', 'MIDDLE', 'UPPER');
