package Case_Study_5_Hospital_Management_System_SOLID;

// Observer pattern interface supporting DIP
public interface AppointmentEventListener {
    void onAppointmentScheduled(Patient patient, String appointmentDetails);
}
