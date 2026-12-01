package Case_Study_5_Hospital_Management_System_SOLID;

public class HospitalSolidDemo {
    public static void main(String[] args) {
        Patient patient = new Patient("P-101", "Gnaneshwar", 20, "+91-9876543210");

        System.out.println("=== 1. APPOINTMENT SCHEDULING (OBSERVER PATTERN & DIP) ===");
        AppointmentScheduler scheduler = new AppointmentScheduler();
        scheduler.addListener(new SmsNotificationListener());
        scheduler.addListener((p, details) -> 
            System.out.println("[EHR AUDIT LOG]: Recorded booking for patient ID " + p.patientId()));

        scheduler.schedule(patient, "Neurology", "Tomorrow at 10:00 AM");

        System.out.println("\n=== 2. BILLING SERVICE (STRATEGY PATTERN & OCP) ===");
        BillingService billing = new BillingService();

        // 1. Standard outpatient billing
        billing.generateBill(patient, 3000.0, new RegularBillingStrategy());

        // 2. Switching to Insurance Copay without modifying BillingService
        billing.generateBill(patient, 3000.0, new InsuranceBillingStrategy(20.0));
    }
}
