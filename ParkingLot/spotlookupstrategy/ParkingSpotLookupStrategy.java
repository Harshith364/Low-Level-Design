package com.parkinglot.spotlookupstrategy;

import com.parkinglot.entity.ParkingSpot;

import java.util.List;

public interface ParkingSpotLookupStrategy {
    public ParkingSpot findSpot(List<ParkingSpot> spots);
}
