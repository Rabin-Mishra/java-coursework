// A class is a blueprint: fields (state) + constructors + methods (behaviour)
public class Student {
    private final int roll;          // fields are private (encapsulation)
    private final String name;
    private double marks;
    private static int count = 0;    // static: ONE copy shared by all objects

    // constructor: runs when we write new Student(...)
    public Student(int roll, String name, double marks) {
        this.roll = roll;            // this.roll = field, roll = parameter
        this.name = name;
        this.marks = checkMarks(marks);
        count++;
    }

    // overloaded constructor: marks not known yet
    public Student(int roll, String name) {
        this(roll, name, 0);         // call the other constructor
    }

    // instance methods
    public String grade() {
        if (marks >= 80) return "A";
        if (marks >= 60) return "B";
        if (marks >= 45) return "C";
        return "F";
    }

    public void setMarks(double marks) {
        this.marks = checkMarks(marks);
    }

    private static double checkMarks(double marks) {   // validation in ONE place
        if (marks < 0 || marks > 100) {
            throw new IllegalArgumentException("marks must be 0-100");
        }
        return marks;
    }

    public String getName()   { return name; }
    public double getMarks()  { return marks; }

    // static method: belongs to the class, not to an object
    public static int getCount() { return count; }

    @Override
    public String toString() {   // used by println(student)
        return roll + ". " + name + " - " + marks + " (" + grade() + ")";
    }
}
