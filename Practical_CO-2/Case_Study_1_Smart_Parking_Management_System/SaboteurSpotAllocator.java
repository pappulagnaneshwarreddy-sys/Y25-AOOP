package Case_Study_1_Smart_Parking_Management_System;

import java.util.*;

/**
 * Saboteur implementation that intentionally violates preconditions,
 * postconditions, and class invariants to verify contract test sensitivity.
 */
public class SaboteurSpotAllocator implements SpotAllocator {
    private final List<ParkingSpot> spots = new ArrayList<>();

    public SaboteurSpotAllocator(List<ParkingSpot> initialSpots) {
        this.spots.addAll(initialSpots);
    }

    @Override
    public ParkingSpot allocateSpot(Vehicle vehicle) {
        // VIOLATION 1: Ignores null preconditions completely
        // VIOLATION 2: Does not check if vehicle is already parked

        // VIOLATION 3: Returns a spot WITHOUT marking it occupied or setting the vehicle
        ParkingSpot spot = spots.get(0);
        return spot;
    }

    @Override
    public void releaseSpot(String spotId) {
        // VIOLATION: Empty implementation
    }

    @Override public int getTotalCapacity() { return spots.size(); }
    @Override public int getAvailableSpotsCount() { return spots.size(); } // Invariant broken
    @Override public int getOccupiedSpotsCount() { return 0; }
    @Override public boolean isVehicleParked(String plate) { return false; }

    @Override
    public void checkInvariants() {
        if (getAvailableSpotsCount() + getOccupiedSpotsCount() != getTotalCapacity()) {
            throw new AssertionError("Saboteur invariant failed");
        }
    }
}
