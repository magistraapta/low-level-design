package observer;

import entities.trip.Trip;
import entities.user.User;

public class Rider extends User {
    public Rider(String userId, String name, String contact) {
        super(userId, name, contact);
    }

    @Override
    public void onUpdate(Trip trip) {
        System.out.printf("Notification for rider: %s\n", getName());
        System.out.printf("Trip: %s status: %s \n", trip.getTripId(), trip.getStatus());

        if (trip.getDriver() != null) {
            System.out.printf("  Driver: %s in a %s (%s)\n",
                    trip.getDriver().getName(), trip.getDriver().getVehicle().getType(),
                    trip.getDriver().getVehicle().getLicenseNumber());
        }
    }
}
