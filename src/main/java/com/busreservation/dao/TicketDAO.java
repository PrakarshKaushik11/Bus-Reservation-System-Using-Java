package com.busreservation.dao;

import com.busreservation.enums.TicketStatus;
import com.busreservation.exception.DatabaseException;
import com.busreservation.model.Ticket;
import com.busreservation.util.DatabaseConnection;

import java.sql.*;

public class TicketDAO {

    public Long createTicket(Ticket ticket) throws DatabaseException {
        String sql = "INSERT INTO tickets (booking_id, ticket_number, status) VALUES (?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setLong(1, ticket.getBookingId());
            stmt.setString(2, ticket.getTicketNumber());
            stmt.setString(3, ticket.getStatus().getValue());
            stmt.executeUpdate();
            try (ResultSet rs = stmt.getGeneratedKeys()) {
                if (rs.next()) {
                    return rs.getLong(1);
                }
            }
        } catch (SQLException e) {
            throw new DatabaseException("Failed to create ticket: " + e.getMessage());
        }
        throw new DatabaseException("Failed to create ticket: no generated key returned");
    }

    public Ticket getTicketById(Long id) throws DatabaseException {
        String sql = "SELECT * FROM tickets WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setLong(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapRow(rs);
                }
            }
        } catch (SQLException e) {
            throw new DatabaseException("Failed to get ticket by id: " + e.getMessage());
        }
        return null;
    }

    public Ticket getTicketByBookingId(Long bookingId) throws DatabaseException {
        String sql = "SELECT * FROM tickets WHERE booking_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setLong(1, bookingId);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapRow(rs);
                }
            }
        } catch (SQLException e) {
            throw new DatabaseException("Failed to get ticket by booking id: " + e.getMessage());
        }
        return null;
    }

    public Ticket getTicketByNumber(String ticketNumber) throws DatabaseException {
        String sql = "SELECT * FROM tickets WHERE ticket_number = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, ticketNumber);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapRow(rs);
                }
            }
        } catch (SQLException e) {
            throw new DatabaseException("Failed to get ticket by number: " + e.getMessage());
        }
        return null;
    }

    public void updateTicketStatus(Long id, String status) throws DatabaseException {
        String sql = "UPDATE tickets SET status = ? WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, status);
            stmt.setLong(2, id);
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new DatabaseException("Failed to update ticket status: " + e.getMessage());
        }
    }

    public void deleteTicketsByBookingId(Long bookingId) throws DatabaseException {
        String sql = "DELETE FROM tickets WHERE booking_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setLong(1, bookingId);
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new DatabaseException("Failed to delete tickets by booking id: " + e.getMessage());
        }
    }

    private Ticket mapRow(ResultSet rs) throws SQLException {
        Ticket ticket = new Ticket();
        ticket.setId(rs.getLong("id"));
        ticket.setBookingId(rs.getLong("booking_id"));
        ticket.setTicketNumber(rs.getString("ticket_number"));
        Timestamp issuedAt = rs.getTimestamp("issued_at");
        if (issuedAt != null) {
            ticket.setIssuedAt(issuedAt.toLocalDateTime());
        }
        ticket.setStatus(TicketStatus.fromValue(rs.getString("status")));
        return ticket;
    }
}