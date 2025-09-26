package entities;

import java.util.Comparator;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

import vehicle.Vehicle;
import vehicle.VehicleSize;

public class ParkingFloor {
    private final int level;

    private final Map<String, ParkingSpot> parkingSpots;

    public ParkingFloor(int level) {
        this.level = level;
        this.parkingSpots = new ConcurrentHashMap<>();
    }

    public void addSpot(ParkingSpot parkingSpot) {
        parkingSpots.put(parkingSpot.getParkingSpotId(), parkingSpot);
    }

    public synchronized Optional<ParkingSpot> findAvailableSpot(Vehicle vehicle) {
        return parkingSpots.values().stream()
            .filter(parkingSpot -> parkingSpot.isAvailable())
            .filter(parkingSpot -> parkingSpot.canFitVehicle(vehicle))
            .sorted(Comparator.comparingInt(parkingSpot -> parkingSpot.getSpotSize().ordinal()))
            .findFirst();
    }

    public void displayAvailableSpots() {
        Map<VehicleSize, Long> availableSpots = parkingSpots.values().stream()
            .filter(parkingSpot -> parkingSpot.isAvailable())
            .collect(Collectors.groupingBy(ParkingSpot::getSpotSize, Collectors.counting()));

        for (VehicleSize size : VehicleSize.values()) {
            System.out.printf("  %s spots: %d\n", size, availableSpots.getOrDefault(size, 0L));
        }
    }
}
