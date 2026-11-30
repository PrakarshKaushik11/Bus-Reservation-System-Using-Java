package com.busreservation.dao;

import com.busreservation.enums.SeatType;
import com.busreservation.exception.DatabaseException;
import com.busreservation.model.Seat;
import com.busreservation.util.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SeatDAO {

    public Long createSeat(Seat seat) throws DatabaseException {
        String sql = "INSERT INTO seats (bus_id, seat_number, seat_type, deck) VALUES (?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setLong(1, seat.getBusId());
            stmt.setString(2, seat.getSeatNumber());
            stmt.setString(3, seat.getSeatType().getValue());
            stmt.setString(4, seat.getDeck() != null ? seat.getDeck() : "MAIN");
            stmt.executeUpdate();
            try (ResultSet rs = stmt.getGeneratedKeys()) {
                if (rs.next()) {
                    return rs.getLong(1);
                }
            }
        } catch (SQLException e) {
            throw new DatabaseException("Failed to create seat: " + e.getMessage());
        }
        throw new DatabaseException("Failed to create seat: no generated key returned");
    }

    public Seat getSeatById(Long id) throws DatabaseException {
        String sql = "SELECT * FROM seats WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setLong(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapRow(rs);
                }
            }
        } catch (SQLException e) {
            throw new DatabaseException("Failed to get seat by id: " + e.getMessage());
        }
        return null;
    }

    public List<Seat> getSeatsByBusId(Long busId) throws DatabaseException {
        List<Seat> seats = new ArrayList<>();
        String sql = "SELECT * FROM seats WHERE bus_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setLong(1, busId);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    seats.add(mapRow(rs));
                }
            }
        } catch (SQLException e) {
            throw new DatabaseException("Failed to get seats by bus id: " + e.getMessage());
        }
        return seats;
    }

    public void deleteSeatsByBusId(Long busId) throws DatabaseException {
        String sql = "DELETE FROM seats WHERE bus_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setLong(1, busId);
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new DatabaseException("Failed to delete seats by bus id: " + e.getMessage());
        }
    }

    public List<Long> getSeatIdsByBusId(Long busId) throws DatabaseException {
        List<Long> ids = new ArrayList<>();
        String sql = "SELECT id FROM seats WHERE bus_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setLong(1, busId);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    ids.add(rs.getLong(1));
                }
            }
        } catch (SQLException e) {
            throw new DatabaseException("Failed to get seat ids by bus id: " + e.getMessage());
        }
        return ids;
    }

    public List<Seat> getAvailableSeats(Long scheduleId) throws DatabaseException {
        List<Seat> seats = new ArrayList<>();
        String sql = "SELECT st.* FROM seats st " +
                "WHERE st.bus_id = (SELECT bus_id FROM schedules WHERE id = ?) " +
                "AND st.id NOT IN (" +
                "    SELECT b.seat_id FROM bookings b " +
                "    WHERE b.schedule_id = ? AND b.status IN ('CONFIRMED', 'PENDING')" +
                ")";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setLong(1, scheduleId);
            stmt.setLong(2, scheduleId);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    seats.add(mapRow(rs));
                }
            }
        } catch (SQLException e) {
            throw new DatabaseException("Failed to get available seats: " + e.getMessage());
        }
        return seats;
    }

    public List<Seat> getBookedSeats(Long scheduleId) throws DatabaseException {
        List<Seat> seats = new ArrayList<>();
        String sql = "SELECT st.* FROM seats st " +
                "WHERE st.bus_id = (SELECT bus_id FROM schedules WHERE id = ?) " +
                "AND st.id IN (" +
                "    SELECT b.seat_id FROM bookings b " +
                "    WHERE b.schedule_id = ? AND b.status IN ('CONFIRMED', 'PENDING')" +
                ")";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setLong(1, scheduleId);
            stmt.setLong(2, scheduleId);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    seats.add(mapRow(rs));
                }
            }
        } catch (SQLException e) {
            throw new DatabaseException("Failed to get booked seats: " + e.getMessage());
        }
        return seats;
    }

    public boolean isSeatAvailable(Long scheduleId, Long seatId) throws DatabaseException {
        String sql = "SELECT COUNT(*) FROM bookings WHERE schedule_id = ? AND seat_id = ? AND status IN ('CONFIRMED', 'PENDING')";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setLong(1, scheduleId);
            stmt.setLong(2, seatId);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1) == 0;
                }
            }
        } catch (SQLException e) {
            throw new DatabaseException("Failed to check seat availability: " + e.getMessage());
        }
        return false;
    }

    public List<Seat> getSeatsByBusAndDeck(Long busId, String deck) throws DatabaseException {
        List<Seat> seats = new ArrayList<>();
        String sql = "SELECT * FROM seats WHERE bus_id = ? AND deck = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setLong(1, busId);
            stmt.setString(2, deck);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    seats.add(mapRow(rs));
                }
            }
        } catch (SQLException e) {
            throw new DatabaseException("Failed to get seats by bus and deck: " + e.getMessage());
        }
        return seats;
    }

    private Seat mapRow(ResultSet rs) throws SQLException {
        Seat seat = new Seat();
        seat.setId(rs.getLong("id"));
        seat.setBusId(rs.getLong("bus_id"));
        seat.setSeatNumber(rs.getString("seat_number"));
        seat.setSeatType(SeatType.fromValue(rs.getString("seat_type")));
        seat.setDeck(rs.getString("deck"));
        Timestamp createdAt = rs.getTimestamp("created_at");
        if (createdAt != null) {
            seat.setCreatedAt(createdAt.toLocalDateTime());
        }
        return seat;
    }
}
