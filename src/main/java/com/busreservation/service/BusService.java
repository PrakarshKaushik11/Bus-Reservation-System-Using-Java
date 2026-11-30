package com.busreservation.service;

import com.busreservation.dao.*;
import com.busreservation.enums.BookingStatus;
import com.busreservation.enums.BusStatus;
import com.busreservation.enums.BusType;
import com.busreservation.enums.SeatType;
import com.busreservation.exception.AuthenticationException;
import com.busreservation.exception.BusNotFoundException;
import com.busreservation.exception.DatabaseException;
import com.busreservation.model.Bus;
import com.busreservation.model.Seat;
import com.busreservation.util.SessionManager;
import com.busreservation.util.ValidationUtil;

import java.util.List;

public class BusService {

    private final BusDAO busDAO = new BusDAO();

    public Bus addBus(Bus bus) throws DatabaseException, AuthenticationException {
        if (!SessionManager.getInstance().isAdmin()) {
            throw new AuthenticationException("Only admin can add buses");
        }
        if (!ValidationUtil.isRequired(bus.getBusNumber())) {
            throw new AuthenticationException("Bus number is required");
        }
        if (!ValidationUtil.isRequired(bus.getBusName())) {
            throw new AuthenticationException("Bus name is required");
        }
        if (bus.getBusType() == null) {
            throw new AuthenticationException("Bus type is required");
        }
        if (bus.getTotalSeats() <= 0) {
            throw new AuthenticationException("Total seats must be greater than 0");
        }
        if (busDAO.existsByBusNumber(bus.getBusNumber())) {
            throw new AuthenticationException("Bus number already exists");
        }

        bus.setStatus(BusStatus.ACTIVE);
        Long id = busDAO.createBus(bus);
        bus.setId(id);

        generateSeatsForBus(id, bus.getTotalSeats(), bus.getBusType());

        return bus;
    }

    private void generateSeatsForBus(Long busId, int totalSeats, BusType busType) throws DatabaseException {
        SeatDAO seatDAO = new SeatDAO();

        if (busType == BusType.DOUBLE_DECKER || busType == BusType.DOUBLE_DECKER_AC) {
            int lowerDeckSeats = totalSeats / 2;
            int upperDeckSeats = totalSeats - lowerDeckSeats;

            // Lower deck: 2+2 layout (4 seats per row)
            int lowerRowsCount = (int) Math.ceil((double) lowerDeckSeats / 4);
            char[] lowerRows = new char[lowerRowsCount];
            for (int i = 0; i < lowerRowsCount; i++) {
                lowerRows[i] = (char) ('A' + i);
            }
            int seatNum = 0;
            for (int r = 0; r < lowerRows.length && seatNum < lowerDeckSeats; r++) {
                for (int c = 1; c <= 4 && seatNum < lowerDeckSeats; c++) {
                    Seat seat = new Seat();
                    seat.setBusId(busId);
                    seat.setSeatNumber(String.valueOf(lowerRows[r]) + c);
                    seat.setDeck("LOWER");

                    // Column 1=WINDOW, 2=AISLE, 3=AISLE, 4=WINDOW
                    if (c == 1 || c == 4) {
                        seat.setSeatType(SeatType.WINDOW);
                    } else {
                        seat.setSeatType(SeatType.AISLE);
                    }

                    seatDAO.createSeat(seat);
                    seatNum++;
                }
            }

            // Upper deck: 2+3 layout (5 seats per row) 
            int upperRowsCount = (int) Math.ceil((double) upperDeckSeats / 5);
            char[] upperRows = new char[upperRowsCount];
            for (int i = 0; i < upperRowsCount; i++) {
                upperRows[i] = (char) ('U' + i);
            }
            seatNum = 0;
            for (int r = 0; r < upperRows.length && seatNum < upperDeckSeats; r++) {
                for (int c = 1; c <= 5 && seatNum < upperDeckSeats; c++) {
                    Seat seat = new Seat();
                    seat.setBusId(busId);
                    seat.setSeatNumber(String.valueOf(upperRows[r]) + c);
                    seat.setDeck("UPPER");

                    // U1=WINDOW, U2=AISLE, U3=MIDDLE, U4=AISLE, U5=WINDOW
                    if (c == 1 || c == 5) {
                        seat.setSeatType(SeatType.WINDOW);
                    } else if (c == 3) {
                        seat.setSeatType(SeatType.MIDDLE);
                    } else {
                        seat.setSeatType(SeatType.AISLE);
                    }

                    seatDAO.createSeat(seat);
                    seatNum++;
                }
            }
        } else {
            // Normal bus: 2+3 layout (5 seats per row)
            int rowsCount = (int) Math.ceil((double) totalSeats / 5);
            char[] rows = new char[rowsCount];
            for (int i = 0; i < rowsCount; i++) {
                rows[i] = (char) ('A' + i);
            }
            int seatNum = 0;

            for (int r = 0; r < rows.length && seatNum < totalSeats; r++) {
                // Left side: 2 seats (columns 1-2)
                for (int c = 1; c <= 2 && seatNum < totalSeats; c++) {
                    Seat seat = new Seat();
                    seat.setBusId(busId);
                    seat.setSeatNumber(String.valueOf(rows[r]) + c);
                    seat.setDeck("MAIN");

                    // Column 1=WINDOW, Column 2=AISLE
                    if (c == 1) {
                        seat.setSeatType(SeatType.WINDOW);
                    } else {
                        seat.setSeatType(SeatType.AISLE);
                    }

                    seatDAO.createSeat(seat);
                    seatNum++;
                }

                // Right side: 3 seats (columns 3-5)
                for (int c = 3; c <= 5 && seatNum < totalSeats; c++) {
                    Seat seat = new Seat();
                    seat.setBusId(busId);
                    seat.setSeatNumber(String.valueOf(rows[r]) + c);
                    seat.setDeck("MAIN");

                    // Column 3=MIDDLE, Column 4=AISLE, Column 5=WINDOW
                    if (c == 3) {
                        seat.setSeatType(SeatType.MIDDLE);
                    } else if (c == 4) {
                        seat.setSeatType(SeatType.AISLE);
                    } else {
                        seat.setSeatType(SeatType.WINDOW);
                    }

                    seatDAO.createSeat(seat);
                    seatNum++;
                }
            }
        }
    }

