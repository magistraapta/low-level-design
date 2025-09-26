package entities;

import vehicle.Vehicle;
import vehicle.VehicleSize;

public class ParkingSpot {
    private final String parkingSpotId;
    private boolean isAvailable;
    private Vehicle parkedVehicle;
    private VehicleSize vehicleSize;

    public ParkingSpot(String parkingSpotId, VehicleSize vehicleSize) {
        this.parkingSpotId = parkingSpotId;
        this.vehicleSize = vehicleSize;
        this.isAvailable = true;
        this.parkedVehicle = null;
    }
    
    public String getParkingSpotId() {
        return parkingSpotId;
    }

    public VehicleSize getSpotSize() {
        return vehicleSize;
    }

    public void parkVehicle(Vehicle vehicle) {
        this.parkedVehicle= vehicle;
        this.isAvailable = false;
    }
    
    public void unparkVehicle(Vehicle vehicle) {
        this.parkedVehicle = null;
        this.isAvailable = true;
    }

    public boolean isAvailable() {
        return this.isAvailable;
    }

    public boolean canFitVehicle(Vehicle vehicle) {
        // Spot must be available to fit any vehicle
        if (!isAvailable) {
            return false;
        }

        VehicleSize spotSize = this.vehicleSize;
        VehicleSize incomingVehicleSize = vehicle.getVehicleSize();

        switch (spotSize) {
            case SMALL:
                return incomingVehicleSize == VehicleSize.SMALL;
            case MEDIUM:
                return incomingVehicleSize == VehicleSize.SMALL || incomingVehicleSize == VehicleSize.MEDIUM;
            case LARGE:
                // A large spot can fit any vehicle size
                return true;
            default:
                return false;
        }
    }
}
