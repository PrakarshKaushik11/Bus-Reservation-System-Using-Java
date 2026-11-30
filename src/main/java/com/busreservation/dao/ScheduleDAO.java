package com.busreservation.dao;

import com.busreservation.enums.ScheduleStatus;
import com.busreservation.exception.DatabaseException;
import com.busreservation.model.Bus;
import com.busreservation.model.Route;
import com.busreservation.model.Schedule;
import com.busreservation.util.DatabaseConnection;

import java.math.BigDecimal;
import java.sql.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class ScheduleDAO {

    public Long createSchedule(Schedule schedule) throws DatabaseException {
        String sql = "INSERT INTO schedules (bus_id, route_id, travel_date, departure_time, arrival_time, fare, status) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setLong(1, schedule.getBusId());
            stmt.setLong(2, schedule.getRouteId());
            stmt.setDate(3, Date.valueOf(schedule.getTravelDate()));
            stmt.setTime(4, Time.valueOf(schedule.getDepartureTime()));
            stmt.setTime(5, Time.valueOf(schedule.getArrivalTime()));
            stmt.setBigDecimal(6, schedule.getFare());
            stmt.setString(7, schedule.getStatus().getValue());
            stmt.executeUpdate();
            try (ResultSet rs = stmt.getGeneratedKeys()) {
                if (rs.next()) {
                    return rs.getLong(1);
                }
            }
        } catch (SQLException e) {
            throw new DatabaseException("Failed to create schedule: " + e.getMessage());
        }
        throw new DatabaseException("Failed to create schedule: no generated key returned");
    }

    public Schedule getScheduleById(Long id) throws DatabaseException {
        String sql = "SELECT s.*, b.bus_number, b.bus_name, b.bus_type, b.total_seats, r.source, r.destination, r.distance_km, r.estimated_duration_minutes " +
                "FROM schedules s JOIN buses b ON s.bus_id = b.id JOIN routes r ON s.route_id = r.id WHERE s.id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setLong(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapRowWithJoins(rs);
                }
            }
        } catch (SQLException e) {
            throw new DatabaseException("Failed to get schedule by id: " + e.getMessage());
        }
        return null;
    }

    public List<Schedule> getAllSchedules() throws DatabaseException {
        List<Schedule> schedules = new ArrayList<>();
        String sql = "SELECT s.*, b.bus_number, b.bus_name, b.bus_type, b.total_seats, r.source, r.destination, r.distance_km, r.estimated_duration_minutes " +
                "FROM schedules s JOIN buses b ON s.bus_id = b.id JOIN routes r ON s.route_id = r.id";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                schedules.add(mapRowWithJoins(rs));
            }
        } catch (SQLException e) {
            throw new DatabaseException("Failed to get all schedules: " + e.getMessage());
        }
        return schedules;
    }

    public List<Schedule> getAvailableSchedules(String source, String destination, String travelDate) throws DatabaseException {
        List<Schedule> schedules = new ArrayList<>();
        String sql = "SELECT s.*, b.bus_number, b.bus_name, b.bus_type, b.total_seats, r.source, r.destination, r.distance_km, r.estimated_duration_minutes " +
                "FROM schedules s " +
                "JOIN buses b ON s.bus_id = b.id " +
                "JOIN routes r ON s.route_id = r.id " +
                "WHERE r.source = ? AND r.destination = ? AND s.travel_date = ? AND s.status = 'SCHEDULED' AND b.status = 'ACTIVE'";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, source);
            stmt.setString(2, destination);
            stmt.setDate(3, Date.valueOf(LocalDate.parse(travelDate)));
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    schedules.add(mapRowWithJoins(rs));
                }
            }
        } catch (SQLException e) {
            throw new DatabaseException("Failed to get available schedules: " + e.getMessage());
        }
        return schedules;
    }

    public void updateSchedule(Schedule schedule) throws DatabaseException {
        String sql = "UPDATE schedules SET bus_id = ?, route_id = ?, travel_date = ?, departure_time = ?, arrival_time = ?, fare = ?, status = ?, updated_at = NOW() WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setLong(1, schedule.getBusId());
            stmt.setLong(2, schedule.getRouteId());
            stmt.setDate(3, Date.valueOf(schedule.getTravelDate()));
            stmt.setTime(4, Time.valueOf(schedule.getDepartureTime()));
            stmt.setTime(5, Time.valueOf(schedule.getArrivalTime()));
            stmt.setBigDecimal(6, schedule.getFare());
            stmt.setString(7, schedule.getStatus().getValue());
            stmt.setLong(8, schedule.getId());
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new DatabaseException("Failed to update schedule: " + e.getMessage());
        }
    }

    public void updateScheduleStatus(Long id, String status) throws DatabaseException {
        String sql = "UPDATE schedules SET status = ?, updated_at = NOW() WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, status);
            stmt.setLong(2, id);
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new DatabaseException("Failed to update schedule status: " + e.getMessage());
        }
    }

    public void deleteSchedule(Long id) throws DatabaseException {
        String sql = "DELETE FROM schedules WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setLong(1, id);
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new DatabaseException("Failed to delete schedule: " + e.getMessage());
        }
    }

    private Schedule mapRow(ResultSet rs) throws SQLException {
        Schedule schedule = new Schedule();
        schedule.setId(rs.getLong("id"));
        schedule.setBusId(rs.getLong("bus_id"));
        schedule.setRouteId(rs.getLong("route_id"));
        schedule.setTravelDate(rs.getDate("travel_date").toLocalDate());
        schedule.setDepartureTime(rs.getTime("departure_time").toLocalTime());
        schedule.setArrivalTime(rs.getTime("arrival_time").toLocalTime());
        schedule.setFare(rs.getBigDecimal("fare"));
        schedule.setStatus(ScheduleStatus.fromValue(rs.getString("status")));
        Timestamp createdAt = rs.getTimestamp("created_at");
        if (createdAt != null) {
            schedule.setCreatedAt(createdAt.toLocalDateTime());
        }
        Timestamp updatedAt = rs.getTimestamp("updated_at");
        if (updatedAt != null) {
            schedule.setUpdatedAt(updatedAt.toLocalDateTime());
        }
        return schedule;
    }

    private Schedule mapRowWithJoins(ResultSet rs) throws SQLException {
        Schedule schedule = mapRow(rs);

        Bus bus = new Bus();
        bus.setId(schedule.getBusId());
        bus.setBusNumber(rs.getString("bus_number"));
        bus.setBusName(rs.getString("bus_name"));
        bus.setBusType(com.busreservation.enums.BusType.fromValue(rs.getString("bus_type")));
        bus.setTotalSeats(rs.getInt("total_seats"));
        schedule.setBus(bus);

        Route route = new Route();
        route.setId(schedule.getRouteId());
        route.setSource(rs.getString("source"));
        route.setDestination(rs.getString("destination"));
        route.setDistanceKm(rs.getBigDecimal("distance_km"));
        route.setEstimatedDurationMinutes(rs.getInt("estimated_duration_minutes"));
        schedule.setRoute(route);

        return schedule;
    }
}
