package strategy.fee;

import entities.location.Location;
import enums.VehicleType;

public interface FeeStrategy {
    public double calculateFeeBasedOnDistance(Location pickupLocation, Location dropoffLocation, VehicleType vehicleType);
}
