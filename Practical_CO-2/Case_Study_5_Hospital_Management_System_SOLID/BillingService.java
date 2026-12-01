package Case_Study_5_Hospital_Management_System_SOLID;

// Demonstrates SRP and OCP: coordinates calculations without modifying core code
public class BillingService {
    public double generateBill(Patient patient, double baseCost, BillingStrategy strategy) {
        if (patient == null) throw new IllegalArgumentException("Patient cannot be null");
        if (strategy == null) throw new IllegalArgumentException("Billing strategy cannot be null");

        double finalAmount = strategy.calculateFinalAmount(baseCost);
        System.out.println("Generated invoice for " + patient.name() + " [" + strategy.getBillingType() + "]: Rs. " + finalAmount);
        return finalAmount;
    }
}
