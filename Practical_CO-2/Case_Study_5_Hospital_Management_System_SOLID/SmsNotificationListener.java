package Case_Study_5_Hospital_Management_System_SOLID;

public class SmsNotificationListener implements AppointmentEventListener {
    @Override
    public void onAppointmentScheduled(Patient patient, String details) {
        System.out.println("[SMS Notification to " + patient.contactNumber() + "]: Confirmed: " + details);
    }
}
