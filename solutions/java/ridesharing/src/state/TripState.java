package state;

import entities.trip.Trip;
import entities.user.Driver;

public interface TripState {
    void request(Trip trip);
    void assignDriver(Trip trip, Driver driver);
    void start(Trip trip);
    void end(Trip trip);
}
