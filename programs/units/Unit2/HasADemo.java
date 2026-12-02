class Engine {                                   // a part
    private final int cc;
    Engine(int cc) { this.cc = cc; }
    void start() { System.out.println("  " + cc + "cc engine started"); }
}

class Vehicle {
    void move() { System.out.println("  vehicle moving"); }
}

class Car extends Vehicle {                      // IS-A: Car is a Vehicle (inheritance)
    private final Engine engine;                 // HAS-A: Car has an Engine (composition)
    Car(int cc) { engine = new Engine(cc); }
    void drive() {
        engine.start();                          // delegate work to the part
        move();                                  // inherited behaviour
    }
}

public class HasADemo {
    public static void main(String[] args) {
        Car c = new Car(1200);
        System.out.println("Car IS-A Vehicle? " + (c instanceof Vehicle));
        c.drive();
    }
}
