package Case_Study_1_Smart_Parking_Management_System;

import java.util.*;

public class NearestToEntranceSpotAllocator implements SpotAllocator {
    private final List<ParkingSpot> spots = new ArrayList<>();
    private final Map<String, ParkingSpot> parkedVehicles = new HashMap<>();

    public NearestToEntranceSpotAllocator(List<ParkingSpot> initialSpots) {
        this.spots.addAll(initialSpots);
        checkInvariants();
    }

    @Override
    public synchronized ParkingSpot allocateSpot(Vehicle vehicle) {
        checkInvariants();
        if (vehicle == null) throw new IllegalArgumentException("Vehicle cannot be null");
        if (isVehicleParked(vehicle.getLicensePlate())) throw new IllegalArgumentException("Vehicle already parked");

        int oldAvailable = getAvailableSpotsCount();

        ParkingSpot target = spots.stream()
                .filter(s -> !s.isOccupied() && s.getSupportedType().compareTo(vehicle.getType()) >= 0)
                .min(Comparator.comparingInt(ParkingSpot::getDistanceToEntrance))
                .orElseThrow(() -> new IllegalStateException("No spot available"));

        target.occupy(vehicle);
        parkedVehicles.put(vehicle.getLicensePlate(), target);

        assert target.isOccupied();
        assert getAvailableSpotsCount() == oldAvailable - 1;
        checkInvariants();
        return target;
    }

    @Override
    public synchronized void releaseSpot(String spotId) {
        checkInvariants();
        ParkingSpot target = spots.stream().filter(s -> s.getSpotId().equals(spotId)).findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Invalid spot ID"));
        if (!target.isOccupied()) throw new IllegalStateException("Spot vacant");

        parkedVehicles.remove(target.getParkedVehicle().getLicensePlate());
        target.vacate();
        checkInvariants();
    }

    @Override public int getTotalCapacity() { return spots.size(); }
    @Override public synchronized int getAvailableSpotsCount() { return (int) spots.stream().filter(s -> !s.isOccupied()).count(); }
    @Override public synchronized int getOccupiedSpotsCount() { return (int) spots.stream().filter(ParkingSpot::isOccupied).count(); }
    @Override public synchronized boolean isVehicleParked(String plate) { return parkedVehicles.containsKey(plate); }

    @Override
    public void checkInvariants() {
        assert getAvailableSpotsCount() + getOccupiedSpotsCount() == getTotalCapacity();
    }
}
