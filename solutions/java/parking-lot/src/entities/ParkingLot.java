package entities;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

import entities.ParkingFloor;
import entities.ParkingSpot;
import entities.ParkingTicket;
import strategy.fee.FeeStrategy;
import strategy.fee.FlateRateStrategy;
import strategy.parking.NearestFitStrategy;
import strategy.parking.ParkingStrategy;
import vehicle.Vehicle;

public class ParkingLot {
    private static ParkingLot instance;
    private final List<ParkingFloor> parkingFloors = new ArrayList<>();
    private final Map<String, ParkingTicket> parkingTickets;
    private  ParkingStrategy parkingStrategy;
    private  FeeStrategy feeStrategy;

    private ParkingLot() {
        this.parkingStrategy = new NearestFitStrategy();
        this.feeStrategy = new FlateRateStrategy();
        this.parkingTickets = new ConcurrentHashMap<>();
    }

    public static synchronized ParkingLot getInstance() {
        if (instance == null) {
            instance = new ParkingLot();
        }
        return instance;
    }

    public void addParkingFloor(ParkingFloor parkingFloor) {
        this.parkingFloors.add(parkingFloor);
    }

    public void setParkingStrategy(ParkingStrategy parkingStrategy) {
        this.parkingStrategy = parkingStrategy;
    }

    public void setFeeStrategy(FeeStrategy feeStrategy) {
        this.feeStrategy = feeStrategy;
    }

    public Optional<ParkingTicket> parkVehicle(Vehicle vehicle) {
        Optional<ParkingSpot> availableSpot = parkingStrategy.findSpot(parkingFloors, vehicle);

        if (availableSpot.isPresent()) {
            ParkingSpot spot = availableSpot.get();
            spot.parkVehicle(vehicle);
            ParkingTicket ticket = new ParkingTicket(spot, vehicle);
            parkingTickets.put(vehicle.getLicenseNumber(), ticket);
            return Optional.of(ticket);
        }

        System.out.println("No available spot found for vehicle: " + vehicle.getLicenseNumber());
        return Optional.empty();
    
    }

    public Optional<Double> unparkVehicle(String licenseNumber) {
        ParkingTicket ticket = parkingTickets.remove(licenseNumber);

        if (ticket == null) {
            System.out.println("Ticket not found for vehicle: " + licenseNumber);
            return Optional.empty();
        }

        ticket.setExitTime(new Date().getTime());
        ticket.getParkingSpot().unparkVehicle(ticket.getVehicle());
        parkingTickets.remove(ticket.getTicketId());

        Double parkingFee = feeStrategy.calculateFee(ticket);
        System.out.println("Parking fee for vehicle: " + licenseNumber + " is " + parkingFee);
        return Optional.of(parkingFee);
    }
}

