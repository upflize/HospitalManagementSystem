public class HospitalTests {
    private static void check(boolean condition, String message) {
        if (!condition) throw new AssertionError(message);
        System.out.println("PASS: " + message);
    }

    public static void main(String[] args) {
        Patient p = new Patient("Amina", 24, "Migraine", 5000);
        Doctor d = new Doctor("Arman", 39, "General Medicine", 450000);
        Patient empty = new Patient();
        Doctor invalid = new Doctor(" ", 121, null, Double.NaN);
        check(p.getId() == 1 && d.getId() == 2 && empty.getId() == 3
                && invalid.getId() == 4, "Unique IDs across subclasses and constructors");
        check(empty.getName().equals("Unknown") && empty.getAge() == 0
                && empty.getDiagnosis().equals("Not assigned") && empty.getOutstandingBalance() == 0,
                "No-argument patient defaults");
        Doctor emptyDoctor = new Doctor();
        check(emptyDoctor.getSpecialization().equals("Not assigned") && emptyDoctor.getSalary() == 0,
                "No-argument doctor defaults");
        check(invalid.getName().equals("Unknown") && invalid.getAge() == 0
                && invalid.getSpecialization().equals("Not assigned") && invalid.getSalary() == 0,
                "Invalid constructor values use safe defaults");
        Patient invalidPatient = new Patient(null, -1, "  ", -5000);
        check(invalidPatient.getName().equals("Unknown") && invalidPatient.getAge() == 0
                && invalidPatient.getDiagnosis().equals("Not assigned") && invalidPatient.getOutstandingBalance() == 0,
                "Invalid patient constructor values use safe defaults");
        check(!d.setName(null) && !d.setName("  ") && !d.setAge(-1) && !d.setAge(121)
                && !d.setSalary(-1) && !d.setSalary(Double.POSITIVE_INFINITY)
                && !d.setSalary(Double.NaN) && !d.setSpecialization(" ")
                && d.getName().equals("Arman") && d.getAge() == 39 && d.getSalary() == 450000
                && d.getSpecialization().equals("General Medicine"), "Invalid setters preserve previous state");
        check(!p.setDiagnosis(null) && !p.setDiagnosis(" ") && p.getDiagnosis().equals("Migraine"),
                "Invalid diagnosis preserves previous state");
        check(empty.setAge(120) && empty.getAge() == 120 && empty.setAge(0), "Age boundaries 0 and 120");
        Billable billable = p;
        check(billable.addCharge(2000) && p.getOutstandingBalance() == 7000, "Charge 2000 to 5000: 7000");
        check(billable.payBill(3000) && p.getOutstandingBalance() == 4000, "Pay 3000 from 7000: 4000");
        check(!billable.payBill(5000) && p.getOutstandingBalance() == 4000, "Overpayment rejected: 4000");
        for (double amount : new double[]{0, -1, Double.NaN, Double.POSITIVE_INFINITY, Double.NEGATIVE_INFINITY}) {
            check(!billable.addCharge(amount) && !billable.payBill(amount)
                    && p.getOutstandingBalance() == 4000, "Invalid amount rejected for both operations: " + amount);
        }
        Patient large = new Patient("Test", 20, "Test", Double.MAX_VALUE);
        check(!large.addCharge(Double.MAX_VALUE) && large.getOutstandingBalance() == Double.MAX_VALUE,
                "Nonfinite result rejected (overflow)");
        check(billable.payBill(4000) && p.getOutstandingBalance() == 0, "Exact payment leaves zero balance");

        Doctor[] group = {d};
        Department department = new Department("General Care", group);
        Appointment appointment = new Appointment(p, d, "2027-01-04", "09:00", "101");
        check(department.getDoctors()[0] == d && appointment.getDoctor() == d
                && appointment.getPatient() == p, "Existing references are reused");
        group[0] = emptyDoctor;
        check(department.getDoctors()[0] == d, "Department protects array without copying doctors");
        check(appointment.toString().contains("General Medicine"), "Appointment shows original specialization");
        check(d.setSpecialization("Internal Medicine") && appointment.toString().contains("Internal Medicine"),
                "Appointment shows updated specialization via shared reference");
        check(appointment.toString().contains("2027-01-04") && appointment.toString().contains("09:00")
                && appointment.toString().contains("Room: 101"), "Appointment displays owned details");
        AppointmentDetails defaults = new AppointmentDetails(null, " ", "");
        check(defaults.getDate().equals("Not assigned") && defaults.getTime().equals("Not assigned")
                && defaults.getRoom().equals("Not assigned"), "Blank detail values use safe defaults");
        Person[] people = {p, d};
        check(people[0].toString().startsWith("Patient") && people[1].toString().startsWith("Doctor"),
                "Overridden methods selected through Person references");
        System.out.println("All domain tests passed.");
    }
}
