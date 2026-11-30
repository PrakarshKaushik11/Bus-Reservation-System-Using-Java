package com.busreservation.exception;

public class SeatAlreadyBookedException extends Exception {

    public SeatAlreadyBookedException() {
        super();
    }

    public SeatAlreadyBookedException(String message) {
        super(message);
    }
}
