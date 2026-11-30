package com.busreservation.enums;

public enum RouteStatus {

    ACTIVE("ACTIVE"),
    INACTIVE("INACTIVE");

    private final String value;

    RouteStatus(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    public static RouteStatus fromValue(String value) {
        for (RouteStatus status : values()) {
            if (status.value.equals(value)) {
                return status;
            }
        }
        throw new IllegalArgumentException("No RouteStatus found for value: " + value);
    }
}
