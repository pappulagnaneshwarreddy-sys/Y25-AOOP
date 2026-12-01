package Case_Study_5_Hospital_Management_System_SOLID;

import java.util.ArrayList;
import java.util.List;

// Subject in Observer Pattern, decoupled from concrete alert channels
public class AppointmentScheduler {
    private final List<AppointmentEventListener> listeners = new ArrayList<>();

    public void addListener(AppointmentEventListener listener) {
        if (listener != null) {
            listeners.add(listener);
        }
    }

    public void schedule(Patient patient, String department, String timeSlot) {
        if (patient == null) throw new IllegalArgumentException("Patient cannot be null");
        String appointmentInfo = department + " appointment scheduled for " + timeSlot;
        System.out.println("Scheduler: Booking registered for " + patient.name());

        for (AppointmentEventListener listener : listeners) {
            listener.onAppointmentScheduled(patient, appointmentInfo);
        }
    }
}
