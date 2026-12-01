interface PaymentProcessor {
    void pay(double amount);
}

class ExternalPaymentGateway {
    void makePayment(double amount) {
        System.out.println("External gateway payment: " + amount);
    }
}

class PaymentAdapter implements PaymentProcessor {
    private ExternalPaymentGateway gateway;

    PaymentAdapter(ExternalPaymentGateway gateway) {
        this.gateway = gateway;
    }

    public void pay(double amount) {
        gateway.makePayment(amount);
    }
}

public class AdapterPatternDemo {
    public static void main(String[] args) {
        ExternalPaymentGateway gateway = new ExternalPaymentGateway();
        PaymentProcessor payment = new PaymentAdapter(gateway);
        payment.pay(500);
    }
}
