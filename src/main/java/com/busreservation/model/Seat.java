package com.busreservation.model;

import com.busreservation.enums.SeatType;

import java.time.LocalDateTime;

public class Seat {

    private Long id;
    private Long busId;
    private String seatNumber;
    private SeatType seatType;
    private String deck;
    private LocalDateTime createdAt;

    public Seat() {
    }

    public Seat(Long id, Long busId, String seatNumber, SeatType seatType, String deck, LocalDateTime createdAt) {
        this.id = id;
        this.busId = busId;
        this.seatNumber = seatNumber;
        this.seatType = seatType;
        this.deck = deck;
        this.createdAt = createdAt;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getBusId() {
        return busId;
    }

    public void setBusId(Long busId) {
        this.busId = busId;
    }

    public String getSeatNumber() {
        return seatNumber;
    }

    public void setSeatNumber(String seatNumber) {
        this.seatNumber = seatNumber;
    }

    public SeatType getSeatType() {
        return seatType;
    }

    public void setSeatType(SeatType seatType) {
        this.seatType = seatType;
    }

    public String getDeck() {
        return deck;
    }

    public void setDeck(String deck) {
        this.deck = deck;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}
