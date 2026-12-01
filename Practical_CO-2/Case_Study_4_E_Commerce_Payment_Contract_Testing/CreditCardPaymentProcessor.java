package Case_Study_4_E_Commerce_Payment_Contract_Testing;

import java.util.UUID;

public class CreditCardPaymentProcessor implements PaymentProcessor {
    private double totalVolume = 0;

    @Override
    public synchronized PaymentResponse processPayment(PaymentRequest request) {
        validatePreconditions(request);

        // Specific Card validation: 16 digits
        if (request.getPaymentTarget().length() != 16) {
            return PaymentResponse.failure(request.getTransactionId(), "Invalid card number format: must be 16 digits");
        }

        totalVolume += request.getAmount();
        return PaymentResponse.success(request.getTransactionId(), "AUTH-CC-" + UUID.randomUUID());
    }

    private void validatePreconditions(PaymentRequest request) {
        if (request == null) throw new IllegalArgumentException("Precondition failed: PaymentRequest cannot be null");
        if (request.getAmount() <= 0) throw new IllegalArgumentException("Precondition failed: Amount must be strictly positive");
        if (request.getTransactionId() == null || request.getTransactionId().isBlank()) {
            throw new IllegalArgumentException("Precondition failed: Transaction ID required");
        }
        if (request.getPaymentTarget() == null || request.getPaymentTarget().isBlank()) {
            throw new IllegalArgumentException("Precondition failed: Card number required");
        }
    }

    @Override public synchronized double getTotalVolumeProcessed() { return totalVolume; }
}
