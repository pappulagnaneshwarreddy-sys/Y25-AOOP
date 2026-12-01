class ParkingConfiguration {
    private static final ParkingConfiguration instance = new ParkingConfiguration();

    private ParkingConfiguration() {
        System.out.println("Configuration object created");
    }

    public static ParkingConfiguration getInstance() {
        return instance;
    }

    public void display() {
        System.out.println("Parking configuration loaded");
    }
}

public class SingletonPatternDemo {
    public static void main(String[] args) {
        ParkingConfiguration obj1 = ParkingConfiguration.getInstance();
        ParkingConfiguration obj2 = ParkingConfiguration.getInstance();
        obj1.display();
        System.out.println(obj1 == obj2);
    }
}
