package state;

import entities.trip.Trip;
import entities.user.Driver;
import enums.TripStatus;

public class RequestedState implements TripState {
    @Override
    public void request(Trip trip) {
        System.out.println("Trip is already requested");
    }

    @Override
    public void assignDriver(Trip trip, Driver driver) {
        trip.setDriver(driver);
        trip.setStatus(TripStatus.ACCEPTED);
        trip.setState(new AssignedState());
    }

    @Override
    public void start(Trip trip) {
        System.out.println("Trip is already started");
    }

    @Override
    public void end(Trip trip) {
        System.out.println("Trip is already ended");
    }
}

