class Student {
    private int rollNo;
    private String name;
    private String faculty;

    // 1. No-arg constructor -> chains to the 2-arg one
    Student() {
        this(0, "Unknown");
        System.out.println("  no-arg constructor finished");
    }
    // 2. Parameterised (2 args) -> chains to the 3-arg one
    Student(int r, String n) {
        this(r, n, "IT");
        System.out.println("  2-arg constructor finished");
    }
    // 3. Parameterised (3 args): does the real work
    Student(int r, String n, String f) {
        rollNo = r; name = n; faculty = f;
        System.out.println("  3-arg constructor finished");
    }
    // 4. Copy constructor
    Student(Student other) {
        this(other.rollNo, other.name, other.faculty);
        System.out.println("  copy constructor finished");
    }
    void display() {
        System.out.println(rollNo + " " + name + " (" + faculty + ")");
    }
}

public class ConstructorTypes {
    public static void main(String[] args) {
        System.out.println("new Student():");
        Student a = new Student();
        System.out.println("new Student(101, \"Sita\"):");
        Student b = new Student(101, "Sita");
        System.out.println("new Student(102, \"Hari\", \"Computer\"):");
        Student c = new Student(102, "Hari", "Computer");
        System.out.println("new Student(c):");
        Student d = new Student(c);
        a.display(); b.display(); c.display(); d.display();
    }
}
