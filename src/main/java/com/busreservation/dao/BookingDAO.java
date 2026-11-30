package com.busreservation.dao;

import com.busreservation.enums.BookingStatus;
import com.busreservation.exception.DatabaseException;
import com.busreservation.exception.SeatAlreadyBookedException;
import com.busreservation.model.*;
import com.busreservation.util.DatabaseConnection;

import java.math.BigDecimal;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BookingDAO {

    public Long createBooking(Booking booking) throws DatabaseException, SeatAlreadyBookedException {
        String sql = "INSERT INTO bookings (booking_reference, user_id, schedule_id, seat_id, passenger_name, passenger_age, passenger_gender, total_amount, status) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setString(1, booking.getBookingReference());
            stmt.setLong(2, booking.getUserId());
            stmt.setLong(3, booking.getScheduleId());
            stmt.setLong(4, booking.getSeatId());
            stmt.setString(5, booking.getPassengerName());
            stmt.setInt(6, booking.getPassengerAge());
            stmt.setString(7, booking.getPassengerGender());
            stmt.setBigDecimal(8, booking.getTotalAmount());
            stmt.setString(9, booking.getStatus().getValue());
            stmt.executeUpdate();
            try (ResultSet rs = stmt.getGeneratedKeys()) {
                if (rs.next()) {
                    return rs.getLong(1);
                }
            }
        } catch (SQLIntegrityConstraintViolationException e) {
            if (e.getErrorCode() == 1062) {
                throw new SeatAlreadyBookedException("Seat is already booked for this schedule");
            }
            throw new DatabaseException("Failed to create booking: " + e.getMessage());
        } catch (SQLException e) {
            throw new DatabaseException("Failed to create booking: " + e.getMessage());
        }
        throw new DatabaseException("Failed to create booking: no generated key returned");
    }

    public Booking getBookingById(Long id) throws DatabaseException {
        String sql = "SELECT b.*, u.full_name AS user_name, u.email AS user_email, " +
                "s.travel_date, s.departure_time, s.arrival_time, s.fare AS schedule_fare, " +
                "st.seat_number, st.seat_type, " +
                "bus.id AS bus_id, bus.bus_number, bus.bus_name, bus.bus_type, " +
                "r.source, r.destination, r.distance_km, r.estimated_duration_minutes " +
                "FROM bookings b " +
                "JOIN users u ON b.user_id = u.id " +
                "JOIN schedules s ON b.schedule_id = s.id " +
                "JOIN seats st ON b.seat_id = st.id " +
                "JOIN buses bus ON s.bus_id = bus.id " +
                "JOIN routes r ON s.route_id = r.id " +
                "WHERE b.id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setLong(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapRowWithJoins(rs);
                }
            }
        } catch (SQLException e) {
            throw new DatabaseException("Failed to get booking by id: " + e.getMessage());
        }
        return null;
    }

    public Booking getBookingByReference(String reference) throws DatabaseException {
        String sql = "SELECT b.*, u.full_name AS user_name, u.email AS user_email, " +
                "s.travel_date, s.departure_time, s.arrival_time, s.fare AS schedule_fare, " +
                "st.seat_number, st.seat_type, " +
                "bus.id AS bus_id, bus.bus_number, bus.bus_name, bus.bus_type, " +
                "r.source, r.destination, r.distance_km, r.estimated_duration_minutes " +
                "FROM bookings b " +
                "JOIN users u ON b.user_id = u.id " +
                "JOIN schedules s ON b.schedule_id = s.id " +
                "JOIN seats st ON b.seat_id = st.id " +
                "JOIN buses bus ON s.bus_id = bus.id " +
                "JOIN routes r ON s.route_id = r.id " +
                "WHERE b.booking_reference = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, reference);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapRowWithJoins(rs);
                }
            }
        } catch (SQLException e) {
            throw new DatabaseException("Failed to get booking by reference: " + e.getMessage());
        }
        return null;
    }

    public List<Booking> getBookingsByUserId(Long userId) throws DatabaseException {
        List<Booking> bookings = new ArrayList<>();
        String sql = "SELECT b.*, u.full_name AS user_name, u.email AS user_email, " +
                "s.travel_date, s.departure_time, s.arrival_time, s.fare AS schedule_fare, " +
                "st.seat_number, st.seat_type, " +
                "bus.id AS bus_id, bus.bus_number, bus.bus_name, bus.bus_type, " +
                "r.source, r.destination, r.distance_km, r.estimated_duration_minutes " +
                "FROM bookings b " +
                "JOIN users u ON b.user_id = u.id " +
                "JOIN schedules s ON b.schedule_id = s.id " +
                "JOIN seats st ON b.seat_id = st.id " +
                "JOIN buses bus ON s.bus_id = bus.id " +
                "JOIN routes r ON s.route_id = r.id " +
                "WHERE b.user_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setLong(1, userId);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    bookings.add(mapRowWithJoins(rs));
                }
            }
        } catch (SQLException e) {
            throw new DatabaseException("Failed to get bookings by user id: " + e.getMessage());
        }
        return bookings;
    }

    public List<Booking> getBookingsByScheduleId(Long scheduleId) throws DatabaseException {
        List<Booking> bookings = new ArrayList<>();
        String sql = "SELECT b.*, u.full_name AS user_name, u.email AS user_email, " +
                "s.travel_date, s.departure_time, s.arrival_time, s.fare AS schedule_fare, " +
                "st.seat_number, st.seat_type, " +
                "bus.id AS bus_id, bus.bus_number, bus.bus_name, bus.bus_type, " +
                "r.source, r.destination, r.distance_km, r.estimated_duration_minutes " +
                "FROM bookings b " +
                "JOIN users u ON b.user_id = u.id " +
                "JOIN schedules s ON b.schedule_id = s.id " +
                "JOIN seats st ON b.seat_id = st.id " +
                "JOIN buses bus ON s.bus_id = bus.id " +
                "JOIN routes r ON s.route_id = r.id " +
                "WHERE b.schedule_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setLong(1, scheduleId);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    bookings.add(mapRowWithJoins(rs));
                }
            }
        } catch (SQLException e) {
            throw new DatabaseException("Failed to get bookings by schedule id: " + e.getMessage());
        }
        return bookings;
    }

    public List<Booking> getAllBookings() throws DatabaseException {
        List<Booking> bookings = new ArrayList<>();
        String sql = "SELECT b.*, u.full_name AS user_name, u.email AS user_email, " +
                "s.travel_date, s.departure_time, s.arrival_time, s.fare AS schedule_fare, " +
                "st.seat_number, st.seat_type, " +
                "bus.id AS bus_id, bus.bus_number, bus.bus_name, bus.bus_type, " +
                "r.source, r.destination, r.distance_km, r.estimated_duration_minutes " +
                "FROM bookings b " +
                "JOIN users u ON b.user_id = u.id " +
                "JOIN schedules s ON b.schedule_id = s.id " +
                "JOIN seats st ON b.seat_id = st.id " +
                "JOIN buses bus ON s.bus_id = bus.id " +
                "JOIN routes r ON s.route_id = r.id";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                bookings.add(mapRowWithJoins(rs));
            }
        } catch (SQLException e) {
            throw new DatabaseException("Failed to get all bookings: " + e.getMessage());
        }
        return bookings;
    }

    public void updateBookingStatus(Long id, String status) throws DatabaseException {
        String sql = "UPDATE bookings SET status = ?, updated_at = NOW() WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, status);
            stmt.setLong(2, id);
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new DatabaseException("Failed to update booking status: " + e.getMessage());
        }
    }

    public void deleteBooking(Long id) throws DatabaseException {
        String sql = "DELETE FROM bookings WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setLong(1, id);
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new DatabaseException("Failed to delete booking: " + e.getMessage());
        }
    }

    public List<Long> getBookingIdsByScheduleId(Long scheduleId) throws DatabaseException {
        List<Long> ids = new ArrayList<>();
        String sql = "SELECT id FROM bookings WHERE schedule_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setLong(1, scheduleId);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    ids.add(rs.getLong(1));
                }
            }
        } catch (SQLException e) {
            throw new DatabaseException("Failed to get booking ids by schedule: " + e.getMessage());
        }
        return ids;
    }

    public List<Long> getBookingIdsByUserId(Long userId) throws DatabaseException {
        List<Long> ids = new ArrayList<>();
        String sql = "SELECT id FROM bookings WHERE user_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setLong(1, userId);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    ids.add(rs.getLong(1));
                }
            }
        } catch (SQLException e) {
            throw new DatabaseException("Failed to get booking ids by user: " + e.getMessage());
        }
        return ids;
    }

    public boolean isSeatBooked(Long scheduleId, Long seatId) throws DatabaseException {
        String sql = "SELECT COUNT(*) FROM bookings WHERE schedule_id = ? AND seat_id = ? AND status IN ('CONFIRMED', 'PENDING')";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setLong(1, scheduleId);
            stmt.setLong(2, seatId);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1) > 0;
                }
            }
        } catch (SQLException e) {
            throw new DatabaseException("Failed to check if seat is booked: " + e.getMessage());
        }
        return false;
    }

    private Booking mapRow(ResultSet rs) throws SQLException {
        Booking booking = new Booking();
        booking.setId(rs.getLong("id"));
        booking.setBookingReference(rs.getString("booking_reference"));
        booking.setUserId(rs.getLong("user_id"));
        booking.setScheduleId(rs.getLong("schedule_id"));
        booking.setSeatId(rs.getLong("seat_id"));
        booking.setPassengerName(rs.getString("passenger_name"));
        booking.setPassengerAge(rs.getInt("passenger_age"));
        booking.setPassengerGender(rs.getString("passenger_gender"));
        Timestamp bookingDate = rs.getTimestamp("booking_date");
        if (bookingDate != null) {
            booking.setBookingDate(bookingDate.toLocalDateTime());
        }
        booking.setTotalAmount(rs.getBigDecimal("total_amount"));
        booking.setStatus(BookingStatus.fromValue(rs.getString("status")));
        Timestamp createdAt = rs.getTimestamp("created_at");
        if (createdAt != null) {
            booking.setCreatedAt(createdAt.toLocalDateTime());
        }
        Timestamp updatedAt = rs.getTimestamp("updated_at");
        if (updatedAt != null) {
            booking.setUpdatedAt(updatedAt.toLocalDateTime());
        }
        return booking;
    }

    private Booking mapRowWithJoins(ResultSet rs) throws SQLException {
        Booking booking = mapRow(rs);

        User user = new User();
        user.setId(booking.getUserId());
        user.setFullName(rs.getString("user_name"));
        user.setEmail(rs.getString("user_email"));
        booking.setUser(user);

        Schedule schedule = new Schedule();
        schedule.setId(booking.getScheduleId());
        schedule.setBusId(rs.getLong("bus_id"));
        schedule.setTravelDate(rs.getDate("travel_date").toLocalDate());
        schedule.setDepartureTime(rs.getTime("departure_time").toLocalTime());
        schedule.setArrivalTime(rs.getTime("arrival_time").toLocalTime());
        schedule.setFare(rs.getBigDecimal("schedule_fare"));

        Bus bus = new Bus();
        bus.setId(rs.getLong("bus_id"));
        bus.setBusNumber(rs.getString("bus_number"));
        bus.setBusName(rs.getString("bus_name"));
        bus.setBusType(com.busreservation.enums.BusType.fromValue(rs.getString("bus_type")));
        schedule.setBus(bus);

        Route route = new Route();
        route.setSource(rs.getString("source"));
        route.setDestination(rs.getString("destination"));
        route.setDistanceKm(rs.getBigDecimal("distance_km"));
        route.setEstimatedDurationMinutes(rs.getInt("estimated_duration_minutes"));
        schedule.setRoute(route);

        booking.setSchedule(schedule);

        Seat seat = new Seat();
        seat.setId(booking.getSeatId());
        seat.setSeatNumber(rs.getString("seat_number"));
        seat.setSeatType(com.busreservation.enums.SeatType.fromValue(rs.getString("seat_type")));
        booking.setSeat(seat);

        return booking;
    }
}
