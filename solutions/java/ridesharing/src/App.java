import entities.location.Location;
import entities.trip.Trip;
import entities.user.Driver;
import entities.vehicle.Vehicle;
import enums.DriverStatus;
import enums.VehicleType;
import observer.Rider;
import strategy.fee.BasedOnDistance;
import strategy.matching.NearestDriver;

public class App {
    public static void main(String[] args) throws Exception {
        RideSharingService service = RideSharingService.getInstance();
        service.setMatchingStrategy(new NearestDriver());
        service.setPricingStrategy(new BasedOnDistance());

        Rider alice = service.registerRider("Alice", "1234567890");

        Driver bob = service.registerDriver("Bob", "1234567890",
            new Vehicle("12345", VehicleType.SEDAN), new Location(1.0, 1.0));
        Driver john = service.registerDriver("John", "1234567890",
            new Vehicle("123455", VehicleType.SEDAN), new Location(1.5, 3.0));

        bob.setStatus(DriverStatus.ONLINE);
        john.setStatus(DriverStatus.ONLINE);
        

        Location pickupLocation = new Location(1.5, 3.0);
        Location dropoffLocation = new Location(5.0, 5.0);

        System.out.printf("\n User: %s is requesting a ride", alice.getName());
        Thread.sleep(1000);

        Trip trip1 = service.requestRide(alice.getUserId(), pickupLocation, dropoffLocation, VehicleType.SEDAN);

        if (trip1 != null) {
            // 5. One of the nearby drivers accepts the ride
            // In this case, Bob (1.0, 1.0) is closer than David (10.0, 10.0 is too far).
            // Charlie is ignored because he drives an SUV.
            System.out.printf("\n Driver: %s is accepting the ride", bob.getName());
            Thread.sleep(1000);
            service.acceptRide(trip1.getTripId(),bob.getUserId());

            // 6. The trip progresses
            System.out.println("\nDriver is heading to pickup...\n");
            Thread.sleep(1000);
            service.startRide(trip1.getTripId());
            System.out.println("\nRide in progress...\n");
            Thread.sleep(1500);
            service.endRide(trip1.getTripId());
        }

        System.out.println("\n--- Checking Trip History ---");
        System.out.println("Alice's trip history: " + alice.getTripHistory());
        System.out.println("Bob's trip history: " + bob.getTripHistory());


        
    }
}
