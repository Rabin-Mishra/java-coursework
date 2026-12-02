class Shape {
    void info() { System.out.println("I am a shape"); }
}
class Circle extends Shape {
    void draw() { System.out.println("Drawing a circle"); }
}
class Square extends Shape {
    void draw() { System.out.println("Drawing a square"); }
}
class Triangle extends Shape {
    void draw() { System.out.println("Drawing a triangle"); }
}

public class HierarchicalDemo {
    public static void main(String[] args) {
        Circle c = new Circle();
        c.info();  c.draw();
        Square s = new Square();
        s.info();  s.draw();
        Triangle t = new Triangle();
        t.info();  t.draw();
    }
}
