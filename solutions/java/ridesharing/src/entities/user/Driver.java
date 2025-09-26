package entities.user;

import entities.location.Location;
import entities.vehicle.Vehicle;
import entities.trip.Trip;
import enums.DriverStatus;
import enums.TripStatus;

public class Driver extends User {
    private Location currentLocation;
    private DriverStatus status;
    private final Vehicle vehicle;

    public Driver(String userId, String name, String contact, Vehicle vehicle, DriverStatus status, Location currentLocation) {
        super(userId, name, contact);
        this.status = DriverStatus.OFFLINE;
        this.currentLocation = currentLocation;
        this.vehicle = vehicle;
    }

    public DriverStatus getDriverStatus() {
        return status;
    }

    public Location getCurrentLocation() {
        return currentLocation;
    }

    public void setStatus(DriverStatus status) {
        this.status = status;
    }

    public void setCurrentLocation(Location currentLocation) {
        this.currentLocation = currentLocation;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    @Override
    public String getContact() {
        return getContact();
    }

    @Override
    public void onUpdate(Trip trip) {
        System.out.printf("Notification for driver: %s", getName());
        System.out.printf("Trip: %s status: %s \n", trip.getTripId(), trip.getStatus());

        if (trip.getStatus() == TripStatus.REQUESTED) {
            System.out.println("New trip request is available to you");
        }
    }

}
