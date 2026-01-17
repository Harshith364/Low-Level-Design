package com.parkinglot.spotmanager;

import com.parkinglot.entity.ParkingSpot;
import com.parkinglot.spotlookupstrategy.ParkingSpotLookupStrategy;

import java.util.List;
import java.util.concurrent.locks.ReentrantLock;

public abstract class ParkingSpotManager {

    protected List<ParkingSpot> parkingSpotList;
    protected ParkingSpotLookupStrategy parkingSpotLookupStrategy;
    ReentrantLock lock=new ReentrantLock(true);

    public ParkingSpotManager(List<ParkingSpot> parkingSpotList,ParkingSpotLookupStrategy parkingSpotLookupStrategy){
        this.parkingSpotList=parkingSpotList;
        this.parkingSpotLookupStrategy=parkingSpotLookupStrategy;
    }

    public ParkingSpot park(){
        lock.lock();
        try{
            ParkingSpot spot=parkingSpotLookupStrategy.findSpot(parkingSpotList);
            if(spot == null) return null;
            spot.occupySpot(true);
            return spot;
        }finally {
            lock.unlock();
        }
    }

    public void unpark(ParkingSpot spot){
        lock.lock();
        try{
            spot.releaseSpot();
        }finally {
            lock.unlock();
        }
    }

    public boolean isSpotAvailable(){
        return parkingSpotList.stream().anyMatch(spot->!spot.isOccupied());
    }
}
