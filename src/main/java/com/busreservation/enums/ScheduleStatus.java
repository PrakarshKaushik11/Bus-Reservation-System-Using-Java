package com.busreservation.enums;

public enum ScheduleStatus {

    SCHEDULED("SCHEDULED"),
    CANCELLED("CANCELLED"),
    COMPLETED("COMPLETED");

    private final String value;

    ScheduleStatus(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    public static ScheduleStatus fromValue(String value) {
        for (ScheduleStatus status : values()) {
            if (status.value.equals(value)) {
                return status;
            }
        }
        throw new IllegalArgumentException("No ScheduleStatus found for value: " + value);
    }
}
