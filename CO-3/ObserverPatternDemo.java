import java.util.*;

interface BookingObserver {
    void update(String message);
}

class CustomerNotification implements BookingObserver {
    public void update(String message) {
        System.out.println("Customer notification: " + message);
    }
}

class AdminNotification implements BookingObserver {
    public void update(String message) {
        System.out.println("Admin notification: " + message);
    }
}

class BookingManager {
    private List<BookingObserver> observers = new ArrayList<>();

    public void addObserver(BookingObserver observer) {
        observers.add(observer);
    }

    public void removeObserver(BookingObserver observer) {
        observers.remove(observer);
    }

    public void confirmBooking() {
        System.out.println("Booking confirmed");
        notifyObservers("A new booking has been confirmed");
    }

    private void notifyObservers(String message) {
        for (BookingObserver observer : List.copyOf(observers)) {
            observer.update(message);
        }
    }
}

public class ObserverPatternDemo {
    public static void main(String[] args) {
        BookingManager manager = new BookingManager();
        manager.addObserver(new CustomerNotification());
        manager.addObserver(new AdminNotification());
        manager.confirmBooking();
    }
}
