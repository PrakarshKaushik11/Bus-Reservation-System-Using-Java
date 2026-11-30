package com.busreservation.exception;

public class ScheduleNotFoundException extends Exception {

    public ScheduleNotFoundException() {
        super();
    }

    public ScheduleNotFoundException(String message) {
        super(message);
    }
}
