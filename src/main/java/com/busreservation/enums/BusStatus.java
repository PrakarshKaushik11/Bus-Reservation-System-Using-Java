package com.busreservation.enums;

public enum BusStatus {

    ACTIVE("ACTIVE"),
    INACTIVE("INACTIVE"),
    MAINTENANCE("MAINTENANCE");

    private final String value;

    BusStatus(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    public static BusStatus fromValue(String value) {
        for (BusStatus status : values()) {
            if (status.value.equals(value)) {
                return status;
            }
        }
        throw new IllegalArgumentException("No BusStatus found for value: " + value);
    }
}
