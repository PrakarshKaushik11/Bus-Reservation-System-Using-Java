package com.busreservation.exception;

public class InvalidBookingException extends Exception {

    public InvalidBookingException() {
        super();
    }

    public InvalidBookingException(String message) {
        super(message);
    }
}
