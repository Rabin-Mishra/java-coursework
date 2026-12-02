// ABSTRACTION: an abstract class says WHAT every shape can do
public abstract class Shape {
    private final String name;              // ENCAPSULATION: private + getter

    protected Shape(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public abstract double area();          // no body: each subclass decides HOW

    public void describe() {                // shared code, inherited by all shapes
        System.out.printf("%-10s area = %7.2f%n", name, area());
    }
}
