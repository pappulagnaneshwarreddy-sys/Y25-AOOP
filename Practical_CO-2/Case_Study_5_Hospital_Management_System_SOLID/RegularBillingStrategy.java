package Case_Study_5_Hospital_Management_System_SOLID;

public class RegularBillingStrategy implements BillingStrategy {
    @Override
    public double calculateFinalAmount(double rawAmount) {
        if (rawAmount < 0) throw new IllegalArgumentException("Amount cannot be negative");
        return rawAmount * 1.05; // Base fee + 5% hospital administrative tax
    }

    @Override
    public String getBillingType() {
        return "STANDARD_OUTPATIENT";
    }
}
