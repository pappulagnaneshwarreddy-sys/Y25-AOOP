import java.util.*;

public class LambdaSortDemo {
    public static void main(String[] args) {
        List<String> vehicles = new ArrayList<>();
        vehicles.add("TS09AB1234");
        vehicles.add("TS10CD5678");
        vehicles.add("TS11EF9012");

        vehicles.sort((a, b) -> a.compareTo(b));
        vehicles.forEach(vehicle -> System.out.println(vehicle));
    }
}
