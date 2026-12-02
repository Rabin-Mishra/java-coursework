// POLYMORPHISM: one Shape reference, many forms
public class ShapeDemo {
    public static void main(String[] args) {
        Shape[] shapes = { new Circle(2), new Rectangle(4, 5), new Triangle(6, 3) };

        double total = 0;
        for (Shape s : shapes) {
            s.describe();                 // run-time polymorphism: right area() is chosen
            total += s.area();
        }
        System.out.printf("Total area = %.2f%n", total);

        // compile-time polymorphism: method overloading
        System.out.println("add(2, 3)     = " + add(2, 3));
        System.out.println("add(2.5, 3.5) = " + add(2.5, 3.5));

        // Shape s = new Shape("x");     // COMPILE ERROR: Shape is abstract
    }

    static int add(int a, int b) { return a + b; }
    static double add(double a, double b) { return a + b; }
}
