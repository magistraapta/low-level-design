package strategy.fee;

import entities.location.Location;
import enums.VehicleType;

public class BasedOnDistance implements FeeStrategy {
    private final double FEE_PER_KM = 10;

    @Override
    public double calculateFeeBasedOnDistance(Location pickupLocation, Location dropoffLocation, VehicleType vehicleType) {
        double distance = pickupLocation.getDistanceTo(dropoffLocation);
        return distance * FEE_PER_KM;
    }

}
