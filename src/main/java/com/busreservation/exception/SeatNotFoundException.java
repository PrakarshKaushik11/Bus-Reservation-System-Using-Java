package com.busreservation.exception;

public class SeatNotFoundException extends Exception {

    public SeatNotFoundException() {
        super();
    }

    public SeatNotFoundException(String message) {
        super(message);
    }
}
