package com.busreservation.util;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.UUID;

public class IdGenerator {

    private static final DateTimeFormatter DATE_FMT = DateTimeFormatter.ofPattern("yyyyMMddHHmmss");

    public static String generateBookingReference() {
        String ts = LocalDateTime.now().format(DATE_FMT);
        String uid = UUID.randomUUID().toString().substring(0, 6).toUpperCase();
        return "BR-" + ts + "-" + uid;
    }

    public static String generatePaymentReference() {
        String ts = LocalDateTime.now().format(DATE_FMT);
        String uid = UUID.randomUUID().toString().substring(0, 6).toUpperCase();
        return "PAY-" + ts + "-" + uid;
    }

    public static String generateTicketNumber() {
        String ts = LocalDateTime.now().format(DATE_FMT);
        String uid = UUID.randomUUID().toString().substring(0, 6).toUpperCase();
        return "TKT-" + ts + "-" + uid;
    }
}
