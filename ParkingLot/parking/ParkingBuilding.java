package com.parkinglot.parking;

import com.parkinglot.entity.ParkingSpot;
import com.parkinglot.entity.Ticket;
import com.parkinglot.entity.Vehicle;

import java.util.List;

public class ParkingBuilding {

    private final List<ParkingLevel> parkingLevels;

//    private final ParkingSpotSearchStrategy parkingSpotSearchStrategy;

    public ParkingBuilding(List<ParkingLevel> parkingLevels) {
        this.parkingLevels = parkingLevels;
    }


    //Here doing a linear search, but a search and find strategy can be applied with different strategies using strategy pattern
    //to locate a parking spot.
    public Ticket allocate(Vehicle vehicle){
        Ticket ticket=null;
        //Instead of this for loop, a strategy can be called that locates and returns an appropriate parking spot
        for(ParkingLevel level:parkingLevels){
            if(level.isSpotAvailable(vehicle.getVehicleType())){
                ParkingSpot spot=level.park(vehicle.getVehicleType());
                ticket=new Ticket(vehicle,spot,level);
                System.out.println("Vehicle Entered : \n Vehicle Number: "+vehicle.getVehicleNumber()+"\n " +
                        "Parking Level: "+level.getLevelNumber()+"\n"+
                        "Parking Spot: "+spot.getId());
                return ticket;
            }
        }
        throw new IllegalStateException("Parking Full - No Parking Spot Available");
    }

    public void deAllocate(Ticket ticket){
        ticket.getLevel().
                unpark(ticket.getVehicle().getVehicleType(), ticket.getSpot());
    }
}
