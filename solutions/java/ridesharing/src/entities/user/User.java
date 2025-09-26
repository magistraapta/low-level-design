package entities.user;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import entities.trip.Trip;
import observer.TripObserver;

public abstract class User implements TripObserver {
    private final String userId;
    private final String name;
    private final String contact;
    private final List<Trip> tripHistory;

    public User(String userId, String name, String contact) {
        this.userId = UUID.randomUUID().toString();
        this.name = name;
        this.tripHistory = new ArrayList<>();
        this.contact = contact;
    }

    public String getName() {
        return name;
    }

    public String getUserId() {
        return userId;
    }

    public void addTripHistory(Trip trip) {
        tripHistory.add(trip);
    }

    public List<Trip> getTripHistory() {
        return tripHistory;
    }

    public String getContact() {
        return contact;
    }

}
