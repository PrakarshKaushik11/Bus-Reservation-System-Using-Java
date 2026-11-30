package com.busreservation.exception;

public class BusNotFoundException extends Exception {

    public BusNotFoundException() {
        super();
    }

    public BusNotFoundException(String message) {
        super(message);
    }
}
