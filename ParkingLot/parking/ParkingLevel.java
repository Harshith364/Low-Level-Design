package com.parkinglot.parking;

import com.parkinglot.entity.ParkingSpot;
import com.parkinglot.enums.VehicleType;
import com.parkinglot.spotmanager.ParkingSpotManager;

import java.util.HashMap;
import java.util.Map;

public class ParkingLevel {
    private final int levelNumber;
    private final Map<VehicleType, ParkingSpotManager> map;

    public ParkingLevel(int levelNumber,Map<VehicleType,ParkingSpotManager> map) {
        this.map=map;
        this.levelNumber = levelNumber;
    }

    public boolean isSpotAvailable(VehicleType type){
        ParkingSpotManager manager=map.get(type);
        if(manager==null) return false;
        return manager.isSpotAvailable();
    }

    public ParkingSpot park(VehicleType type){
        ParkingSpotManager manager=map.get(type);
        if(manager!=null){
            return manager.park();
        }
        return null;
    }

    public void unpark(VehicleType type,ParkingSpot spot){
        ParkingSpotManager manager=map.get(type);
        if(manager!=null){
            manager.unpark(spot);
        }
    }

    public int getLevelNumber(){
        return levelNumber;
    }
}
