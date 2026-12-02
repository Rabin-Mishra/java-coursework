public class Person {
    protected final String name;

    public Person(String name) {
        this.name = name;
        System.out.println("1. Person constructor");
    }

    public String role() {
        return "Person";
    }

    public final String getName() {      // final: subclasses cannot override it
        return name;
    }
}
