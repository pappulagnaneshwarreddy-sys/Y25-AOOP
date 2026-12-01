package Case_Study_1_Smart_Parking_Management_System;

import java.util.*;

public class FirstAvailableSpotAllocator implements SpotAllocator {
    private final List<ParkingSpot> spots = new ArrayList<>();
    private final Map<String, ParkingSpot> parkedVehicles = new HashMap<>();

    public FirstAvailableSpotAllocator(List<ParkingSpot> initialSpots) {
        this.spots.addAll(initialSpots);
        checkInvariants();
    }

    @Override
    public synchronized ParkingSpot allocateSpot(Vehicle vehicle) {
        checkInvariants();
        if (vehicle == null) throw new IllegalArgumentException("Vehicle cannot be null");
        if (isVehicleParked(vehicle.getLicensePlate())) {
            throw new IllegalArgumentException("Vehicle already parked: " + vehicle.getLicensePlate());
        }

        int oldAvailable = getAvailableSpotsCount();

        ParkingSpot target = spots.stream()
                .filter(s -> !s.isOccupied() && s.getSupportedType().compareTo(vehicle.getType()) >= 0)
                .findFirst()
                .orElseThrow(() -> new IllegalStateException("No available spots for vehicle type: " + vehicle.getType()));

        target.occupy(vehicle);
        parkedVehicles.put(vehicle.getLicensePlate(), target);

        assert target.isOccupied() : "Postcondition failed: spot not occupied";
        assert target.getParkedVehicle().equals(vehicle) : "Postcondition failed: vehicle mismatch";
        assert getAvailableSpotsCount() == oldAvailable - 1 : "Postcondition failed: available count mismatch";

        checkInvariants();
        return target;
    }

    @Override
    public synchronized void releaseSpot(String spotId) {
        checkInvariants();
        if (spotId == null) throw new IllegalArgumentException("Spot ID cannot be null");
        ParkingSpot target = spots.stream().filter(s -> s.getSpotId().equals(spotId)).findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Invalid spot ID: " + spotId));
        if (!target.isOccupied()) throw new IllegalStateException("Spot is already vacant: " + spotId);

        int oldAvailable = getAvailableSpotsCount();
        parkedVehicles.remove(target.getParkedVehicle().getLicensePlate());
        target.vacate();

        assert !target.isOccupied() : "Postcondition failed: spot still occupied";
        assert getAvailableSpotsCount() == oldAvailable + 1 : "Postcondition failed: count not incremented";
        checkInvariants();
    }

    @Override public int getTotalCapacity() { return spots.size(); }
    @Override public synchronized int getAvailableSpotsCount() { return (int) spots.stream().filter(s -> !s.isOccupied()).count(); }
    @Override public synchronized int getOccupiedSpotsCount() { return (int) spots.stream().filter(ParkingSpot::isOccupied).count(); }
    @Override public synchronized boolean isVehicleParked(String plate) { return parkedVehicles.containsKey(plate); }

    @Override
    public void checkInvariants() {
        assert getAvailableSpotsCount() >= 0 && getAvailableSpotsCount() <= getTotalCapacity() : "Invariant violated: spot count out of range";
        assert getAvailableSpotsCount() + getOccupiedSpotsCount() == getTotalCapacity() : "Invariant violated: sum != total";
    }
}
