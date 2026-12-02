class Person {
    protected String name;
    Person(String name) {
        this.name = name;
        System.out.println("Person(" + name + ")");
    }
}
class Student extends Person {
    protected int roll;
    Student(String name, int roll) {
        super(name);                       // must be first: initialise the Person part
        this.roll = roll;
        System.out.println("Student(" + roll + ")");
    }
}
class GradStudent extends Student {
    private final String thesis;
    GradStudent(String name, int roll, String thesis) {
        super(name, roll);                 // initialise the Student part
        this.thesis = thesis;
        System.out.println("GradStudent(" + thesis + ")");
    }
    void show() { System.out.println(name + ", roll " + roll + ", thesis: " + thesis); }
}

public class ParamChain {
    public static void main(String[] args) {
        new GradStudent("Anisha", 7, "Cloud cost optimisation").show();
    }
}
