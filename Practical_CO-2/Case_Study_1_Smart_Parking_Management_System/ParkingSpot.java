package Case_Study_1_Smart_Parking_Management_System;

public class ParkingSpot {
    private final String spotId;
    private final VehicleType supportedType;
    private final int distanceToEntrance;
    private boolean occupied;
    private Vehicle parkedVehicle;

    public ParkingSpot(String spotId, VehicleType supportedType, int distanceToEntrance) {
        this.spotId = spotId;
        this.supportedType = supportedType;
        this.distanceToEntrance = distanceToEntrance;
        this.occupied = false;
        this.parkedVehicle = null;
    }

    public String getSpotId() { return spotId; }
    public VehicleType getSupportedType() { return supportedType; }
    public int getDistanceToEntrance() { return distanceToEntrance; }
    public boolean isOccupied() { return occupied; }
    public Vehicle getParkedVehicle() { return parkedVehicle; }

    public void occupy(Vehicle vehicle) {
        this.parkedVehicle = vehicle;
        this.occupied = true;
    }

    public void vacate() {
        this.parkedVehicle = null;
        this.occupied = false;
    }
}
