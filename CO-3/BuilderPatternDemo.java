class Booking {
    private final int bookingId;
    private final String customerName;
    private final String vehicleNumber;
    private final String location;
    private final int hours;

    private Booking(Builder builder) {
        this.bookingId = builder.bookingId;
        this.customerName = builder.customerName;
        this.vehicleNumber = builder.vehicleNumber;
        this.location = builder.location;
        this.hours = builder.hours;
    }

    public void display() {
        System.out.println("Booking ID: " + bookingId);
        System.out.println("Customer: " + customerName);
        System.out.println("Vehicle: " + vehicleNumber);
        System.out.println("Location: " + location);
        System.out.println("Hours: " + hours);
    }

    static class Builder {
        private final int bookingId;
        private String customerName;
        private String vehicleNumber;
        private String location;
        private int hours;

        Builder(int bookingId) {
            this.bookingId = bookingId;
        }

        Builder customer(String name) {
            this.customerName = name;
            return this;
        }

        Builder vehicle(String vehicle) {
            this.vehicleNumber = vehicle;
            return this;
        }

        Builder location(String location) {
            this.location = location;
            return this;
        }

        Builder hours(int hours) {
            this.hours = hours;
            return this;
        }

        Booking build() {
            if (customerName == null || customerName.isBlank()
                    || vehicleNumber == null || vehicleNumber.isBlank()
                    || location == null || location.isBlank()
                    || hours <= 0) {
                throw new IllegalArgumentException("Invalid booking details");
            }
            return new Booking(this);
        }
    }
}

public class BuilderPatternDemo {
    public static void main(String[] args) {
        Booking booking = new Booking.Builder(101)
                .customer("Ramya")
                .vehicle("TS09AB1234")
                .location("Bachupally")
                .hours(2)
                .build();
        booking.display();
    }
}
