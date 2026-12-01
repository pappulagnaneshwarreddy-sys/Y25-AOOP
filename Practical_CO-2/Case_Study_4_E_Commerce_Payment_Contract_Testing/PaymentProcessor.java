package Case_Study_4_E_Commerce_Payment_Contract_Testing;

/**
 * Common contract for all payment method implementations.
 *
 * <p><b>Contract Specification (Design by Contract):</b></p>
 * <ul>
 *   <li><b>Preconditions:</b>
 *     <ul>
 *       <li>{@code request != null}</li>
 *       <li>{@code request.getAmount() > 0.0}</li>
 *       <li>{@code request.getTransactionId() != null && !request.getTransactionId().isBlank()}</li>
 *       <li>{@code request.getPaymentTarget() != null && !request.getPaymentTarget().isBlank()}</li>
 *     </ul>
 *   </li>
 *   <li><b>Postconditions:</b>
 *     <ul>
 *       <li>{@code response != null}</li>
 *       <li>{@code response.getTransactionId().equals(request.getTransactionId())}</li>
 *       <li>If SUCCESS: {@code response.getAuthCode() != null}</li>
 *       <li>If FAILED: {@code response.getFailureReason() != null}</li>
 *     </ul>
 *   </li>
 *   <li><b>Class Invariant:</b>
 *     <ul>
 *       <li>{@code getTotalVolumeProcessed() >= 0.0}</li>
 *     </ul>
 *   </li>
 * </ul>
 */
public interface PaymentProcessor {

    PaymentResponse processPayment(PaymentRequest request);

    double getTotalVolumeProcessed();
}
