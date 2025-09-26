import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

import entities.location.Location;
import entities.trip.Trip;
import entities.user.Driver;
import entities.vehicle.Vehicle;
import enums.DriverStatus;
import enums.VehicleType;
import observer.Rider;
import strategy.fee.FeeStrategy;
import strategy.matching.MatchingStrategy;

public class RideSharingService {
    private static volatile RideSharingService instance;
    private Map<String, Rider> riders = new ConcurrentHashMap<>();
    private Map<String, Driver> drivers = new ConcurrentHashMap<>();
    private Map<String, Trip> trips = new ConcurrentHashMap<>();
    private MatchingStrategy matchingStrategy;
    private FeeStrategy feeStrategy;

    private RideSharingService() {}

    public static synchronized RideSharingService getInstance() {
        if (instance == null) {
            instance = new RideSharingService();
        }
        return instance;
    }
    
    public void setPricingStrategy(FeeStrategy feeStrategy) {
        this.feeStrategy = feeStrategy;
    }

    public void setMatchingStrategy(MatchingStrategy matchingStrategy) {
        this.matchingStrategy = matchingStrategy;
    }
    
    public Rider registerRider(String name, String contact) {
        Rider rider = new Rider(UUID.randomUUID().toString(), name, contact);
        riders.put(rider.getUserId(), rider);
        return rider;
    }
    
    public Driver registerDriver(String name, String contact, Vehicle vehicle, Location initialLocation) {
        Driver driver = new Driver(UUID.randomUUID().toString(), name, contact, vehicle, DriverStatus.OFFLINE, initialLocation);
        drivers.put(driver.getUserId(), driver);
        return driver;
    }

    public Trip requestRide(String riderId, Location pickupLocation, Location dropoffLocation, VehicleType vehicleType) {
        Rider rider = riders.get(riderId);
        if (rider == null) {
            throw new IllegalArgumentException("Rider not found");
        }

        System.out.println("New ride request received from rider: " + rider.getName());

        List<Driver> drivers = matchingStrategy.findDrivers(List.copyOf(this.drivers.values()), pickupLocation, vehicleType);
        if (drivers.isEmpty()) {
            System.out.println("No drivers found for the request");
            return null;
        }

        System.out.println("available drivers: " + drivers.size());

        // calculate fare
        double fare = feeStrategy.calculateFeeBasedOnDistance(pickupLocation, dropoffLocation, vehicleType);

        // build trip
        Trip trip = new Trip.TripBuilder()
            .withRider(rider)
            .withPickupLocation(pickupLocation)
            .withDropoffLocation(dropoffLocation)
            .withFare(fare)
            .build();

        // add trip to trips
        trips.put(trip.getTripId(), trip);

        System.out.println("Notifying nearby drivers of the new ride request...");
        for (Driver driver : drivers) {
            System.out.println(" > Notifying " + driver.getName() + " at " + driver.getCurrentLocation());
            driver.onUpdate(trip);
        }

        return trip;
    }

    public void acceptRide(String tripId, String driverId) {
        Driver driver = drivers.get(driverId);
        Trip trip = trips.get(tripId);

        if (driver == null || trip == null) {
            throw new IllegalArgumentException("Driver or trip not found");
        }

        System.out.println("\n--- Driver " + driver.getName() + " accepted the ride ---");


        driver.setStatus(DriverStatus.ON_TRIP);
        trip.assignDriver(driver);
        driver.addTripHistory(trip);
        trip.getRider().addTripHistory(trip);
    }

    public void startRide(String tripId) {
        Trip trip = trips.get(tripId);
        if (trip == null) {
            throw new IllegalArgumentException("Trip not found");
        }

        System.out.println("\n--- Driver " + trip.getDriver().getName() + " started the ride ---");
        trip.startTrip();
    }

    public void endRide(String tripId) {
        Trip trip = trips.get(tripId);

        if (trip == null) {
            throw new IllegalArgumentException("Trip not found");
        }

        System.out.println("\n--- Driver " + trip.getDriver().getName() + " ended the ride ---");
        trip.endTrip();
        trip.getDriver().setStatus(DriverStatus.OFFLINE);
        trip.getRider().addTripHistory(trip);
        trip.getDriver().addTripHistory(trip);
    }
}
