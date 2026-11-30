package com.busreservation.service;

import com.busreservation.dao.*;
import com.busreservation.enums.BookingStatus;
import com.busreservation.enums.RouteStatus;
import com.busreservation.exception.AuthenticationException;
import com.busreservation.exception.DatabaseException;
import com.busreservation.exception.RouteNotFoundException;
import com.busreservation.model.Route;
import com.busreservation.util.SessionManager;
import com.busreservation.util.ValidationUtil;

import java.util.List;

public class RouteService {

    private final RouteDAO routeDAO = new RouteDAO();

    public Route addRoute(Route route) throws DatabaseException, AuthenticationException {
        if (!SessionManager.getInstance().isAdmin()) {
            throw new AuthenticationException("Only admin can add routes");
        }
        if (!ValidationUtil.isRequired(route.getSource())) {
            throw new AuthenticationException("Source is required");
        }
        if (!ValidationUtil.isRequired(route.getDestination())) {
            throw new AuthenticationException("Destination is required");
        }
        if (route.getSource().equalsIgnoreCase(route.getDestination())) {
            throw new AuthenticationException("Source and destination cannot be the same");
        }
        if (route.getDistanceKm() == null || route.getDistanceKm().signum() <= 0) {
            throw new AuthenticationException("Distance must be greater than 0");
        }
        if (route.getEstimatedDurationMinutes() <= 0) {
            throw new AuthenticationException("Duration must be greater than 0");
        }

        route.setStatus(RouteStatus.ACTIVE);
        Long id = routeDAO.createRoute(route);
        route.setId(id);
        return route;
    }

    public Route getRoute(Long id) throws DatabaseException, RouteNotFoundException {
        Route route = routeDAO.getRouteById(id);
        if (route == null) {
            throw new RouteNotFoundException("Route not found with id: " + id);
        }
        return route;
    }

    public List<Route> getAllRoutes() throws DatabaseException {
        return routeDAO.getAllRoutes();
    }

    public List<Route> getActiveRoutes() throws DatabaseException {
        return routeDAO.getActiveRoutes();
    }

    public void updateRoute(Route route) throws DatabaseException, AuthenticationException, RouteNotFoundException {
        if (!SessionManager.getInstance().isAdmin()) {
            throw new AuthenticationException("Only admin can update routes");
        }
        if (route.getId() == null) {
            throw new AuthenticationException("Route ID is required");
        }
        if (!ValidationUtil.isRequired(route.getSource())) {
            throw new AuthenticationException("Source is required");
        }
        if (!ValidationUtil.isRequired(route.getDestination())) {
            throw new AuthenticationException("Destination is required");
        }
        if (route.getSource().equalsIgnoreCase(route.getDestination())) {
            throw new AuthenticationException("Source and destination cannot be the same");
        }
        if (route.getDistanceKm() == null || route.getDistanceKm().signum() <= 0) {
            throw new AuthenticationException("Distance must be greater than 0");
        }
        if (route.getEstimatedDurationMinutes() <= 0) {
            throw new AuthenticationException("Duration must be greater than 0");
        }

        Route existing = routeDAO.getRouteById(route.getId());
        if (existing == null) {
            throw new RouteNotFoundException("Route not found with id: " + route.getId());
        }

        routeDAO.updateRoute(route);
    }

    public void deleteRoute(Long id) throws DatabaseException, AuthenticationException, RouteNotFoundException {
        if (!SessionManager.getInstance().isAdmin()) {
            throw new AuthenticationException("Only admin can delete routes");
        }
        Route route = routeDAO.getRouteById(id);
        if (route == null) {
            throw new RouteNotFoundException("Route not found with id: " + id);
        }

        ScheduleDAO scheduleDAO = new ScheduleDAO();
        BookingDAO bookingDAO = new BookingDAO();
        PaymentDAO paymentDAO = new PaymentDAO();
        TicketDAO ticketDAO = new TicketDAO();

        List<Long> scheduleIds = scheduleDAO.getAllSchedules().stream()
                .filter(s -> s.getRouteId() != null && s.getRouteId().equals(id))
                .map(s -> s.getId())
                .collect(java.util.stream.Collectors.toList());

        for (Long scheduleId : scheduleIds) {
            List<Long> bookingIds = bookingDAO.getBookingIdsByScheduleId(scheduleId);
            for (Long bookingId : bookingIds) {
                paymentDAO.deletePaymentsByBookingId(bookingId);
                ticketDAO.deleteTicketsByBookingId(bookingId);
                bookingDAO.deleteBooking(bookingId);
            }
            scheduleDAO.deleteSchedule(scheduleId);
        }

        routeDAO.deleteRoute(id);
    }
}
