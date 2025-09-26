package entities.trip;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import entities.location.Location;
import entities.user.Driver;
import enums.TripStatus;
import observer.Rider;
import observer.TripObserver;
import state.RequestedState;
import state.TripState;

public class Trip {
    private final String tripId;
    private final Rider rider;
    private Driver driver;
    private Location pickupLocation;
    private Location dropoffLocation;
    private TripStatus status;
    private double fare;

    private TripState state;
    private final List<TripObserver> observers = new ArrayList<>();

    private Trip(TripBuilder tripBuilder) {
        this.tripId = tripBuilder.tripId;
        this.rider = tripBuilder.rider;
        this.pickupLocation = tripBuilder.pickupLocation;
        this.dropoffLocation = tripBuilder.dropoffLocation;
        this.status = TripStatus.REQUESTED;
        this.fare = tripBuilder.fare;
        this.state = new RequestedState();
    }

    public void addObserver(TripObserver observer) {
        observers.add(observer);
    }

    public void notifyObservers() {
        for (TripObserver observer : observers) {
            observer.onUpdate(this);
        }
    }

    public void assignDriver(Driver driver) {
        state.assignDriver(this, driver);
        notifyObservers();
    }

    public void startTrip() {
        state.start(this);
        notifyObservers();
    }

    public void endTrip() {
        state.end(this);
        notifyObservers();
    }
    

    // getters
    public String getTripId() { return tripId; }
    public Rider getRider() { return rider; }
    public Driver getDriver() { return driver; }
    public Location getPickupLocation() { return pickupLocation; }
    public Location getDropoffLocation() { return dropoffLocation; }
    public TripStatus getStatus() { return status; }
    public TripState getState() { return state; }

    public void setStatus(TripStatus status) {
        this.status = status;
    }
    
    public void setState(TripState state) {
        this.state = state;
    }

    public void setDriver(Driver driver) {
        this.driver = driver;
    }

    public static class TripBuilder {
        private String tripId;
        private Rider rider;
        private Location pickupLocation;
        private Location dropoffLocation;
        private double fare;

        public TripBuilder() {
            this.tripId = UUID.randomUUID().toString();
        }

        public TripBuilder withRider(Rider rider) {
            this.rider = rider;
            return this;
        }

        public TripBuilder withPickupLocation(Location pickupLocation) {
            this.pickupLocation = pickupLocation;
            return this;
        }

        public TripBuilder withDropoffLocation(Location dropoffLocation) {
            this.dropoffLocation = dropoffLocation;
            return this;
        }

        public TripBuilder withFare(double fare) {
            this.fare = fare;
            return this;
        }
        
        public Trip build() {
            if (this.rider == null || this.pickupLocation == null || this.dropoffLocation == null || this.fare == 0) {
                throw new IllegalStateException("Rider, pickup, and dropoff locations are required to build a trip.");
            }
            return new Trip(this);
        }
    }

    @Override
    public String toString() {
        return "Trip [id=" + tripId + ", status=" + status + ", fare=$" + String.format("%.2f", fare) + "]";
    }
}
