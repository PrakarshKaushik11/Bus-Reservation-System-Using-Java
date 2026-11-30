package com.busreservation.service;

import com.busreservation.dao.SeatDAO;
import com.busreservation.exception.DatabaseException;
import com.busreservation.exception.SeatAlreadyBookedException;
import com.busreservation.exception.SeatNotFoundException;
import com.busreservation.model.Seat;

import java.util.List;

public class SeatService {

    private final SeatDAO seatDAO;

    public SeatService() {
        this.seatDAO = new SeatDAO();
    }

    public List<Seat> getSeatsByBus(Long busId) throws DatabaseException {
        return seatDAO.getSeatsByBusId(busId);
    }

    public List<Seat> getAvailableSeats(Long scheduleId) throws DatabaseException {
        return seatDAO.getAvailableSeats(scheduleId);
    }

    public List<Seat> getBookedSeats(Long scheduleId) throws DatabaseException {
        return seatDAO.getBookedSeats(scheduleId);
    }

    public boolean isSeatAvailable(Long scheduleId, Long seatId) throws DatabaseException {
        return seatDAO.isSeatAvailable(scheduleId, seatId);
    }

    public List<Seat> getSeatsByBusAndDeck(Long busId, String deck) throws DatabaseException {
        return seatDAO.getSeatsByBusAndDeck(busId, deck);
    }

    public void validateSeatForSchedule(Long scheduleId, Long seatId)
            throws SeatNotFoundException, SeatAlreadyBookedException, DatabaseException {
        Seat seat = seatDAO.getSeatById(seatId);
        if (seat == null) {
            throw new SeatNotFoundException("Seat not found with id: " + seatId);
        }

        if (!seatDAO.isSeatAvailable(scheduleId, seatId)) {
            throw new SeatAlreadyBookedException("Seat " + seat.getSeatNumber() + " is already booked for schedule: " + scheduleId);
        }
    }
}
