// Exam version of the Factory Method pattern (write this in 10 minutes)
interface Shape { void draw(); }                                   // product
class Circle implements Shape { public void draw() { System.out.println("Drawing a Circle"); } }
class Square implements Shape { public void draw() { System.out.println("Drawing a Square"); } }

abstract class ShapeCreator {                                      // creator
    abstract Shape createShape();                                  // factory method
    void render() { createShape().draw(); }
}
class CircleCreator extends ShapeCreator { Shape createShape() { return new Circle(); } }
class SquareCreator extends ShapeCreator { Shape createShape() { return new Square(); } }

public class ShapeFactory {
    public static void main(String[] args) {
        ShapeCreator creator = new CircleCreator();   // choose the creator ...
        creator.render();
        creator = new SquareCreator();                // ... the client code is unchanged
        creator.render();
    }
}
