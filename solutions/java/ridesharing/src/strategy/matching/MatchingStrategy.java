package strategy.matching;

import java.util.List;

import entities.location.Location;
import entities.user.Driver;
import enums.VehicleType;

public interface MatchingStrategy {
    public List<Driver> findDrivers(List<Driver> allDrivers, Location pickupLocation, VehicleType vehicleType);
}
