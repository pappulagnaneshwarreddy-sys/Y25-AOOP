abstract class ParkingSpot {
    abstract void display();
}

class CarParkingSpot extends ParkingSpot {
    void display() {
        System.out.println("Car parking spot");
    }
}

class BikeParkingSpot extends ParkingSpot {
    void display() {
        System.out.println("Bike parking spot");
    }
}

class ElectricParkingSpot extends ParkingSpot {
    void display() {
        System.out.println("Electric vehicle parking spot");
    }
}

class ParkingSpotFactory {
    public static ParkingSpot createSpot(String type) {
        if (type.equalsIgnoreCase("CAR")) {
            return new CarParkingSpot();
        }
        if (type.equalsIgnoreCase("BIKE")) {
            return new BikeParkingSpot();
        }
        if (type.equalsIgnoreCase("ELECTRIC")) {
            return new ElectricParkingSpot();
        }
        throw new IllegalArgumentException("Invalid spot type");
    }
}

public class FactoryPatternDemo {
    public static void main(String[] args) {
        ParkingSpot spot = ParkingSpotFactory.createSpot("CAR");
        spot.display();
    }
}
