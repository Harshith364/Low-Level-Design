package com.parkinglot.spotmanager;

import com.parkinglot.entity.ParkingSpot;
import com.parkinglot.spotlookupstrategy.ParkingSpotLookupStrategy;

import java.util.List;

public class TwoWheelerParkingSpotManager extends ParkingSpotManager{

    TwoWheelerParkingSpotManager(List<ParkingSpot> parkingSpotList, ParkingSpotLookupStrategy parkingSpotLookupStrategy){
        super(parkingSpotList,parkingSpotLookupStrategy);
    }
}
