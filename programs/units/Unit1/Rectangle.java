public class Rectangle {
    private double length, breadth;

    Rectangle() {                               // no-arg constructor
        this(1, 1);                             // constructor chaining with this()
    }
    Rectangle(double length, double breadth) {  // parameterised constructor
        this.length = length;                   // this.length = field, length = parameter
        this.breadth = breadth;
    }
    Rectangle(Rectangle r) {                    // copy constructor
        this(r.length, r.breadth);
    }
    double area() { return length * breadth; }

    public static void main(String[] args) {
        Rectangle r1 = new Rectangle();
        Rectangle r2 = new Rectangle(4, 5);
        Rectangle r3 = new Rectangle(r2);
        System.out.println("Areas: " + r1.area() + " " + r2.area() + " " + r3.area());
        System.out.println("r2 == r3 ? " + (r2 == r3));  // copy is a different object
    }
}
