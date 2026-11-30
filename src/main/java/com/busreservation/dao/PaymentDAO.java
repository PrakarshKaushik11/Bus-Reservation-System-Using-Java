package com.busreservation.dao;

import com.busreservation.enums.PaymentMethod;
import com.busreservation.enums.PaymentStatus;
import com.busreservation.exception.DatabaseException;
import com.busreservation.model.Payment;
import com.busreservation.util.DatabaseConnection;

import java.math.BigDecimal;
import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class PaymentDAO {

    public Long createPayment(Payment payment) throws DatabaseException {
        String sql = "INSERT INTO payments (booking_id, payment_reference, payment_method, amount, status, payment_date) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setLong(1, payment.getBookingId());
            stmt.setString(2, payment.getPaymentReference());
            stmt.setString(3, payment.getPaymentMethod().getValue());
            stmt.setBigDecimal(4, payment.getAmount());
            stmt.setString(5, payment.getStatus().getValue());
            stmt.setTimestamp(6, payment.getPaymentDate() != null ? Timestamp.valueOf(payment.getPaymentDate()) : Timestamp.valueOf(LocalDateTime.now()));
            stmt.executeUpdate();
            try (ResultSet rs = stmt.getGeneratedKeys()) {
                if (rs.next()) {
                    return rs.getLong(1);
                }
            }
        } catch (SQLException e) {
            throw new DatabaseException("Failed to create payment: " + e.getMessage());
        }
        throw new DatabaseException("Failed to create payment: no generated key returned");
    }

    public Payment getPaymentById(Long id) throws DatabaseException {
        String sql = "SELECT * FROM payments WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setLong(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapRow(rs);
                }
            }
        } catch (SQLException e) {
            throw new DatabaseException("Failed to get payment by id: " + e.getMessage());
        }
        return null;
    }

    public Payment getPaymentByBookingId(Long bookingId) throws DatabaseException {
        String sql = "SELECT * FROM payments WHERE booking_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setLong(1, bookingId);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapRow(rs);
                }
            }
        } catch (SQLException e) {
            throw new DatabaseException("Failed to get payment by booking id: " + e.getMessage());
        }
        return null;
    }

    public void updatePaymentStatus(Long id, String status) throws DatabaseException {
        String sql = "UPDATE payments SET status = ? WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, status);
            stmt.setLong(2, id);
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new DatabaseException("Failed to update payment status: " + e.getMessage());
        }
    }

    public void deletePaymentsByBookingId(Long bookingId) throws DatabaseException {
        String sql = "DELETE FROM payments WHERE booking_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setLong(1, bookingId);
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new DatabaseException("Failed to delete payments by booking id: " + e.getMessage());
        }
    }

    private Payment mapRow(ResultSet rs) throws SQLException {
        Payment payment = new Payment();
        payment.setId(rs.getLong("id"));
        payment.setBookingId(rs.getLong("booking_id"));
        payment.setPaymentReference(rs.getString("payment_reference"));
        payment.setPaymentMethod(PaymentMethod.fromValue(rs.getString("payment_method")));
        payment.setAmount(rs.getBigDecimal("amount"));
        payment.setStatus(PaymentStatus.fromValue(rs.getString("status")));
        Timestamp paymentDate = rs.getTimestamp("payment_date");
        if (paymentDate != null) {
            payment.setPaymentDate(paymentDate.toLocalDateTime());
        }
        Timestamp createdAt = rs.getTimestamp("created_at");
        if (createdAt != null) {
            payment.setCreatedAt(createdAt.toLocalDateTime());
        }
        return payment;
    }
}
