package observer;

import entities.trip.Trip;

public interface TripObserver {
    void onUpdate(Trip trip);
}
