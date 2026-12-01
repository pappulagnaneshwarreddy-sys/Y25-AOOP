package Case_Study_1_Smart_Parking_Management_System;

import java.util.List;

public class ContractTestSuite {

    public static void runAllTests(SpotAllocator allocator, String testName) {
        System.out.println("--- Running Contract Test Suite for: " + testName + " ---");
        try {
            testPreconditionNullVehicle(allocator);
            testAllocationPostconditionsAndInvariants(allocator);
            testDuplicateVehiclePrecondition(allocator);
            System.out.println(">>> [PASS] All contract tests passed for: " + testName);
        } catch (AssertionError | Exception e) {
            System.out.println(">>> [FAIL] Contract violation detected in " + testName + ": " + e.getMessage());
        }
    }

    private static void testPreconditionNullVehicle(SpotAllocator allocator) {
        try {
            allocator.allocateSpot(null);
            throw new AssertionError("Test Failed: Allocator accepted null vehicle (Precondition ignored)!");
        } catch (IllegalArgumentException e) {
            // Expected
        }
    }

    private static void testAllocationPostconditionsAndInvariants(SpotAllocator allocator) {
        Vehicle v1 = new Vehicle("TS09AB1234", VehicleType.SEDAN);
        int initialAvailable = allocator.getAvailableSpotsCount();

        ParkingSpot allocated = allocator.allocateSpot(v1);

        if (allocated == null) throw new AssertionError("Postcondition failed: Returned spot is null");
        if (!allocated.isOccupied()) throw new AssertionError("Postcondition failed: Spot is not marked occupied");
        if (allocated.getParkedVehicle() == null || !allocated.getParkedVehicle().equals(v1)) {
            throw new AssertionError("Postcondition failed: Parked vehicle does not match");
        }
        if (allocator.getAvailableSpotsCount() != initialAvailable - 1) {
            throw new AssertionError("Postcondition failed: Available count did not decrement by 1");
        }
        if (!allocator.isVehicleParked("TS09AB1234")) {
            throw new AssertionError("Postcondition failed: isVehicleParked returned false");
        }

        allocator.checkInvariants();
    }

    private static void testDuplicateVehiclePrecondition(SpotAllocator allocator) {
        Vehicle v2 = new Vehicle("TS09AB1234", VehicleType.SEDAN);
        try {
            allocator.allocateSpot(v2);
            throw new AssertionError("Test Failed: System accepted duplicate parking for same license plate!");
        } catch (IllegalArgumentException e) {
            // Expected
        }
    }

    public static void main(String[] args) {
        runAllTests(new FirstAvailableSpotAllocator(createTestSpots()), "FirstAvailableSpotAllocator");
        runAllTests(new BestFitSpotAllocator(createTestSpots()), "BestFitSpotAllocator");
        runAllTests(new NearestToEntranceSpotAllocator(createTestSpots()), "NearestToEntranceSpotAllocator");
        runAllTests(new SaboteurSpotAllocator(createTestSpots()), "SaboteurSpotAllocator");
    }

    private static List<ParkingSpot> createTestSpots() {
        return List.of(
            new ParkingSpot("S1", VehicleType.SEDAN, 10),
            new ParkingSpot("S2", VehicleType.TRUCK, 25),
            new ParkingSpot("S3", VehicleType.MOTORCYCLE, 5)
        );
    }
}
