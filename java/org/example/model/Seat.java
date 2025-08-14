package org.example.model;

public class Seat {
    private final String id;
    private String seatNumber;
    private SeatType seatType;

    public Seat(String seatNumber, SeatType seatType) {
        this.id = IDGenerator.generateID();
        this.seatNumber = seatNumber;
        this.seatType = seatType;
    }

    public String getId() { return id; }
    public String getSeatNumber() { return seatNumber; }
    public SeatType getSeatType() { return seatType; }
}
