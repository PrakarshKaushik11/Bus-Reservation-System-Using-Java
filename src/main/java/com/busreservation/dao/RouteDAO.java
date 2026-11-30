package com.busreservation.dao;

import com.busreservation.enums.RouteStatus;
import com.busreservation.exception.DatabaseException;
import com.busreservation.model.Route;
import com.busreservation.util.DatabaseConnection;

import java.math.BigDecimal;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class RouteDAO {

    public Long createRoute(Route route) throws DatabaseException {
        String sql = "INSERT INTO routes (source, destination, distance_km, estimated_duration_minutes, status) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setString(1, route.getSource());
            stmt.setString(2, route.getDestination());
            stmt.setBigDecimal(3, route.getDistanceKm());
            stmt.setInt(4, route.getEstimatedDurationMinutes());
            stmt.setString(5, route.getStatus().getValue());
            stmt.executeUpdate();
            try (ResultSet rs = stmt.getGeneratedKeys()) {
                if (rs.next()) {
                    return rs.getLong(1);
                }
            }
        } catch (SQLException e) {
            throw new DatabaseException("Failed to create route: " + e.getMessage());
        }
        throw new DatabaseException("Failed to create route: no generated key returned");
    }

    public Route getRouteById(Long id) throws DatabaseException {
        String sql = "SELECT * FROM routes WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setLong(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapRow(rs);
                }
            }
        } catch (SQLException e) {
            throw new DatabaseException("Failed to get route by id: " + e.getMessage());
        }
        return null;
    }

    public List<Route> getAllRoutes() throws DatabaseException {
        List<Route> routes = new ArrayList<>();
        String sql = "SELECT * FROM routes";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                routes.add(mapRow(rs));
            }
        } catch (SQLException e) {
            throw new DatabaseException("Failed to get all routes: " + e.getMessage());
        }
        return routes;
    }

    public List<Route> getActiveRoutes() throws DatabaseException {
        List<Route> routes = new ArrayList<>();
        String sql = "SELECT * FROM routes WHERE status = 'ACTIVE'";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                routes.add(mapRow(rs));
            }
        } catch (SQLException e) {
            throw new DatabaseException("Failed to get active routes: " + e.getMessage());
        }
        return routes;
    }

    public void updateRoute(Route route) throws DatabaseException {
        String sql = "UPDATE routes SET source = ?, destination = ?, distance_km = ?, estimated_duration_minutes = ?, status = ?, updated_at = NOW() WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, route.getSource());
            stmt.setString(2, route.getDestination());
            stmt.setBigDecimal(3, route.getDistanceKm());
            stmt.setInt(4, route.getEstimatedDurationMinutes());
            stmt.setString(5, route.getStatus().getValue());
            stmt.setLong(6, route.getId());
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new DatabaseException("Failed to update route: " + e.getMessage());
        }
    }

    public void updateRouteStatus(Long id, String status) throws DatabaseException {
        String sql = "UPDATE routes SET status = ?, updated_at = NOW() WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, status);
            stmt.setLong(2, id);
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new DatabaseException("Failed to update route status: " + e.getMessage());
        }
    }

    public void deleteRoute(Long id) throws DatabaseException {
        String sql = "DELETE FROM routes WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setLong(1, id);
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new DatabaseException("Failed to delete route: " + e.getMessage());
        }
    }

    private Route mapRow(ResultSet rs) throws SQLException {
        Route route = new Route();
        route.setId(rs.getLong("id"));
        route.setSource(rs.getString("source"));
        route.setDestination(rs.getString("destination"));
        route.setDistanceKm(rs.getBigDecimal("distance_km"));
        route.setEstimatedDurationMinutes(rs.getInt("estimated_duration_minutes"));
        route.setStatus(RouteStatus.fromValue(rs.getString("status")));
        Timestamp createdAt = rs.getTimestamp("created_at");
        if (createdAt != null) {
            route.setCreatedAt(createdAt.toLocalDateTime());
        }
        Timestamp updatedAt = rs.getTimestamp("updated_at");
        if (updatedAt != null) {
            route.setUpdatedAt(updatedAt.toLocalDateTime());
        }
        return route;
    }
}
