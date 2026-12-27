public class Doctor extends Person {
    private String specialization;
    private double salary;

    public Doctor() {
        super();
        specialization = "Not assigned";
        salary = 0;
    }

    public Doctor(String name, int age, String specialization, double salary) {
        super(name, age);
        this.specialization = hasText(specialization) ? specialization : "Not assigned";
        this.salary = isValidSalary(salary) ? salary : 0;
    }

    public String getSpecialization() { return specialization; }
    public double getSalary() { return salary; }

    private boolean isValidSalary(double salary) {
        return Double.isFinite(salary) && salary >= 0;
    }

    public boolean setSpecialization(String specialization) {
        if (!hasText(specialization)) return false;
        this.specialization = specialization;
        return true;
    }

    public boolean setSalary(double salary) {
        if (!isValidSalary(salary)) return false;
        this.salary = salary;
        return true;
    }

    @Override
    public void displayInfo() {
        System.out.println(toString());
    }

    @Override
    public String toString() {
        return "Doctor | ID: " + id + ", Name: " + getName() + ", Age: " + getAge()
                + ", Specialization: " + specialization + ", Salary: " + salary;
    }
}
