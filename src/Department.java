import java.util.Objects;

public class Department {
    private String name;
    private Doctor[] doctors;

    public Department(String name, Doctor[] doctors) {
        this.name = Person.hasText(name) ? name : "Not assigned";
        // Copy the array, not the doctors: the existing objects remain shared.
        this.doctors = Objects.requireNonNull(doctors).clone();
        for (Doctor doctor : this.doctors) {
            Objects.requireNonNull(doctor);
        }
    }

    public String getName() { return name; }
    public Doctor[] getDoctors() { return doctors.clone(); }

    public void displayInfo() {
        System.out.println("Department: " + name);
        for (Doctor doctor : doctors) {
            doctor.displayInfo();
        }
    }
}
