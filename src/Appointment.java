import java.util.Objects;

public class Appointment {
    private Patient patient;
    private Doctor doctor;
    private final AppointmentDetails details;

    public Appointment(Patient patient, Doctor doctor, String date, String time, String room) {
        // Association: keep references to existing objects.
        this.patient = Objects.requireNonNull(patient);
        this.doctor = Objects.requireNonNull(doctor);
        // Composition: create the owned object internally.
        this.details = new AppointmentDetails(date, time, room);
    }

    public Patient getPatient() { return patient; }
    public Doctor getDoctor() { return doctor; }

    public void displayInfo() {
        System.out.println(toString());
    }

    @Override
    public String toString() {
        return "Appointment\n  " + patient + "\n  " + doctor + "\n  " + details;
    }
}
