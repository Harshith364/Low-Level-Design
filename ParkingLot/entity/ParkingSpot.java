package com.parkinglot.entity;

public class ParkingSpot {

    private final String id;
    boolean occupied;

    public ParkingSpot(String id, boolean occupied) {
        this.id = id;
        this.occupied = occupied;
    }

    public String getId() {
        return id;
    }

    public boolean isOccupied() {
        return occupied;
    }

    public void occupySpot(boolean occupied) {
        this.occupied = occupied;
    }

    public void releaseSpot(){
        this.occupied=false;
    }
}
