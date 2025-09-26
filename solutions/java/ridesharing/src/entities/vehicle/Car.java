package entities.vehicle;
import enums.VehicleType;

public class Car extends Vehicle {
    public Car(String licenseNumber, VehicleType vehicleType) {
        super(licenseNumber, VehicleType.SEDAN);
    }
}
