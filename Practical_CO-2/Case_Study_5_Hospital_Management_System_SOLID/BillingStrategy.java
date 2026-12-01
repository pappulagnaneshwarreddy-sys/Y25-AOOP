package Case_Study_5_Hospital_Management_System_SOLID;

public interface BillingStrategy {
    double calculateFinalAmount(double rawAmount);
    String getBillingType();
}
