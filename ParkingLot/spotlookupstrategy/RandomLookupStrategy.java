package com.parkinglot.spotlookupstrategy;

import com.parkinglot.entity.ParkingSpot;

import java.util.List;

public class RandomLookupStrategy implements ParkingSpotLookupStrategy{

    @Override
    public ParkingSpot findSpot(List<ParkingSpot> spots){
        for(ParkingSpot spot:spots){
            if(!spot.isOccupied()) return spot;
        }
        return null;
    }
}
