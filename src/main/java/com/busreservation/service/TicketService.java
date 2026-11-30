package com.busreservation.service;

import com.busreservation.dao.BookingDAO;
import com.busreservation.dao.TicketDAO;
import com.busreservation.enums.BookingStatus;
import com.busreservation.enums.TicketStatus;
import com.busreservation.exception.*;
import com.busreservation.model.Booking;
import com.busreservation.model.Ticket;
import com.busreservation.util.IdGenerator;

import java.time.LocalDateTime;

public class TicketService {

    private final TicketDAO ticketDAO;
    private final BookingDAO bookingDAO;

    public TicketService() {
        this.ticketDAO = new TicketDAO();
        this.bookingDAO = new BookingDAO();
    }

    public Ticket generateTicket(Long bookingId)
            throws BookingNotFoundException, InvalidBookingException, DatabaseException {
        Booking booking = bookingDAO.getBookingById(bookingId);
        if (booking == null) {
            throw new BookingNotFoundException("Booking not found with id: " + bookingId);
        }

        if (booking.getStatus() != BookingStatus.CONFIRMED) {
            throw new InvalidBookingException("Ticket can only be generated for CONFIRMED bookings. Current status: " + booking.getStatus().getValue());
        }

        Ticket ticket = new Ticket();
        ticket.setBookingId(bookingId);
        ticket.setTicketNumber(IdGenerator.generateTicketNumber());
        ticket.setStatus(TicketStatus.VALID);

        Long id = ticketDAO.createTicket(ticket);
        ticket.setId(id);

        return ticket;
    }

    public Ticket getTicketByBooking(Long bookingId) throws TicketNotFoundException, DatabaseException {
        Ticket ticket = ticketDAO.getTicketByBookingId(bookingId);
        if (ticket == null) {
            throw new TicketNotFoundException("No ticket found for booking id: " + bookingId);
        }
        return ticket;
    }

    public Ticket getTicketByNumber(String ticketNumber) throws TicketNotFoundException, DatabaseException {
        Ticket ticket = ticketDAO.getTicketByNumber(ticketNumber);
        if (ticket == null) {
            throw new TicketNotFoundException("Ticket not found with number: " + ticketNumber);
        }
        return ticket;
    }

    public Ticket cancelTicket(Long bookingId) throws TicketNotFoundException, DatabaseException {
        Ticket ticket = ticketDAO.getTicketByBookingId(bookingId);
        if (ticket == null) {
            throw new TicketNotFoundException("No ticket found for booking id: " + bookingId);
        }

        ticketDAO.updateTicketStatus(ticket.getId(), TicketStatus.CANCELLED.getValue());
        ticket.setStatus(TicketStatus.CANCELLED);

        return ticket;
    }
}
