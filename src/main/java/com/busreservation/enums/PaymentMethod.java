package com.busreservation.enums;

public enum PaymentMethod {

    UPI("UPI"),
    CARD("CARD"),
    NET_BANKING("NET_BANKING"),
    CASH("CASH");

    private final String value;

    PaymentMethod(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    public static PaymentMethod fromValue(String value) {
        for (PaymentMethod method : values()) {
            if (method.value.equals(value)) {
                return method;
            }
        }
        throw new IllegalArgumentException("No PaymentMethod found for value: " + value);
    }
}
