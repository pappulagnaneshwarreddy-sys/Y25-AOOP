import java.util.*;
import java.util.stream.*;

class ParkingSpot {
    int spotId;
    boolean available;

    ParkingSpot(int spotId, boolean available) {
        this.spotId = spotId;
        this.available = available;
    }
}

public class StreamFilterDemo {
    public static void main(String[] args) {
        List<ParkingSpot> spots = List.of(
            new ParkingSpot(101, true),
            new ParkingSpot(102, false),
            new ParkingSpot(103, true),
            new ParkingSpot(104, false)
        );

        List<ParkingSpot> availableSpots = spots.stream()
                .filter(spot -> spot.available)
                .collect(Collectors.toList());

        availableSpots.forEach(spot -> System.out.println(spot.spotId));
    }
}
