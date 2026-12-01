package Case_Study_4_E_Commerce_Payment_Contract_Testing;

public class PaymentRequest {
    private final String transactionId;
    private final double amount;
    private final String currency;
    private final String paymentTarget; // Card Number, UPI VPA, or Bank Account Code

    public PaymentRequest(String transactionId, double amount, String currency, String paymentTarget) {
        this.transactionId = transactionId;
        this.amount = amount;
        this.currency = currency;
        this.paymentTarget = paymentTarget;
    }

    public String getTransactionId() { return transactionId; }
    public double getAmount() { return amount; }
    public String getCurrency() { return currency; }
    public String getPaymentTarget() { return paymentTarget; }
}
