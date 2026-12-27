import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Patient p1 = new Patient("Amina Sapar", 24, "Migraine", 5000);
        Patient p2 = new Patient();
        p2.setName("Daniyar Omar");
        p2.setAge(31);
        p2.setDiagnosis("Allergic rhinitis");
        Patient p3 = new Patient("Mira Toleu", 42, "Routine checkup", 2500);
        Patient[] patients = {p1, p2, p3};

        Doctor d1 = new Doctor("Arman Bek", 39, "General Medicine", 450000);
        Doctor d2 = new Doctor();
        d2.setName("Dana Nur");
        d2.setAge(35);
        d2.setSpecialization("Neurology");
        d2.setSalary(480000);
        Doctor d3 = new Doctor("Timur Ali", 46, "Dermatology", 520000);
        Doctor[] doctors = {d1, d2, d3};

        Department[] departments = {
                new Department("General Care", new Doctor[]{d1, d3}),
                new Department("Neurology", new Doctor[]{d2})
        };

        Appointment[] appointments = {
                new Appointment(p1, d1, "2027-01-04", "09:00", "101"),
                new Appointment(p2, d2, "2027-01-04", "10:30", "202"),
                new Appointment(p3, d3, "2027-01-05", "11:00", "103")
        };

        Person[] people = {p1, p2, p3, d1, d2, d3};
        System.out.println("=== Polymorphism demonstration ===");
        for (Person person : people) {
            person.displayInfo();
        }

        System.out.println("\n=== Shared doctor reference: before update ===");
        appointments[0].displayInfo();
        d1.setSpecialization("Internal Medicine");
        System.out.println("=== Shared doctor reference: after update ===");
        appointments[0].displayInfo();

        try (Scanner scanner = new Scanner(System.in)) {
            while (true) {
                printMenu();
                System.out.print("Choose option: ");
                if (!scanner.hasNextLine()) break;
                Integer choice = readInt(scanner, "");
                if (choice == null) continue;
                switch (choice) {
                    case 0:
                        System.out.println("Goodbye!");
                        return;
                    case 1:
                        for (Patient patient : patients) patient.displayInfo();
                        break;
                    case 2:
                        for (Doctor doctor : doctors) doctor.displayInfo();
                        break;
                    case 3:
                        for (Department department : departments) department.displayInfo();
                        break;
                    case 4:
                        for (Appointment appointment : appointments) appointment.displayInfo();
                        break;
                    case 5: {
                        Person person = readPerson(scanner, people);
                        if (person != null) person.displayInfo();
                        break;
                    }
                    case 6:
                    case 7: {
                        Person person = readPerson(scanner, patients);
                        if (person == null) break;
                        Patient patient = (Patient) person;
                        Double amount = readDouble(scanner, "Enter amount: ");
                        if (amount == null) break;
                        Billable billable = patient;
                        boolean success = choice == 6
                                ? billable.addCharge(amount) : billable.payBill(amount);
                        System.out.println(success ? "Success." : "Error: transaction rejected.");
                        System.out.println("Current balance: " + patient.getOutstandingBalance());
                        break;
                    }
                    case 8: {
                        Person person = readPerson(scanner, doctors);
                        if (person == null) break;
                        Doctor doctor = (Doctor) person;
                        System.out.print("Enter new specialization: ");
                        if (!scanner.hasNextLine()) break;
                        boolean success = doctor.setSpecialization(scanner.nextLine());
                        System.out.println(success ? "Success: specialization updated."
                                : "Error: invalid specialization.");
                        break;
                    }
                    default:
                        System.out.println("Error: unknown menu option.");
                }
            }
        }
        System.out.println("Input ended. Goodbye!");
    }

    private static void printMenu() {
        System.out.println("\n===== HOSPITAL MANAGEMENT SYSTEM =====");
        System.out.println("1 - Display all patients");
        System.out.println("2 - Display all doctors");
        System.out.println("3 - Display departments and their doctors");
        System.out.println("4 - Display appointments and their details");
        System.out.println("5 - Find a person by ID");
        System.out.println("6 - Add a patient charge");
        System.out.println("7 - Pay a patient bill");
        System.out.println("8 - Update a doctor's specialization");
        System.out.println("0 - Exit");
    }

    private static Person findPersonById(Person[] people, int id) {
        for (Person person : people) {
            if (person.getId() == id) return person;
        }
        return null;
    }

    private static Person readPerson(Scanner scanner, Person[] people) {
        Integer id = readInt(scanner, "Enter ID: ");
        if (id == null) return null;
        Person person = findPersonById(people, id);
        if (person == null) System.out.println("Error: ID not found.");
        return person;
    }

    // A line scanner checks the full input before reading a numeric value.
    private static Integer readInt(Scanner scanner, String prompt) {
        System.out.print(prompt);
        if (!scanner.hasNextLine()) return null;
        try (Scanner line = new Scanner(scanner.nextLine())) {
            if (line.hasNextInt()) {
                int value = line.nextInt();
                if (!line.hasNext()) return value;
            }
        }
        System.out.println("Error: enter a valid integer.");
        return null;
    }

    private static Double readDouble(Scanner scanner, String prompt) {
        System.out.print(prompt);
        if (!scanner.hasNextLine()) return null;
        try (Scanner line = new Scanner(scanner.nextLine()).useLocale(Locale.US)) {
            if (line.hasNextDouble()) {
                double value = line.nextDouble();
                if (!line.hasNext()) return value;
            }
        }
        System.out.println("Error: enter a valid number.");
        return null;
    }
}
