abstract class Shape {
    String color;
    Shape(String color) { this.color = color; }

    abstract double area();            // no body

    void describe() {                  // concrete method
        System.out.printf("%s shape, area = %.2f%n",
                          color, area());
    }
}

class Circle extends Shape {
    double r;
    Circle(String c, double r) { super(c); this.r = r; }
    double area() { return Math.PI * r * r; }
}

class Rectangle extends Shape {
    double l, b;
    Rectangle(String c, double l, double b) {
        super(c); this.l = l; this.b = b;
    }
    double area() { return l * b; }
}

public class AbstractDemo {
    public static void main(String[] args) {
        // Shape s = new Shape("Red");  // ERROR: abstract
        Shape s1 = new Circle("Red", 2);
        Shape s2 = new Rectangle("Blue", 4, 5);
        s1.describe();
        s2.describe();
    }
}
