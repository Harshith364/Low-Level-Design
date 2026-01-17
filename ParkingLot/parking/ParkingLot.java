package com.parkinglot.parking;

import com.parkinglot.entity.Ticket;
import com.parkinglot.entity.Vehicle;

public class ParkingLot {

    private final ParkingBuilding parkingBuilding;
    private final EntranceGate entranceGate;
    private final ExitGate exitGate;

    public ParkingLot(ParkingBuilding parkingBuilding, EntranceGate entranceGate, ExitGate exitGate) {
        this.parkingBuilding = parkingBuilding;
        this.entranceGate = entranceGate;
        this.exitGate = exitGate;
    }

    public Ticket enterVehicle(Vehicle vehicle){
        return entranceGate.enter(parkingBuilding,vehicle);
    }

    public void exitVehicle(Ticket ticket){
        exitGate.exit(parkingBuilding,ticket);
    }
}
