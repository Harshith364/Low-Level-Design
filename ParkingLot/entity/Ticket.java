package com.parkinglot.entity;

import com.parkinglot.parking.ParkingLevel;

import java.time.LocalDateTime;

public class Ticket {
    private final Vehicle vehicle;
    private final ParkingSpot spot;
    private final ParkingLevel level;
    private final LocalDateTime entryTime;

    public Ticket(Vehicle vehicle, ParkingSpot spot, ParkingLevel level) {
        this.vehicle = vehicle;
        this.spot = spot;
        this.level = level;
        this.entryTime = LocalDateTime.now();
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public ParkingSpot getSpot() {
        return spot;
    }

    public ParkingLevel getLevel() {
        return level;
    }

    public LocalDateTime getEntryTime() {
        return entryTime;
    }
}
