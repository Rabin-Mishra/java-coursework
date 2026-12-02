abstract class Shape {
    String color;
    Shape(String color) {                    // abstract classes CAN have constructors
        this.color = color;
        System.out.println("Shape constructor: " + color);
    }

    abstract double area();                  // abstract method: no body

    void describe() {                        // concrete method
        System.out.printf("%s %s, area = %.2f%n", color, getClass().getSimpleName(), area());
    }
}

class Circle extends Shape {
    double r;
    Circle(String c, double r) { super(c); this.r = r; }
    @Override double area() { return Math.PI * r * r; }
}

class Rectangle extends Shape {
    double l, b;
    Rectangle(String c, double l, double b) { super(c); this.l = l; this.b = b; }
    @Override double area() { return l * b; }
}

public class AbstractDemo {
    public static void main(String[] args) {
        // Shape s = new Shape("Red");       // ERROR: Shape is abstract; cannot be instantiated
        Shape s1 = new Circle("Red", 2);
        Shape s2 = new Rectangle("Blue", 4, 5);
        s1.describe();
        s2.describe();
    }
}
