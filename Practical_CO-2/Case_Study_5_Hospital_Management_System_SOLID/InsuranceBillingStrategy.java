package Case_Study_5_Hospital_Management_System_SOLID;

public class InsuranceBillingStrategy implements BillingStrategy {
    private final double copayPercentage;

    public InsuranceBillingStrategy(double copayPercentage) {
        if (copayPercentage < 0 || copayPercentage > 100) {
            throw new IllegalArgumentException("Copay percentage must be between 0 and 100");
        }
        this.copayPercentage = copayPercentage;
    }

    @Override
    public double calculateFinalAmount(double rawAmount) {
        if (rawAmount < 0) throw new IllegalArgumentException("Amount cannot be negative");
        return rawAmount * (copayPercentage / 100.0);
    }

    @Override
    public String getBillingType() {
        return "INSURANCE_COPAY (" + copayPercentage + "%)";
    }
}
