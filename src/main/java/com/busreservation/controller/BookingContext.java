package com.busreservation.controller;

import com.busreservation.model.Booking;
import com.busreservation.model.Schedule;
import com.busreservation.model.Seat;
import com.busreservation.model.Ticket;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class BookingContext {

    public static class PassengerDetail {
        private String name;
        private int age;
        private String gender;

        public PassengerDetail() {
        }

        public PassengerDetail(String name, int age, String gender) {
            this.name = name;
            this.age = age;
            this.gender = gender;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public int getAge() {
            return age;
        }

        public void setAge(int age) {
            this.age = age;
        }

        public String getGender() {
            return gender;
        }

        public void setGender(String gender) {
            this.gender = gender;
        }
    }

    private static Schedule selectedSchedule;
    private static List<Seat> selectedSeats = new ArrayList<>();
    private static String passengerName;
    private static int passengerAge;
    private static String passengerGender;
    private static List<PassengerDetail> passengers = new ArrayList<>();
    private static BigDecimal totalAmount;
    private static Booking lastBooking;
    private static Ticket lastTicket;
    private static List<Booking> currentBookings = new ArrayList<>();
    private static List<Ticket> currentTickets = new ArrayList<>();

    public static void clear() {
        selectedSchedule = null;
        selectedSeats.clear();
        passengerName = null;
        passengerAge = 0;
        passengerGender = null;
        passengers.clear();
        totalAmount = null;
        lastBooking = null;
        lastTicket = null;
        currentBookings.clear();
        currentTickets.clear();
    }

    public static Schedule getSchedule() {
        return selectedSchedule;
    }

    public static void setSchedule(Schedule schedule) {
        selectedSchedule = schedule;
        if (schedule != null) {
            totalAmount = schedule.getFare();
        }
    }

    public static List<Seat> getSelectedSeats() {
        return selectedSeats;
    }

    public static void addSeat(Seat seat) {
        if (!selectedSeats.contains(seat)) {
            selectedSeats.add(seat);
        }
    }

    public static void removeSeat(Seat seat) {
        selectedSeats.remove(seat);
    }

    public static void clearSeats() {
        selectedSeats.clear();
    }

    public static boolean isSeatSelected(Seat seat) {
        return selectedSeats.contains(seat);
    }

    public static String getPassengerName() {
        return passengerName;
    }

    public static void setPassengerName(String name) {
        passengerName = name;
    }

    public static int getPassengerAge() {
        return passengerAge;
    }

    public static void setPassengerAge(int age) {
        passengerAge = age;
    }

    public static String getPassengerGender() {
        return passengerGender;
    }

    public static void setPassengerGender(String gender) {
        passengerGender = gender;
    }

    public static List<PassengerDetail> getPassengers() {
        return passengers;
    }

    public static void setPassengers(List<PassengerDetail> list) {
        passengers = list != null ? list : new ArrayList<>();
    }

    public static void addPassenger(PassengerDetail detail) {
        if (detail != null) {
            passengers.add(detail);
        }
    }

    public static void clearPassengers() {
        passengers.clear();
    }

    public static BigDecimal getTotalAmount() {
        return totalAmount;
    }

    public static void setTotalAmount(BigDecimal amount) {
        totalAmount = amount;
    }

    public static Booking getLastBooking() {
        return lastBooking;
    }

    public static void setLastBooking(Booking booking) {
        lastBooking = booking;
    }

    public static Ticket getLastTicket() {
        return lastTicket;
    }

    public static void setLastTicket(Ticket ticket) {
        lastTicket = ticket;
    }

    public static List<Booking> getCurrentBookings() {
        return currentBookings;
    }

    public static void setCurrentBookings(List<Booking> bookings) {
        currentBookings = bookings;
    }

    public static void addCurrentBooking(Booking booking) {
        if (booking != null) {
            currentBookings.add(booking);
        }
    }

    public static List<Ticket> getCurrentTickets() {
        return currentTickets;
    }

    public static void setCurrentTickets(List<Ticket> tickets) {
        currentTickets = tickets;
    }

    public static void addCurrentTicket(Ticket ticket) {
        if (ticket != null) {
            currentTickets.add(ticket);
        }
    }
}
