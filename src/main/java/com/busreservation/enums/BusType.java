package com.busreservation.enums;

public enum BusType {

    AC("AC"),
    NON_AC("NON_AC"),
    SLEEPER("SLEEPER"),
    SEMI_SLEEPER("SEMI_SLEEPER"),
    DOUBLE_DECKER("DOUBLE_DECKER"),
    DOUBLE_DECKER_AC("DOUBLE_DECKER_AC");

    private final String value;

    BusType(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    public static BusType fromValue(String value) {
        for (BusType type : values()) {
            if (type.value.equals(value)) {
                return type;
            }
        }
        throw new IllegalArgumentException("No BusType found for value: " + value);
    }
}
