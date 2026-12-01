package Case_Study_4_E_Commerce_Payment_Contract_Testing;

public class PaymentResponse {
    private final String transactionId;
    private final PaymentStatus status;
    private final String authCode;
    private final String failureReason;

    private PaymentResponse(String transactionId, PaymentStatus status, String authCode, String failureReason) {
        this.transactionId = transactionId;
        this.status = status;
        this.authCode = authCode;
        this.failureReason = failureReason;
    }

    public static PaymentResponse success(String transactionId, String authCode) {
        return new PaymentResponse(transactionId, PaymentStatus.SUCCESS, authCode, null);
    }

    public static PaymentResponse failure(String transactionId, String failureReason) {
        return new PaymentResponse(transactionId, PaymentStatus.FAILED, null, failureReason);
    }

    public String getTransactionId() { return transactionId; }
    public PaymentStatus getStatus() { return status; }
    public String getAuthCode() { return authCode; }
    public String getFailureReason() { return failureReason; }
}
