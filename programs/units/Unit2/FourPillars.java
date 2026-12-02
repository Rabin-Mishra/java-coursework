// One small program that shows all four pillars of OOP
abstract class Shape {                              // ABSTRACTION: what, not how
    private final String name;                      // ENCAPSULATION: hidden data
    Shape(String name) { this.name = name; }
    public String getName() { return name; }        // controlled access
    abstract double area();                         // no body here
}

class Circle extends Shape {                        // INHERITANCE: Circle IS-A Shape
    private final double r;
    Circle(double r) { super("Circle"); this.r = r; }
    double area() { return Math.PI * r * r; }
}

class Square extends Shape {
    private final double side;
    Square(double side) { super("Square"); this.side = side; }
    double area() { return side * side; }
}

public class FourPillars {
    public static void main(String[] args) {
        Shape[] shapes = { new Circle(1), new Square(3) };
        for (Shape s : shapes)                      // POLYMORPHISM: same call, different forms
            System.out.printf("%-6s area = %.2f%n", s.getName(), s.area());
    }
}
