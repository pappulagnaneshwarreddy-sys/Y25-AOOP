interface PaymentMethod {
    void pay();
}

class UPIPayment implements PaymentMethod {
    public void pay() {
        System.out.println("Payment through UPI");
    }
}

class CardPayment implements PaymentMethod {
    public void pay() {
        System.out.println("Payment through Card");
    }
}

class Booking {
    private PaymentMethod payment;

    public Booking(PaymentMethod payment) {
        this.payment = payment;
    }

    public void confirm() {
        payment.pay();
    }
}

public class DependencyInversionDemo {
    public static void main(String[] args) {
        PaymentMethod method = new UPIPayment();
        Booking booking = new Booking(method);
        booking.confirm();
    }
}
