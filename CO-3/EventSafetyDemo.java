import java.util.HashSet;
import java.util.Set;

class PaymentEventHandler {
    private Set<String> processedEvents = new HashSet<>();

    public void processPayment(String eventId) {
        if (!processedEvents.add(eventId)) {
            System.out.println("Duplicate event ignored");
            return;
        }
        System.out.println("Payment processed");
    }
}

public class EventSafetyDemo {
    public static void main(String[] args) {
        PaymentEventHandler handler = new PaymentEventHandler();
        handler.processPayment("PAY101");
        handler.processPayment("PAY101");
    }
}
