# Hospital Management System

Educational Java console application demonstrating data abstraction, encapsulation, inheritance, polymorphism, interfaces and object relationships. All names, diagnoses and appointments are fictional. The program stores information in memory; it does not use a database.

**AI disclosure:** This reference implementation, diagram, test code and documentation were generated with assistance from OpenAI ChatGPT. It is a worked learning example, not evidence of independent student authorship. Review the university's AI policy and obtain instructor approval before using any AI-generated implementation in an assessed submission. Do not represent this example or its test results as independently produced.

## Requirements and execution

- JDK 11 or later (tested using OpenJDK 21 with `javac --release 11`).
- IntelliJ IDEA or a terminal with `java` and `javac` on PATH.
- No external libraries.

In IntelliJ IDEA, open the project folder, set a JDK, mark `src` as Sources Root if necessary, open `Main.java` and run its `main()` method.

From the project root in a terminal (PowerShell, CMD or a Unix-like shell):

```sh
javac -d out src/*.java
java -cp out Main
```

If your shell/compiler does not expand `src/*.java`, select the Java files in IntelliJ and run `Main` instead.

## Class responsibilities

| Class/interface | Responsibility |
| --- | --- |
| Person | Common identity, name, age and validation; one shared static ID generator |
| Patient | Diagnosis, outstanding balance, controlled charge and payment operations |
| Doctor | Specialization and salary with validation |
| Billable | Contract for charge and payment operations |
| Department | Aggregation of existing Doctor objects |
| Appointment | Association with an existing Patient and Doctor; owns appointment details |
| AppointmentDetails | Date, time and room, validated against blank values |
| Main | Creates sample data, demonstrates polymorphism and shared references, runs the menu |

Person is the direct superclass of Patient and Doctor; Object is their indirect superclass. `toString()` overrides a method inherited from Object. The protected ID is accessed in subclass `toString()` implementations; private name and age are read through getters. The package-private static helper `Person.hasText()` is used by other domain classes. Patient has a private `isValidAmount()` helper and implements `Billable`. Both billing methods return a boolean; there is no public balance setter or ID setter.

## Object relationships and design choices

- Inheritance: Patient and Doctor extend Person (IS-A).
- Realization: Patient implements Billable.
- Aggregation: Department receives existing Doctor references and stores a copy of the array, not copies of the Doctor objects. A doctor can exist outside a department.
- Association: Appointment receives existing Patient and Doctor references. Updates to a doctor are visible in linked appointments.
- Composition: Appointment constructs its own AppointmentDetails internally and stores it in a private final field. No getter exposes the owned details object.
- Multiplicities: a department can have zero or more doctors; a doctor can be referenced by zero or more departments. An appointment has exactly one patient, one doctor and one owned details object. A patient or doctor can appear in zero or more appointments.
- Validated setters return boolean so the caller can distinguish rejection from success. Invalid values preserve existing state. Blank detail values use `Not assigned`. Null relationship references are rejected by constructors; Main only creates valid relationships. The menu checks input with Scanner and does not need exception handling.
- Monetary values use `double` as specified by the assignment. This is not a production billing system.

See the domain-class [UML diagram](docs/UML.png) and editable Graphviz source [UML.dot](docs/UML.dot). Main is an entry point rather than a domain class and is omitted from the domain diagram.

## Console menu

| Option | Operation |
| --- | --- |
| 1 | Display all patients |
| 2 | Display all doctors |
| 3 | Display departments and their doctors |
| 4 | Display appointments and details |
| 5 | Find a person by ID |
| 6 | Add a patient charge |
| 7 | Pay a patient bill |
| 8 | Update a doctor's specialization |
| 0 | Exit |

At startup, Main displays all six people via `Person[]` and demonstrates that a specialization change is visible through an existing appointment. Patient IDs are 1–3 and doctor IDs are 4–6 in a fresh run. Patient 1 begins with a balance of 5000. Enter one value per line; decimal amounts use a dot. The menu repeats until Exit or end of input.

## Testing

See [TESTS.md](tests/TESTS.md) for input, expected and observed results, and the recorded [domain test output](tests/domain-results.txt) and [menu output](tests/menu-results.txt). These are actual executions of this AI-assisted reference implementation, not manually fabricated results.

To rerun the domain tests:

```sh
javac -d out src/*.java tests/HospitalTests.java
java -cp out HospitalTests
```

To rerun the console test in CMD or a Unix-like shell:

```sh
java -cp out Main < tests/menu-input.txt
```

In PowerShell, use `Get-Content tests/menu-input.txt | java -cp out Main`.
