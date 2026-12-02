class Student {
    private final int roll; private final String name;
    Student(int roll, String name) { this.roll = roll; this.name = name; }
}
class StudentV2 {
    private final int roll; private final String name;
    StudentV2(int roll, String name) { this.roll = roll; this.name = name; }
    @Override
    public String toString() { return "Student{roll=" + roll + ", name='" + name + "'}"; }
}

public class ToStringOverride {
    public static void main(String[] args) {
        String before = new Student(1, "Aarav").toString();
        System.out.println("Without override: " + before.substring(0, before.indexOf('@') + 1) + "<hash>");
        System.out.println("With override   : " + new StudentV2(1, "Aarav"));
    }
}
