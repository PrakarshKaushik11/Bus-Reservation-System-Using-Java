package com.busreservation.dao;

import com.busreservation.enums.BusStatus;
import com.busreservation.enums.BusType;
import com.busreservation.exception.DatabaseException;
import com.busreservation.model.Bus;
import com.busreservation.util.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BusDAO {

    public Long createBus(Bus bus) throws DatabaseException {
        String sql = "INSERT INTO buses (bus_number, bus_name, bus_type, total_seats, status) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setString(1, bus.getBusNumber());
            stmt.setString(2, bus.getBusName());
            stmt.setString(3, bus.getBusType().getValue());
            stmt.setInt(4, bus.getTotalSeats());
            stmt.setString(5, bus.getStatus().getValue());
            stmt.executeUpdate();
            try (ResultSet rs = stmt.getGeneratedKeys()) {
                if (rs.next()) {
                    return rs.getLong(1);
                }
            }
        } catch (SQLException e) {
            throw new DatabaseException("Failed to create bus: " + e.getMessage());
        }
        throw new DatabaseException("Failed to create bus: no generated key returned");
    }

    public Bus getBusById(Long id) throws DatabaseException {
        String sql = "SELECT * FROM buses WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setLong(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapRow(rs);
                }
            }
        } catch (SQLException e) {
            throw new DatabaseException("Failed to get bus by id: " + e.getMessage());
        }
        return null;
    }

    public List<Bus> getAllBuses() throws DatabaseException {
        List<Bus> buses = new ArrayList<>();
        String sql = "SELECT * FROM buses";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                buses.add(mapRow(rs));
            }
        } catch (SQLException e) {
            throw new DatabaseException("Failed to get all buses: " + e.getMessage());
        }
        return buses;
    }

    public List<Bus> getActiveBuses() throws DatabaseException {
        List<Bus> buses = new ArrayList<>();
        String sql = "SELECT * FROM buses WHERE status = 'ACTIVE'";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                buses.add(mapRow(rs));
            }
        } catch (SQLException e) {
            throw new DatabaseException("Failed to get active buses: " + e.getMessage());
        }
        return buses;
    }

    public void updateBus(Bus bus) throws DatabaseException {
        String sql = "UPDATE buses SET bus_number = ?, bus_name = ?, bus_type = ?, total_seats = ?, status = ?, updated_at = NOW() WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, bus.getBusNumber());
            stmt.setString(2, bus.getBusName());
            stmt.setString(3, bus.getBusType().getValue());
            stmt.setInt(4, bus.getTotalSeats());
            stmt.setString(5, bus.getStatus().getValue());
            stmt.setLong(6, bus.getId());
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new DatabaseException("Failed to update bus: " + e.getMessage());
        }
    }

    public void updateBusStatus(Long id, String status) throws DatabaseException {
        String sql = "UPDATE buses SET status = ?, updated_at = NOW() WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, status);
            stmt.setLong(2, id);
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new DatabaseException("Failed to update bus status: " + e.getMessage());
        }
    }

    public void deleteBus(Long id) throws DatabaseException {
        String sql = "DELETE FROM buses WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setLong(1, id);
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new DatabaseException("Failed to delete bus: " + e.getMessage());
        }
    }

    public boolean existsByBusNumber(String busNumber) throws DatabaseException {
        String sql = "SELECT COUNT(*) FROM buses WHERE bus_number = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, busNumber);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1) > 0;
                }
            }
        } catch (SQLException e) {
            throw new DatabaseException("Failed to check bus number existence: " + e.getMessage());
        }
        return false;
    }

    private Bus mapRow(ResultSet rs) throws SQLException {
        Bus bus = new Bus();
        bus.setId(rs.getLong("id"));
        bus.setBusNumber(rs.getString("bus_number"));
        bus.setBusName(rs.getString("bus_name"));
        bus.setBusType(BusType.fromValue(rs.getString("bus_type")));
        bus.setTotalSeats(rs.getInt("total_seats"));
        bus.setStatus(BusStatus.fromValue(rs.getString("status")));
        Timestamp createdAt = rs.getTimestamp("created_at");
        if (createdAt != null) {
            bus.setCreatedAt(createdAt.toLocalDateTime());
        }
        Timestamp updatedAt = rs.getTimestamp("updated_at");
        if (updatedAt != null) {
            bus.setUpdatedAt(updatedAt.toLocalDateTime());
        }
        return bus;
    }
}
