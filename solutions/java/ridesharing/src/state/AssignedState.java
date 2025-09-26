package state;

import entities.trip.Trip;
import entities.user.Driver;
import enums.TripStatus;

public class AssignedState implements TripState {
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
        trip.setStatus(TripStatus.IN_PROGRESS);
        trip.setState(new InProgressState());
    }

    @Override
    public void end(Trip trip) {
        System.out.println("cannot end a trip that is already assigned");
    }
}
