package Case_Study_4_E_Commerce_Payment_Contract_Testing;

public class PaymentContractTestRunner {

    public static void runContractTests(PaymentProcessor processor, String name, String validTarget) {
        System.out.println("--- Contract Test Suite: " + name + " ---");
        try {
            // Test 1: Reject null request (Precondition)
            try {
                processor.processPayment(null);
                throw new AssertionError("FAILED: Processor accepted null request!");
            } catch (IllegalArgumentException e) {
                // Expected
            }

            // Test 2: Reject negative amount (Precondition)
            try {
                processor.processPayment(new PaymentRequest("TX-1", -100.0, "INR", validTarget));
                throw new AssertionError("FAILED: Processor accepted negative amount!");
            } catch (IllegalArgumentException e) {
                // Expected
            }

            // Test 3: Response non-null & ID match (Postcondition)
            PaymentResponse res = processor.processPayment(new PaymentRequest("TX-2", 250.0, "INR", validTarget));
            if (res == null) throw new AssertionError("FAILED: Returned response was null!");
            if (!"TX-2".equals(res.getTransactionId())) throw new AssertionError("FAILED: TransactionId mismatch!");

            // Test 4: Auth code non-null on success (Postcondition)
            if (res.getStatus() == PaymentStatus.SUCCESS && res.getAuthCode() == null) {
                throw new AssertionError("FAILED: Successful response contains null authCode!");
            }

            // Test 5: Volume invariant
            if (processor.getTotalVolumeProcessed() < 0) {
                throw new AssertionError("FAILED: Class invariant breached (negative volume)!");
            }

            System.out.println(">>> [PASS] All contract checks verified for " + name);
        } catch (AssertionError | Exception e) {
            System.out.println(">>> [FAIL] Contract violation detected in " + name + ": " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        runContractTests(new CreditCardPaymentProcessor(), "CreditCardProcessor", "1234567812345678");
        runContractTests(new UpiPaymentProcessor(), "UpiProcessor", "gnaneshwar@okhdfcbank");
        runContractTests(new NetBankingPaymentProcessor(), "NetBankingProcessor", "HDFC-10928");
        runContractTests(new SaboteurPaymentProcessor(), "SaboteurProcessor", "DUMMY");
    }
}
