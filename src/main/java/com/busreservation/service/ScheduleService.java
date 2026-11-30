package com.busreservation.service;

import com.busreservation.dao.*;
import com.busreservation.enums.BookingStatus;
import com.busreservation.enums.BusStatus;
import com.busreservation.enums.RouteStatus;
import com.busreservation.enums.ScheduleStatus;
import com.busreservation.exception.AuthenticationException;
import com.busreservation.exception.BusNotFoundException;
import com.busreservation.exception.DatabaseException;
import com.busreservation.exception.InvalidBookingException;
import com.busreservation.exception.RouteNotFoundException;
import com.busreservation.exception.ScheduleNotFoundException;
import com.busreservation.model.Booking;
import com.busreservation.model.Bus;
import com.busreservation.model.Route;
import com.busreservation.model.Schedule;
import com.busreservation.util.SessionManager;
import com.busreservation.util.ValidationUtil;

import java.time.LocalDate;
import java.util.List;

public class ScheduleService {

    private final ScheduleDAO scheduleDAO = new ScheduleDAO();
    private final BusDAO busDAO = new BusDAO();
    private final RouteDAO routeDAO = new RouteDAO();

    public Schedule createSchedule(Schedule schedule) throws DatabaseException, AuthenticationException,
            BusNotFoundException, RouteNotFoundException {
        if (!SessionManager.getInstance().isAdmin()) {
            throw new AuthenticationException("Only admin can create schedules");
        }
        if (schedule.getBusId() == null) {
            throw new AuthenticationException("Bus ID is required");
        }
        if (schedule.getRouteId() == null) {
            throw new AuthenticationException("Route ID is required");
        }
        if (schedule.getTravelDate() == null) {
            throw new AuthenticationException("Travel date is required");
        }
        if (schedule.getDepartureTime() == null) {
            throw new AuthenticationException("Departure time is required");
        }
        if (schedule.getArrivalTime() == null) {
            throw new AuthenticationException("Arrival time is required");
        }
        if (schedule.getFare() == null || schedule.getFare().signum() <= 0) {
            throw new AuthenticationException("Fare must be greater than 0");
        }

        Bus bus = busDAO.getBusById(schedule.getBusId());
        if (bus == null) {
            throw new BusNotFoundException("Bus not found with id: " + schedule.getBusId());
        }
        if (bus.getStatus() != BusStatus.ACTIVE) {
            throw new AuthenticationException("Bus is not active");
        }

        Route route = routeDAO.getRouteById(schedule.getRouteId());
        if (route == null) {
            throw new RouteNotFoundException("Route not found with id: " + schedule.getRouteId());
        }
        if (route.getStatus() != RouteStatus.ACTIVE) {
            throw new AuthenticationException("Route is not active");
        }

        schedule.setStatus(ScheduleStatus.SCHEDULED);
        Long id = scheduleDAO.createSchedule(schedule);
        schedule.setId(id);
        return schedule;
    }

    public Schedule getSchedule(Long id) throws DatabaseException, ScheduleNotFoundException {
        Schedule schedule = scheduleDAO.getScheduleById(id);
        if (schedule == null) {
            throw new ScheduleNotFoundException("Schedule not found with id: " + id);
        }
        return schedule;
    }

    public List<Schedule> getAllSchedules() throws DatabaseException {
        return scheduleDAO.getAllSchedules();
    }

    public List<Schedule> searchSchedules(String source, String destination, LocalDate travelDate)
            throws DatabaseException, InvalidBookingException {
        if (!ValidationUtil.isRequired(source)) {
            throw new InvalidBookingException("Source is required");
        }
        if (!ValidationUtil.isRequired(destination)) {
            throw new InvalidBookingException("Destination is required");
        }
        if (source.equalsIgnoreCase(destination)) {
            throw new InvalidBookingException("Source and destination cannot be the same");
        }
        if (travelDate == null) {
            throw new InvalidBookingException("Travel date is required");
        }
        return scheduleDAO.getAvailableSchedules(source, destination, travelDate.toString());
    }

    public void updateSchedule(Schedule schedule) throws DatabaseException, AuthenticationException,
            ScheduleNotFoundException {
        if (!SessionManager.getInstance().isAdmin()) {
            throw new AuthenticationException("Only admin can update schedules");
        }
        if (schedule.getId() == null) {
            throw new AuthenticationException("Schedule ID is required");
        }
        if (schedule.getBusId() == null) {
            throw new AuthenticationException("Bus ID is required");
        }
        if (schedule.getRouteId() == null) {
            throw new AuthenticationException("Route ID is required");
        }
        if (schedule.getTravelDate() == null) {
            throw new AuthenticationException("Travel date is required");
        }
        if (schedule.getDepartureTime() == null) {
            throw new AuthenticationException("Departure time is required");
        }
        if (schedule.getArrivalTime() == null) {
            throw new AuthenticationException("Arrival time is required");
        }
        if (schedule.getFare() == null || schedule.getFare().signum() <= 0) {
            throw new AuthenticationException("Fare must be greater than 0");
        }

        Schedule existing = scheduleDAO.getScheduleById(schedule.getId());
        if (existing == null) {
            throw new ScheduleNotFoundException("Schedule not found with id: " + schedule.getId());
        }

        scheduleDAO.updateSchedule(schedule);
    }

    public void deleteSchedule(Long id) throws DatabaseException, AuthenticationException, ScheduleNotFoundException {
        if (!SessionManager.getInstance().isAdmin()) {
            throw new AuthenticationException("Only admin can delete schedules");
        }
        Schedule schedule = scheduleDAO.getScheduleById(id);
        if (schedule == null) {
            throw new ScheduleNotFoundException("Schedule not found with id: " + id);
        }

        BookingDAO bookingDAO = new BookingDAO();
        PaymentDAO paymentDAO = new PaymentDAO();
        TicketDAO ticketDAO = new TicketDAO();

        List<Long> bookingIds = bookingDAO.getBookingIdsByScheduleId(id);
        for (Long bookingId : bookingIds) {
            // Only delete bookings that are not cancelled (preserve cancelled for history)
            Booking booking = bookingDAO.getBookingById(bookingId);
            if (booking != null && booking.getStatus() != BookingStatus.CANCELLED) {
                paymentDAO.deletePaymentsByBookingId(bookingId);
                ticketDAO.deleteTicketsByBookingId(bookingId);
                bookingDAO.deleteBooking(bookingId);
            }
        }

        scheduleDAO.deleteSchedule(id);
    }
}
