package Case_Study_1_Smart_Parking_Management_System;

/**
 * Interface representing the Smart Parking Spot Allocator contract.
 *
 * <p><b>Contract Specification (Design by Contract):</b></p>
 *
 * <ul>
 *   <li><b>Class Invariant:</b>
 *     <ul>
 *       <li>{@code 0 <= getAvailableSpotsCount() <= getTotalCapacity()}</li>
 *       <li>{@code getAvailableSpotsCount() + getOccupiedSpotsCount() == getTotalCapacity()}</li>
 *       <li>Every allocated spot references a distinct, non-null Vehicle license plate.</li>
 *     </ul>
 *   </li>
 *   <li><b>Additional Contract Clauses:</b>
 *     <ul>
 *       <li>Clause 1 (Thread Safety): Allocation and release operations must maintain state integrity under concurrent invocations.</li>
 *       <li>Clause 2 (Query Purity): {@code getAvailableSpotsCount()} and {@code isVehicleParked()} are side-effect free.</li>
 *       <li>Clause 3 (Size Compatibility): A spot cannot be allocated to a vehicle exceeding the spot's supported size.</li>
 *       <li>Clause 4 (Deterministic Exception): When full, throws {@code IllegalStateException} with state unchanged.</li>
 *       <li>Clause 5 (Time Complexity): Spot lookup must execute in O(N) or better.</li>
 *       <li>Clause 6 (Deterministic Selection): Subclasses must document their spot selection strategy deterministically.</li>
 *     </ul>
 *   </li>
 * </ul>
 */
public interface SpotAllocator {

    /**
     * Allocates an available parking spot for the specified vehicle.
     *
     * @param vehicle the vehicle requesting allocation (non-null, unique license plate)
     * @return the allocated ParkingSpot
     * @throws IllegalArgumentException if vehicle is null or already parked in the system (Precondition violation)
     * @throws IllegalStateException if no suitable spot is currently available (Precondition violation)
     *
     * <p><b>Preconditions:</b></p>
     * <ul>
     *   <li>{@code vehicle != null}</li>
     *   <li>{@code !isVehicleParked(vehicle.getLicensePlate())}</li>
     *   <li>{@code getAvailableSpotsCount() > 0}</li>
     * </ul>
     *
     * <p><b>Postconditions:</b></p>
     * <ul>
     *   <li>{@code returnedSpot != null && returnedSpot.isOccupied()}</li>
     *   <li>{@code returnedSpot.getParkedVehicle().equals(vehicle)}</li>
     *   <li>{@code getAvailableSpotsCount() == old(getAvailableSpotsCount()) - 1}</li>
     *   <li>{@code isVehicleParked(vehicle.getLicensePlate()) == true}</li>
     * </ul>
     */
    ParkingSpot allocateSpot(Vehicle vehicle);

    /**
     * Releases a parking spot by spot ID.
     *
     * @param spotId the identifier of the spot to vacate
     * @throws IllegalArgumentException if spotId is null or invalid
     * @throws IllegalStateException if spot is already vacant
     *
     * <p><b>Preconditions:</b></p>
     * <ul>
     *   <li>{@code spotId != null && isValidSpot(spotId)}</li>
     *   <li>{@code isSpotOccupied(spotId)}</li>
     * </ul>
     *
     * <p><b>Postconditions:</b></p>
     * <ul>
     *   <li>{@code !isSpotOccupied(spotId)}</li>
     *   <li>{@code getAvailableSpotsCount() == old(getAvailableSpotsCount()) + 1}</li>
     * </ul>
     */
    void releaseSpot(String spotId);

    int getTotalCapacity();
    int getAvailableSpotsCount();
    int getOccupiedSpotsCount();
    boolean isVehicleParked(String licensePlate);
    void checkInvariants();
}
