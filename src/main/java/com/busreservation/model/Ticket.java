package com.busreservation.model;

import com.busreservation.enums.TicketStatus;

import java.time.LocalDateTime;

public class Ticket {

    private Long id;
    private Long bookingId;
    private String ticketNumber;
    private LocalDateTime issuedAt;
    private TicketStatus status;

    private Booking booking;

    public Ticket() {
    }

    public Ticket(Long id, Long bookingId, String ticketNumber, LocalDateTime issuedAt,
                  TicketStatus status) {
        this.id = id;
        this.bookingId = bookingId;
        this.ticketNumber = ticketNumber;
        this.issuedAt = issuedAt;
        this.status = status;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getBookingId() {
        return bookingId;
    }

    public void setBookingId(Long bookingId) {
        this.bookingId = bookingId;
    }

    public String getTicketNumber() {
        return ticketNumber;
    }

    public void setTicketNumber(String ticketNumber) {
        this.ticketNumber = ticketNumber;
    }

    public LocalDateTime getIssuedAt() {
        return issuedAt;
    }

    public void setIssuedAt(LocalDateTime issuedAt) {
        this.issuedAt = issuedAt;
    }

    public TicketStatus getStatus() {
        return status;
    }

    public void setStatus(TicketStatus status) {
        this.status = status;
    }

    public Booking getBooking() {
        return booking;
    }

    public void setBooking(Booking booking) {
        this.booking = booking;
    }
}
