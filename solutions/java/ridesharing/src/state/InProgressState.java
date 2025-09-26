package state;

import entities.trip.Trip;
import enums.TripStatus;
import entities.user.Driver;

public class InProgressState implements TripState {
    @Override
    public void request(Trip trip) {
        System.out.println("Trip is already requested");
    }

    @Override
    public void assignDriver(Trip trip, Driver driver) {
        System.out.println("Trip is already assigned to a driver");
    }

    @Override
    public void start(Trip trip) {
        System.out.println("Trip is already started");
    }

    @Override
    public void end(Trip trip) {
        trip.setStatus(TripStatus.COMPLETED);
        trip.setState(new CompletedState());
    }
}
