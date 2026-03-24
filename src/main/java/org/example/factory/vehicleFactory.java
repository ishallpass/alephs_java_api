package org.example.factory;

import org.example.model.Vehicle;
import org.example.model.VehicleType;

public class vehicleFactory {
    public  static Vehicle createVehicle(VehicleType vehicleType){
        return switch (vehicleType){
            case TRUCK-> new Vehicle(VehicleType.TRUCK,2000,1500,"SCANIA");
            case VAN-> new Vehicle(VehicleType.VAN,1200,900,"FORD");
            case DRONE -> new Vehicle(VehicleType.DRONE,50,10,"DJI");
        };
    }
}
