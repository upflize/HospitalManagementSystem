public class Person {
    protected int id;
    private String name;
    private int age;
    private static int idGenerator = 1;

    public Person() {
        this("Unknown", 0);
    }

    public Person(String name, int age) {
        id = idGenerator++;
        this.name = hasText(name) ? name : "Unknown";
        this.age = isValidAge(age) ? age : 0;
    }

    // Package-private: shared text validation within the same package.
    static boolean hasText(String value) {
        return value != null && !value.isBlank();
    }

    private boolean isValidAge(int value) {
        return value >= 0 && value <= 120;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public int getAge() { return age; }

    public boolean setName(String name) {
        if (!hasText(name)) return false;
        this.name = name;
        return true;
    }

    public boolean setAge(int age) {
        if (!isValidAge(age)) return false;
        this.age = age;
        return true;
    }

    public void displayInfo() {
        System.out.println(toString());
    }

    @Override
    public String toString() {
        return "Person | ID: " + id + ", Name: " + name + ", Age: " + age;
    }
}
