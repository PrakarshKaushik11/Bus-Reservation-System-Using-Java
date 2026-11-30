package com.busreservation.enums;

public enum SeatType {

    WINDOW("WINDOW"),
    AISLE("AISLE"),
    MIDDLE("MIDDLE"),
    LOWER("LOWER"),
    UPPER("UPPER"),
    SLEEPER("SLEEPER"),
    SEMI_SLEEPER("SEMI_SLEEPER");

    private final String value;

    SeatType(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    public static SeatType fromValue(String value) {
        for (SeatType type : values()) {
            if (type.value.equals(value)) {
                return type;
            }
        }
        throw new IllegalArgumentException("No SeatType found for value: " + value);
    }
}
