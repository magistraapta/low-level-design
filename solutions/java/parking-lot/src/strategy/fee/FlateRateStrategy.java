package strategy.fee;

import entities.ParkingTicket;

/*
 * Calculate the fee based on the flat rate per hour
 */

public class FlateRateStrategy implements FeeStrategy {

    private final double RATE_PER_HOUR = 10.0;

    @Override
    public double calculateFee(ParkingTicket parkingTicket) {
        long duration = parkingTicket.getExitTime() - parkingTicket.getEntryTime();
        long hours = duration / 3600000;
        if (duration % 3600000 != 0) hours++; // round up
        return Math.max(RATE_PER_HOUR, RATE_PER_HOUR * hours);
    }
}
