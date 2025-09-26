package strategy.matching;

import java.util.List;
import java.util.stream.Collectors;

import entities.location.Location;
import entities.user.Driver;
import enums.DriverStatus;
import enums.VehicleType;

public class NearestDriver implements MatchingStrategy {

    private final double MAX_DISTANCE = 5.0;

    @Override
    public List<Driver> findDrivers(List<Driver> allDrivers, Location pickupLocation, VehicleType vehicleType) {
        System.out.println("Finding drivers for pickup location: " + pickupLocation + " and vehicle type: " + vehicleType);
        return allDrivers.stream()
            .filter(driver -> driver.getDriverStatus() == DriverStatus.ONLINE)
            .filter(driver -> driver.getVehicle().getType() == vehicleType)
            .filter(driver -> driver.getCurrentLocation().getDistanceTo(pickupLocation) <= MAX_DISTANCE)
            .collect(Collectors.toList());
    }

}
