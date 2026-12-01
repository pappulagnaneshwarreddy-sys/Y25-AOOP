package Case_Study_4_E_Commerce_Payment_Contract_Testing;

import java.util.UUID;

public class UpiPaymentProcessor implements PaymentProcessor {
    private double totalVolume = 0;

    @Override
    public synchronized PaymentResponse processPayment(PaymentRequest request) {
        validatePreconditions(request);

        // Specific UPI validation: must contain @
        if (!request.getPaymentTarget().contains("@")) {
            return PaymentResponse.failure(request.getTransactionId(), "Invalid UPI VPA format: missing @");
        }

        totalVolume += request.getAmount();
        return PaymentResponse.success(request.getTransactionId(), "AUTH-UPI-" + UUID.randomUUID());
    }

    private void validatePreconditions(PaymentRequest request) {
        if (request == null) throw new IllegalArgumentException("Precondition failed: PaymentRequest cannot be null");
        if (request.getAmount() <= 0) throw new IllegalArgumentException("Precondition failed: Amount must be strictly positive");
        if (request.getTransactionId() == null || request.getTransactionId().isBlank()) {
            throw new IllegalArgumentException("Precondition failed: Transaction ID required");
        }
        if (request.getPaymentTarget() == null || request.getPaymentTarget().isBlank()) {
            throw new IllegalArgumentException("Precondition failed: UPI VPA required");
        }
    }

    @Override public synchronized double getTotalVolumeProcessed() { return totalVolume; }
}
