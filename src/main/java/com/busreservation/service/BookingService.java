package com.busreservation.service;

import com.busreservation.dao.BookingDAO;
import com.busreservation.dao.PaymentDAO;
import com.busreservation.dao.ScheduleDAO;
import com.busreservation.dao.SeatDAO;
import com.busreservation.dao.TicketDAO;
import com.busreservation.dao.UserDAO;
import com.busreservation.enums.BookingStatus;
import com.busreservation.enums.PaymentStatus;
import com.busreservation.enums.ScheduleStatus;
import com.busreservation.enums.TicketStatus;
import com.busreservation.exception.*;
import com.busreservation.model.Booking;
import com.busreservation.model.Payment;
import com.busreservation.model.Schedule;
import com.busreservation.model.Seat;
import com.busreservation.model.Ticket;
import com.busreservation.model.User;
import com.busreservation.util.IdGenerator;

import java.time.LocalDateTime;
import java.util.List;

public class BookingService {

    private final BookingDAO bookingDAO;
    private final ScheduleDAO scheduleDAO;
    private final SeatDAO seatDAO;
    private final UserDAO userDAO;

    public BookingService() {
        this.bookingDAO = new BookingDAO();
        this.scheduleDAO = new ScheduleDAO();
        this.seatDAO = new SeatDAO();
        this.userDAO = new UserDAO();
    }

    public Booking createBooking(Booking booking)
            throws UserNotFoundException, ScheduleNotFoundException, SeatNotFoundException,
            SeatAlreadyBookedException, InvalidBookingException, DatabaseException {

        User user = userDAO.getUserById(booking.getUserId());
        if (user == null) {
            throw new UserNotFoundException("User not found with id: " + booking.getUserId());
        }

        Schedule schedule = scheduleDAO.getScheduleById(booking.getScheduleId());
        if (schedule == null) {
            throw new ScheduleNotFoundException("Schedule not found with id: " + booking.getScheduleId());
        }
        if (schedule.getStatus() != ScheduleStatus.SCHEDULED) {
            throw new InvalidBookingException("Schedule is not available for booking. Status: " + schedule.getStatus().getValue());
        }

        if (booking.getPassengerName() == null || booking.getPassengerName().trim().isEmpty()) {
            throw new InvalidBookingException("Passenger name is required");
        }
        if (booking.getPassengerAge() <= 0 || booking.getPassengerAge() > 150) {
            throw new InvalidBookingException("Passenger age must be between 1 and 150");
        }
        if (booking.getPassengerGender() == null || booking.getPassengerGender().trim().isEmpty()) {
            throw new InvalidBookingException("Passenger gender is required");
        }

        Seat seat = seatDAO.getSeatById(booking.getSeatId());
        if (seat == null) {
            throw new SeatNotFoundException("Seat not found with id: " + booking.getSeatId());
        }
        if (!seat.getBusId().equals(schedule.getBusId())) {
            throw new InvalidBookingException("Seat " + booking.getSeatId() + " does not belong to the bus for this schedule");
        }

        if (bookingDAO.isSeatBooked(booking.getScheduleId(), booking.getSeatId())) {
            Seat seatObj = seatDAO.getSeatById(booking.getSeatId());
            String seatNum = seatObj != null ? seatObj.getSeatNumber() : String.valueOf(booking.getSeatId());
            throw new SeatAlreadyBookedException("Seat " + seatNum + " is already booked for this schedule");
        }

        booking.setBookingReference(IdGenerator.generateBookingReference());
        booking.setStatus(BookingStatus.CONFIRMED);
        booking.setBookingDate(LocalDateTime.now());
        booking.setTotalAmount(schedule.getFare());

        Long id = bookingDAO.createBooking(booking);
        booking.setId(id);

        return booking;
    }

    public Booking getBooking(Long id) throws BookingNotFoundException, DatabaseException {
        Booking booking = bookingDAO.getBookingById(id);
        if (booking == null) {
            throw new BookingNotFoundException("Booking not found with id: " + id);
        }
        return booking;
    }

    public Booking getBookingByReference(String reference) throws BookingNotFoundException, DatabaseException {
        Booking booking = bookingDAO.getBookingByReference(reference);
        if (booking == null) {
            throw new BookingNotFoundException("Booking not found with reference: " + reference);
        }
        return booking;
    }

    public List<Booking> getUserBookings(Long userId) throws DatabaseException {
        return bookingDAO.getBookingsByUserId(userId);
    }

    public List<Booking> getAllBookings() throws DatabaseException {
        return bookingDAO.getAllBookings();
    }

    public Booking cancelBooking(Long bookingId, Long userId)
            throws BookingNotFoundException, InvalidBookingException, DatabaseException {
        Booking booking = bookingDAO.getBookingById(bookingId);
        if (booking == null) {
            throw new BookingNotFoundException("Booking not found with id: " + bookingId);
        }

        if (!booking.getUserId().equals(userId)) {
            throw new InvalidBookingException("You are not authorized to cancel this booking");
        }

        if (booking.getStatus() != BookingStatus.CONFIRMED) {
            throw new InvalidBookingException("Only CONFIRMED bookings can be cancelled. Current status: " + booking.getStatus().getValue());
        }

        Schedule schedule = scheduleDAO.getScheduleById(booking.getScheduleId());
        if (schedule != null && schedule.getStatus() == ScheduleStatus.COMPLETED) {
            throw new InvalidBookingException("Cannot cancel a booking for a completed schedule");
        }

        TicketDAO ticketDAO = new TicketDAO();
        PaymentDAO paymentDAO = new PaymentDAO();

        bookingDAO.updateBookingStatus(bookingId, BookingStatus.CANCELLED.getValue());
        booking.setStatus(BookingStatus.CANCELLED);

        Ticket ticket = ticketDAO.getTicketByBookingId(bookingId);
        if (ticket != null) {
            ticketDAO.updateTicketStatus(ticket.getId(), TicketStatus.CANCELLED.getValue());
        }

        Payment payment = paymentDAO.getPaymentByBookingId(bookingId);
        if (payment != null && payment.getStatus() != PaymentStatus.REFUNDED) {
            paymentDAO.updatePaymentStatus(payment.getId(), PaymentStatus.REFUNDED.getValue());
        }

        return booking;
    }

    public void deleteBooking(Long bookingId)
            throws BookingNotFoundException, DatabaseException {
        Booking booking = bookingDAO.getBookingById(bookingId);
        if (booking == null) {
            throw new BookingNotFoundException("Booking not found with id: " + bookingId);
        }

        PaymentDAO paymentDAO = new PaymentDAO();
        TicketDAO ticketDAO = new TicketDAO();

        paymentDAO.deletePaymentsByBookingId(bookingId);
        ticketDAO.deleteTicketsByBookingId(bookingId);
        bookingDAO.deleteBooking(bookingId);
    }
}
