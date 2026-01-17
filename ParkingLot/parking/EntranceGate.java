package com.parkinglot.parking;

import com.parkinglot.entity.Ticket;
import com.parkinglot.entity.Vehicle;

public class EntranceGate {


    public Ticket enter(ParkingBuilding parkingBuilding, Vehicle vehicle){
        return parkingBuilding.allocate(vehicle);
    }
}
