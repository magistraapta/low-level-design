import java.util.Optional;

import entities.ParkingFloor;
import entities.ParkingLot;
import entities.ParkingSpot;
import entities.ParkingTicket;
import strategy.fee.FlateRateStrategy;
import strategy.parking.NearestFitStrategy;
import vehicle.Car;
import vehicle.Vehicle;
import vehicle.VehicleSize;

public class App {
    public static void main(String[] args) throws Exception {
        ParkingLot parkingLot = ParkingLot.getInstance();

        ParkingFloor parkingFloor1 = new ParkingFloor(1);
        parkingFloor1.addSpot(new ParkingSpot("F1-S1", VehicleSize.SMALL));
        parkingFloor1.addSpot(new ParkingSpot("F1-M1", VehicleSize.MEDIUM));
        parkingFloor1.addSpot(new ParkingSpot("F1-L1", VehicleSize.LARGE));

        parkingLot.addParkingFloor(parkingFloor1);

        parkingLot.setParkingStrategy(new NearestFitStrategy());
        parkingLot.setFeeStrategy(new FlateRateStrategy());

        parkingFloor1.displayAvailableSpots();

        Vehicle Car = new Car("1234567890");

        Optional<ParkingTicket> ticket = parkingLot.parkVehicle(Car);

        System.out.println("After parking\n");
        parkingFloor1.displayAvailableSpots();

        if (ticket.isPresent()) {
            Optional<Double> fee = parkingLot.unparkVehicle(Car.getLicenseNumber());
            fee.ifPresent(feeOptional -> System.out.println("Parking fee: " + feeOptional));
        }

        System.out.println("After unparking\n");
        parkingFloor1.displayAvailableSpots();
    }
}
