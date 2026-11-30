package com.busreservation.enums;

public enum TicketStatus {

    VALID("VALID"),
    CANCELLED("CANCELLED");

    private final String value;

    TicketStatus(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    public static TicketStatus fromValue(String value) {
        for (TicketStatus status : values()) {
            if (status.value.equals(value)) {
                return status;
            }
        }
        throw new IllegalArgumentException("No TicketStatus found for value: " + value);
    }
}
