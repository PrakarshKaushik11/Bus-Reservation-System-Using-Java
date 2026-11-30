package com.busreservation.exception;

public class RouteNotFoundException extends Exception {

    public RouteNotFoundException() {
        super();
    }

    public RouteNotFoundException(String message) {
        super(message);
    }
}
