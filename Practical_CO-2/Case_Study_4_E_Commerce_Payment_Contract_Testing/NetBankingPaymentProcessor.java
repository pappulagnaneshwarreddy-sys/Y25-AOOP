package Case_Study_4_E_Commerce_Payment_Contract_Testing;

import java.util.UUID;

public class NetBankingPaymentProcessor implements PaymentProcessor {
    private double totalVolume = 0;

    @Override
    public synchronized PaymentResponse processPayment(PaymentRequest request) {
        validatePreconditions(request);

        // Specific Net Banking check: bank code prefix
        if (!request.getPaymentTarget().startsWith("HDFC-") && !request.getPaymentTarget().startsWith("SBI-")) {
            return PaymentResponse.failure(request.getTransactionId(), "Unsupported bank code");
        }

        totalVolume += request.getAmount();
        return PaymentResponse.success(request.getTransactionId(), "AUTH-NB-" + UUID.randomUUID());
    }

    private void validatePreconditions(PaymentRequest request) {
        if (request == null) throw new IllegalArgumentException("Precondition failed: PaymentRequest cannot be null");
        if (request.getAmount() <= 0) throw new IllegalArgumentException("Precondition failed: Amount must be strictly positive");
        if (request.getTransactionId() == null || request.getTransactionId().isBlank()) {
            throw new IllegalArgumentException("Precondition failed: Transaction ID required");
        }
        if (request.getPaymentTarget() == null || request.getPaymentTarget().isBlank()) {
            throw new IllegalArgumentException("Precondition failed: Bank credential required");
        }
    }

    @Override public synchronized double getTotalVolumeProcessed() { return totalVolume; }
}
