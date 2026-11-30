package com.busreservation.service;

import com.busreservation.dao.PaymentDAO;
import com.busreservation.enums.PaymentStatus;
import com.busreservation.exception.DatabaseException;
import com.busreservation.exception.PaymentException;
import com.busreservation.model.Payment;
import com.busreservation.util.IdGenerator;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class PaymentService {

    private final PaymentDAO paymentDAO;

    public PaymentService() {
        this.paymentDAO = new PaymentDAO();
    }

    public Payment processPayment(Payment payment) throws PaymentException, DatabaseException {
        if (payment.getAmount() == null || payment.getAmount().compareTo(BigDecimal.ZERO) <= 0) {
            throw new PaymentException("Payment amount must be greater than zero");
        }

        if (payment.getPaymentMethod() == null) {
            throw new PaymentException("Payment method is required");
        }

        payment.setPaymentReference(IdGenerator.generatePaymentReference());
        payment.setStatus(PaymentStatus.SUCCESS);
        payment.setPaymentDate(LocalDateTime.now());

        Long id = paymentDAO.createPayment(payment);
        payment.setId(id);

        return payment;
    }

    public Payment getPaymentByBooking(Long bookingId) throws PaymentException, DatabaseException {
        Payment payment = paymentDAO.getPaymentByBookingId(bookingId);
        if (payment == null) {
            throw new PaymentException("No payment found for booking id: " + bookingId);
        }
        return payment;
    }

    public void updatePaymentStatus(Long paymentId, PaymentStatus status) throws DatabaseException {
        paymentDAO.updatePaymentStatus(paymentId, status.getValue());
    }

    public Payment refundPayment(Long bookingId) throws PaymentException, DatabaseException {
        Payment payment = paymentDAO.getPaymentByBookingId(bookingId);
        if (payment == null) {
            throw new PaymentException("No payment found for booking id: " + bookingId);
        }

        paymentDAO.updatePaymentStatus(payment.getId(), PaymentStatus.REFUNDED.getValue());
        payment.setStatus(PaymentStatus.REFUNDED);

        return payment;
    }
}