    public Bus getBus(Long id) throws DatabaseException, BusNotFoundException {
        Bus bus = busDAO.getBusById(id);
        if (bus == null) {
            throw new BusNotFoundException("Bus not found with id: " + id);
        }
        return bus;
    }

    public List<Bus> getAllBuses() throws DatabaseException {
        return busDAO.getAllBuses();
    }

    public List<Bus> getActiveBuses() throws DatabaseException {
        return busDAO.getActiveBuses();
    }

    public void updateBus(Bus bus) throws DatabaseException, AuthenticationException, BusNotFoundException {
        if (!SessionManager.getInstance().isAdmin()) {
            throw new AuthenticationException("Only admin can update buses");
        }
        if (bus.getId() == null) {
            throw new AuthenticationException("Bus ID is required");
        }
        if (!ValidationUtil.isRequired(bus.getBusNumber())) {
            throw new AuthenticationException("Bus number is required");
        }
        if (!ValidationUtil.isRequired(bus.getBusName())) {
            throw new AuthenticationException("Bus name is required");
        }
        if (bus.getBusType() == null) {
            throw new AuthenticationException("Bus type is required");
        }
        if (bus.getTotalSeats() <= 0) {
            throw new AuthenticationException("Total seats must be greater than 0");
        }

        Bus existing = busDAO.getBusById(bus.getId());
        if (existing == null) {
            throw new BusNotFoundException("Bus not found with id: " + bus.getId());
        }

        busDAO.updateBus(bus);
    }

    public void deleteBus(Long id) throws DatabaseException, AuthenticationException, BusNotFoundException {
        if (!SessionManager.getInstance().isAdmin()) {
            throw new AuthenticationException("Only admin can delete buses");
        }
        Bus bus = busDAO.getBusById(id);
        if (bus == null) {
            throw new BusNotFoundException("Bus not found with id: " + id);
        }

        ScheduleDAO scheduleDAO = new ScheduleDAO();
        BookingDAO bookingDAO = new BookingDAO();
        PaymentDAO paymentDAO = new PaymentDAO();
        TicketDAO ticketDAO = new TicketDAO();
        SeatDAO seatDAO = new SeatDAO();

        List<Long> scheduleIds = scheduleDAO.getAllSchedules().stream()
                .filter(s -> s.getBusId() != null && s.getBusId().equals(id))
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

        seatDAO.deleteSeatsByBusId(id);
        busDAO.deleteBus(id);
    }
}
