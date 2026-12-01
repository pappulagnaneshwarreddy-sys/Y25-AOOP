package Case_Study_4_E_Commerce_Payment_Contract_Testing;

/**
 * Intentionally defective implementation for Contract Testing and Design Autopsy.
 */
public class SaboteurPaymentProcessor implements PaymentProcessor {
    @Override
    public PaymentResponse processPayment(PaymentRequest request) {
        // VIOLATION 1: Silently accepts negative amounts (Precondition violation ignored)

        // VIOLATION 2: Returns null if amount == 100 (Postcondition violation)
        if (request != null && request.getAmount() == 100) {
            return null;
        }

        // VIOLATION 3: Returns success with null authCode (Postcondition violation)
        String txId = request != null ? request.getTransactionId() : "UNKNOWN";
        return PaymentResponse.success(txId, null);
    }

    // VIOLATION 4: Negative volume breaks class invariant
    @Override public double getTotalVolumeProcessed() { return -1.0; }
}
